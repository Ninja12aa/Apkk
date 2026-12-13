package Y2;

import b3.C0442g;
import u5.C1291c;
import u5.InterfaceC1292d;
import x5.C1491a;

/* loaded from: classes.dex */
public final class g implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public static final g f7855a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final C1291c f7856b = new C1291c("startMs", U4.e.m(U4.e.l(x5.e.class, new C1491a(1))));

    /* renamed from: c, reason: collision with root package name */
    public static final C1291c f7857c = new C1291c("endMs", U4.e.m(U4.e.l(x5.e.class, new C1491a(2))));

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        C0442g c0442g = (C0442g) obj;
        u5.e eVar = (u5.e) obj2;
        eVar.b(f7856b, c0442g.f9415a);
        eVar.b(f7857c, c0442g.f9416b);
    }
}
