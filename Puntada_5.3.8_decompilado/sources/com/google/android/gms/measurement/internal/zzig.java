package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class zzig implements Callable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzhn zzb;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        zznc zzncVar;
        zznc zzncVar2;
        zzncVar = this.zzb.zza;
        zzncVar.zzr();
        zzncVar2 = this.zzb.zza;
        return zzncVar2.zzf().zzk(this.zza);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzig(zzhn zzhnVar, String str) {
        this.zza = str;
        this.zzb = zzhnVar;
    }
}
