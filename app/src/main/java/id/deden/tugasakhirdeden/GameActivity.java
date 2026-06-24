package id.deden.tugasakhirdeden;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.speech.RecognizerIntent;
import android.view.View;
import android.view.WindowManager;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.util.ArrayList;
import java.util.List;

public class GameActivity extends AppCompatActivity {

    // ── Utils ──────────────────────────────────────────────────
    private AccessibilityPrefs prefs;
    private TtsHelper   tts;
    private HapticHelper haptic;
    private static final int REQ_CODE_VOICE_ANSWER = 400;

    // ── Data ───────────────────────────────────────────────────
    private List<Question> questions;
    private int currentIndex = 0;
    private int score  = 0;
    private int correct= 0;
    private int wrong  = 0;

    // ── Timer ──────────────────────────────────────────────────
    private CountDownTimer countDownTimer;
    private static final int TIME_PER_QUESTION = 20; // detik
    private boolean answered = false;

    // ── Scan Mode ─────────────────────────────────────────────
    private Handler  scanHandler = new Handler();
    private Runnable scanRunnable;
    private int      scanIndex = 0;
    private Button[] answerButtons;

    // ── Views ──────────────────────────────────────────────────
    private TextView  tvProgress, tvScore, tvTimer, tvQuestion, tvEmoji, tvSubtitleFeedback;
    private ProgressBar pbTimer;
    private Button   btnA, btnB, btnC, btnD;
    private CardView cardQuestion;
    private LinearLayout mainLayout, llFeedback;
    private ImageView ivFeedbackIcon;
    private TextView  tvFeedbackText;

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

        // Agar layar tetap menyala selama permainan
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        setContentView(R.layout.activity_game);

        prefs  = new AccessibilityPrefs(this);
        tts    = new TtsHelper(this);
        haptic = new HapticHelper(this);

        // Atur listener agar mic terbuka otomatis setelah soal dibacakan
        tts.setOnFinishListener(() -> {
            if (!answered) {
                runOnUiThread(() -> startVoiceInput("Sebutkan jawabanmu: A, B, C, atau D"));
            }
        });

        String category   = getIntent().getStringExtra("CATEGORY");
        String difficulty = getIntent().getStringExtra("DIFFICULTY");

        // Ambil soal: 10 soal untuk semua mode
        int limit = 10;
        questions = QuestionBank.get(category, difficulty, limit);

        if (questions.isEmpty()) {
            Toast.makeText(this, "Soal tidak tersedia untuk pilihan ini.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        bindViews();
        applyAccessibilityStyles();
        loadQuestion();
    }

    private void bindViews() {
        tvProgress       = findViewById(R.id.tv_progress);
        tvScore          = findViewById(R.id.tv_score);
        tvTimer          = findViewById(R.id.tv_timer);
        tvQuestion       = findViewById(R.id.tv_question);
        tvEmoji          = findViewById(R.id.tv_emoji);
        pbTimer          = findViewById(R.id.pb_timer);
        btnA             = findViewById(R.id.btn_a);
        btnB             = findViewById(R.id.btn_b);
        btnC             = findViewById(R.id.btn_c);
        btnD             = findViewById(R.id.btn_d);
        cardQuestion     = findViewById(R.id.card_question);
        llFeedback       = findViewById(R.id.ll_feedback);
        mainLayout       = findViewById(R.id.main_layout);
        ivFeedbackIcon   = findViewById(R.id.iv_feedback_icon);
        tvFeedbackText   = findViewById(R.id.tv_feedback_text);
        tvSubtitleFeedback = findViewById(R.id.tv_subtitle_feedback);

        answerButtons = new Button[]{btnA, btnB, btnC, btnD};

        btnA.setOnClickListener(v -> checkAnswer("A"));
        btnB.setOnClickListener(v -> checkAnswer("B"));
        btnC.setOnClickListener(v -> checkAnswer("C"));
        btnD.setOnClickListener(v -> checkAnswer("D"));
    }

    @SuppressLint("SetTextI18n")
    private void applyAccessibilityStyles() {
        float fs = prefs.getFontSizeSp();

        // Ukuran teks sesuai preferensi
        tvQuestion.setTextSize(fs + 2);
        for (Button b : answerButtons) b.setTextSize(fs);
        tvScore.setTextSize(fs - 2);
        tvProgress.setTextSize(fs - 2);

        // High contrast mode (Tunanetra)
        if (prefs.isHighContrast()) {
            if (mainLayout != null) mainLayout.setBackgroundColor(Color.WHITE);
            tvQuestion.setTextColor(Color.WHITE);
            tvProgress.setTextColor(Color.YELLOW);
            for (Button b : answerButtons) {
                b.setBackgroundColor(Color.parseColor("#333333"));
                b.setTextColor(Color.WHITE);
            }
        } else {
            if (mainLayout != null) mainLayout.setBackgroundColor(Color.WHITE);
        }

        // Pastikan pilihan C dan D selalu muncul (Pembatasan Easy Mode dihapus)
        btnC.setVisibility(View.VISIBLE);
        btnD.setVisibility(View.VISIBLE);

        // Subtitle mode (Tunarungu) — aktifkan panel subtitle
        if (prefs.isSubtitleMode()) {
            tvSubtitleFeedback.setVisibility(View.VISIBLE);
        }

        // Scan mode (Tunadaksa) — mulai auto-scan
        if (prefs.isScanMode()) {
            startScanMode();
            // Seluruh layar bisa di-tap untuk memilih pilihan yang disorot
            getWindow().getDecorView().setOnClickListener(v -> selectScannedOption());
        }

        // Timer
        if (prefs.isNoTimer()) {
            tvTimer.setVisibility(View.GONE);
            pbTimer.setVisibility(View.GONE);
        }
    }

    @SuppressLint("SetTextI18n")
    private void loadQuestion() {
        if (currentIndex >= questions.size()) {
            finishGame();
            return;
        }

        answered = false;
        Question q = questions.get(currentIndex);

        // Reset warna tombol
        resetButtonColors();
        llFeedback.setVisibility(View.GONE);

        // Isi konten
        tvProgress.setText("Soal " + (currentIndex + 1) + " / " + questions.size());
        tvScore.setText("Skor: " + score);
        tvQuestion.setText(q.getQuestionText());
        
        // Emoji hint removed (Hapus emoji)
        tvEmoji.setVisibility(View.GONE);

        btnA.setText("A.  " + q.getOptionA());
        btnB.setText("B.  " + q.getOptionB());
        btnC.setText("C.  " + q.getOptionC());
        btnD.setText("D.  " + q.getOptionD());

        // ContentDescription untuk TalkBack (Tunanetra)
        btnA.setContentDescription("Pilihan A: " + q.getOptionA());
        btnB.setContentDescription("Pilihan B: " + q.getOptionB());
        btnC.setContentDescription("Pilihan C: " + q.getOptionC());
        btnD.setContentDescription("Pilihan D: " + q.getOptionD());

        // TTS baca soal (Tunanetra/Umum)
        if (prefs.isTtsEnabled()) {
            String ttsTextContent = "Soal " + (currentIndex + 1) + ". " + q.getQuestionText()
                    + ". Pilihan A: " + q.getOptionA()
                    + ". Pilihan B: " + q.getOptionB()
                    + ". Pilihan C: " + q.getOptionC()
                    + ". Pilihan D: " + q.getOptionD();
            
            // PERBAIKAN: Berikan delay khusus untuk soal pertama (indeks 0) agar TTS siap
            if (currentIndex == 0) {
                new Handler().postDelayed(() -> tts.speak(ttsTextContent), 1500);
            } else {
                tts.speak(ttsTextContent);
            }
        }

        // Subtitle update (Tunarungu)
        if (prefs.isSubtitleMode()) {
            tvSubtitleFeedback.setText("📋 " + q.getQuestionText());
        }

        // Timer
        if (!prefs.isNoTimer()) startTimer();

        // Reset scan
        scanIndex = 0;
    }

    private void startVoiceInput(String prompt) {
        if (isFinishing()) return;
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "id-ID");
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, prompt);
        try {
            startActivityForResult(intent, REQ_CODE_VOICE_ANSWER);
        } catch (Exception e) {
            // Toast.makeText(this, "Voice input tidak didukung.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQ_CODE_VOICE_ANSWER && resultCode == RESULT_OK && data != null) {
            ArrayList<String> results = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (results != null && !results.isEmpty()) {
                String spoken = results.get(0).toLowerCase();
                Question q = questions.get(currentIndex);

                // Cek Huruf (A, B, C, D)
                if (spoken.startsWith("a") || spoken.contains("pilihan a")) checkAnswer("A");
                else if (spoken.startsWith("b") || spoken.contains("pilihan b")) checkAnswer("B");
                else if (spoken.startsWith("c") || spoken.contains("pilihan c")) checkAnswer("C");
                else if (spoken.startsWith("d") || spoken.contains("pilihan d")) checkAnswer("D");
                
                // Cek Isi Jawaban (Misal: user bilang "Jakarta")
                else if (spoken.contains(q.getOptionA().toLowerCase())) checkAnswer("A");
                else if (spoken.contains(q.getOptionB().toLowerCase())) checkAnswer("B");
                else if (spoken.contains(q.getOptionC().toLowerCase())) checkAnswer("C");
                else if (spoken.contains(q.getOptionD().toLowerCase())) checkAnswer("D");
                
                else {
                    tts.speak("Maaf, jawaban tidak dimengerti. Silakan sebutkan pilihan atau isi jawabannya.");
                }
            }
        }
    }

    // ── Timer ─────────────────────────────────────────────────
    private void startTimer() {
        if (countDownTimer != null) countDownTimer.cancel();
        pbTimer.setMax(TIME_PER_QUESTION);
        pbTimer.setProgress(TIME_PER_QUESTION);

        countDownTimer = new CountDownTimer(TIME_PER_QUESTION * 1000L, 1000) {
            @SuppressLint("SetTextI18n")
            @Override public void onTick(long ms) {
                int secs = (int)(ms / 1000);
                tvTimer.setText("⏱ " + secs + "s");
                pbTimer.setProgress(secs);
                if (secs <= 5) tvTimer.setTextColor(Color.RED);
                else tvTimer.setTextColor(Color.parseColor("#FF6F00"));
            }
            @Override public void onFinish() {
                if (!answered) {
                    // Waktu habis = salah
                    showFeedback(false, "⏰ Waktu habis! Jawaban: " +
                            questions.get(currentIndex).getCorrectAnswer());
                    wrong++;
                    answered = true;
                    new Handler().postDelayed(() -> nextQuestion(), 2000);
                }
            }
        }.start();
    }

    // ── Cek jawaban ───────────────────────────────────────────
    private void checkAnswer(String selected) {
        if (answered) return;
        answered = true;
        haptic.tap();

        if (countDownTimer != null) countDownTimer.cancel();

        Question q = questions.get(currentIndex);
        boolean isCorrect = q.isCorrect(selected);

        // Warnai tombol yang dipilih
        Button selectedBtn = getButtonByLetter(selected);
        Button correctBtn  = getButtonByLetter(q.getCorrectAnswer());

        if (isCorrect) {
            score += 10;
            correct++;
            if (selectedBtn != null) selectedBtn.setBackgroundColor(Color.parseColor("#4CAF50"));
            haptic.correct();
            showFeedback(true, "✅ Benar! +10 poin 🎉");
            if (prefs.isTtsEnabled()) tts.speak("Benar! Luar biasa!");
        } else {
            wrong++;
            if (selectedBtn != null) selectedBtn.setBackgroundColor(Color.parseColor("#F44336"));
            if (correctBtn  != null) correctBtn.setBackgroundColor(Color.parseColor("#4CAF50"));
            haptic.wrong();
            showFeedback(false, "❌ Salah. Jawaban benar: " + q.getCorrectAnswer()
                    + ". " + q.getExplanation());
            if (prefs.isTtsEnabled()) tts.speak("Salah. Jawaban yang benar adalah "
                    + q.getOptionByLetter(q.getCorrectAnswer()));
        }

        // Update score display
        tvScore.setText("Skor: " + score);

        new Handler().postDelayed(() -> nextQuestion(), 3000);
    }

    private void showFeedback(boolean correct, String msg) {
        llFeedback.setVisibility(View.VISIBLE);
        tvFeedbackText.setText(msg);
        ivFeedbackIcon.setImageResource(correct ? R.drawable.ic_correct : R.drawable.ic_wrong);
        llFeedback.setBackgroundColor(correct
                ? Color.parseColor("#E8F5E9") : Color.parseColor("#FFEBEE"));

        // Subtitle visual (Tunarungu)
        if (prefs.isSubtitleMode()) {
            tvSubtitleFeedback.setText(msg);
        }

        // Animasi flash
        llFeedback.setAlpha(0f);
        llFeedback.animate().alpha(1f).setDuration(250).start();
    }

    private void nextQuestion() {
        currentIndex++;
        loadQuestion();
    }

    // ── Scan Mode (Tunadaksa) ─────────────────────────────────
    private void startScanMode() {
        scanRunnable = new Runnable() {
            @Override public void run() {
                if (answered) return;
                resetButtonColors();
                scanIndex = (scanIndex + 1) % 4; // Selalu scan 4 tombol
                Button highlighted = answerButtons[scanIndex];
                highlighted.setBackgroundColor(Color.parseColor("#FF6F00"));
                scanHandler.postDelayed(this, 900);
            }
        };
        scanHandler.postDelayed(scanRunnable, 900);
    }

    private void selectScannedOption() {
        if (answered) return;
        String[] letters = {"A", "B", "C", "D"};
        if (scanIndex < 4) {
            checkAnswer(letters[scanIndex]);
        }
    }

    // ── Helpers ───────────────────────────────────────────────
    private void resetButtonColors() {
        int defaultColor = prefs.isHighContrast()
                ? Color.parseColor("#333333")
                : Color.parseColor("#5C6BC0");
        for (Button b : answerButtons) b.setBackgroundColor(defaultColor);
    }

    private Button getButtonByLetter(String letter) {
        switch (letter) {
            case "A": return btnA;
            case "B": return btnB;
            case "C": return btnC;
            case "D": return btnD;
        }
        return null;
    }

    // ── Selesai game ──────────────────────────────────────────
    private void finishGame() {
        if (countDownTimer != null) countDownTimer.cancel();
        scanHandler.removeCallbacksAndMessages(null);
        haptic.reward();
        if (tts != null) {
            tts.stop();
            if (prefs.isTtsEnabled()) {
                tts.speak("Permainan selesai! Skor kamu adalah " + score
                        + " dari " + (questions.size() * 10) + ".");
            }
        }
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("SCORE",    score);
        intent.putExtra("CORRECT",  correct);
        intent.putExtra("WRONG",    wrong);
        intent.putExtra("TOTAL",    questions.size());
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) countDownTimer.cancel();
        scanHandler.removeCallbacksAndMessages(null);
        if (tts != null) tts.shutdown();
    }
}
