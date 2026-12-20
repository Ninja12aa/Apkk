package com.google.android.datatransport.cct.internal;

import W4.k;
import W4.l;
import W4.m;
import W4.n;
import W4.o;
import com.appsflyer.AdRevenueScheme;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements H7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17024a = new a();

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class C0221a implements G7.d<W4.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0221a f17025a = new C0221a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17026b = G7.c.c("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f17027c = G7.c.c("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f17028d = G7.c.c("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f17029e = G7.c.c("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f17030f = G7.c.c("product");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f17031g = G7.c.c("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f17032h = G7.c.c("manufacturer");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final G7.c f17033i = G7.c.c(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final G7.c f17034j = G7.c.c("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final G7.c f17035k = G7.c.c(AdRevenueScheme.COUNTRY);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final G7.c f17036l = G7.c.c("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final G7.c f17037m = G7.c.c("applicationBuild");

        private C0221a() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            W4.a aVar = (W4.a) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f17026b, aVar.l());
            eVar2.add(f17027c, aVar.i());
            eVar2.add(f17028d, aVar.e());
            eVar2.add(f17029e, aVar.c());
            eVar2.add(f17030f, aVar.k());
            eVar2.add(f17031g, aVar.j());
            eVar2.add(f17032h, aVar.g());
            eVar2.add(f17033i, aVar.d());
            eVar2.add(f17034j, aVar.f());
            eVar2.add(f17035k, aVar.b());
            eVar2.add(f17036l, aVar.h());
            eVar2.add(f17037m, aVar.a());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class b implements G7.d<W4.j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f17038a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17039b = G7.c.c("logRequest");

        private b() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f17039b, ((W4.j) obj).a());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class c implements G7.d<ClientInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f17040a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17041b = G7.c.c("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f17042c = G7.c.c("androidClientInfo");

        private c() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            ClientInfo clientInfo = (ClientInfo) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f17041b, clientInfo.b());
            eVar2.add(f17042c, clientInfo.a());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class d implements G7.d<ComplianceData> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f17043a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17044b = G7.c.c("privacyContext");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f17045c = G7.c.c("productIdOrigin");

        private d() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            ComplianceData complianceData = (ComplianceData) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f17044b, complianceData.a());
            eVar2.add(f17045c, complianceData.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class e implements G7.d<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f17046a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17047b = G7.c.c("clearBlob");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f17048c = G7.c.c("encryptedBlob");

        private e() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            k kVar = (k) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f17047b, kVar.a());
            eVar2.add(f17048c, kVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class f implements G7.d<l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f17049a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17050b = G7.c.c("originAssociatedProductId");

        private f() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f17050b, ((l) obj).a());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class g implements G7.d<m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f17051a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17052b = G7.c.c("prequest");

        private g() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f17052b, ((m) obj).a());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class h implements G7.d<n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f17053a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17054b = G7.c.c("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f17055c = G7.c.c("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f17056d = G7.c.c("complianceData");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f17057e = G7.c.c("eventUptimeMs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f17058f = G7.c.c("sourceExtension");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f17059g = G7.c.c("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f17060h = G7.c.c("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final G7.c f17061i = G7.c.c("networkConnectionInfo");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final G7.c f17062j = G7.c.c("experimentIds");

        private h() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            n nVar = (n) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f17054b, nVar.c());
            eVar2.add(f17055c, nVar.b());
            eVar2.add(f17056d, nVar.a());
            eVar2.add(f17057e, nVar.d());
            eVar2.add(f17058f, nVar.g());
            eVar2.add(f17059g, nVar.h());
            eVar2.add(f17060h, nVar.i());
            eVar2.add(f17061i, nVar.f());
            eVar2.add(f17062j, nVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class i implements G7.d<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f17063a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17064b = G7.c.c("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f17065c = G7.c.c("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f17066d = G7.c.c("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f17067e = G7.c.c("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f17068f = G7.c.c("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f17069g = G7.c.c("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f17070h = G7.c.c("qosTier");

        private i() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            o oVar = (o) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f17064b, oVar.f());
            eVar2.add(f17065c, oVar.g());
            eVar2.add(f17066d, oVar.a());
            eVar2.add(f17067e, oVar.c());
            eVar2.add(f17068f, oVar.d());
            eVar2.add(f17069g, oVar.b());
            eVar2.add(f17070h, oVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    public static final class j implements G7.d<NetworkConnectionInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f17071a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f17072b = G7.c.c("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f17073c = G7.c.c("mobileSubtype");

        private j() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            NetworkConnectionInfo networkConnectionInfo = (NetworkConnectionInfo) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f17072b, networkConnectionInfo.b());
            eVar2.add(f17073c, networkConnectionInfo.a());
        }
    }

    private a() {
    }

    @Override // H7.a
    public final void configure(H7.b<?> bVar) {
        b bVar2 = b.f17038a;
        bVar.registerEncoder(W4.j.class, bVar2);
        bVar.registerEncoder(W4.c.class, bVar2);
        i iVar = i.f17063a;
        bVar.registerEncoder(o.class, iVar);
        bVar.registerEncoder(W4.h.class, iVar);
        c cVar = c.f17040a;
        bVar.registerEncoder(ClientInfo.class, cVar);
        bVar.registerEncoder(com.google.android.datatransport.cct.internal.b.class, cVar);
        C0221a c0221a = C0221a.f17025a;
        bVar.registerEncoder(W4.a.class, c0221a);
        bVar.registerEncoder(W4.b.class, c0221a);
        h hVar = h.f17053a;
        bVar.registerEncoder(n.class, hVar);
        bVar.registerEncoder(W4.g.class, hVar);
        d dVar = d.f17043a;
        bVar.registerEncoder(ComplianceData.class, dVar);
        bVar.registerEncoder(com.google.android.datatransport.cct.internal.c.class, dVar);
        g gVar = g.f17051a;
        bVar.registerEncoder(m.class, gVar);
        bVar.registerEncoder(W4.f.class, gVar);
        f fVar = f.f17049a;
        bVar.registerEncoder(l.class, fVar);
        bVar.registerEncoder(W4.e.class, fVar);
        j jVar = j.f17071a;
        bVar.registerEncoder(NetworkConnectionInfo.class, jVar);
        bVar.registerEncoder(com.google.android.datatransport.cct.internal.d.class, jVar);
        e eVar = e.f17046a;
        bVar.registerEncoder(k.class, eVar);
        bVar.registerEncoder(W4.d.class, eVar);
    }
}
