package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes2.dex */
final class zzfy implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzgh zzb;

    zzfy(zzgh zzghVar, zzp zzpVar) {
        this.zzb = zzghVar;
        this.zza = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzkiVar = this.zzb.zza;
        zzkiVar.zzH();
        zzkiVar2 = this.zzb.zza;
        zzp zzpVar = this.zza;
        zzkiVar2.zzav().zzg();
        zzkiVar2.zzr();
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzkiVar2.zzU(zzpVar);
    }
}
