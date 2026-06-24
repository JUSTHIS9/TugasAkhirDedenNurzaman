package id.deden.tugasakhirdeden;

import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.util.ArrayList;

public class ProfileActivity extends AppCompatActivity {

    private EditText etName;
    private AccessibilityPrefs prefs;
    private TtsHelper tts;
    private HapticHelper haptic;
    private static final int REQ_CODE_VOICE_NAME = 100;
    private static final int REQ_CODE_VOICE_CONFIRM = 101;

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

        setContentView(R.layout.activity_profile);

        prefs = new AccessibilityPrefs(this);
        tts = new TtsHelper(this);
        haptic = new HapticHelper(this);
        etName = findViewById(R.id.et_name);

        // Nama dikosongkan setiap kali masuk (karena di-reset di Splash)
        etName.setText("");

        Button btnNext = findViewById(R.id.btn_next);
        Button btnSkip = findViewById(R.id.btn_skip);
        ImageButton btnVoice = findViewById(R.id.btn_voice);

        btnNext.setOnClickListener(v -> {
            haptic.tap();
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Masukkan nama kamu dulu ya!", Toast.LENGTH_SHORT).show();
                return;
            }
            prefs.setProfile(name);
            goToLoading();
        });

        btnSkip.setOnClickListener(v -> {
            haptic.tap();
            prefs.setProfile("Pemain");
            goToLoading();
        });

        btnVoice.setOnClickListener(v -> {
            haptic.tap();
            startVoiceInput(REQ_CODE_VOICE_NAME, "Sebutkan nama kamu...");
        });
    }

    private void startVoiceInput(int requestCode, String prompt) {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "id-ID");
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, prompt);
        try {
            startActivityForResult(intent, requestCode);
        } catch (Exception e) {
            Toast.makeText(this, "Voice input tidak didukung di perangkat ini.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {
            ArrayList<String> result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (result != null && !result.isEmpty()) {
                String spokenText = result.get(0);

                if (requestCode == REQ_CODE_VOICE_NAME) {
                    etName.setText(spokenText);
                    // Bacakan ulang dan minta konfirmasi
                    tts.speak("Nama kamu adalah " + spokenText + ". Apakah sudah benar?");
                    
                    // Tunggu TTS selesai bicara sebentar baru buka mic lagi untuk konfirmasi
                    etName.postDelayed(() -> startVoiceInput(REQ_CODE_VOICE_CONFIRM, "Katakan 'Benar' atau 'Salah'"), 3000);

                } else if (requestCode == REQ_CODE_VOICE_CONFIRM) {
                    if (spokenText.equalsIgnoreCase("benar") || spokenText.toLowerCase().contains("benar")) {
                        prefs.setProfile(etName.getText().toString());
                        goToLoading();
                    } else if (spokenText.equalsIgnoreCase("salah") || spokenText.toLowerCase().contains("salah")) {
                        tts.speak("Silakan sebutkan kembali nama kamu.");
                        etName.postDelayed(() -> startVoiceInput(REQ_CODE_VOICE_NAME, "Sebutkan nama kamu..."), 2000);
                    } else {
                        tts.speak("Maaf, saya tidak mengerti. Tolong katakan benar atau salah.");
                        etName.postDelayed(() -> startVoiceInput(REQ_CODE_VOICE_CONFIRM, "Katakan 'Benar' atau 'Salah'"), 2000);
                    }
                }
            }
        }
    }

    private void goToLoading() {
        if (tts != null) tts.stop();
        startActivity(new Intent(this, LoadingActivity.class));
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (tts != null) tts.shutdown();
    }
}
