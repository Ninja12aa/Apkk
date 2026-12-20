package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2014c4 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2014c4 f18775a = new C2014c4();

    static {
        G7.c.b bVar = new G7.c.b("deviceInfo");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        G7.c.b bVarL = C1443e.l(c2203x, bVar, "nnapiInfo");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        G7.c.b bVarL2 = C1443e.l(c2203x2, bVarL, "gpuInfo");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        G7.c.b bVarL3 = C1443e.l(c2203x3, bVarL2, "pipelineIdentifier");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        G7.c.b bVarL4 = C1443e.l(c2203x4, bVarL3, "acceptedConfigurations");
        C2203x c2203x5 = new C2203x();
        c2203x5.f19104a = 5;
        G7.c.b bVarL5 = C1443e.l(c2203x5, bVarL4, "action");
        C2203x c2203x6 = new C2203x();
        c2203x6.f19104a = 6;
        G7.c.b bVarL6 = C1443e.l(c2203x6, bVarL5, "status");
        C2203x c2203x7 = new C2203x();
        c2203x7.f19104a = 7;
        G7.c.b bVarL7 = C1443e.l(c2203x7, bVarL6, "customErrors");
        C2203x c2203x8 = new C2203x();
        c2203x8.f19104a = 8;
        G7.c.b bVarL8 = C1443e.l(c2203x8, bVarL7, "benchmarkStatus");
        C2203x c2203x9 = new C2203x();
        c2203x9.f19104a = 9;
        G7.c.b bVarL9 = C1443e.l(c2203x9, bVarL8, "validationTestResult");
        C2203x c2203x10 = new C2203x();
        c2203x10.f19104a = 10;
        bVarL9.b(c2203x10.b());
        bVarL9.a();
        G7.c.b bVar2 = new G7.c.b("timestampUs");
        C2203x c2203x11 = new C2203x();
        c2203x11.f19104a = 11;
        G7.c.b bVarL10 = C1443e.l(c2203x11, bVar2, "elapsedUs");
        C2203x c2203x12 = new C2203x();
        c2203x12.f19104a = 12;
        android.support.v4.media.session.c.s(c2203x12, bVarL10);
    }

    private C2014c4() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}
