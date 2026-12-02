package com.google.android.gms.internal.mlkit_vision_common;

/* compiled from: com.google.mlkit:vision-common@@17.0.0 */
/* loaded from: classes2.dex */
public final class zzkg {
    private static zzkg zza;

    private zzkg() {
    }

    public static synchronized zzkg zza() {
        zzkg zzkgVar;
        synchronized (zzkg.class) {
            if (zza == null) {
                zza = new zzkg();
            }
            zzkgVar = zza;
        }
        return zzkgVar;
    }

    public static final boolean zzb() {
        return zzkf.zza("mlkit-dev-profiling");
    }
}
