package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X3 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X3 f18744a = new X3();

    static {
        G7.c.b bVar = new G7.c.b("languageOption");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 3;
        G7.c.b bVarL = C1443e.l(c2203x, bVar, "isUsingLegacyApi");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 4;
        G7.c.b bVarL2 = C1443e.l(c2203x2, bVarL, "sdkVersion");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 5;
        android.support.v4.media.session.c.s(c2203x3, bVarL2);
    }

    private X3() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}
