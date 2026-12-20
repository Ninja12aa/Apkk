package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2188v2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2188v2 f19075a = new C2188v2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f19076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G7.c f19077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G7.c f19078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G7.c f19079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G7.c f19080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G7.c f19081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G7.c f19082h;

    static {
        G7.c.b bVar = new G7.c.b("options");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        f19076b = androidx.camera.camera2.pipe.internal.j.h(c2203x, bVar);
        G7.c.b bVar2 = new G7.c.b("roughDownloadDurationMs");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        f19077c = androidx.camera.camera2.pipe.internal.j.h(c2203x2, bVar2);
        G7.c.b bVar3 = new G7.c.b("errorCode");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        f19078d = androidx.camera.camera2.pipe.internal.j.h(c2203x3, bVar3);
        G7.c.b bVar4 = new G7.c.b("exactDownloadDurationMs");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        f19079e = androidx.camera.camera2.pipe.internal.j.h(c2203x4, bVar4);
        G7.c.b bVar5 = new G7.c.b("downloadStatus");
        C2203x c2203x5 = new C2203x();
        c2203x5.f19104a = 5;
        f19080f = androidx.camera.camera2.pipe.internal.j.h(c2203x5, bVar5);
        G7.c.b bVar6 = new G7.c.b("downloadFailureStatus");
        C2203x c2203x6 = new C2203x();
        c2203x6.f19104a = 6;
        f19081g = androidx.camera.camera2.pipe.internal.j.h(c2203x6, bVar6);
        G7.c.b bVar7 = new G7.c.b("mddDownloadErrorCodes");
        C2203x c2203x7 = new C2203x();
        c2203x7.f19104a = 7;
        f19082h = androidx.camera.camera2.pipe.internal.j.h(c2203x7, bVar7);
    }

    private C2188v2() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        J5 j10 = (J5) obj;
        G7.e eVar2 = eVar;
        eVar2.add(f19076b, j10.f18668a);
        eVar2.add(f19077c, j10.f18669b);
        eVar2.add(f19078d, j10.f18670c);
        eVar2.add(f19079e, j10.f18671d);
        eVar2.add(f19080f, j10.f18672e);
        eVar2.add(f19081g, j10.f18673f);
        eVar2.add(f19082h, (Object) null);
    }
}
