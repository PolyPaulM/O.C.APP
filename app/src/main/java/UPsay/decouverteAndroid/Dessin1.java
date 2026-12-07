package UPsay.decouverteAndroid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

public class Dessin1 extends View {
    private Bitmap croppedBitmap;
    private float xText;
    private float yText;
    private float textSize = 10f;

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
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            performClick();
        }
        xText = event.getX();
        yText = event.getY();
        invalidate();
        return true;
    }

    @Override
    public boolean performClick() {
        return super.performClick();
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


