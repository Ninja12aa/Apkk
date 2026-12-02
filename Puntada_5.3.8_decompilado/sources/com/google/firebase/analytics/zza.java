package com.google.firebase.analytics;

import com.google.android.gms.internal.measurement.zzdq;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
final class zza implements Callable {
    private final /* synthetic */ FirebaseAnalytics zza;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        zzdq zzdqVar;
        zzdqVar = this.zza.zzb;
        return zzdqVar.zze();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zza(FirebaseAnalytics firebaseAnalytics) {
        this.zza = firebaseAnalytics;
    }
}
