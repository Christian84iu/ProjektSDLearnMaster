package com.designwerk.LearnMaster;

import androidx.appcompat.app.AppCompatActivity;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;

public class MainActivity extends AppCompatActivity {


    FrameLayout cardLayotFront;
    FrameLayout cardLayot2Back;

    Button buttonFlipCard;
    Button buttonFlipCard2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ausblenden der Action Bar
        getSupportActionBar().hide();

        cardLayotFront = findViewById(R.id.fl_card_inner_front);
        cardLayot2Back = findViewById(R.id.fl_card_inner_back);
        buttonFlipCard = findViewById(R.id.button1);
        buttonFlipCard2 = findViewById(R.id.button2);

        // macht den Abstand der cam größer, die Perspektivischeverzerrung realistischer (diestance sieh View klasse vieleicht mit brennweite Brennweite zu vergleichen)
        float scale = this.getResources().getDisplayMetrics().density;
        cardLayotFront.setCameraDistance(8000 * scale);
        cardLayot2Back.setCameraDistance(8000 * scale);

        // Forderseite der Karte
        buttonFlipCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                starteFrontAnimation();

            }
        });


        // Rückseite der Karte
        buttonFlipCard2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                starteBackAnimation();

            }
        });

    }

    // Animation Kartenforderseite
    public void starteFrontAnimation(){

        AnimatorSet cardAnimator = (AnimatorSet) AnimatorInflater.loadAnimator(MainActivity.this, R.animator.card_animation_y);
        cardAnimator.setTarget(cardLayotFront);
        cardAnimator.start();

        AnimatorSet cardAnimator2 = (AnimatorSet) AnimatorInflater.loadAnimator(MainActivity.this, R.animator.card_animation_y_2);
        cardAnimator2.setTarget(cardLayot2Back);
        cardAnimator2.start();

    }

    // Animation Karten Rückseite
    public void starteBackAnimation(){

        AnimatorSet cardAnimator = (AnimatorSet) AnimatorInflater.loadAnimator(MainActivity.this, R.animator.card_animation_y);
        cardAnimator.setTarget(cardLayot2Back);
        cardAnimator.start();

        AnimatorSet cardAnimator2 = (AnimatorSet) AnimatorInflater.loadAnimator(MainActivity.this, R.animator.card_animation_y_2);
        cardAnimator2.setTarget(cardLayotFront);
        cardAnimator2.start();
    }
}
