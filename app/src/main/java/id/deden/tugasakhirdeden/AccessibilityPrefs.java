package id.deden.tugasakhirdeden;

import android.content.Context;
import android.content.SharedPreferences;

public class AccessibilityPrefs {

    private static final String PREF_NAME       = "eduquest_prefs";
    private static final String KEY_TTS         = "tts_enabled";
    private static final String KEY_HIGH_CONTRAST= "high_contrast";
    private static final String KEY_FONT_SIZE    = "font_size";   // 1=S,2=M,3=L,4=XL
    private static final String KEY_SCAN_MODE    = "scan_mode";
    private static final String KEY_SUBTITLE     = "subtitle_mode";
    private static final String KEY_HAPTIC       = "haptic";
    private static final String KEY_NO_TIMER     = "no_timer";
    private static final String KEY_EASY_MODE    = "easy_mode";   // 2 pilihan saja
    private static final String KEY_PROFILE      = "profile_name";

    private final SharedPreferences prefs;

    public AccessibilityPrefs(Context ctx) {
        prefs = ctx.getApplicationContext()
                   .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // ── TTS (Tunanetra) ───────────────────────────────────────
    public boolean isTtsEnabled()          { return prefs.getBoolean(KEY_TTS, false); }
    public void    setTtsEnabled(boolean v){ prefs.edit().putBoolean(KEY_TTS, v).apply(); }

    // ── High Contrast (Tunanetra) ─────────────────────────────
    public boolean isHighContrast()          { return prefs.getBoolean(KEY_HIGH_CONTRAST, false); }
    public void    setHighContrast(boolean v){ prefs.edit().putBoolean(KEY_HIGH_CONTRAST, v).apply(); }

    // ── Font Size: 1=S 2=M 3=L 4=XL ─────────────────────────
    public int  getFontSize()        { return prefs.getInt(KEY_FONT_SIZE, 2); }
    public void setFontSize(int v)   { prefs.edit().putInt(KEY_FONT_SIZE, v).apply(); }
    public float getFontSizeSp() {
        switch (getFontSize()) {
            case 1: return 14f;
            case 3: return 22f;
            case 4: return 28f;
            default: return 18f;
        }
    }

    // ── Scan Mode (Tunadaksa) ─────────────────────────────────
    public boolean isScanMode()          { return prefs.getBoolean(KEY_SCAN_MODE, false); }
    public void    setScanMode(boolean v){ prefs.edit().putBoolean(KEY_SCAN_MODE, v).apply(); }

    // ── Subtitle / Visual Mode (Tunarungu) ───────────────────
    public boolean isSubtitleMode()          { return prefs.getBoolean(KEY_SUBTITLE, false); }
    public void    setSubtitleMode(boolean v){ prefs.edit().putBoolean(KEY_SUBTITLE, v).apply(); }

    // ── Haptic (Tunanetra/Tunadaksa) ─────────────────────────
    public boolean isHapticEnabled()          { return prefs.getBoolean(KEY_HAPTIC, true); }
    public void    setHapticEnabled(boolean v){ prefs.edit().putBoolean(KEY_HAPTIC, v).apply(); }

    // ── No Timer (Tunadaksa/Tunagrahita) ─────────────────────
    public boolean isNoTimer()          { return prefs.getBoolean(KEY_NO_TIMER, false); }
    public void    setNoTimer(boolean v){ prefs.edit().putBoolean(KEY_NO_TIMER, v).apply(); }

    // ── Easy Mode / 2 pilihan (Tunagrahita) ──────────────────
    public boolean isEasyMode()          { return prefs.getBoolean(KEY_EASY_MODE, false); }
    public void    setEasyMode(boolean v){ prefs.edit().putBoolean(KEY_EASY_MODE, v).apply(); }

    // ── Profile ───────────────────────────────────────────────
    public String getProfile()         { return prefs.getString(KEY_PROFILE, "Pemain"); }
    public void   setProfile(String v) { prefs.edit().putString(KEY_PROFILE, v).apply(); }
}
