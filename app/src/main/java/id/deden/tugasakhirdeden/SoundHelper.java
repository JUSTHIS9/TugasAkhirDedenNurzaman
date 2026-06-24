package id.deden.tugasakhirdeden;

import android.content.Context;
import android.media.AudioManager;
import android.view.SoundEffectConstants;

public class SoundHelper {

    private final AudioManager audioManager;

    public SoundHelper(Context ctx) {
        audioManager = (AudioManager) ctx.getSystemService(Context.AUDIO_SERVICE);
    }

    /** Memainkan suara klik sistem */
    public void playClick() {
        if (audioManager != null) {
            audioManager.playSoundEffect(AudioManager.FX_KEY_CLICK);
        }
    }
}
