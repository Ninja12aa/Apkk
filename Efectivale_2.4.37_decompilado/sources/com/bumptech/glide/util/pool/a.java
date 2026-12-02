package com.bumptech.glide.util.pool;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class b extends a {

        /* renamed from: a, reason: collision with root package name */
        private volatile boolean f6718a;

        b() {
            super();
        }

        @Override // com.bumptech.glide.util.pool.a
        public void b(boolean z6) {
            this.f6718a = z6;
        }

        @Override // com.bumptech.glide.util.pool.a
        public void c() {
            if (!this.f6718a) {
            } else {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public static a a() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void b(boolean z6);

    public abstract void c();

    private a() {
    }
}
