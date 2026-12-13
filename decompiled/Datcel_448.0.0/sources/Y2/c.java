package Y2;

import b3.C0439d;
import u5.C1291c;
import u5.InterfaceC1292d;
import x5.C1491a;

/* loaded from: classes.dex */
public final class c implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public static final c f7845a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final C1291c f7846b = new C1291c("eventsDroppedCount", U4.e.m(U4.e.l(x5.e.class, new C1491a(1))));

    /* renamed from: c, reason: collision with root package name */
    public static final C1291c f7847c = new C1291c("reason", U4.e.m(U4.e.l(x5.e.class, new C1491a(3))));

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        C0439d c0439d = (C0439d) obj;
        u5.e eVar = (u5.e) obj2;
        eVar.b(f7846b, c0439d.f9408a);
        eVar.a(f7847c, c0439d.f9409b);
    }
}
