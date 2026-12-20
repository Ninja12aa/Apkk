package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2146q4 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2146q4 f18904a = new C2146q4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f18905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G7.c f18906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G7.c f18907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G7.c f18908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G7.c f18909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G7.c f18910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G7.c f18911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final G7.c f18912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final G7.c f18913j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final G7.c f18914k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final G7.c f18915l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final G7.c f18916m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final G7.c f18917n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final G7.c f18918o;

    static {
        G7.c.b bVar = new G7.c.b("appId");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        f18905b = androidx.camera.camera2.pipe.internal.j.h(c2203x, bVar);
        G7.c.b bVar2 = new G7.c.b("appVersion");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        f18906c = androidx.camera.camera2.pipe.internal.j.h(c2203x2, bVar2);
        G7.c.b bVar3 = new G7.c.b("firebaseProjectId");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        f18907d = androidx.camera.camera2.pipe.internal.j.h(c2203x3, bVar3);
        G7.c.b bVar4 = new G7.c.b("mlSdkVersion");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        f18908e = androidx.camera.camera2.pipe.internal.j.h(c2203x4, bVar4);
        G7.c.b bVar5 = new G7.c.b("tfliteSchemaVersion");
        C2203x c2203x5 = new C2203x();
        c2203x5.f19104a = 5;
        f18909f = androidx.camera.camera2.pipe.internal.j.h(c2203x5, bVar5);
        G7.c.b bVar6 = new G7.c.b("gcmSenderId");
        C2203x c2203x6 = new C2203x();
        c2203x6.f19104a = 6;
        f18910g = androidx.camera.camera2.pipe.internal.j.h(c2203x6, bVar6);
        G7.c.b bVar7 = new G7.c.b("apiKey");
        C2203x c2203x7 = new C2203x();
        c2203x7.f19104a = 7;
        f18911h = androidx.camera.camera2.pipe.internal.j.h(c2203x7, bVar7);
        G7.c.b bVar8 = new G7.c.b("languages");
        C2203x c2203x8 = new C2203x();
        c2203x8.f19104a = 8;
        f18912i = androidx.camera.camera2.pipe.internal.j.h(c2203x8, bVar8);
        G7.c.b bVar9 = new G7.c.b("mlSdkInstanceId");
        C2203x c2203x9 = new C2203x();
        c2203x9.f19104a = 9;
        f18913j = androidx.camera.camera2.pipe.internal.j.h(c2203x9, bVar9);
        G7.c.b bVar10 = new G7.c.b("isClearcutClient");
        C2203x c2203x10 = new C2203x();
        c2203x10.f19104a = 10;
        f18914k = androidx.camera.camera2.pipe.internal.j.h(c2203x10, bVar10);
        G7.c.b bVar11 = new G7.c.b("isStandaloneMlkit");
        C2203x c2203x11 = new C2203x();
        c2203x11.f19104a = 11;
        f18915l = androidx.camera.camera2.pipe.internal.j.h(c2203x11, bVar11);
        G7.c.b bVar12 = new G7.c.b("isJsonLogging");
        C2203x c2203x12 = new C2203x();
        c2203x12.f19104a = 12;
        f18916m = androidx.camera.camera2.pipe.internal.j.h(c2203x12, bVar12);
        G7.c.b bVar13 = new G7.c.b("buildLevel");
        C2203x c2203x13 = new C2203x();
        c2203x13.f19104a = 13;
        f18917n = androidx.camera.camera2.pipe.internal.j.h(c2203x13, bVar13);
        G7.c.b bVar14 = new G7.c.b("optionalModuleVersion");
        C2203x c2203x14 = new C2203x();
        c2203x14.f19104a = 14;
        f18918o = androidx.camera.camera2.pipe.internal.j.h(c2203x14, bVar14);
    }

    private C2146q4() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        D7 d10 = (D7) obj;
        G7.e eVar2 = eVar;
        eVar2.add(f18905b, d10.f18603a);
        eVar2.add(f18906c, d10.f18604b);
        eVar2.add(f18907d, (Object) null);
        eVar2.add(f18908e, d10.f18605c);
        eVar2.add(f18909f, d10.f18606d);
        eVar2.add(f18910g, (Object) null);
        eVar2.add(f18911h, (Object) null);
        eVar2.add(f18912i, d10.f18607e);
        eVar2.add(f18913j, d10.f18608f);
        eVar2.add(f18914k, d10.f18609g);
        eVar2.add(f18915l, d10.f18610h);
        eVar2.add(f18916m, d10.f18611i);
        eVar2.add(f18917n, d10.f18612j);
        eVar2.add(f18918o, d10.f18613k);
    }
}
