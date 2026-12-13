package J5;

import org.apache.tika.mime.MimeTypesReaderMetKeys;
import u5.C1291c;
import u5.InterfaceC1292d;
import x5.C1491a;

/* renamed from: J5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0123a implements InterfaceC1292d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0123a f3892a = new C0123a();

    /* renamed from: b, reason: collision with root package name */
    public static final C1291c f3893b = new C1291c("projectNumber", U4.e.m(U4.e.l(x5.e.class, new C1491a(1))));

    /* renamed from: c, reason: collision with root package name */
    public static final C1291c f3894c = new C1291c("messageId", U4.e.m(U4.e.l(x5.e.class, new C1491a(2))));

    /* renamed from: d, reason: collision with root package name */
    public static final C1291c f3895d = new C1291c("instanceId", U4.e.m(U4.e.l(x5.e.class, new C1491a(3))));

    /* renamed from: e, reason: collision with root package name */
    public static final C1291c f3896e = new C1291c("messageType", U4.e.m(U4.e.l(x5.e.class, new C1491a(4))));

    /* renamed from: f, reason: collision with root package name */
    public static final C1291c f3897f = new C1291c("sdkPlatform", U4.e.m(U4.e.l(x5.e.class, new C1491a(5))));

    /* renamed from: g, reason: collision with root package name */
    public static final C1291c f3898g = new C1291c("packageName", U4.e.m(U4.e.l(x5.e.class, new C1491a(6))));

    /* renamed from: h, reason: collision with root package name */
    public static final C1291c f3899h = new C1291c("collapseKey", U4.e.m(U4.e.l(x5.e.class, new C1491a(7))));

    /* renamed from: i, reason: collision with root package name */
    public static final C1291c f3900i = new C1291c(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, U4.e.m(U4.e.l(x5.e.class, new C1491a(8))));

    /* renamed from: j, reason: collision with root package name */
    public static final C1291c f3901j = new C1291c("ttl", U4.e.m(U4.e.l(x5.e.class, new C1491a(9))));

    /* renamed from: k, reason: collision with root package name */
    public static final C1291c f3902k = new C1291c("topic", U4.e.m(U4.e.l(x5.e.class, new C1491a(10))));
    public static final C1291c l = new C1291c("bulkId", U4.e.m(U4.e.l(x5.e.class, new C1491a(11))));
    public static final C1291c m = new C1291c("event", U4.e.m(U4.e.l(x5.e.class, new C1491a(12))));

    /* renamed from: n, reason: collision with root package name */
    public static final C1291c f3903n = new C1291c("analyticsLabel", U4.e.m(U4.e.l(x5.e.class, new C1491a(13))));

    /* renamed from: o, reason: collision with root package name */
    public static final C1291c f3904o = new C1291c("campaignId", U4.e.m(U4.e.l(x5.e.class, new C1491a(14))));

    /* renamed from: p, reason: collision with root package name */
    public static final C1291c f3905p = new C1291c("composerLabel", U4.e.m(U4.e.l(x5.e.class, new C1491a(15))));

    @Override // u5.InterfaceC1289a
    public final void a(Object obj, Object obj2) {
        K5.d dVar = (K5.d) obj;
        u5.e eVar = (u5.e) obj2;
        eVar.b(f3893b, dVar.f4100a);
        eVar.a(f3894c, dVar.f4101b);
        eVar.a(f3895d, dVar.f4102c);
        eVar.a(f3896e, dVar.f4103d);
        eVar.a(f3897f, K5.c.ANDROID);
        eVar.a(f3898g, dVar.f4104e);
        eVar.a(f3899h, dVar.f4105f);
        eVar.d(f3900i, dVar.f4106g);
        eVar.d(f3901j, dVar.f4107h);
        eVar.a(f3902k, dVar.f4108i);
        eVar.b(l, 0L);
        eVar.a(m, K5.a.MESSAGE_DELIVERED);
        eVar.a(f3903n, dVar.f4109j);
        eVar.b(f3904o, 0L);
        eVar.a(f3905p, dVar.f4110k);
    }
}
