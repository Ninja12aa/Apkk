package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzut implements Runnable {
    final /* synthetic */ zzuv zza;
    final /* synthetic */ zzuu zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzut(zzuu zzuuVar, zzuv zzuvVar) {
        this.zzb = zzuuVar;
        this.zza = zzuvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzb.zza.zzh) {
            if (!this.zzb.zza.zzh.isEmpty()) {
                this.zza.zza(this.zzb.zza.zzh.get(0), new Object[0]);
            }
        }
    }
}
