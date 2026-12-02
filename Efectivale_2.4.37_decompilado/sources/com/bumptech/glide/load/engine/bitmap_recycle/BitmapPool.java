package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface BitmapPool {
    void a(int i6);

    void b();

    void c(Bitmap bitmap);

    Bitmap d(int i6, int i7, Bitmap.Config config);

    Bitmap e(int i6, int i7, Bitmap.Config config);
}
