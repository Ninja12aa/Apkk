package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
final class zzfu implements Callable<List<zzkn>> {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgh zzd;

    zzfu(zzgh zzghVar, String str, String str2, String str3) {
        this.zzd = zzghVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ List<zzkn> call() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzkiVar = this.zzd.zza;
        zzkiVar.zzH();
        zzkiVar2 = this.zzd.zza;
        return zzkiVar2.zzi().zzm(this.zza, this.zzb, this.zzc);
    }
}
