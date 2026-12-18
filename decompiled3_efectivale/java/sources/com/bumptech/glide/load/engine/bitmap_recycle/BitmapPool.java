package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface BitmapPool {
    void a(int i6);

    void b();

    void c(Bitmap bitmap);

    Bitmap d(int i6, int i7, Bitmap.Config config);

    Bitmap e(int i6, int i7, Bitmap.Config config);
}
