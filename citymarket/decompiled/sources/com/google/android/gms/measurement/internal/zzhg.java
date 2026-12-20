package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes2.dex */
final class zzhg implements zzko {
    final /* synthetic */ zzhr zza;

    zzhg(zzhr zzhrVar) {
        this.zza = zzhrVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzko
    public final void zza(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.zza.zzs("auto", "_err", bundle);
            return;
        }
        zzhr zzhrVar = this.zza;
        zzfp.zzP();
        zzhrVar.zzx("auto", "_err", zzhrVar.zzs.zzay().currentTimeMillis(), bundle, false, true, false, str);
    }
}
