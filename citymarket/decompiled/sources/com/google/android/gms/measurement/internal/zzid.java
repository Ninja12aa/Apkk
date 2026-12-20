package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzid implements Runnable {
    final /* synthetic */ zzhy zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzif zzc;

    zzid(zzif zzifVar, zzhy zzhyVar, long j10) {
        this.zzc = zzifVar;
        this.zza = zzhyVar;
        this.zzb = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzC(this.zza, false, this.zzb);
        zzif zzifVar = this.zzc;
        zzifVar.zza = null;
        zzifVar.zzs.zzy().zzz(null);
    }
}
