package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.lang.Thread;

/* loaded from: classes2.dex */
final class zzfj implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ zzfm zza;
    private final String zzb;

    public zzfj(zzfm zzfmVar, String str) {
        this.zza = zzfmVar;
        Preconditions.checkNotNull(str);
        this.zzb = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.zza.zzs.zzau().zzb().zzb(this.zzb, th);
    }
}
