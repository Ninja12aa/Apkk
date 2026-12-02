package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f0 implements ResourceDecoder {
    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource b(Bitmap bitmap, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return new a(bitmap);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Bitmap bitmap, com.bumptech.glide.load.e eVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Resource {

        /* renamed from: b, reason: collision with root package name */
        private final Bitmap f6551b;

        a(Bitmap bitmap) {
            this.f6551b = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f6551b;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public int c() {
            return a1.k.h(this.f6551b);
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public Class d() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public void b() {
        }
    }
}
