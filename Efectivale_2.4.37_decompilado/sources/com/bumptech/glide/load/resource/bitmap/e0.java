package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e0 implements ResourceDecoder {

    /* renamed from: a, reason: collision with root package name */
    private final Downsampler f6545a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayPool f6546b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements Downsampler.DecodeCallbacks {

        /* renamed from: a, reason: collision with root package name */
        private final c0 f6547a;

        /* renamed from: b, reason: collision with root package name */
        private final a1.d f6548b;

        a(c0 c0Var, a1.d dVar) {
            this.f6547a = c0Var;
            this.f6548b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        public void a(BitmapPool bitmapPool, Bitmap bitmap) {
            IOException b7 = this.f6548b.b();
            if (b7 != null) {
                if (bitmap != null) {
                    bitmapPool.c(bitmap);
                    throw b7;
                }
                throw b7;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        public void b() {
            this.f6547a.c();
        }
    }

    public e0(Downsampler downsampler, ArrayPool arrayPool) {
        this.f6545a = downsampler;
        this.f6546b = arrayPool;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource b(InputStream inputStream, int i6, int i7, com.bumptech.glide.load.e eVar) {
        boolean z6;
        c0 c0Var;
        if (inputStream instanceof c0) {
            c0Var = (c0) inputStream;
            z6 = false;
        } else {
            z6 = true;
            c0Var = new c0(inputStream, this.f6546b);
        }
        a1.d c7 = a1.d.c(c0Var);
        try {
            Resource f6 = this.f6545a.f(new a1.h(c7), i6, i7, eVar, new a(c0Var, c7));
            c7.j();
            if (z6) {
                c0Var.j();
            }
            return f6;
        } finally {
        }
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, com.bumptech.glide.load.e eVar) {
        return this.f6545a.p(inputStream);
    }
}
