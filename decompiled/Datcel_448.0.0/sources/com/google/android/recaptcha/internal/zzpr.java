package com.google.android.recaptcha.internal;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
abstract class zzpr {
    final Unsafe zza;

    public zzpr(Unsafe unsafe) {
        this.zza = unsafe;
    }

    public abstract double zza(Object obj, long j9);

    public abstract float zzb(Object obj, long j9);

    public abstract void zzc(Object obj, long j9, boolean z8);

    public abstract void zzd(Object obj, long j9, byte b9);

    public abstract void zze(Object obj, long j9, double d4);

    public abstract void zzf(Object obj, long j9, float f9);

    public abstract boolean zzg(Object obj, long j9);
}
