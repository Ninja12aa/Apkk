package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2042f2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2042f2 f18803a = new C2042f2();

    static {
        G7.c.b bVar = new G7.c.b("imageFormat");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        G7.c.b bVarL = C1443e.l(c2203x, bVar, "originalImageSize");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        G7.c.b bVarL2 = C1443e.l(c2203x2, bVarL, "compressedImageSize");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        G7.c.b bVarL3 = C1443e.l(c2203x3, bVarL2, "isOdmlImage");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        android.support.v4.media.session.c.s(c2203x4, bVarL3);
    }

    private C2042f2() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}
