package com.google.android.gms.measurement.internal;

/* loaded from: classes.dex */
final class zzmj implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zzmh zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmj(zzmh zzmhVar, long j) {
        this.zza = j;
        this.zzb = zzmhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmh.zza(this.zzb, this.zza);
    }
}
