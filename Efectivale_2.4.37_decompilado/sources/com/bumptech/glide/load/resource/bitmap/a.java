package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements ResourceDecoder {

    /* renamed from: a, reason: collision with root package name */
    private final ResourceDecoder f6526a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources f6527b;

    public a(Resources resources, ResourceDecoder resourceDecoder) {
        this.f6527b = (Resources) a1.j.e(resources);
        this.f6526a = (ResourceDecoder) a1.j.e(resourceDecoder);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public boolean a(Object obj, com.bumptech.glide.load.e eVar) {
        return this.f6526a.a(obj, eVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public Resource b(Object obj, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return a0.f(this.f6527b, this.f6526a.b(obj, i6, i7, eVar));
    }
}
