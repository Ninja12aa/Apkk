package com.google.firebase.analytics;

import com.google.android.gms.internal.measurement.C0959t3;
import com.google.android.gms.internal.measurement.F3;
import com.google.android.gms.internal.measurement.T2;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class zzc implements Callable {
    final /* synthetic */ FirebaseAnalytics zza;

    public zzc(FirebaseAnalytics firebaseAnalytics) {
        Objects.requireNonNull(firebaseAnalytics);
        this.zza = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        F3 zza = this.zza.zza();
        zza.getClass();
        T2 t22 = new T2();
        zza.c(new C0959t3(zza, t22, 6, false));
        return (Long) T2.J(t22.f(120000L), Long.class);
    }
}
