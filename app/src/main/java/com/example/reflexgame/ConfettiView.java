package com.example.reflexgame;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ConfettiView extends View {

    private List<ConfettiParticle> particles;
    private Random random = new Random();
    private Paint paint = new Paint();

    public ConfettiView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initParticles();
    }

    private void initParticles() {
        particles = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            particles.add(new ConfettiParticle(random.nextInt(1000), random.nextInt(2000), randomColor(), random.nextFloat() * 10 + 5));
        }
    }

    private int randomColor() {
        int[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.MAGENTA, Color.CYAN};
        return colors[random.nextInt(colors.length)];
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        for (ConfettiParticle particle : particles) {
            paint.setColor(particle.color);
            canvas.drawCircle(particle.x, particle.y, particle.size, paint);

            particle.y += particle.speed;

            if (particle.y > getHeight()) {
                particle.y = -particle.size;
                particle.x = random.nextInt(getWidth());
            }
        }
        postInvalidateOnAnimation();
    }

    private static class ConfettiParticle {
        float x, y, size, speed;
        int color;

        ConfettiParticle(float x, float y, int color, float size) {
            this.x = x;
            this.y = y;
            this.color = color;
            this.size = size;
            this.speed = size / 2;
        }
    }
}
