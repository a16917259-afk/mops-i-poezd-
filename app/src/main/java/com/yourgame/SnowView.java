package com.yourgame;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.Random;

public class SnowView extends View {
    private static final int NUM_SNOWFLAKES = 85;
    private final float[] snowX = new float[NUM_SNOWFLAKES];
    private final float[] snowY = new float[NUM_SNOWFLAKES];
    private final float[] snowRadius = new float[NUM_SNOWFLAKES];
    private final float[] snowSpeed = new float[NUM_SNOWFLAKES];
    private final Paint paint = new Paint();
    private final Random random = new Random();
    private boolean initialized = false;

    public SnowView(Context context) {
        super(context);
        init();
    }

    public SnowView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint.setColor(Color.WHITE);
        paint.setAntiAlias(true);
        setClickable(false);
        setFocusable(false);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();

        if (!initialized && width > 0 && height > 0) {
            for (int i = 0; i < NUM_SNOWFLAKES; i++) {
                snowX[i] = random.nextInt(width);
                snowY[i] = random.nextInt(height);
                snowRadius[i] = 3 + random.nextInt(6);
                snowSpeed[i] = 2 + random.nextInt(5);
            }
            initialized = true;
        }

        for (int i = 0; i < NUM_SNOWFLAKES; i++) {
            canvas.drawCircle(snowX[i], snowY[i], snowRadius[i], paint);
            snowY[i] += snowSpeed[i];
            if (snowY[i] > height) {
                snowY[i] = 0;
                snowX[i] = random.nextInt(width);
            }
        }
        postInvalidateDelayed(30);
    }
}
