package b2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final c f6187a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final A3.c f6188b;

    /* renamed from: c, reason: collision with root package name */
    public static final A3.c f6189c;

    /* JADX WARN: Type inference failed for: r0v0, types: [b2.c, java.lang.Object] */
    static {
        D3.b b6 = D3.b.b();
        b6.f747a = 1;
        f6188b = new A3.c("eventsDroppedCount", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b6.a())));
        D3.b b7 = D3.b.b();
        b7.f747a = 3;
        f6189c = new A3.c("reason", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b7.a())));
    }

    @Override // A3.a
    public final void a(Object obj, Object obj2) {
        e2.d dVar = (e2.d) obj;
        A3.e eVar = (A3.e) obj2;
        eVar.d(f6188b, dVar.f7311a);
        eVar.a(f6189c, dVar.f7312b);
    }
}
