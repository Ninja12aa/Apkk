package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public final class zzjq {
    private static zzjq zza;

    private zzjq() {
    }

    public static synchronized zzjq zza() {
        zzjq zzjqVar;
        synchronized (zzjq.class) {
            try {
                if (zza == null) {
                    zza = new zzjq();
                }
                zzjqVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzjqVar;
    }
}
