package crc643d7034af174d7324;

import android.content.res.Resources;
import android.graphics.Bitmap;
import java.io.InputStream;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class FFAnimatedDrawable extends SelfDisposingBitmapDrawable implements IGCUserPeer {
    public static final String __md_methods = "";
    private ArrayList refList;

    static {
        Runtime.register("FFImageLoading.Drawables.FFAnimatedDrawable, FFImageLoading.Maui", FFAnimatedDrawable.class, "");
    }

    public FFAnimatedDrawable() {
        if (getClass() == FFAnimatedDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFAnimatedDrawable, FFImageLoading.Maui", "", this, new Object[0]);
        }
    }

    public FFAnimatedDrawable(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
        if (getClass() == FFAnimatedDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFAnimatedDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android:Android.Graphics.Bitmap, Mono.Android", this, new Object[]{resources, bitmap});
        }
    }

    public FFAnimatedDrawable(Resources resources, InputStream inputStream) {
        super(resources, inputStream);
        if (getClass() == FFAnimatedDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFAnimatedDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android:System.IO.Stream, System.Private.CoreLib", this, new Object[]{resources, inputStream});
        }
    }

    public FFAnimatedDrawable(Resources resources, String str) {
        super(resources, str);
        if (getClass() == FFAnimatedDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFAnimatedDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android:System.String, System.Private.CoreLib", this, new Object[]{resources, str});
        }
    }

    public FFAnimatedDrawable(Resources resources) {
        super(resources);
        if (getClass() == FFAnimatedDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFAnimatedDrawable, FFImageLoading.Maui", "Android.Content.Res.Resources, Mono.Android", this, new Object[]{resources});
        }
    }

    public FFAnimatedDrawable(Bitmap bitmap) {
        super(bitmap);
        if (getClass() == FFAnimatedDrawable.class) {
            TypeManager.Activate("FFImageLoading.Drawables.FFAnimatedDrawable, FFImageLoading.Maui", "Android.Graphics.Bitmap, Mono.Android", this, new Object[]{bitmap});
        }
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
