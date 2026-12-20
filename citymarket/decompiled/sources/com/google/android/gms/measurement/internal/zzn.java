package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: classes2.dex */
final class zzn implements zzgp {
    public final com.google.android.gms.internal.measurement.zzw zza;
    final /* synthetic */ AppMeasurementDynamiteService zzb;

    zzn(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.zzw zzwVar) {
        this.zzb = appMeasurementDynamiteService;
        this.zza = zzwVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgp
    public final void interceptEvent(String str, String str2, Bundle bundle, long j10) {
        try {
            this.zza.zzd(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            zzfp zzfpVar = this.zzb.zza;
            if (zzfpVar != null) {
                zzfpVar.zzau().zze().zzb("Event interceptor threw exception", e10);
            }
        }
    }
}
