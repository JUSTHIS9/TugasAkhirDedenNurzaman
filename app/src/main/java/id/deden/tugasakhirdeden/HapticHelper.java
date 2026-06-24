package id.deden.tugasakhirdeden;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

public class HapticHelper {

    private final Vibrator vibrator;
    private final AccessibilityPrefs prefs;
    private final AudioManager audioManager;

    public HapticHelper(Context ctx) {
        vibrator = (Vibrator) ctx.getSystemService(Context.VIBRATOR_SERVICE);
        prefs    = new AccessibilityPrefs(ctx);
        audioManager = (AudioManager) ctx.getSystemService(Context.AUDIO_SERVICE);
    }

    /** Getaran pendek = jawaban BENAR */
    public void correct() {
        if (!prefs.isHapticEnabled()) return;
        vibrate(new long[]{0, 60, 40, 60}, -1);
    }

    /** Getaran panjang = jawaban SALAH */
    public void wrong() {
        if (!prefs.isHapticEnabled()) return;
        vibrate(new long[]{0, 300}, -1);
    }

    /** Getaran singkat & suara klik = tap / navigasi */
    public void tap() {
        // Mainkan suara klik sistem
        if (audioManager != null) {
            audioManager.playSoundEffect(AudioManager.FX_KEY_CLICK);
        }
        
        // Getaran
        if (!prefs.isHapticEnabled()) return;
        vibrate(new long[]{0, 30}, -1);
    }

    /** Pola getaran = reward / menang */
    public void reward() {
        if (!prefs.isHapticEnabled()) return;
        vibrate(new long[]{0, 50, 30, 50, 30, 100}, -1);
    }

    private void vibrate(long[] pattern, int repeat) {
        if (vibrator == null || !vibrator.hasVibrator()) return;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createWaveform(pattern, repeat));
        } else {
            vibrator.vibrate(pattern, repeat);
        }
    }
}
