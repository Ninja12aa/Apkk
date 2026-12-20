package g4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public interface k {
    Context getContext();

    String getImageTag();

    p3.j getThemeClass();

    void setImageBitmap(Bitmap bitmap);

    void setImageDrawable(Drawable drawable);

    void setImageResource(int i10);

    void setImageTag(String str);

    void setLayerType(int i10, Paint paint);
}
