package id.deden.tugasakhirdeden;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.view.View;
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

public class MainActivity extends AppCompatActivity {

    private TtsHelper tts;
    private AccessibilityPrefs prefs;
    private HapticHelper haptic;
    private static final int REQ_CODE_VOICE_CAT = 200;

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

        setContentView(R.layout.activity_main);

        prefs = new AccessibilityPrefs(this);
        tts   = new TtsHelper(this);
        haptic = new HapticHelper(this);

        String name = prefs.getProfile();
        
        TextView tvWelcome = findViewById(R.id.tv_welcome);
        TextView tvTitle = findViewById(R.id.tv_title);
        TextView tvSelect = findViewById(R.id.tv_select_category);
        
        tvWelcome.setText("Halo, " + name + "! 👋");
        tvWelcome.setTextSize(prefs.getFontSizeSp() + 4);

        ImageButton btnBack = findViewById(R.id.btn_back_to_profile);
        ImageButton btnSettings = findViewById(R.id.btn_settings_icon);
        View ivBackground = findViewById(R.id.iv_background);

        if (ivBackground != null) ivBackground.setVisibility(View.VISIBLE);
        
        tvWelcome.setTextColor(Color.WHITE);
        tvTitle.setTextColor(Color.WHITE);
        btnBack.setColorFilter(Color.WHITE);
        btnSettings.setColorFilter(Color.WHITE);

        if (prefs.isHighContrast()) {
            tvSelect.setTextColor(Color.YELLOW);
        } else {
            tvSelect.setTextColor(Color.WHITE);
        }

        // Sambutan otomatis dan aktifkan Mic setelah selesai bicara
        tts.setOnFinishListener(() -> {
            runOnUiThread(() -> startVoiceInput("Sebutkan pilihan kategori: Matematika, Bahasa, atau I P A"));
        });

        // Delay sedikit agar TTS siap
        tvWelcome.postDelayed(() -> {
            String welcomeMsg = "Halo " + name + "! Selamat datang di EduQuest. " +
                    "Pilihan kategori permainannya adalah: pertama Matematika, kedua Bahasa Indonesia, dan yang ketiga Ilmu Pengetahuan Alam. " +
                    "Sebutkan pilihanmu sekarang.";
            tts.speak(welcomeMsg);
        }, 1000);

        // Tombol kategori
        setupCategoryButton(R.id.btn_math,   "MATH",   "Matematika");
        setupCategoryButton(R.id.btn_bahasa, "BAHASA", "Bahasa Indonesia");
        setupCategoryButton(R.id.btn_ipa,    "IPA",    "Ilmu Pengetahuan Alam");

        btnBack.setOnClickListener(v -> {
            haptic.tap();
            if (tts != null) tts.stop();
            startActivity(new Intent(this, ProfileActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        });

        btnSettings.setOnClickListener(v -> {
            haptic.tap();
            if (tts != null) tts.stop();
            startActivity(new Intent(this, AccessibilitySetupActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        float fs = prefs.getFontSizeSp();
        int[] btnIds = {R.id.btn_math, R.id.btn_bahasa, R.id.btn_ipa};
        for (int bid : btnIds) {
            Button b = findViewById(bid);
            if (b != null) b.setTextSize(fs);
        }
    }

    private void startVoiceInput(String prompt) {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "id-ID");
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, prompt);
        try {
            startActivityForResult(intent, REQ_CODE_VOICE_CAT);
        } catch (Exception e) {
            Toast.makeText(this, "Voice input tidak didukung.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQ_CODE_VOICE_CAT && resultCode == RESULT_OK && data != null) {
            ArrayList<String> results = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (results != null && !results.isEmpty()) {
                String choice = results.get(0).toLowerCase();
                
                if (choice.contains("matematika")) {
                    goToCategory("MATH", "Matematika");
                } else if (choice.contains("bahasa")) {
                    goToCategory("BAHASA", "Bahasa Indonesia");
                } else if (choice.contains("alam") || choice.contains("ipa") || choice.contains("ilmu")) {
                    goToCategory("IPA", "Ilmu Pengetahuan Alam");
                } else {
                    tts.speak("Maaf, kategori tidak ditemukan. Silakan sebutkan: Matematika, Bahasa, atau I P A.");
                }
            }
        }
    }

    private void goToCategory(String category, String label) {
        if (tts != null) tts.stop();
        Intent intent = new Intent(this, CategoryActivity.class);
        intent.putExtra("CATEGORY", category);
        intent.putExtra("CATEGORY_LABEL", label);
        startActivity(intent);
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    private void setupCategoryButton(int btnId, String category, String label) {
        Button btn = findViewById(btnId);
        if (btn == null) return;
        btn.setText(label);
        btn.setContentDescription("Pilih kategori " + label);
        btn.setOnClickListener(v -> {
            haptic.tap();
            goToCategory(category, label);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (tts != null) tts.shutdown();
    }
}
