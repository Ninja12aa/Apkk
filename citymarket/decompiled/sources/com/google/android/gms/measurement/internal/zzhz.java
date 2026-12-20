package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* loaded from: classes2.dex */
final class zzhz implements Runnable {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ zzhy zzb;
    final /* synthetic */ zzhy zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzif zze;

    zzhz(zzif zzifVar, Bundle bundle, zzhy zzhyVar, zzhy zzhyVar2, long j10) {
        this.zze = zzifVar;
        this.zza = bundle;
        this.zzb = zzhyVar;
        this.zzc = zzhyVar2;
        this.zzd = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzif.zzu(this.zze, this.zza, this.zzb, this.zzc, this.zzd);
    }
}
