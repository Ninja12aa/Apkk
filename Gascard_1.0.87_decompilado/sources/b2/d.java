package b2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f6190a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final A3.c f6191b;

    /* renamed from: c, reason: collision with root package name */
    public static final A3.c f6192c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, b2.d] */
    static {
        D3.b b6 = D3.b.b();
        b6.f747a = 1;
        f6191b = new A3.c("logSource", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b6.a())));
        D3.b b7 = D3.b.b();
        b7.f747a = 2;
        f6192c = new A3.c("logEventDropped", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b7.a())));
    }

    @Override // A3.a
    public final void a(Object obj, Object obj2) {
        e2.e eVar = (e2.e) obj;
        A3.e eVar2 = (A3.e) obj2;
        eVar2.a(f6191b, eVar.f7314a);
        eVar2.a(f6192c, eVar.f7315b);
    }
}
