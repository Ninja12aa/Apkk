package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
public final class zzia {
    private static zzia zza;

    private zzia() {
    }

    public static synchronized zzia zza() {
        zzia zziaVar;
        synchronized (zzia.class) {
            try {
                if (zza == null) {
                    zza = new zzia();
                }
                zziaVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zziaVar;
    }
}
