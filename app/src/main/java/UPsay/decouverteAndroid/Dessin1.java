package UPsay.decouverteAndroid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class Dessin1 extends View {
    private Bitmap croppedBitmap;

    public Dessin1(Context context, AttributeSet attrs) {
        super(context, attrs);
        Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.labralove);
        if (bitmap != null) {
            int x = Math.min(20, Math.max(0, bitmap.getWidth() - 1));
            int y = Math.min(705, Math.max(0, bitmap.getHeight() - 1));
            int w = Math.min(50, bitmap.getWidth() - x);
            int h = Math.min(65, bitmap.getHeight() - y);
            if (w > 0 && h > 0) {
                Bitmap subBitmap = Bitmap.createBitmap(bitmap, x, y, w, h);
                croppedBitmap = Bitmap.createScaledBitmap(subBitmap, 200, 200, true);

                //Je me suis arreter debut de page 12 !!
            }
        }
    }

    @Override
    public void onDraw (Canvas canvas) {
        Paint p = new Paint();
        /*définir la couleur de l’objet de dessin */
        p.setColor(Color.BLACK);
        /*définir son style en remplissage*/
        p.setStyle(android.graphics.Paint.Style.FILL);
        /*dessiner un rectangle qui occupe la totalité du View*/
        canvas.drawRect(0,0,getWidth(),getHeight(), p);
        /*définir une autre couleur pour dessiner un texte*/
        p.setColor(Color.GREEN);
        /*définir la taille du texte*/
        p.setTextSize(100);
        /*définir le centre du texte comme étant son origine*/
        p.setTextAlign(android.graphics.Paint.Align.CENTER);
 /*dessiner le texte en positionnant son origine au centre
du
 View */
        String texte = "Bonjour MONDE";
        canvas.drawText(texte, getWidth()/2, getHeight()/2, p);

        if (croppedBitmap != null) {
            canvas.drawBitmap(croppedBitmap, 200, 200, p);
        }
    }
}


