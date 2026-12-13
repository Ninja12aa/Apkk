package Y2;

import b3.C0441f;
import u5.C1291c;
import u5.InterfaceC1292d;
import x5.C1491a;

/* loaded from: classes.dex */
public final class f implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public static final f f7852a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final C1291c f7853b = new C1291c("currentCacheSizeBytes", U4.e.m(U4.e.l(x5.e.class, new C1491a(1))));

    /* renamed from: c, reason: collision with root package name */
    public static final C1291c f7854c = new C1291c("maxCacheSizeBytes", U4.e.m(U4.e.l(x5.e.class, new C1491a(2))));

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        C0441f c0441f = (C0441f) obj;
        u5.e eVar = (u5.e) obj2;
        eVar.b(f7853b, c0441f.f9413a);
        eVar.b(f7854c, c0441f.f9414b);
    }
}
