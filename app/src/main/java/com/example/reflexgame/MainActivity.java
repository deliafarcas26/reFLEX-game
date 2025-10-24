package com.example.reflexgame;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    public Button b1, b2;
    public ConstraintLayout cl;
    public TextView tvHS;
    public ConfettiView confettiView;

    SharedPreferences pref;
    long highScore;
    private boolean isWaitingForReaction = false;

    Runnable r = new Runnable() {
        @SuppressLint("ResourceAsColor")
        @Override
        public void run() {
            cl.setBackgroundColor(getResources().getColor(R.color.purple_200));
            final long time = System.currentTimeMillis();

            b2.setOnClickListener(null);

            b2.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (!isWaitingForReaction) return;

                    long timp1 = System.currentTimeMillis();
                    long reactionTime = timp1 - time;

                    if (reactionTime < highScore) {
                        highScore = reactionTime;
                        SharedPreferences.Editor editor = pref.edit();
                        editor.putLong("HighScore", highScore);
                        editor.apply();

                        Toast.makeText(getApplicationContext(),
                                "New High Score! " + reactionTime + " ms",
                                Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(getApplicationContext(),
                                "Your time: " + reactionTime + " ms\nHigh score: " + highScore + " ms",
                                Toast.LENGTH_LONG).show();
                    }

                    if (reactionTime < 500) {
                        confettiView.setVisibility(View.VISIBLE);

                        new Handler().postDelayed(() -> confettiView.setVisibility(View.GONE), 2000);
                    }

                    if (highScore != Long.MAX_VALUE) {
                        tvHS.setText("High Score: " + highScore + " ms");
                    }

                    cl.setBackgroundColor(Color.parseColor("#ffb3da"));
                    isWaitingForReaction = false;
                    b1.setEnabled(true);
                }
            });
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cl = findViewById(R.id.cl);
        b1 = findViewById(R.id.btnStart);
        b2 = findViewById(R.id.btnStop);
        tvHS = findViewById(R.id.tvHighScore);

        pref = getSharedPreferences("reFLEXgamePref", MODE_PRIVATE);
        highScore = pref.getLong("HighScore", Long.MAX_VALUE);

        confettiView = findViewById(R.id.confettiView);

        if (highScore != Long.MAX_VALUE) {
            tvHS.setText("High Score: " + highScore + " ms");
        }

        b1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (isWaitingForReaction) return;

                b1.setBackgroundResource(R.drawable.btn_rounded_p);
                b1.setEnabled(false);
                isWaitingForReaction = true;

                new Handler().postDelayed(new Runnable() {
                    public void run() {
                        b1.setBackgroundResource(R.drawable.btn_rounded);
                    }
                }, 200);

                Random random = new Random();
                int nr = random.nextInt(5) + 2;

                Handler handler = new Handler();
                handler.postDelayed(r, nr * 1000);
            }
        });

    }

}