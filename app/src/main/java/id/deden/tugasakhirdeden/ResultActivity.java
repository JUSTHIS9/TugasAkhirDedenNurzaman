package id.deden.tugasakhirdeden;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class ResultActivity extends AppCompatActivity {

    private TtsHelper tts;
    private HapticHelper haptic;
    private AccessibilityPrefs prefs;
    private Handler autoReturnHandler = new Handler();
    private Runnable autoReturnRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Hide System Bars (Immersive Mode)
        WindowInsetsControllerCompat windowInsetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        windowInsetsController.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        );
        windowInsetsController.hide(WindowInsetsCompat.Type.systemBars());

        // Keep screen on
        getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        setContentView(R.layout.activity_result);

        prefs  = new AccessibilityPrefs(this);
        tts    = new TtsHelper(this);
        haptic = new HapticHelper(this);

        int score   = getIntent().getIntExtra("SCORE",   0);
        int correct = getIntent().getIntExtra("CORRECT", 0);
        int wrong   = getIntent().getIntExtra("WRONG",   0);
        int total   = getIntent().getIntExtra("TOTAL",   10);

        // Hitung bintang (1–3)
        double pct = total > 0 ? (double) correct / total : 0;
        int stars = pct >= 0.9 ? 3 : pct >= 0.6 ? 2 : 1;

        // ── Views ─────────────────────────────────────────────
        TextView tvStars    = findViewById(R.id.tv_stars);
        TextView tvScore    = findViewById(R.id.tv_result_score);
        TextView tvCorrect  = findViewById(R.id.tv_correct);
        TextView tvWrong    = findViewById(R.id.tv_wrong);
        TextView tvMessage  = findViewById(R.id.tv_message);
        Button btnPlayAgain = findViewById(R.id.btn_play_again);
        ImageButton btnBack = findViewById(R.id.btn_back_icon);

        // ── Bintang ───────────────────────────────────────────
        StringBuilder starStr = new StringBuilder();
        for (int i = 0; i < stars; i++) starStr.append("⭐ ");
        tvStars.setText(starStr.toString().trim());
        tvStars.setTextSize(prefs.getFontSizeSp() + 16);

        // ── Skor ──────────────────────────────────────────────
        tvScore.setText(String.valueOf(score));
        tvScore.setTextSize(prefs.getFontSizeSp() + 20);
        tvCorrect.setText("✅ Benar: " + correct);
        tvWrong.setText("❌ Salah: " + wrong);

        float fs = prefs.getFontSizeSp();
        tvCorrect.setTextSize(fs);
        tvWrong.setTextSize(fs);

        // ── Pesan motivasi ────────────────────────────────────
        String msg;
        if (stars == 3)     msg = " Luar Biasa! Kamu hebat!";
        else if (stars == 2) msg = " Bagus! Terus semangat belajar!";
        else                 msg = " Jangan menyerah! Coba lagi ya!";
        tvMessage.setText(msg);
        tvMessage.setTextSize(fs + 2);

        // ── TTS (Tunanetra) ───────────────────────────────────
        if (prefs.isTtsEnabled()) {
            tts.speak(msg + " Skor kamu " + score + " poin. "
                    + correct + " soal benar dan " + wrong + " soal salah.");
        }

        // ── Haptic reward (Tunadaksa/Tunanetra) ───────────────
        haptic.reward();

        // ── Navigasi ──────────────────────────────────────────
        btnPlayAgain.setOnClickListener(v -> {
            autoReturnHandler.removeCallbacks(autoReturnRunnable);
            if (tts != null) tts.stop();
            startActivity(new Intent(this, MainActivity.class)
                    .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });

        btnPlayAgain.setTextSize(fs);

        btnBack.setOnClickListener(v -> {
            autoReturnHandler.removeCallbacks(autoReturnRunnable);
            if (tts != null) tts.stop();
            startActivity(new Intent(this, MainActivity.class)
                    .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });

        // ── Auto Return (15 Detik) ────────────────────────────
        autoReturnRunnable = () -> {
            if (!isFinishing()) {
                if (tts != null) tts.stop();
                startActivity(new Intent(ResultActivity.this, MainActivity.class)
                        .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                finish();
            }
        };
        autoReturnHandler.postDelayed(autoReturnRunnable, 15000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (autoReturnHandler != null) {
            autoReturnHandler.removeCallbacks(autoReturnRunnable);
        }
        if (tts != null) tts.shutdown();
    }
}
