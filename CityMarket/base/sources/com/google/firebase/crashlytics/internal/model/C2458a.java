package com.google.firebase.crashlytics.internal.model;

import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2458a implements H7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2458a f21656a = new C2458a();

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$A */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class A implements G7.d<CrashlyticsReport.f.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final A f21657a = new A();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21658b = G7.c.c("platform");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21659c = G7.c.c("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21660d = G7.c.c("buildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21661e = G7.c.c("jailbroken");

        private A() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.e eVar2 = (CrashlyticsReport.f.e) obj;
            G7.e eVar3 = eVar;
            eVar3.add(f21658b, eVar2.b());
            eVar3.add(f21659c, eVar2.c());
            eVar3.add(f21660d, eVar2.a());
            eVar3.add(f21661e, eVar2.d());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$B */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class B implements G7.d<CrashlyticsReport.f.AbstractC0267f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final B f21662a = new B();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21663b = G7.c.c(Constants.IDENTIFIER);

        private B() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f21663b, ((CrashlyticsReport.f.AbstractC0267f) obj).a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class C0268a implements G7.d<CrashlyticsReport.a.AbstractC0251a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0268a f21664a = new C0268a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21665b = G7.c.c("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21666c = G7.c.c("libraryName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21667d = G7.c.c(Constants.BUILD_ID);

        private C0268a() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.a.AbstractC0251a abstractC0251a = (CrashlyticsReport.a.AbstractC0251a) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21665b, abstractC0251a.a());
            eVar2.add(f21666c, abstractC0251a.c());
            eVar2.add(f21667d, abstractC0251a.b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class C2459b implements G7.d<CrashlyticsReport.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C2459b f21668a = new C2459b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21669b = G7.c.c("pid");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21670c = G7.c.c("processName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21671d = G7.c.c("reasonCode");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21672e = G7.c.c("importance");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21673f = G7.c.c("pss");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f21674g = G7.c.c("rss");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f21675h = G7.c.c(Constants.TIMESTAMP);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final G7.c f21676i = G7.c.c("traceFile");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final G7.c f21677j = G7.c.c("buildIdMappingForArch");

        private C2459b() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.a aVar = (CrashlyticsReport.a) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21669b, aVar.c());
            eVar2.add(f21670c, aVar.d());
            eVar2.add(f21671d, aVar.f());
            eVar2.add(f21672e, aVar.b());
            eVar2.add(f21673f, aVar.e());
            eVar2.add(f21674g, aVar.g());
            eVar2.add(f21675h, aVar.h());
            eVar2.add(f21676i, aVar.i());
            eVar2.add(f21677j, aVar.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$c */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class c implements G7.d<CrashlyticsReport.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f21678a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21679b = G7.c.c(Constants.KEY);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21680c = G7.c.c("value");

        private c() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.c cVar = (CrashlyticsReport.c) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21679b, cVar.a());
            eVar2.add(f21680c, cVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$d */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class d implements G7.d<CrashlyticsReport> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f21681a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21682b = G7.c.c("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21683c = G7.c.c("gmpAppId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21684d = G7.c.c("platform");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21685e = G7.c.c("installationUuid");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21686f = G7.c.c("firebaseInstallationId");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f21687g = G7.c.c("firebaseAuthenticationToken");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f21688h = G7.c.c("appQualitySessionId");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final G7.c f21689i = G7.c.c("buildVersion");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final G7.c f21690j = G7.c.c("displayVersion");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final G7.c f21691k = G7.c.c("session");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final G7.c f21692l = G7.c.c("ndkPayload");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final G7.c f21693m = G7.c.c("appExitInfo");

        private d() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport crashlyticsReport = (CrashlyticsReport) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21682b, crashlyticsReport.k());
            eVar2.add(f21683c, crashlyticsReport.g());
            eVar2.add(f21684d, crashlyticsReport.j());
            eVar2.add(f21685e, crashlyticsReport.h());
            eVar2.add(f21686f, crashlyticsReport.f());
            eVar2.add(f21687g, crashlyticsReport.e());
            eVar2.add(f21688h, crashlyticsReport.b());
            eVar2.add(f21689i, crashlyticsReport.c());
            eVar2.add(f21690j, crashlyticsReport.d());
            eVar2.add(f21691k, crashlyticsReport.l());
            eVar2.add(f21692l, crashlyticsReport.i());
            eVar2.add(f21693m, crashlyticsReport.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$e */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class e implements G7.d<CrashlyticsReport.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f21694a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21695b = G7.c.c("files");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21696c = G7.c.c("orgId");

        private e() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.d dVar = (CrashlyticsReport.d) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21695b, dVar.a());
            eVar2.add(f21696c, dVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$f */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class f implements G7.d<CrashlyticsReport.d.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f21697a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21698b = G7.c.c("filename");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21699c = G7.c.c("contents");

        private f() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.d.b bVar = (CrashlyticsReport.d.b) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21698b, bVar.b());
            eVar2.add(f21699c, bVar.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$g */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class g implements G7.d<CrashlyticsReport.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f21700a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21701b = G7.c.c("profilingTrigger");

        private g() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f21701b, ((CrashlyticsReport.e) obj).a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$h */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class h implements G7.d<CrashlyticsReport.e.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f21702a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21703b = G7.c.c("trigger");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21704c = G7.c.c("isHeapDumpCollectionEnabled");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21705d = G7.c.c("wasHeapDumpGenerated");

        private h() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.e.b bVar = (CrashlyticsReport.e.b) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21703b, bVar.b());
            eVar2.add(f21704c, bVar.a());
            eVar2.add(f21705d, bVar.c());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$i */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class i implements G7.d<CrashlyticsReport.f.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f21706a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21707b = G7.c.c(Constants.IDENTIFIER);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21708c = G7.c.c("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21709d = G7.c.c("displayVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21710e = G7.c.c("organization");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21711f = G7.c.c("installationUuid");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f21712g = G7.c.c("developmentPlatform");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f21713h = G7.c.c("developmentPlatformVersion");

        private i() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.a aVar = (CrashlyticsReport.f.a) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21707b, aVar.d());
            eVar2.add(f21708c, aVar.g());
            eVar2.add(f21709d, aVar.c());
            eVar2.add(f21710e, aVar.f());
            eVar2.add(f21711f, aVar.e());
            eVar2.add(f21712g, aVar.a());
            eVar2.add(f21713h, aVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$j */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class j implements G7.d<CrashlyticsReport.f.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f21714a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21715b = G7.c.c("clsId");

        private j() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f21715b, ((CrashlyticsReport.f.a.b) obj).a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$k */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class k implements G7.d<CrashlyticsReport.f.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f21716a = new k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21717b = G7.c.c("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21718c = G7.c.c("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21719d = G7.c.c("cores");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21720e = G7.c.c("ram");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21721f = G7.c.c("diskSpace");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f21722g = G7.c.c("simulator");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f21723h = G7.c.c("state");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final G7.c f21724i = G7.c.c("manufacturer");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final G7.c f21725j = G7.c.c("modelClass");

        private k() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.c cVar = (CrashlyticsReport.f.c) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21717b, cVar.a());
            eVar2.add(f21718c, cVar.e());
            eVar2.add(f21719d, cVar.b());
            eVar2.add(f21720e, cVar.g());
            eVar2.add(f21721f, cVar.c());
            eVar2.add(f21722g, cVar.i());
            eVar2.add(f21723h, cVar.h());
            eVar2.add(f21724i, cVar.d());
            eVar2.add(f21725j, cVar.f());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$l */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class l implements G7.d<CrashlyticsReport.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f21726a = new l();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21727b = G7.c.c("generator");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21728c = G7.c.c(Constants.IDENTIFIER);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21729d = G7.c.c("appQualitySessionId");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21730e = G7.c.c("startedAt");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21731f = G7.c.c("endedAt");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f21732g = G7.c.c("crashed");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f21733h = G7.c.c("app");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final G7.c f21734i = G7.c.c("user");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final G7.c f21735j = G7.c.c("os");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final G7.c f21736k = G7.c.c("device");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final G7.c f21737l = G7.c.c("events");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final G7.c f21738m = G7.c.c("generatorType");

        private l() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f fVar = (CrashlyticsReport.f) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21727b, fVar.f());
            eVar2.add(f21728c, fVar.h().getBytes(CrashlyticsReport.f21655a));
            eVar2.add(f21729d, fVar.b());
            eVar2.add(f21730e, fVar.j());
            eVar2.add(f21731f, fVar.d());
            eVar2.add(f21732g, fVar.l());
            eVar2.add(f21733h, fVar.a());
            eVar2.add(f21734i, fVar.k());
            eVar2.add(f21735j, fVar.i());
            eVar2.add(f21736k, fVar.c());
            eVar2.add(f21737l, fVar.e());
            eVar2.add(f21738m, fVar.g());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$m */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class m implements G7.d<CrashlyticsReport.f.d.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f21739a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21740b = G7.c.c("execution");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21741c = G7.c.c("customAttributes");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21742d = G7.c.c("internalKeys");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21743e = G7.c.c("background");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21744f = G7.c.c("currentProcessDetails");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f21745g = G7.c.c("appProcessDetails");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f21746h = G7.c.c("uiOrientation");

        private m() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.a aVar = (CrashlyticsReport.f.d.a) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21740b, aVar.e());
            eVar2.add(f21741c, aVar.d());
            eVar2.add(f21742d, aVar.f());
            eVar2.add(f21743e, aVar.b());
            eVar2.add(f21744f, aVar.c());
            eVar2.add(f21745g, aVar.a());
            eVar2.add(f21746h, aVar.g());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$n */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class n implements G7.d<CrashlyticsReport.f.d.a.b.AbstractC0255a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f21747a = new n();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21748b = G7.c.c("baseAddress");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21749c = G7.c.c("size");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21750d = G7.c.c(io.flutter.plugins.firebase.analytics.Constants.NAME);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21751e = G7.c.c("uuid");

        private n() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.a.b.AbstractC0255a abstractC0255a = (CrashlyticsReport.f.d.a.b.AbstractC0255a) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21748b, abstractC0255a.a());
            eVar2.add(f21749c, abstractC0255a.c());
            eVar2.add(f21750d, abstractC0255a.b());
            String strD = abstractC0255a.d();
            eVar2.add(f21751e, strD != null ? strD.getBytes(CrashlyticsReport.f21655a) : null);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$o */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class o implements G7.d<CrashlyticsReport.f.d.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f21752a = new o();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21753b = G7.c.c("threads");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21754c = G7.c.c(Constants.EXCEPTION);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21755d = G7.c.c("appExitInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21756e = G7.c.c("profilingManagerInfo");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21757f = G7.c.c("signal");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f21758g = G7.c.c("binaries");

        private o() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.a.b bVar = (CrashlyticsReport.f.d.a.b) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21753b, bVar.f());
            eVar2.add(f21754c, bVar.c());
            eVar2.add(f21755d, bVar.a());
            eVar2.add(f21756e, bVar.d());
            eVar2.add(f21757f, bVar.e());
            eVar2.add(f21758g, bVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$p */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class p implements G7.d<CrashlyticsReport.f.d.a.b.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f21759a = new p();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21760b = G7.c.c(S0.f24292a);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21761c = G7.c.c(Constants.REASON);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21762d = G7.c.c("frames");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21763e = G7.c.c("causedBy");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21764f = G7.c.c("overflowCount");

        private p() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.a.b.c cVar = (CrashlyticsReport.f.d.a.b.c) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21760b, cVar.e());
            eVar2.add(f21761c, cVar.d());
            eVar2.add(f21762d, cVar.b());
            eVar2.add(f21763e, cVar.a());
            eVar2.add(f21764f, cVar.c());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$q */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class q implements G7.d<CrashlyticsReport.f.d.a.b.AbstractC0259d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f21765a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21766b = G7.c.c(io.flutter.plugins.firebase.analytics.Constants.NAME);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21767c = G7.c.c("code");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21768d = G7.c.c("address");

        private q() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.a.b.AbstractC0259d abstractC0259d = (CrashlyticsReport.f.d.a.b.AbstractC0259d) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21766b, abstractC0259d.c());
            eVar2.add(f21767c, abstractC0259d.b());
            eVar2.add(f21768d, abstractC0259d.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$r */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class r implements G7.d<CrashlyticsReport.f.d.a.b.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f21769a = new r();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21770b = G7.c.c(io.flutter.plugins.firebase.analytics.Constants.NAME);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21771c = G7.c.c("importance");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21772d = G7.c.c("frames");

        private r() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.a.b.e eVar2 = (CrashlyticsReport.f.d.a.b.e) obj;
            G7.e eVar3 = eVar;
            eVar3.add(f21770b, eVar2.c());
            eVar3.add(f21771c, eVar2.b());
            eVar3.add(f21772d, eVar2.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$s */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class s implements G7.d<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f21773a = new s();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21774b = G7.c.c("pc");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21775c = G7.c.c("symbol");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21776d = G7.c.c(Constants.FILE);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21777e = G7.c.c("offset");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21778f = G7.c.c("importance");

        private s() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.a.b.e.AbstractC0262b abstractC0262b = (CrashlyticsReport.f.d.a.b.e.AbstractC0262b) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21774b, abstractC0262b.d());
            eVar2.add(f21775c, abstractC0262b.e());
            eVar2.add(f21776d, abstractC0262b.a());
            eVar2.add(f21777e, abstractC0262b.c());
            eVar2.add(f21778f, abstractC0262b.b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$t */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class t implements G7.d<CrashlyticsReport.f.d.a.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f21779a = new t();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21780b = G7.c.c("processName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21781c = G7.c.c("pid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21782d = G7.c.c("importance");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21783e = G7.c.c("defaultProcess");

        private t() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.a.c cVar = (CrashlyticsReport.f.d.a.c) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21780b, cVar.c());
            eVar2.add(f21781c, cVar.b());
            eVar2.add(f21782d, cVar.a());
            eVar2.add(f21783e, cVar.d());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$u */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class u implements G7.d<CrashlyticsReport.f.d.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final u f21784a = new u();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21785b = G7.c.c("batteryLevel");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21786c = G7.c.c("batteryVelocity");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21787d = G7.c.c("proximityOn");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21788e = G7.c.c("orientation");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21789f = G7.c.c("ramUsed");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f21790g = G7.c.c("diskUsed");

        private u() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.c cVar = (CrashlyticsReport.f.d.c) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21785b, cVar.a());
            eVar2.add(f21786c, cVar.b());
            eVar2.add(f21787d, cVar.f());
            eVar2.add(f21788e, cVar.d());
            eVar2.add(f21789f, cVar.e());
            eVar2.add(f21790g, cVar.c());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$v */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class v implements G7.d<CrashlyticsReport.f.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f21791a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21792b = G7.c.c(Constants.TIMESTAMP);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21793c = G7.c.c(S0.f24292a);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21794d = G7.c.c("app");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21795e = G7.c.c("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f21796f = G7.c.c("log");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f21797g = G7.c.c("rollouts");

        private v() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d dVar = (CrashlyticsReport.f.d) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21792b, dVar.e());
            eVar2.add(f21793c, dVar.f());
            eVar2.add(f21794d, dVar.a());
            eVar2.add(f21795e, dVar.b());
            eVar2.add(f21796f, dVar.c());
            eVar2.add(f21797g, dVar.d());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$w */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class w implements G7.d<CrashlyticsReport.f.d.AbstractC0265d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w f21798a = new w();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21799b = G7.c.c("content");

        private w() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f21799b, ((CrashlyticsReport.f.d.AbstractC0265d) obj).a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$x */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class x implements G7.d<CrashlyticsReport.f.d.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final x f21800a = new x();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21801b = G7.c.c("rolloutVariant");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21802c = G7.c.c("parameterKey");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f21803d = G7.c.c("parameterValue");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f21804e = G7.c.c("templateVersion");

        private x() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.e eVar2 = (CrashlyticsReport.f.d.e) obj;
            G7.e eVar3 = eVar;
            eVar3.add(f21801b, eVar2.c());
            eVar3.add(f21802c, eVar2.a());
            eVar3.add(f21803d, eVar2.b());
            eVar3.add(f21804e, eVar2.d());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$y */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class y implements G7.d<CrashlyticsReport.f.d.e.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y f21805a = new y();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21806b = G7.c.c("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f21807c = G7.c.c("variantId");

        private y() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            CrashlyticsReport.f.d.e.b bVar = (CrashlyticsReport.f.d.e.b) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f21806b, bVar.a());
            eVar2.add(f21807c, bVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.a$z */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    public static final class z implements G7.d<CrashlyticsReport.f.d.AbstractC0266f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final z f21808a = new z();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f21809b = G7.c.c("assignments");

        private z() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f21809b, ((CrashlyticsReport.f.d.AbstractC0266f) obj).a());
        }
    }

    private C2458a() {
    }

    @Override // H7.a
    public final void configure(H7.b<?> bVar) {
        d dVar = d.f21681a;
        bVar.registerEncoder(CrashlyticsReport.class, dVar);
        bVar.registerEncoder(C2460b.class, dVar);
        l lVar = l.f21726a;
        bVar.registerEncoder(CrashlyticsReport.f.class, lVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.j.class, lVar);
        i iVar = i.f21706a;
        bVar.registerEncoder(CrashlyticsReport.f.a.class, iVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.k.class, iVar);
        j jVar = j.f21714a;
        bVar.registerEncoder(CrashlyticsReport.f.a.b.class, jVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.l.class, jVar);
        B b10 = B.f21662a;
        bVar.registerEncoder(CrashlyticsReport.f.AbstractC0267f.class, b10);
        bVar.registerEncoder(C.class, b10);
        A a10 = A.f21657a;
        bVar.registerEncoder(CrashlyticsReport.f.e.class, a10);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.B.class, a10);
        k kVar = k.f21716a;
        bVar.registerEncoder(CrashlyticsReport.f.c.class, kVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.m.class, kVar);
        v vVar = v.f21791a;
        bVar.registerEncoder(CrashlyticsReport.f.d.class, vVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.n.class, vVar);
        m mVar = m.f21739a;
        bVar.registerEncoder(CrashlyticsReport.f.d.a.class, mVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.o.class, mVar);
        o oVar = o.f21752a;
        bVar.registerEncoder(CrashlyticsReport.f.d.a.b.class, oVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.p.class, oVar);
        r rVar = r.f21769a;
        bVar.registerEncoder(CrashlyticsReport.f.d.a.b.e.class, rVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.t.class, rVar);
        s sVar = s.f21773a;
        bVar.registerEncoder(CrashlyticsReport.f.d.a.b.e.AbstractC0262b.class, sVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.u.class, sVar);
        p pVar = p.f21759a;
        bVar.registerEncoder(CrashlyticsReport.f.d.a.b.c.class, pVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.r.class, pVar);
        C2459b c2459b = C2459b.f21668a;
        bVar.registerEncoder(CrashlyticsReport.a.class, c2459b);
        bVar.registerEncoder(C2461c.class, c2459b);
        C0268a c0268a = C0268a.f21664a;
        bVar.registerEncoder(CrashlyticsReport.a.AbstractC0251a.class, c0268a);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.d.class, c0268a);
        g gVar = g.f21700a;
        bVar.registerEncoder(CrashlyticsReport.e.class, gVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.h.class, gVar);
        h hVar = h.f21702a;
        bVar.registerEncoder(CrashlyticsReport.e.b.class, hVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.i.class, hVar);
        q qVar = q.f21765a;
        bVar.registerEncoder(CrashlyticsReport.f.d.a.b.AbstractC0259d.class, qVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.s.class, qVar);
        n nVar = n.f21747a;
        bVar.registerEncoder(CrashlyticsReport.f.d.a.b.AbstractC0255a.class, nVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.q.class, nVar);
        c cVar = c.f21678a;
        bVar.registerEncoder(CrashlyticsReport.c.class, cVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.e.class, cVar);
        t tVar = t.f21779a;
        bVar.registerEncoder(CrashlyticsReport.f.d.a.c.class, tVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.v.class, tVar);
        u uVar = u.f21784a;
        bVar.registerEncoder(CrashlyticsReport.f.d.c.class, uVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.w.class, uVar);
        w wVar = w.f21798a;
        bVar.registerEncoder(CrashlyticsReport.f.d.AbstractC0265d.class, wVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.x.class, wVar);
        z zVar = z.f21808a;
        bVar.registerEncoder(CrashlyticsReport.f.d.AbstractC0266f.class, zVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.A.class, zVar);
        x xVar = x.f21800a;
        bVar.registerEncoder(CrashlyticsReport.f.d.e.class, xVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.y.class, xVar);
        y yVar = y.f21805a;
        bVar.registerEncoder(CrashlyticsReport.f.d.e.b.class, yVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.z.class, yVar);
        e eVar = e.f21694a;
        bVar.registerEncoder(CrashlyticsReport.d.class, eVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.f.class, eVar);
        f fVar = f.f21697a;
        bVar.registerEncoder(CrashlyticsReport.d.b.class, fVar);
        bVar.registerEncoder(com.google.firebase.crashlytics.internal.model.g.class, fVar);
    }
}
