package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.engine.cache.DiskCache;
import java.io.File;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class d implements DiskCache.Writer {

    /* renamed from: a, reason: collision with root package name */
    private final Encoder f6206a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f6207b;

    /* renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.e f6208c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Encoder encoder, Object obj, com.bumptech.glide.load.e eVar) {
        this.f6206a = encoder;
        this.f6207b = obj;
        this.f6208c = eVar;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache.Writer
    public boolean a(File file) {
        return this.f6206a.a(this.f6207b, file, this.f6208c);
    }
}
