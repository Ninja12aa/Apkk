package com.google.android.gms.internal.mlkit_common;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzjy {
    private static zzjy zza;

    private zzjy() {
    }

    public static synchronized zzjy zza() {
        zzjy zzjyVar;
        synchronized (zzjy.class) {
            if (zza == null) {
                zza = new zzjy();
            }
            zzjyVar = zza;
        }
        return zzjyVar;
    }
}
