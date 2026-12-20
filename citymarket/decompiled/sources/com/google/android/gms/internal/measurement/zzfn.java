package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class zzfn<T> implements Serializable {
    zzfn() {
    }

    public static <T> zzfn<T> zzc() {
        return zzfl.zza;
    }

    public static <T> zzfn<T> zzd(T t10) {
        return new zzfo(t10);
    }

    public abstract boolean zza();

    public abstract T zzb();
}
