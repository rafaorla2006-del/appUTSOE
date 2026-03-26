package com.example.appcursosuveg;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView; // Sigue siendo necesario para TextView, pero no lo usaremos directamente
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    private static final long SPLASH_DURATION = 3000L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_activity);

        // ELIMINADO/COMENTADO: ImageView logoImageView = findViewById(R.id.logoImageView);
        TextView appNameTextView = findViewById(R.id.textView);

        Animation fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        // ELIMINADO/COMENTADO: logoImageView.startAnimation(fadeInAnimation);
        appNameTextView.startAnimation(fadeInAnimation);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Animation fadeOutAnimation = AnimationUtils.loadAnimation(SplashActivity.this, R.anim.fade_out);

            fadeOutAnimation.setAnimationListener(new Animation.AnimationListener() {
                @Override
                public void onAnimationStart(Animation animation) {}

                @Override
                public void onAnimationEnd(Animation animation) {
                    Intent intent = new Intent(SplashActivity.this, IntroActivity.class);
                    startActivity(intent);
                    finish();
                }

                @Override
                public void onAnimationRepeat(Animation animation) {}
            });

            // ELIMINADO/COMENTADO: logoImageView.startAnimation(fadeOutAnimation);
            appNameTextView.startAnimation(fadeOutAnimation);

        }, SPLASH_DURATION);
    }
}