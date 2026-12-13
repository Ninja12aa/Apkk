package Y2;

import b3.C0440e;
import u5.C1291c;
import u5.InterfaceC1292d;
import x5.C1491a;

/* loaded from: classes.dex */
public final class d implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f7848a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final C1291c f7849b = new C1291c("logSource", U4.e.m(U4.e.l(x5.e.class, new C1491a(1))));

    /* renamed from: c, reason: collision with root package name */
    public static final C1291c f7850c = new C1291c("logEventDropped", U4.e.m(U4.e.l(x5.e.class, new C1491a(2))));

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        C0440e c0440e = (C0440e) obj;
        u5.e eVar = (u5.e) obj2;
        eVar.a(f7849b, c0440e.f9411a);
        eVar.a(f7850c, c0440e.f9412b);
    }
}
