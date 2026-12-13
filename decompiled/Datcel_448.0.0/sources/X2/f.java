package X2;

import u5.C1291c;
import u5.InterfaceC1292d;

/* loaded from: classes.dex */
public final class f implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public static final f f7364a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final C1291c f7365b = C1291c.a("requestTimeMs");

    /* renamed from: c, reason: collision with root package name */
    public static final C1291c f7366c = C1291c.a("requestUptimeMs");

    /* renamed from: d, reason: collision with root package name */
    public static final C1291c f7367d = C1291c.a("clientInfo");

    /* renamed from: e, reason: collision with root package name */
    public static final C1291c f7368e = C1291c.a("logSource");

    /* renamed from: f, reason: collision with root package name */
    public static final C1291c f7369f = C1291c.a("logSourceName");

    /* renamed from: g, reason: collision with root package name */
    public static final C1291c f7370g = C1291c.a("logEvent");

    /* renamed from: h, reason: collision with root package name */
    public static final C1291c f7371h = C1291c.a("qosTier");

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        u5.e eVar = (u5.e) obj2;
        l lVar = (l) ((s) obj);
        eVar.b(f7365b, lVar.f7395a);
        eVar.b(f7366c, lVar.f7396b);
        eVar.a(f7367d, lVar.f7397c);
        eVar.a(f7368e, lVar.f7398d);
        eVar.a(f7369f, lVar.f7399e);
        eVar.a(f7370g, lVar.f7400f);
        eVar.a(f7371h, w.f7410a);
    }
}
