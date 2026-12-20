package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes2.dex */
final class zzkg implements zzko {
    final /* synthetic */ zzki zza;

    zzkg(zzki zzkiVar) {
        this.zza = zzkiVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzko
    public final void zza(String str, String str2, Bundle bundle) {
        zzfp zzfpVar;
        zzfp zzfpVar2;
        if (!TextUtils.isEmpty(str)) {
            this.zza.zzav().zzh(new zzkf(this, str, "_err", bundle));
            return;
        }
        zzfpVar = this.zza.zzm;
        if (zzfpVar != null) {
            zzfpVar2 = this.zza.zzm;
            zzfpVar2.zzau().zzb().zzb("AppId not known when logging event", "_err");
        }
    }
}
