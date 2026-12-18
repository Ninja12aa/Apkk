package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class u extends g {

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f6571b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(Key.f5986a);

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f6571b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.g
    protected Bitmap c(BitmapPool bitmapPool, Bitmap bitmap, int i6, int i7) {
        return TransformationUtils.e(bitmapPool, bitmap, i6, i7);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof u;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return 1572326941;
    }
}
