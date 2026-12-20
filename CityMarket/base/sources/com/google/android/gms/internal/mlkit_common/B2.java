package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;
import io.flutter.plugins.firebase.analytics.Constants;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B2 f18564a = new B2();

    static {
        G7.c.b bVar = new G7.c.b(Constants.NAME);
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        G7.c.b bVarL = C1443e.l(c2203x, bVar, com.medallia.digital.mobilesdk.S0.f24292a);
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        G7.c.b bVarL2 = C1443e.l(c2203x2, bVarL, "version");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        G7.c.b bVarL3 = C1443e.l(c2203x3, bVarL2, "featureLevel");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        android.support.v4.media.session.c.s(c2203x4, bVarL3);
    }

    private B2() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}
