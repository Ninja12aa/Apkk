package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.bitmap.c0;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h implements DataRewinder {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f6031a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements DataRewinder.Factory {

        /* renamed from: a, reason: collision with root package name */
        private final ArrayPool f6032a;

        public a(ArrayPool arrayPool) {
            this.f6032a = arrayPool;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public Class a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataRewinder b(InputStream inputStream) {
            return new h(inputStream, this.f6032a);
        }
    }

    public h(InputStream inputStream, ArrayPool arrayPool) {
        c0 c0Var = new c0(inputStream, arrayPool);
        this.f6031a = c0Var;
        c0Var.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public void b() {
        this.f6031a.j();
    }

    public void c() {
        this.f6031a.c();
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream a() {
        this.f6031a.reset();
        return this.f6031a;
    }
}
