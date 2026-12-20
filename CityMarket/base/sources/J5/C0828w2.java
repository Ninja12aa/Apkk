package J5;

/* JADX INFO: renamed from: J5.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0828w2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0828w2 f3761a = new C0828w2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f3762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G7.c f3763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G7.c f3764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G7.c f3765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G7.c f3766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G7.c f3767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G7.c f3768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final G7.c f3769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final G7.c f3770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final G7.c f3771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final G7.c f3772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final G7.c f3773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final G7.c f3774n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final G7.c f3775o;

    static {
        G7.c.b bVar = new G7.c.b("appId");
        C0704d c0704d = new C0704d();
        c0704d.f3536a = 1;
        f3762b = B.l.i(c0704d, bVar);
        G7.c.b bVar2 = new G7.c.b("appVersion");
        C0704d c0704d2 = new C0704d();
        c0704d2.f3536a = 2;
        f3763c = B.l.i(c0704d2, bVar2);
        G7.c.b bVar3 = new G7.c.b("firebaseProjectId");
        C0704d c0704d3 = new C0704d();
        c0704d3.f3536a = 3;
        f3764d = B.l.i(c0704d3, bVar3);
        G7.c.b bVar4 = new G7.c.b("mlSdkVersion");
        C0704d c0704d4 = new C0704d();
        c0704d4.f3536a = 4;
        f3765e = B.l.i(c0704d4, bVar4);
        G7.c.b bVar5 = new G7.c.b("tfliteSchemaVersion");
        C0704d c0704d5 = new C0704d();
        c0704d5.f3536a = 5;
        f3766f = B.l.i(c0704d5, bVar5);
        G7.c.b bVar6 = new G7.c.b("gcmSenderId");
        C0704d c0704d6 = new C0704d();
        c0704d6.f3536a = 6;
        f3767g = B.l.i(c0704d6, bVar6);
        G7.c.b bVar7 = new G7.c.b("apiKey");
        C0704d c0704d7 = new C0704d();
        c0704d7.f3536a = 7;
        f3768h = B.l.i(c0704d7, bVar7);
        G7.c.b bVar8 = new G7.c.b("languages");
        C0704d c0704d8 = new C0704d();
        c0704d8.f3536a = 8;
        f3769i = B.l.i(c0704d8, bVar8);
        G7.c.b bVar9 = new G7.c.b("mlSdkInstanceId");
        C0704d c0704d9 = new C0704d();
        c0704d9.f3536a = 9;
        f3770j = B.l.i(c0704d9, bVar9);
        G7.c.b bVar10 = new G7.c.b("isClearcutClient");
        C0704d c0704d10 = new C0704d();
        c0704d10.f3536a = 10;
        f3771k = B.l.i(c0704d10, bVar10);
        G7.c.b bVar11 = new G7.c.b("isStandaloneMlkit");
        C0704d c0704d11 = new C0704d();
        c0704d11.f3536a = 11;
        f3772l = B.l.i(c0704d11, bVar11);
        G7.c.b bVar12 = new G7.c.b("isJsonLogging");
        C0704d c0704d12 = new C0704d();
        c0704d12.f3536a = 12;
        f3773m = B.l.i(c0704d12, bVar12);
        G7.c.b bVar13 = new G7.c.b("buildLevel");
        C0704d c0704d13 = new C0704d();
        c0704d13.f3536a = 13;
        f3774n = B.l.i(c0704d13, bVar13);
        G7.c.b bVar14 = new G7.c.b("optionalModuleVersion");
        C0704d c0704d14 = new C0704d();
        c0704d14.f3536a = 14;
        f3775o = B.l.i(c0704d14, bVar14);
    }

    private C0828w2() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        D4 d10 = (D4) obj;
        G7.e eVar2 = eVar;
        eVar2.add(f3762b, d10.f3430a);
        eVar2.add(f3763c, d10.f3431b);
        eVar2.add(f3764d, (Object) null);
        eVar2.add(f3765e, d10.f3432c);
        eVar2.add(f3766f, d10.f3433d);
        eVar2.add(f3767g, (Object) null);
        eVar2.add(f3768h, (Object) null);
        eVar2.add(f3769i, d10.f3434e);
        eVar2.add(f3770j, d10.f3435f);
        eVar2.add(f3771k, d10.f3436g);
        eVar2.add(f3772l, d10.f3437h);
        eVar2.add(f3773m, d10.f3438i);
        eVar2.add(f3774n, d10.f3439j);
        eVar2.add(f3775o, d10.f3440k);
    }
}
