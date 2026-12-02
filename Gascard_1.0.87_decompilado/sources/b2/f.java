package b2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final f f6194a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final A3.c f6195b;

    /* renamed from: c, reason: collision with root package name */
    public static final A3.c f6196c;

    /* JADX WARN: Type inference failed for: r0v0, types: [b2.f, java.lang.Object] */
    static {
        D3.b b6 = D3.b.b();
        b6.f747a = 1;
        f6195b = new A3.c("currentCacheSizeBytes", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b6.a())));
        D3.b b7 = D3.b.b();
        b7.f747a = 2;
        f6196c = new A3.c("maxCacheSizeBytes", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b7.a())));
    }

    @Override // A3.a
    public final void a(Object obj, Object obj2) {
        e2.f fVar = (e2.f) obj;
        A3.e eVar = (A3.e) obj2;
        eVar.d(f6195b, fVar.f7316a);
        eVar.d(f6196c, fVar.f7317b);
    }
}
