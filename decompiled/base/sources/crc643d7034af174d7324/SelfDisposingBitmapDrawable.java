package crc643d7034af174d7324;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.InputStream;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class SelfDisposingBitmapDrawable extends BitmapDrawable implements IGCUserPeer {
    private ArrayList refList;

    private native void n_finalize();

    public SelfDisposingBitmapDrawable() {
        if (getClass() == SelfDisposingBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.SelfDisposingBitmapDrawable, FFImageLoading.Maui", "", this, new Object[0]);
        }
    }

    public SelfDisposingBitmapDrawable(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
        if (getClass() == SelfDisposingBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.SelfDisposingBitmapDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android:Android.Graphics.Bitmap, Mono.Android", this, new Object[]{resources, bitmap});
        }
    }

    public SelfDisposingBitmapDrawable(Resources resources, InputStream inputStream) {
        super(resources, inputStream);
        if (getClass() == SelfDisposingBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.SelfDisposingBitmapDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android:System.IO.Stream, System.Private.CoreLib", this, new Object[]{resources, inputStream});
        }
    }

    public SelfDisposingBitmapDrawable(Resources resources, String str) {
        super(resources, str);
        if (getClass() == SelfDisposingBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.SelfDisposingBitmapDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android:System.String, System.Private.CoreLib", this, new Object[]{resources, str});
        }
    }

    public SelfDisposingBitmapDrawable(Resources resources) {
        super(resources);
        if (getClass() == SelfDisposingBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.SelfDisposingBitmapDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android", this, new Object[]{resources});
        }
    }

    public SelfDisposingBitmapDrawable(Bitmap bitmap) {
        super(bitmap);
        if (getClass() == SelfDisposingBitmapDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.SelfDisposingBitmapDrawable, FFImageLoading.Maui", "Android.Graphics.Bitmap, Mono.Android", this, new Object[]{bitmap});
        }
    }

    public void finalize() {
        n_finalize();
    }

    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
