package com.google.android.gms.internal.mlkit_common;

import io.flutter.plugins.firebase.analytics.Constants;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2197w2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2197w2 f19088a = new C2197w2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f19089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G7.c f19090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G7.c f19091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G7.c f19092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G7.c f19093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G7.c f19094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G7.c f19095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final G7.c f19096i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final G7.c f19097j;

    static {
        G7.c.b bVar = new G7.c.b(Constants.NAME);
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        f19089b = androidx.camera.camera2.pipe.internal.j.h(c2203x, bVar);
        G7.c.b bVar2 = new G7.c.b("version");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        f19090c = androidx.camera.camera2.pipe.internal.j.h(c2203x2, bVar2);
        G7.c.b bVar3 = new G7.c.b("source");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        f19091d = androidx.camera.camera2.pipe.internal.j.h(c2203x3, bVar3);
        G7.c.b bVar4 = new G7.c.b("uri");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        f19092e = androidx.camera.camera2.pipe.internal.j.h(c2203x4, bVar4);
        G7.c.b bVar5 = new G7.c.b("hash");
        C2203x c2203x5 = new C2203x();
        c2203x5.f19104a = 5;
        f19093f = androidx.camera.camera2.pipe.internal.j.h(c2203x5, bVar5);
        G7.c.b bVar6 = new G7.c.b("modelType");
        C2203x c2203x6 = new C2203x();
        c2203x6.f19104a = 6;
        f19094g = androidx.camera.camera2.pipe.internal.j.h(c2203x6, bVar6);
        G7.c.b bVar7 = new G7.c.b("size");
        C2203x c2203x7 = new C2203x();
        c2203x7.f19104a = 7;
        f19095h = androidx.camera.camera2.pipe.internal.j.h(c2203x7, bVar7);
        G7.c.b bVar8 = new G7.c.b("hasLabelMap");
        C2203x c2203x8 = new C2203x();
        c2203x8.f19104a = 8;
        f19096i = androidx.camera.camera2.pipe.internal.j.h(c2203x8, bVar8);
        G7.c.b bVar9 = new G7.c.b("isManifestModel");
        C2203x c2203x9 = new C2203x();
        c2203x9.f19104a = 9;
        f19097j = androidx.camera.camera2.pipe.internal.j.h(c2203x9, bVar9);
    }

    private C2197w2() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        M5 m10 = (M5) obj;
        G7.e eVar2 = eVar;
        eVar2.add(f19089b, m10.f18690a);
        eVar2.add(f19090c, (Object) null);
        eVar2.add(f19091d, m10.f18691b);
        eVar2.add(f19092e, (Object) null);
        eVar2.add(f19093f, m10.f18692c);
        eVar2.add(f19094g, m10.f18693d);
        eVar2.add(f19095h, (Object) null);
        eVar2.add(f19096i, (Object) null);
        eVar2.add(f19097j, (Object) null);
    }
}
