package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzhl implements Runnable {
    final /* synthetic */ Boolean zza;
    final /* synthetic */ zzhr zzb;

    zzhl(zzhr zzhrVar, Boolean bool) {
        this.zzb = zzhrVar;
        this.zza = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzY(this.zza, true);
    }
}
