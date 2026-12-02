package g4;

import i2.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    private static final b f11891b = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final g4.a f11892a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private g4.a f11893a = null;

        a() {
        }

        public b a() {
            return new b(this.f11893a);
        }

        public a b(g4.a aVar) {
            this.f11893a = aVar;
            return this;
        }
    }

    b(g4.a aVar) {
        this.f11892a = aVar;
    }

    public static a b() {
        return new a();
    }

    public g4.a a() {
        return this.f11892a;
    }

    public byte[] c() {
        return e.a(this);
    }
}
