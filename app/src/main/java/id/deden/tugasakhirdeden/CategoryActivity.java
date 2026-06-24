package id.deden.tugasakhirdeden;

import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {

    private TtsHelper tts;
    private AccessibilityPrefs prefs;
    private HapticHelper haptic;
    private String category, categoryLabel;
    private static final int REQ_CODE_VOICE_DIFF = 300;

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

        setContentView(R.layout.activity_category);

        prefs         = new AccessibilityPrefs(this);
        tts           = new TtsHelper(this);
        haptic        = new HapticHelper(this);
        category      = getIntent().getStringExtra("CATEGORY");
        categoryLabel = getIntent().getStringExtra("CATEGORY_LABEL");

        TextView tvTitle = findViewById(R.id.tv_category_title);
        tvTitle.setText(categoryLabel);
        tvTitle.setTextSize(prefs.getFontSizeSp() + 6);

        // Sambutan otomatis dan aktifkan Mic setelah selesai bicara
        tts.setOnFinishListener(() -> {
            runOnUiThread(() -> startVoiceInput("Sebutkan tingkat kesulitan: Mudah, Sedang, atau Sulit"));
        });

        // Delay sedikit agar TTS siap
        tvTitle.postDelayed(() -> {
            String welcomeMsg = "Kategori " + categoryLabel + " dipilih. " +
                    "Tersedia tiga tingkat kesulitan: satu Mudah, dua Sedang, dan tiga Sulit. " +
                    "Sebutkan pilihan tingkat kesulitanmu sekarang.";
            tts.speak(welcomeMsg);
        }, 1000);

        setupDiffButton(R.id.btn_easy,   "EASY",   "Mudah");
        setupDiffButton(R.id.btn_medium, "MEDIUM", "Sedang");
        setupDiffButton(R.id.btn_hard,   "HARD",   "Sulit");

        float fs = prefs.getFontSizeSp();
        int[] ids = {R.id.btn_easy, R.id.btn_medium, R.id.btn_hard};
        for (int id : ids) {
            Button b = findViewById(id);
            if (b != null) b.setTextSize(fs);
        }

        ImageButton btnBack = findViewById(R.id.btn_back_icon);
        btnBack.setOnClickListener(v -> {
            haptic.tap();
            if (tts != null) tts.stop();
            finish();
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });
    }

    private void startVoiceInput(String prompt) {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "id-ID");
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, prompt);
        try {
            startActivityForResult(intent, REQ_CODE_VOICE_DIFF);
        } catch (Exception e) {
            Toast.makeText(this, "Voice input tidak didukung.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQ_CODE_VOICE_DIFF && resultCode == RESULT_OK && data != null) {
            ArrayList<String> results = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (results != null && !results.isEmpty()) {
                String choice = results.get(0).toLowerCase();
                
                if (choice.contains("mudah")) {
                    startGame("EASY", "Mudah");
                } else if (choice.contains("sedang")) {
                    startGame("MEDIUM", "Sedang");
                } else if (choice.contains("sulit") || choice.contains("hard")) {
                    startGame("HARD", "Sulit");
                } else {
                    tts.speak("Maaf, tingkat kesulitan tidak ditemukan. Silakan sebutkan: Mudah, Sedang, atau Sulit.");
                }
            }
        }
    }

    private void startGame(String difficulty, String label) {
        // Hapus listener agar tidak buka mic di halaman ini lagi saat TTS selesai
        tts.setOnFinishListener(null);
        if (tts != null) tts.stop();
        
        if (prefs.isTtsEnabled()) {
            tts.speak("Tingkat " + label + " dipilih. Permainan dimulai!");
        }

        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra("CATEGORY",   category);
        intent.putExtra("DIFFICULTY", difficulty);
        startActivity(intent);
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    private void setupDiffButton(int btnId, String difficulty, String label) {
        Button btn = findViewById(btnId);
        if (btn == null) return;
        btn.setText(label);
        btn.setContentDescription("Pilih tingkat " + label);
        btn.setOnClickListener(v -> {
            haptic.tap();
            startGame(difficulty, label);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (tts != null) tts.shutdown();
    }
}
