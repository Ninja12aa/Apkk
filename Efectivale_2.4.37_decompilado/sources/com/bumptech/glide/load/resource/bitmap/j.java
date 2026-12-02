package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class j extends g {

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f6554b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(Key.f5986a);

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f6554b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.g
    protected Bitmap c(BitmapPool bitmapPool, Bitmap bitmap, int i6, int i7) {
        return TransformationUtils.b(bitmapPool, bitmap, i6, i7);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return -599754482;
    }
}
