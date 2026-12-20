package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* loaded from: classes2.dex */
final class zzjc implements Runnable {
    final /* synthetic */ zzje zza;

    zzjc(zzje zzjeVar) {
        this.zza = zzjeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjf zzjfVar = this.zza.zza;
        Context zzax = zzjfVar.zzs.zzax();
        this.zza.zza.zzs.zzat();
        zzjf.zzJ(zzjfVar, new ComponentName(zzax, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
