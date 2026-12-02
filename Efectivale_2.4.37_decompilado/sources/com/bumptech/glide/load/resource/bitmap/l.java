package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.Option;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f6556a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final l f6557b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final l f6558c = new e();

    /* renamed from: d, reason: collision with root package name */
    public static final l f6559d = new c();

    /* renamed from: e, reason: collision with root package name */
    public static final l f6560e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f6561f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f6562g;

    /* renamed from: h, reason: collision with root package name */
    public static final Option f6563h;

    /* renamed from: i, reason: collision with root package name */
    static final boolean f6564i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a extends l {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i6, int i7, int i8, int i9) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i6, int i7, int i8, int i9) {
            if (Math.min(i7 / i9, i6 / i8) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class b extends l {
        b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i6, int i7, int i8, int i9) {
            return g.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i6, int i7, int i8, int i9) {
            int ceil = (int) Math.ceil(Math.max(i7 / i9, i6 / i8));
            int i10 = 1;
            if (Math.max(1, Integer.highestOneBit(ceil)) >= ceil) {
                i10 = 0;
            }
            return 1.0f / (r2 << i10);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class c extends l {
        c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i6, int i7, int i8, int i9) {
            if (b(i6, i7, i8, i9) == 1.0f) {
                return g.QUALITY;
            }
            return l.f6558c.a(i6, i7, i8, i9);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i6, int i7, int i8, int i9) {
            return Math.min(1.0f, l.f6558c.b(i6, i7, i8, i9));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class d extends l {
        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i6, int i7, int i8, int i9) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i6, int i7, int i8, int i9) {
            return Math.max(i8 / i6, i9 / i7);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class e extends l {
        e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i6, int i7, int i8, int i9) {
            if (l.f6564i) {
                return g.QUALITY;
            }
            return g.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i6, int i7, int i8, int i9) {
            if (l.f6564i) {
                return Math.min(i8 / i6, i9 / i7);
            }
            if (Math.max(i7 / i9, i6 / i8) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class f extends l {
        f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i6, int i7, int i8, int i9) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i6, int i7, int i8, int i9) {
            return 1.0f;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f6560e = dVar;
        f6561f = new f();
        f6562g = dVar;
        f6563h = Option.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f6564i = true;
    }

    public abstract g a(int i6, int i7, int i8, int i9);

    public abstract float b(int i6, int i7, int i8, int i9);
}
