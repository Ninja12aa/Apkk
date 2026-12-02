package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.File;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements ResourceEncoder {

    /* renamed from: a, reason: collision with root package name */
    private final BitmapPool f6530a;

    /* renamed from: b, reason: collision with root package name */
    private final ResourceEncoder f6531b;

    public b(BitmapPool bitmapPool, ResourceEncoder resourceEncoder) {
        this.f6530a = bitmapPool;
        this.f6531b = resourceEncoder;
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    public com.bumptech.glide.load.c b(com.bumptech.glide.load.e eVar) {
        return this.f6531b.b(eVar);
    }

    @Override // com.bumptech.glide.load.Encoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(Resource resource, File file, com.bumptech.glide.load.e eVar) {
        return this.f6531b.a(new f(((BitmapDrawable) resource.get()).getBitmap(), this.f6530a), file, eVar);
    }
}
