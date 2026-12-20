package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
final class zzhf implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzhr zze;

    zzhf(zzhr zzhrVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z10) {
        this.zze = zzhrVar;
        this.zza = atomicReference;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zze.zzs.zzy().zzq(this.zza, null, this.zzb, this.zzc, this.zzd);
    }
}
