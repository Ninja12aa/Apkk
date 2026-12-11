package com.google.firebase.analytics;

import com.google.android.gms.internal.measurement.C0959t3;
import com.google.android.gms.internal.measurement.F3;
import com.google.android.gms.internal.measurement.T2;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class zzb implements Callable {
    final /* synthetic */ FirebaseAnalytics zza;

    public zzb(FirebaseAnalytics firebaseAnalytics) {
        Objects.requireNonNull(firebaseAnalytics);
        this.zza = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        F3 zza = this.zza.zza();
        zza.getClass();
        T2 t22 = new T2();
        zza.c(new C0959t3(zza, t22, 5, false));
        return t22.e(120000L);
    }
}
