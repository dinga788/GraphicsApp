package com.example.graphicsapp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

public class MeadowView extends View {

    private Paint paint;
    private Bitmap catBitmap;

    public MeadowView(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        paint = new Paint();
        paint.setAntiAlias(true);

        try {
            catBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.cat);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();

        paint.setColor(Color.rgb(135, 206, 235));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(0, 0, width, height, paint);

        int grassTop = height * 3 / 4;
        paint.setColor(Color.rgb(34, 139, 34));
        canvas.drawRect(0, grassTop, width, height, paint);

        drawFlowerDaisy(canvas, 80, grassTop + 40, Color.YELLOW, Color.WHITE);

        drawFlowerSimple(canvas, 250, grassTop + 25, Color.rgb(255, 100, 150));

        drawFlowerSimple(canvas, width / 2, grassTop + 50, Color.rgb(255, 50, 50));

        drawFlowerSimple(canvas, width - 250, grassTop + 30, Color.rgb(150, 50, 200));

        drawFlowerDaisy(canvas, width - 80, grassTop + 45, Color.YELLOW, Color.rgb(255, 180, 100));

        int sunX = width - 100;
        int sunY = 120;
        int sunRadius = 100;

        paint.setColor(Color.rgb(255, 220, 80));
        paint.setStrokeWidth(8);
        for (int i = 0; i < 20; i++) {
            double angle = Math.toRadians(i * 18);
            int length = (i % 2 == 0) ? 50 : 35;
            float startX = sunX + (float) (Math.cos(angle) * sunRadius);
            float startY = sunY + (float) (Math.sin(angle) * sunRadius);
            float endX = sunX + (float) (Math.cos(angle) * (sunRadius + length));
            float endY = sunY + (float) (Math.sin(angle) * (sunRadius + length));
            canvas.drawLine(startX, startY, endX, endY, paint);
        }

        paint.setColor(Color.rgb(255, 200, 50));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(sunX, sunY, sunRadius, paint);

        paint.setColor(Color.BLACK);
        paint.setStrokeWidth(5);
        canvas.drawCircle(sunX - 35, sunY - 25, 8, paint);
        canvas.drawCircle(sunX + 35, sunY - 25, 8, paint);

        paint.setStrokeWidth(4);
        Path smile = new Path();
        smile.moveTo(sunX - 40, sunY + 20);
        smile.quadTo(sunX, sunY + 55, sunX + 40, sunY + 20);
        canvas.drawPath(smile, paint);

        paint.setColor(Color.rgb(255, 120, 120));
        canvas.drawCircle(sunX - 55, sunY - 5, 15, paint);
        canvas.drawCircle(sunX + 55, sunY - 5, 15, paint);

        paint.setColor(Color.WHITE);

        canvas.drawCircle(70, 80, 40, paint);
        canvas.drawCircle(110, 65, 55, paint);
        canvas.drawCircle(150, 80, 35, paint);

        canvas.drawCircle(300, 140, 35, paint);
        canvas.drawCircle(335, 125, 50, paint);
        canvas.drawCircle(370, 140, 30, paint);

        canvas.drawCircle(width - 200, 200, 30, paint);
        canvas.drawCircle(width - 165, 190, 40, paint);
        canvas.drawCircle(width - 130, 205, 25, paint);

        if (catBitmap != null) {
            int catWidth = 600;
            int catHeight = 600;
            int catX = (width - catWidth) / 2;
            int catY = grassTop - 120;

            Bitmap scaledCat = Bitmap.createScaledBitmap(catBitmap, catWidth, catHeight, true);
            canvas.drawBitmap(scaledCat, catX, catY, paint);
        } else {
            paint.setColor(Color.BLACK);
            paint.setTextSize(30);
            canvas.drawText("Добавь cat.png в res/drawable/", width / 2 - 200, height / 2, paint);
        }
    }

    private void drawFlowerDaisy(Canvas canvas, float x, float y, int centerColor, int petalColor) {
        paint.setColor(petalColor);
        for (int i = 0; i < 8; i++) {
            double angle = Math.toRadians(i * 45);
            float px = x + (float) (Math.cos(angle) * 12);
            float py = y + (float) (Math.sin(angle) * 12);
            canvas.drawCircle(px, py, 7, paint);
        }
        paint.setColor(centerColor);
        canvas.drawCircle(x, y, 8, paint);

        paint.setColor(Color.rgb(34, 139, 34));
        paint.setStrokeWidth(3);
        canvas.drawLine(x, y + 7, x, y + 35, paint);
    }

    private void drawFlowerSimple(Canvas canvas, float x, float y, int color) {
        paint.setColor(color);
        for (int i = 0; i < 6; i++) {
            double angle = Math.toRadians(i * 60);
            float px = x + (float) (Math.cos(angle) * 10);
            float py = y + (float) (Math.sin(angle) * 10);
            canvas.drawCircle(px, py, 6, paint);
        }
        paint.setColor(Color.YELLOW);
        canvas.drawCircle(x, y, 5, paint);

        paint.setColor(Color.rgb(34, 139, 34));
        paint.setStrokeWidth(3);
        canvas.drawLine(x, y + 5, x, y + 35, paint);
    }
}