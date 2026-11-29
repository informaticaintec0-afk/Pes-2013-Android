package com.informaticaintec0.pes2013;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/**
 * Initial display test only.
 * The original Java ME game engine has NOT been ported yet.
 */
public class PrototypeView extends View {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public PrototypeView(Context context) {
        super(context);
        setFocusable(true);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(Color.rgb(12, 35, 25));

        // Fit a 240x320 reference canvas without stretching.
        float scale = Math.min(getWidth() / 240f, getHeight() / 320f);
        float w = 240f * scale;
        float h = 320f * scale;
        float left = (getWidth() - w) / 2f;
        float top = (getHeight() - h) / 2f;

        int save = canvas.save();
        canvas.translate(left, top);
        canvas.scale(scale, scale);

        paint.setColor(Color.rgb(27, 91, 54));
        canvas.drawRect(0, 0, 240, 320, paint);

        paint.setColor(Color.WHITE);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(17);
        canvas.drawText("PES 2013", 120, 125, paint);
        paint.setTextSize(10);
        canvas.drawText("ANDROID - PROTOTIPO 0.1", 120, 145, paint);
        paint.setTextSize(9);
        canvas.drawText("Teste de tela e proporcao", 120, 174, paint);
        canvas.drawText("Motor Java ME ainda nao integrado", 120, 190, paint);

        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1);
        paint.setColor(Color.argb(180, 255, 255, 255));
        canvas.drawRect(new RectF(5, 5, 235, 315), paint);
        paint.setStyle(Paint.Style.FILL);

        canvas.restoreToCount(save);
    }
}
