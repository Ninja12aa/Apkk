package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f implements Resource, Initializable {

    /* renamed from: b, reason: collision with root package name */
    private final Bitmap f6549b;

    /* renamed from: e, reason: collision with root package name */
    private final BitmapPool f6550e;

    public f(Bitmap bitmap, BitmapPool bitmapPool) {
        this.f6549b = (Bitmap) a1.j.f(bitmap, "Bitmap must not be null");
        this.f6550e = (BitmapPool) a1.j.f(bitmapPool, "BitmapPool must not be null");
    }

    public static f f(Bitmap bitmap, BitmapPool bitmapPool) {
        if (bitmap == null) {
            return null;
        }
        return new f(bitmap, bitmapPool);
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    public void a() {
        this.f6549b.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
        this.f6550e.c(this.f6549b);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return a1.k.h(this.f6549b);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f6549b;
    }
}
