package g4;

import i2.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    private static final b f11888b = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final g4.a f11889a;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private g4.a f11890a = null;

        a() {
        }

        public b a() {
            return new b(this.f11890a);
        }

        public a b(g4.a aVar) {
            this.f11890a = aVar;
            return this;
        }
    }

    b(g4.a aVar) {
        this.f11889a = aVar;
    }

    public static a b() {
        return new a();
    }

    public g4.a a() {
        return this.f11889a;
    }

    public byte[] c() {
        return e.a(this);
    }
}
