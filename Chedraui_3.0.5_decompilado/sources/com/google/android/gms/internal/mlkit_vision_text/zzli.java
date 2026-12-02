package com.google.android.gms.internal.mlkit_vision_text;

/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition@@16.3.0 */
/* loaded from: classes2.dex */
public final class zzli {
    private static zzli zza;

    private zzli() {
    }

    public static synchronized zzli zza() {
        zzli zzliVar;
        synchronized (zzli.class) {
            if (zza == null) {
                zza = new zzli();
            }
            zzliVar = zza;
        }
        return zzliVar;
    }
}
