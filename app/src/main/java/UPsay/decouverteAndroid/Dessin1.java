package UPsay.decouverteAndroid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

public class Dessin1 extends View {
    private Bitmap croppedBitmap;
    private float xText;
    private float yText;
    private float textSize = 10f;
    private float x1, x2, y1, y2;
    private int pencheH, pencheV, penche;

    private final Handler timerHandler = new Handler(Looper.getMainLooper());
    private final Runnable updateTimerThread = new Runnable() {
        @Override
        public void run() {
            textSize += 4f;
            if (textSize > 150f) {
                textSize = 10f;
            }
            timerHandler.postDelayed(this, 100);
            invalidate(); // appel de onDraw pour redessiner
        }
    };

    public Dessin1(Context context) {
        this(context, null);
    }

    public Dessin1(Context context, AttributeSet attrs) {
        super(context, attrs);
        setXYText(600, 600);
        timerHandler.postDelayed(updateTimerThread, 10);

        /* accelerometre */
        SensorManager m = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        if (m != null) {
            Sensor accelerometre = m.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            final SensorEventListener mSensorEventListener = new SensorEventListener() {
                @Override
                public void onAccuracyChanged(Sensor sensor, int accuracy) {
                }

                @Override
                public void onSensorChanged(SensorEvent sensorEvent) {
                    // Que faire en cas d'évènements sur le capteur ?
                    pencheH = -(int)(sensorEvent.values[0]);
                    pencheV = (int)(sensorEvent.values[1]);
                    penche = pencheH * pencheH + pencheV * pencheV;
                    if (penche > 0) {
                        xText += pencheH * 2f;
                        yText += pencheV * 2f;
                    }
                }
            };
            m.registerListener(mSensorEventListener, accelerometre, SensorManager.SENSOR_DELAY_UI);
        }

        OnTouchListener onTouchListener = new OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                float dx, dy;
                String direction;
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        v.performClick();
                        x1 = event.getX();
                        y1 = event.getY();
                        xText = x1;
                        yText = y1;
                        Log.i("pacman", "appuyé");
                        break;

                    case MotionEvent.ACTION_UP:
                        x2 = event.getX();
                        y2 = event.getY();
                        dx = x2 - x1;
                        dy = y2 - y1;
                        // Use dx and dy to determine the direction of the move
                        if (Math.abs(dx) > Math.abs(dy)) {
                            if (dx > 0)
                                direction = "right";
                            else
                                direction = "left";
                        } else {
                            if (dy > 0)
                                direction = "down";
                            else
                                direction = "up";
                        }
                        Log.i("pacman", "laché " + direction);
                        Log.i("pacman", "dx = " + dx + "; dy = " + dy);
                        break;
                }
                invalidate();
                return true;
            }
        };
        setOnTouchListener(onTouchListener);

        Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.labralove);
        if (bitmap != null) {
            int x = Math.min(20, Math.max(0, bitmap.getWidth() - 1));
            int y = Math.min(705, Math.max(0, bitmap.getHeight() - 1));
            int w = Math.min(50, bitmap.getWidth() - x);
            int h = Math.min(65, bitmap.getHeight() - y);
            if (w > 0 && h > 0) {
                Bitmap subBitmap = Bitmap.createBitmap(bitmap, x, y, w, h);
                croppedBitmap = Bitmap.createScaledBitmap(subBitmap, 200, 200, true);
            }
        }
    }

    public void setXYText(float x, float y) {
        xText = x;
        yText = y;
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint p = new Paint();
        /*définir la couleur de l’objet de dessin */
        p.setColor(Color.BLACK);
        /*définir son style en remplissage*/
        p.setStyle(Paint.Style.FILL);
        /*dessiner un rectangle qui occupe la totalité du View*/
        canvas.drawRect(0, 0, getWidth(), getHeight(), p);
        /*définir une autre couleur pour dessiner un texte*/
        p.setColor(Color.GREEN);
        /*définir la taille du texte animée*/
        p.setTextSize(textSize);
        /*définir le centre du texte comme étant son origine*/
        p.setTextAlign(Paint.Align.CENTER);
        /*dessiner le texte aux coordonnées xText et yText*/
        String texte = "Bonjour MONDE";
        canvas.drawText(texte, xText, yText, p);

        if (croppedBitmap != null) {
            canvas.drawBitmap(croppedBitmap, 200, 200, p);
        }
    }
}


