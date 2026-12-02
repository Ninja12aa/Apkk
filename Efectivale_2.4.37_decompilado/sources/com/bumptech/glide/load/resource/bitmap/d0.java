package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d0 implements ResourceDecoder {

    /* renamed from: a, reason: collision with root package name */
    private final t0.g f6542a;

    /* renamed from: b, reason: collision with root package name */
    private final BitmapPool f6543b;

    public d0(t0.g gVar, BitmapPool bitmapPool) {
        this.f6542a = gVar;
        this.f6543b = bitmapPool;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource b(Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar) {
        Resource b7 = this.f6542a.b(uri, i6, i7, eVar);
        if (b7 == null) {
            return null;
        }
        return r.a(this.f6543b, (Drawable) b7.get(), i6, i7);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, com.bumptech.glide.load.e eVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
