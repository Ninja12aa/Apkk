package com.bumptech.glide.load.resource.gif;

import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class g implements ResourceDecoder {

    /* renamed from: a, reason: collision with root package name */
    private final BitmapPool f6630a;

    public g(BitmapPool bitmapPool) {
        this.f6630a = bitmapPool;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource b(GifDecoder gifDecoder, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return com.bumptech.glide.load.resource.bitmap.f.f(gifDecoder.a(), this.f6630a);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(GifDecoder gifDecoder, com.bumptech.glide.load.e eVar) {
        return true;
    }
}
