package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h implements ResourceDecoder {

    /* renamed from: a, reason: collision with root package name */
    private final Downsampler f6552a;

    public h(Downsampler downsampler) {
        this.f6552a = downsampler;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource b(ByteBuffer byteBuffer, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return this.f6552a.g(byteBuffer, i6, i7, eVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, com.bumptech.glide.load.e eVar) {
        return this.f6552a.q(byteBuffer);
    }
}
