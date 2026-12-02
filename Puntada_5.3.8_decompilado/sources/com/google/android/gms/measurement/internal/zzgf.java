package com.google.android.gms.measurement.internal;

/* loaded from: classes.dex */
final class zzgf implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzgg zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgf(zzgg zzggVar, boolean z) {
        this.zza = z;
        this.zzb = zzggVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznc zzncVar;
        zzncVar = this.zzb.zza;
        zzncVar.zza(this.zza);
    }
}
