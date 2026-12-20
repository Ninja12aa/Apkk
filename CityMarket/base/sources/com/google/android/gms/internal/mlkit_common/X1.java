package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X1 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X1 f18742a = new X1();

    static {
        G7.c.b bVar = new G7.c.b("source");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        G7.c.b bVarL = C1443e.l(c2203x, bVar, "appliedFilter");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        G7.c.b bVarL2 = C1443e.l(c2203x2, bVarL, "isAutoCaptureManuallyTriggered");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        G7.c.b bVarL3 = C1443e.l(c2203x3, bVarL2, "isRotated");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        G7.c.b bVarL4 = C1443e.l(c2203x4, bVarL3, "hasLowConfidenceProposedCorners");
        C2203x c2203x5 = new C2203x();
        c2203x5.f19104a = 5;
        G7.c.b bVarL5 = C1443e.l(c2203x5, bVarL4, "autoCaptureTriggerLatencyMs");
        C2203x c2203x6 = new C2203x();
        c2203x6.f19104a = 6;
        G7.c.b bVarL6 = C1443e.l(c2203x6, bVarL5, "galleryImportProcessingMs");
        C2203x c2203x7 = new C2203x();
        c2203x7.f19104a = 7;
        G7.c.b bVarL7 = C1443e.l(c2203x7, bVarL6, "imageWidth");
        C2203x c2203x8 = new C2203x();
        c2203x8.f19104a = 8;
        G7.c.b bVarL8 = C1443e.l(c2203x8, bVarL7, "imageHeight");
        C2203x c2203x9 = new C2203x();
        c2203x9.f19104a = 9;
        G7.c.b bVarL9 = C1443e.l(c2203x9, bVarL8, "proposedCorners");
        C2203x c2203x10 = new C2203x();
        c2203x10.f19104a = 10;
        bVarL9.b(c2203x10.b());
        bVarL9.a();
        G7.c.b bVar2 = new G7.c.b("adjustedCorners");
        C2203x c2203x11 = new C2203x();
        c2203x11.f19104a = 11;
        G7.c.b bVarL10 = C1443e.l(c2203x11, bVar2, "isShadowRemoved");
        C2203x c2203x12 = new C2203x();
        c2203x12.f19104a = 12;
        G7.c.b bVarL11 = C1443e.l(c2203x12, bVarL10, "numOfAppliedCleanUpStrokes");
        C2203x c2203x13 = new C2203x();
        c2203x13.f19104a = 13;
        G7.c.b bVarL12 = C1443e.l(c2203x13, bVarL11, "numOfAttemptedCleanUpStrokes");
        C2203x c2203x14 = new C2203x();
        c2203x14.f19104a = 14;
        android.support.v4.media.session.c.s(c2203x14, bVarL12);
    }

    private X1() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}
