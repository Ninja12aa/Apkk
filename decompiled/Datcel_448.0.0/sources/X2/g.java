package X2;

import u5.C1291c;
import u5.InterfaceC1292d;

/* loaded from: classes.dex */
public final class g implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public static final g f7372a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final C1291c f7373b = C1291c.a("networkType");

    /* renamed from: c, reason: collision with root package name */
    public static final C1291c f7374c = C1291c.a("mobileSubtype");

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        u5.e eVar = (u5.e) obj2;
        n nVar = (n) ((v) obj);
        eVar.a(f7373b, nVar.f7402a);
        eVar.a(f7374c, nVar.f7403b);
    }
}
