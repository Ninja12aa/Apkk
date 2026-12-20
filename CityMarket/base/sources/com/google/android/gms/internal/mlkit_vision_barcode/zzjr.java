package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzjr implements d {
    static final zzjr zza = new zzjr();

    static {
        c.b bVarK = C1443e.k(9, C1443e.k(8, C1443e.k(7, C1443e.k(6, C1443e.k(5, C1443e.k(4, C1443e.k(3, C1443e.k(2, C1443e.k(1, new c.b("sdkVersion"), "osBuild"), "brand"), "device"), "hardware"), "manufacturer"), "model"), "product"), "soc"), "socMetaBuildId");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(10);
        bVarK.b(zzfaVar.zzb());
        bVarK.a();
        android.support.v4.media.session.c.r(11, new c.b(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT));
    }

    private zzjr() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        throw null;
    }
}
