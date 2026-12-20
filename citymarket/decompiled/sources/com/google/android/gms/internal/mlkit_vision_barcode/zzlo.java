package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public final class zzlo {
    private static zzln zza;
    private static final zzcc<String> zzb = zzcc.zzf("common", "vision-common", "play-services-mlkit-barcode-scanning", "barcode-scanning", "play-services-mlkit-face-detection", "face-detection", "play-services-mlkit-image-labeling", "play-services-mlkit-text-recognition");

    public static synchronized zzld zza(String str) {
        zzld zzb2;
        synchronized (zzlo.class) {
            zzku zzf = zzkv.zzf(str);
            zzf.zzb(zzb.contains(str));
            zzb2 = zzb(zzf.zzf());
        }
        return zzb2;
    }

    public static synchronized zzld zzb(zzkv zzkvVar) {
        zzld zzldVar;
        synchronized (zzlo.class) {
            try {
                if (zza == null) {
                    zza = new zzln(null);
                }
                zzldVar = zza.get(zzkvVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzldVar;
    }
}
