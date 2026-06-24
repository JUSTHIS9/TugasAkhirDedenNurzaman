package id.deden.tugasakhirdeden;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class SplashActivity extends AppCompatActivity {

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

        // Keep screen on throughout the app
        getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        // Reset nama pemain setiap kali aplikasi dibuka (Close/Restart)
        AccessibilityPrefs prefs = new AccessibilityPrefs(this);
        prefs.setProfile("Pemain");

        setContentView(R.layout.activity_splash);

        TextView tvLogo = findViewById(R.id.tv_logo);
        TextView tvTagline = findViewById(R.id.tv_tagline);
        android.widget.ProgressBar pbLoading = findViewById(R.id.pb_loading);

        // Animasi fade-in
        AlphaAnimation fadeIn = new AlphaAnimation(0f, 1f);
        fadeIn.setDuration(1200);
        tvLogo.startAnimation(fadeIn);
        tvTagline.startAnimation(fadeIn);
        if (pbLoading != null) pbLoading.startAnimation(fadeIn);

        // Pindah ke ProfileActivity setelah 2 detik
        new Handler().postDelayed(() -> {
            startActivity(new Intent(this, ProfileActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        }, 2200);
    }
}
