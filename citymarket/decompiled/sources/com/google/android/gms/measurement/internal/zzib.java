package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzib implements Runnable {
    final /* synthetic */ zzif zza;

    zzib(zzif zzifVar) {
        this.zza = zzifVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzhy zzhyVar;
        zzif zzifVar = this.zza;
        zzhyVar = zzifVar.zzh;
        zzifVar.zza = zzhyVar;
    }
}
