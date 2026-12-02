package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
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
