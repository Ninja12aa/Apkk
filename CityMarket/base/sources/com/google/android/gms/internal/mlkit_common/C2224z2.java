package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2224z2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2224z2 f19122a = new C2224z2();

    static {
        G7.c.b bVar = new G7.c.b("eventType");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        G7.c.b bVarL = C1443e.l(c2203x, bVar, "errorCode");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        android.support.v4.media.session.c.s(c2203x2, bVarL);
    }

    private C2224z2() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}
