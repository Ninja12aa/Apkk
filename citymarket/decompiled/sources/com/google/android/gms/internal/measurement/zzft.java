package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class zzft {
    public static <T> zzfp<T> zza(zzfp<T> zzfpVar) {
        return ((zzfpVar instanceof zzfr) || (zzfpVar instanceof zzfq)) ? zzfpVar : zzfpVar instanceof Serializable ? new zzfq(zzfpVar) : new zzfr(zzfpVar);
    }

    public static <T> zzfp<T> zzb(T t10) {
        return new zzfs(t10);
    }
}
