package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public final class zzlq {
    private static zzlq zza;

    private zzlq() {
    }

    public static synchronized zzlq zza() {
        zzlq zzlqVar;
        synchronized (zzlq.class) {
            try {
                if (zza == null) {
                    zza = new zzlq();
                }
                zzlqVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzlqVar;
    }
}
