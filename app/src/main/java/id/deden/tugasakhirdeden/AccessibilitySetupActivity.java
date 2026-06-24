package id.deden.tugasakhirdeden;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class AccessibilitySetupActivity extends AppCompatActivity {

    private AccessibilityPrefs prefs;

    // Switches
    private Switch swTts, swHighContrast, swScanMode, swSubtitle, swHaptic, swNoTimer, swEasyMode;
    private RadioGroup rgFontSize;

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

        setContentView(R.layout.activity_accessibility_setup);

        prefs = new AccessibilityPrefs(this);

        // ── Bind views ────────────────────────────────────────
        swTts         = findViewById(R.id.sw_tts);
        swHighContrast= findViewById(R.id.sw_high_contrast);
        swScanMode    = findViewById(R.id.sw_scan_mode);
        swSubtitle    = findViewById(R.id.sw_subtitle);
        swHaptic      = findViewById(R.id.sw_haptic);
        swNoTimer     = findViewById(R.id.sw_no_timer);
        swEasyMode    = findViewById(R.id.sw_easy_mode);
        rgFontSize    = findViewById(R.id.rg_font_size);

        // ── Load saved values ─────────────────────────────────
        swTts.setChecked(prefs.isTtsEnabled());
        swHighContrast.setChecked(prefs.isHighContrast());
        swScanMode.setChecked(prefs.isScanMode());
        swSubtitle.setChecked(prefs.isSubtitleMode());
        swHaptic.setChecked(prefs.isHapticEnabled());
        swNoTimer.setChecked(prefs.isNoTimer());
        swEasyMode.setChecked(prefs.isEasyMode());

        // Font size radio
        int fs = prefs.getFontSize();
        int radioId = R.id.rb_font_m;
        if (fs == 1) radioId = R.id.rb_font_s;
        else if (fs == 3) radioId = R.id.rb_font_l;
        else if (fs == 4) radioId = R.id.rb_font_xl;
        rgFontSize.check(radioId);

        // ── Save on change ────────────────────────────────────
        swTts.setOnCheckedChangeListener((b, v)         -> prefs.setTtsEnabled(v));
        swHighContrast.setOnCheckedChangeListener((b,v) -> prefs.setHighContrast(v));
        swScanMode.setOnCheckedChangeListener((b, v)    -> prefs.setScanMode(v));
        swSubtitle.setOnCheckedChangeListener((b, v)    -> prefs.setSubtitleMode(v));
        swHaptic.setOnCheckedChangeListener((b, v)      -> prefs.setHapticEnabled(v));
        swNoTimer.setOnCheckedChangeListener((b, v)     -> prefs.setNoTimer(v));
        swEasyMode.setOnCheckedChangeListener((b, v)    -> prefs.setEasyMode(v));

        rgFontSize.setOnCheckedChangeListener((g, id) -> {
            if      (id == R.id.rb_font_s)  prefs.setFontSize(1);
            else if (id == R.id.rb_font_m)  prefs.setFontSize(2);
            else if (id == R.id.rb_font_l)  prefs.setFontSize(3);
            else if (id == R.id.rb_font_xl) prefs.setFontSize(4);
        });

        // ── Tombol Mulai ──────────────────────────────────────
        Button btnStart = findViewById(R.id.btn_done);
        btnStart.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        // Preset cepat
        Button btnPresetNetra  = findViewById(R.id.btn_preset_netra);
        Button btnPresetRungu  = findViewById(R.id.btn_preset_rungu);
        Button btnPresetDaksa  = findViewById(R.id.btn_preset_daksa);
        Button btnPresetGrahita= findViewById(R.id.btn_preset_grahita);

        btnPresetNetra.setOnClickListener(v -> applyPresetNetra());
        btnPresetRungu.setOnClickListener(v -> applyPresetRungu());
        btnPresetDaksa.setOnClickListener(v -> applyPresetDaksa());
        btnPresetGrahita.setOnClickListener(v -> applyPresetGrahita());
    }

    // ── Preset untuk Tunanetra ────────────────────────────────
    private void applyPresetNetra() {
        prefs.setTtsEnabled(true);   prefs.setHighContrast(true);
        prefs.setHapticEnabled(true); prefs.setFontSize(4);
        reload();
        Toast.makeText(this, "✅ Preset Tunanetra diterapkan", Toast.LENGTH_SHORT).show();
    }

    // ── Preset untuk Tunarungu ────────────────────────────────
    private void applyPresetRungu() {
        prefs.setTtsEnabled(false);  prefs.setSubtitleMode(true);
        prefs.setFontSize(3);        prefs.setHapticEnabled(true);
        reload();
        Toast.makeText(this, "✅ Preset Tunarungu diterapkan", Toast.LENGTH_SHORT).show();
    }

    // ── Preset untuk Tunadaksa ────────────────────────────────
    private void applyPresetDaksa() {
        prefs.setScanMode(true);  prefs.setNoTimer(true);
        prefs.setFontSize(3);     prefs.setHapticEnabled(true);
        reload();
        Toast.makeText(this, "✅ Preset Tunadaksa diterapkan", Toast.LENGTH_SHORT).show();
    }

    // ── Preset untuk Tunagrahita ──────────────────────────────
    private void applyPresetGrahita() {
        prefs.setEasyMode(true); prefs.setNoTimer(true);
        prefs.setTtsEnabled(true); prefs.setFontSize(4);
        reload();
        Toast.makeText(this, "✅ Preset Tunagrahita diterapkan", Toast.LENGTH_SHORT).show();
    }

    private void reload() {
        recreate();
    }
}
