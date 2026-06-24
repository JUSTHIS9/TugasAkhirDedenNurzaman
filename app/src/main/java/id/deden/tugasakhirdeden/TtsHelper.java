package id.deden.tugasakhirdeden;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.util.Log;

import java.util.Locale;

public class TtsHelper {

    private TextToSpeech tts;
    private boolean ready = false;
    private static final String TAG = "TtsHelper";
    private Runnable onFinishListener;

    public TtsHelper(Context context) {
        tts = new TextToSpeech(context.getApplicationContext(), status -> {
            if (status == TextToSpeech.SUCCESS) {
                int result = tts.setLanguage(new Locale("id", "ID")); // Bahasa Indonesia
                if (result == TextToSpeech.LANG_MISSING_DATA ||
                    result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts.setLanguage(Locale.ENGLISH); // fallback
                }
                tts.setSpeechRate(0.85f);
                tts.setPitch(1.0f);
                
                tts.setOnUtteranceProgressListener(new UtteranceProgressListener() {
                    @Override public void onStart(String utteranceId) {}
                    @Override public void onDone(String utteranceId) {
                        if (onFinishListener != null) onFinishListener.run();
                    }
                    @Override public void onError(String utteranceId) {}
                });
                
                ready = true;
            } else {
                Log.e(TAG, "TTS initialization failed");
            }
        });
    }

    public void setOnFinishListener(Runnable listener) {
        this.onFinishListener = listener;
    }

    /** Langsung ucapkan teks (interrupt jika sedang bicara) */
    public void speak(String text) {
        if (ready && tts != null && text != null && !text.isEmpty()) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "tts_" + System.currentTimeMillis());
        }
    }

    /** Tambahkan ke antrian (tidak interrupt) */
    public void speakAdd(String text) {
        if (ready && tts != null && text != null) {
            tts.speak(text, TextToSpeech.QUEUE_ADD, null, "tts_" + System.currentTimeMillis());
        }
    }

    public void stop() {
        if (tts != null) tts.stop();
    }

    public void shutdown() {
        if (tts != null) { tts.stop(); tts.shutdown(); tts = null; ready = false; }
    }

    public boolean isReady() { return ready; }
}
