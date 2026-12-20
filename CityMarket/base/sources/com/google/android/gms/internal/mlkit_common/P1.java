package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P1 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P1 f18707a = new P1();

    static {
        G7.c.b bVar = new G7.c.b("sdkVersion");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        G7.c.b bVarL = C1443e.l(c2203x, bVar, "osBuild");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        G7.c.b bVarL2 = C1443e.l(c2203x2, bVarL, "brand");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        G7.c.b bVarL3 = C1443e.l(c2203x3, bVarL2, "device");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        G7.c.b bVarL4 = C1443e.l(c2203x4, bVarL3, "hardware");
        C2203x c2203x5 = new C2203x();
        c2203x5.f19104a = 5;
        G7.c.b bVarL5 = C1443e.l(c2203x5, bVarL4, "manufacturer");
        C2203x c2203x6 = new C2203x();
        c2203x6.f19104a = 6;
        G7.c.b bVarL6 = C1443e.l(c2203x6, bVarL5, "model");
        C2203x c2203x7 = new C2203x();
        c2203x7.f19104a = 7;
        G7.c.b bVarL7 = C1443e.l(c2203x7, bVarL6, "product");
        C2203x c2203x8 = new C2203x();
        c2203x8.f19104a = 8;
        G7.c.b bVarL8 = C1443e.l(c2203x8, bVarL7, "soc");
        C2203x c2203x9 = new C2203x();
        c2203x9.f19104a = 9;
        G7.c.b bVarL9 = C1443e.l(c2203x9, bVarL8, "socMetaBuildId");
        C2203x c2203x10 = new C2203x();
        c2203x10.f19104a = 10;
        bVarL9.b(c2203x10.b());
        bVarL9.a();
        G7.c.b bVar2 = new G7.c.b(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT);
        C2203x c2203x11 = new C2203x();
        c2203x11.f19104a = 11;
        android.support.v4.media.session.c.s(c2203x11, bVar2);
    }

    private P1() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}
