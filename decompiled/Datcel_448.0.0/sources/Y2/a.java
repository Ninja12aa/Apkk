package Y2;

import b3.C0436a;
import u5.C1291c;
import u5.InterfaceC1292d;
import x5.C1491a;

/* loaded from: classes.dex */
public final class a implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public static final a f7838a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final C1291c f7839b = new C1291c("window", U4.e.m(U4.e.l(x5.e.class, new C1491a(1))));

    /* renamed from: c, reason: collision with root package name */
    public static final C1291c f7840c = new C1291c("logSourceMetrics", U4.e.m(U4.e.l(x5.e.class, new C1491a(2))));

    /* renamed from: d, reason: collision with root package name */
    public static final C1291c f7841d = new C1291c("globalMetrics", U4.e.m(U4.e.l(x5.e.class, new C1491a(3))));

    /* renamed from: e, reason: collision with root package name */
    public static final C1291c f7842e = new C1291c("appNamespace", U4.e.m(U4.e.l(x5.e.class, new C1491a(4))));

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        C0436a c0436a = (C0436a) obj;
        u5.e eVar = (u5.e) obj2;
        eVar.a(f7839b, c0436a.f9394a);
        eVar.a(f7840c, c0436a.f9395b);
        eVar.a(f7841d, c0436a.f9396c);
        eVar.a(f7842e, c0436a.f9397d);
    }
}
