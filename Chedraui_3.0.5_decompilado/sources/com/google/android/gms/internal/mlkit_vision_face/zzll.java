package com.google.android.gms.internal.mlkit_vision_face;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
public final class zzll {
    private static zzlk zza;

    public static synchronized zzla zza(zzkt zzktVar) {
        zzla zzlaVar;
        synchronized (zzll.class) {
            if (zza == null) {
                zza = new zzlk(null);
            }
            zzlaVar = zza.get(zzktVar);
        }
        return zzlaVar;
    }

    public static synchronized zzla zzb(String str) {
        zzla zza2;
        synchronized (zzll.class) {
            zza2 = zza(zzkt.zzd(str).zzd());
        }
        return zza2;
    }
}
