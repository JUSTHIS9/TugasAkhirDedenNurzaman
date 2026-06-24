package id.deden.tugasakhirdeden;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class LoadingActivity extends AppCompatActivity {

    private TtsHelper tts;
    private HapticHelper haptic;

    @SuppressLint("SetTextI18n")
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

        setContentView(R.layout.activity_loading);

        AccessibilityPrefs prefs = new AccessibilityPrefs(this);
        haptic = new HapticHelper(this);
        String playerName = prefs.getProfile();

        TextView tvMsg = findViewById(R.id.tv_loading_msg);
        tvMsg.setText("Selamat Datang " + playerName + ",\nPertanyaan sudah menunggu…\nberani coba?");

        Button btnYes = findViewById(R.id.btn_yes);
        Button btnNo  = findViewById(R.id.btn_no);

        // TTS (Opsional agar lebih aksesibel)
        tts = new TtsHelper(this);
        new Handler().postDelayed(() -> {
            if (prefs.isTtsEnabled()) {
                tts.speak(tvMsg.getText().toString());
            }
        }, 500);

        btnYes.setOnClickListener(v -> {
            haptic.tap();
            // Suara konfirmasi sebelum pindah
            tts.speak("oke, selamat mencoba");
            
            // Berikan jeda sebentar agar suara terdengar baru pindah halaman
            new Handler().postDelayed(() -> {
                if (tts != null) tts.stop();
                Intent intent = new Intent(LoadingActivity.this, MainActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                finish();
            }, 2300);
        });

        btnNo.setOnClickListener(v -> {
            haptic.tap();
            // Suara konfirmasi "Baiklah"
            tts.speak("Baiklah");
            
            // Jeda sebentar agar suara terdengar baru pindah halaman kembali ke Profile
            new Handler().postDelayed(() -> {
                if (tts != null) tts.stop();
                Intent intent = new Intent(LoadingActivity.this, ProfileActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                finish();
            }, 1300);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (tts != null) tts.shutdown();
    }
}
