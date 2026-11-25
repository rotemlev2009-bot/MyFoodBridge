package com.rotem.myfoodbridge;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Splash extends AppCompatActivity {

    private ImageView myImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //קישור לתמונה מהעיצוב
        myImageView = findViewById(R.id.imageView3);

        // טעינה והפעלה של האנימציה
        Animation myFadeInAnimation = AnimationUtils.loadAnimation(Splash.this, R.anim.tween);
        myImageView.startAnimation(myFadeInAnimation);

        // יצירת Thread להמתנה ומעבר למסך הבא
        Thread mSplashThread = new Thread() {
            @Override
            public void run() {
                try {
                    synchronized (this) {
                        wait(3000); // המתנה של 3 שניות (3000 מילי-שניות)
                    }
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }

                // מעבר למסך הבא וסגירת מסך הפתיחה
                Intent intent = new Intent(Splash.this, MainActivity.class); // ודאי ששם המחלקה תואם למסך הבא שלך!
                startActivity(intent);
                finish();
            }
        };
        mSplashThread.start();
    }
}