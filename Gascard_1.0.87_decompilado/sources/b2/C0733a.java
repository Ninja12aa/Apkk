package b2;

import B.AbstractC0025m0;
import e2.C0919a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: b2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0733a implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0733a f6180a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final A3.c f6181b;

    /* renamed from: c, reason: collision with root package name */
    public static final A3.c f6182c;

    /* renamed from: d, reason: collision with root package name */
    public static final A3.c f6183d;

    /* renamed from: e, reason: collision with root package name */
    public static final A3.c f6184e;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, b2.a] */
    static {
        D3.b b6 = D3.b.b();
        b6.f747a = 1;
        f6181b = new A3.c("window", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b6.a())));
        D3.b b7 = D3.b.b();
        b7.f747a = 2;
        f6182c = new A3.c("logSourceMetrics", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b7.a())));
        D3.b b8 = D3.b.b();
        b8.f747a = 3;
        f6183d = new A3.c("globalMetrics", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b8.a())));
        D3.b b9 = D3.b.b();
        b9.f747a = 4;
        f6184e = new A3.c("appNamespace", AbstractC0025m0.u(AbstractC0025m0.r(D3.f.class, b9.a())));
    }

    @Override // A3.a
    public final void a(Object obj, Object obj2) {
        C0919a c0919a = (C0919a) obj;
        A3.e eVar = (A3.e) obj2;
        eVar.a(f6181b, c0919a.f7306a);
        eVar.a(f6182c, c0919a.f7307b);
        eVar.a(f6183d, c0919a.f7308c);
        eVar.a(f6184e, c0919a.f7309d);
    }
}
