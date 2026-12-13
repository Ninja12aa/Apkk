package X2;

import u5.C1291c;
import u5.InterfaceC1292d;

/* loaded from: classes.dex */
public final class e implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public static final e f7356a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final C1291c f7357b = C1291c.a("eventTimeMs");

    /* renamed from: c, reason: collision with root package name */
    public static final C1291c f7358c = C1291c.a("eventCode");

    /* renamed from: d, reason: collision with root package name */
    public static final C1291c f7359d = C1291c.a("eventUptimeMs");

    /* renamed from: e, reason: collision with root package name */
    public static final C1291c f7360e = C1291c.a("sourceExtension");

    /* renamed from: f, reason: collision with root package name */
    public static final C1291c f7361f = C1291c.a("sourceExtensionJsonProto3");

    /* renamed from: g, reason: collision with root package name */
    public static final C1291c f7362g = C1291c.a("timezoneOffsetSeconds");

    /* renamed from: h, reason: collision with root package name */
    public static final C1291c f7363h = C1291c.a("networkConnectionInfo");

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        u5.e eVar = (u5.e) obj2;
        k kVar = (k) ((r) obj);
        eVar.b(f7357b, kVar.f7388a);
        eVar.a(f7358c, kVar.f7389b);
        eVar.b(f7359d, kVar.f7390c);
        eVar.a(f7360e, kVar.f7391d);
        eVar.a(f7361f, kVar.f7392e);
        eVar.b(f7362g, kVar.f7393f);
        eVar.a(f7363h, kVar.f7394g);
    }
}
