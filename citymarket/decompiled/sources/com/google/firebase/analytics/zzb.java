package com.google.firebase.analytics;

import com.google.android.gms.internal.measurement.zzbs;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
final class zzb implements Callable<String> {
    final /* synthetic */ FirebaseAnalytics zza;

    zzb(FirebaseAnalytics firebaseAnalytics) {
        this.zza = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ String call() {
        zzbs zzbsVar;
        zzbsVar = this.zza.zzb;
        return zzbsVar.zzF();
    }
}
