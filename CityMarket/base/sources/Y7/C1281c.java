package Y7;

/* JADX INFO: renamed from: Y7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoSessionEventEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1281c implements H7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1281c f9991a = new C1281c();

    /* JADX INFO: renamed from: Y7.c$a */
    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    public static final class a implements G7.d<C1279a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9992a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f9993b = G7.c.c("packageName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f9994c = G7.c.c("versionName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f9995d = G7.c.c("appBuildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f9996e = G7.c.c("deviceManufacturer");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f9997f = G7.c.c("currentProcessDetails");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f9998g = G7.c.c("appProcessDetails");

        private a() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            C1279a c1279a = (C1279a) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f9993b, c1279a.f9979a);
            eVar2.add(f9994c, c1279a.f9980b);
            eVar2.add(f9995d, c1279a.f9981c);
            eVar2.add(f9996e, c1279a.f9982d);
            eVar2.add(f9997f, c1279a.f9983e);
            eVar2.add(f9998g, c1279a.f9984f);
        }
    }

    /* JADX INFO: renamed from: Y7.c$b */
    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    public static final class b implements G7.d<C1280b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9999a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f10000b = G7.c.c("appId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f10001c = G7.c.c("deviceModel");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f10002d = G7.c.c("sessionSdkVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f10003e = G7.c.c("osVersion");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f10004f = G7.c.c("logEnvironment");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f10005g = G7.c.c("androidAppInfo");

        private b() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            C1280b c1280b = (C1280b) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f10000b, c1280b.f9985a);
            eVar2.add(f10001c, c1280b.f9986b);
            eVar2.add(f10002d, c1280b.f9987c);
            eVar2.add(f10003e, c1280b.f9988d);
            eVar2.add(f10004f, c1280b.f9989e);
            eVar2.add(f10005g, c1280b.f9990f);
        }
    }

    /* JADX INFO: renamed from: Y7.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    public static final class C0138c implements G7.d<C1285g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0138c f10006a = new C0138c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f10007b = G7.c.c("performance");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f10008c = G7.c.c("crashlytics");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f10009d = G7.c.c("sessionSamplingRate");

        private C0138c() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            C1285g c1285g = (C1285g) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f10007b, c1285g.f10049a);
            eVar2.add(f10008c, c1285g.f10050b);
            eVar2.add(f10009d, c1285g.f10051c);
        }
    }

    /* JADX INFO: renamed from: Y7.c$d */
    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    public static final class d implements G7.d<z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f10010a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f10011b = G7.c.c("processName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f10012c = G7.c.c("pid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f10013d = G7.c.c("importance");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f10014e = G7.c.c("defaultProcess");

        private d() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            z zVar = (z) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f10011b, zVar.f10093a);
            eVar2.add(f10012c, zVar.f10094b);
            eVar2.add(f10013d, zVar.f10095c);
            eVar2.add(f10014e, zVar.f10096d);
        }
    }

    /* JADX INFO: renamed from: Y7.c$e */
    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    public static final class e implements G7.d<F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f10015a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f10016b = G7.c.c("eventType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f10017c = G7.c.c("sessionData");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f10018d = G7.c.c("applicationInfo");

        private e() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            F f10 = (F) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f10016b, f10.f9921a);
            eVar2.add(f10017c, f10.f9922b);
            eVar2.add(f10018d, f10.f9923c);
        }
    }

    /* JADX INFO: renamed from: Y7.c$f */
    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    public static final class f implements G7.d<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f10019a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f10020b = G7.c.c("sessionId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f10021c = G7.c.c("firstSessionId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f10022d = G7.c.c("sessionIndex");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f10023e = G7.c.c("eventTimestampUs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f10024f = G7.c.c("dataCollectionStatus");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f10025g = G7.c.c("firebaseInstallationId");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f10026h = G7.c.c("firebaseAuthenticationToken");

        private f() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            N n10 = (N) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f10020b, n10.f9954a);
            eVar2.add(f10021c, n10.f9955b);
            eVar2.add(f10022d, n10.f9956c);
            eVar2.add(f10023e, n10.f9957d);
            eVar2.add(f10024f, n10.f9958e);
            eVar2.add(f10025g, n10.f9959f);
            eVar2.add(f10026h, n10.f9960g);
        }
    }

    private C1281c() {
    }

    @Override // H7.a
    public final void configure(H7.b<?> bVar) {
        bVar.registerEncoder(F.class, e.f10015a);
        bVar.registerEncoder(N.class, f.f10019a);
        bVar.registerEncoder(C1285g.class, C0138c.f10006a);
        bVar.registerEncoder(C1280b.class, b.f9999a);
        bVar.registerEncoder(C1279a.class, a.f9992a);
        bVar.registerEncoder(z.class, d.f10010a);
    }
}
