package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;
import io.flutter.plugins.firebase.analytics.Constants;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2004b4 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2004b4 f18768a = new C2004b4();

    static {
        G7.c.b bVar = new G7.c.b("pipelineNamespace");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        G7.c.b bVarL = C1443e.l(c2203x, bVar, Constants.NAME);
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        G7.c.b bVarL2 = C1443e.l(c2203x2, bVarL, "clientLibraryName");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        G7.c.b bVarL3 = C1443e.l(c2203x3, bVarL2, "clientLibraryVersion");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        G7.c.b bVarL4 = C1443e.l(c2203x4, bVarL3, "minClientLibraryVersion");
        C2203x c2203x5 = new C2203x();
        c2203x5.f19104a = 5;
        G7.c.b bVarL5 = C1443e.l(c2203x5, bVarL4, "maxClientLibraryVersion");
        C2203x c2203x6 = new C2203x();
        c2203x6.f19104a = 6;
        G7.c.b bVarL6 = C1443e.l(c2203x6, bVarL5, "sourceProduct");
        C2203x c2203x7 = new C2203x();
        c2203x7.f19104a = 7;
        android.support.v4.media.session.c.s(c2203x7, bVarL6);
    }

    private C2004b4() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}
