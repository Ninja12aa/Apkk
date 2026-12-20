package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzjd implements Runnable {
    final /* synthetic */ zzje zza;

    zzjd(zzje zzjeVar) {
        this.zza = zzjeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjf.zzK(this.zza.zza, null);
        this.zza.zza.zzR();
    }
}
