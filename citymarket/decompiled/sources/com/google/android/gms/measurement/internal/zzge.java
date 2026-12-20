package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
final class zzge implements Callable<List<zzkn>> {
    final /* synthetic */ String zza;
    final /* synthetic */ zzgh zzb;

    zzge(zzgh zzghVar, String str) {
        this.zzb = zzghVar;
        this.zza = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ List<zzkn> call() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzkiVar = this.zzb.zza;
        zzkiVar.zzH();
        zzkiVar2 = this.zzb.zza;
        return zzkiVar2.zzi().zzl(this.zza);
    }
}
