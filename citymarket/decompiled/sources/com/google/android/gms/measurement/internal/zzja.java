package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* loaded from: classes2.dex */
final class zzja implements Runnable {
    final /* synthetic */ ComponentName zza;
    final /* synthetic */ zzje zzb;

    zzja(zzje zzjeVar, ComponentName componentName) {
        this.zzb = zzjeVar;
        this.zza = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjf.zzJ(this.zzb.zza, this.zza);
    }
}
