package crc643d7034af174d7324;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import java.io.InputStream;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class FFBitmapDrawable extends SelfDisposingBitmapDrawable implements IGCUserPeer {
    private ArrayList refList;

    private native void n_draw(Canvas canvas);

    private native void n_onBoundsChange(Rect rect);

    private native void n_setAlpha(int i);

    private native void n_setColorFilter(int i, PorterDuff.Mode mode);

    public FFBitmapDrawable() {
        if (getClass() == FFBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFBitmapDrawable, FFImageLoading.Maui", "", this, new Object[0]);
        }
    }

    public FFBitmapDrawable(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
        if (getClass() == FFBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFBitmapDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android:Android.Graphics.Bitmap, Mono.Android", this, new Object[]{resources, bitmap});
        }
    }

    public FFBitmapDrawable(Resources resources, InputStream inputStream) {
        super(resources, inputStream);
        if (getClass() == FFBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFBitmapDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android:System.IO.Stream, System.Private.CoreLib", this, new Object[]{resources, inputStream});
        }
    }

    public FFBitmapDrawable(Resources resources, String str) {
        super(resources, str);
        if (getClass() == FFBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFBitmapDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android:System.String, System.Private.CoreLib", this, new Object[]{resources, str});
        }
    }

    public FFBitmapDrawable(Resources resources) {
        super(resources);
        if (getClass() == FFBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFBitmapDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android", this, new Object[]{resources});
        }
    }

    public FFBitmapDrawable(Bitmap bitmap) {
        super(bitmap);
        if (getClass() == FFBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFBitmapDrawable, FFImageLoading.Maui", "Android.Graphics.Bitmap, Mono.Android", this, new Object[]{bitmap});
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        n_onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        n_draw(canvas);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        n_setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i, PorterDuff.Mode mode) {
        n_setColorFilter(i, mode);
    }

    @Override // crc643d7034af174d7324.SelfDisposingBitmapDrawable, mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // crc643d7034af174d7324.SelfDisposingBitmapDrawable, mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
