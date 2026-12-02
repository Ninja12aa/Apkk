package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g implements Transformation {
    @Override // com.bumptech.glide.load.Transformation
    public final Resource b(Context context, Resource resource, int i6, int i7) {
        if (a1.k.t(i6, i7)) {
            BitmapPool f6 = Glide.c(context).f();
            Bitmap bitmap = (Bitmap) resource.get();
            if (i6 == Integer.MIN_VALUE) {
                i6 = bitmap.getWidth();
            }
            if (i7 == Integer.MIN_VALUE) {
                i7 = bitmap.getHeight();
            }
            Bitmap c7 = c(f6, bitmap, i6, i7);
            if (bitmap.equals(c7)) {
                return resource;
            }
            return f.f(c7, f6);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i6 + " or height: " + i7 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    protected abstract Bitmap c(BitmapPool bitmapPool, Bitmap bitmap, int i6, int i7);
}
