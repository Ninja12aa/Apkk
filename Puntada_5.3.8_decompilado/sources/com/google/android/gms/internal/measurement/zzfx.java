package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public abstract class zzfx {
    private static zzga zza;

    public static synchronized zzga zza() {
        zzga zzgaVar;
        synchronized (zzfx.class) {
            try {
                if (zza == null) {
                    zza(new zzfz());
                }
                zzgaVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgaVar;
    }

    private static synchronized void zza(zzga zzgaVar) {
        synchronized (zzfx.class) {
            if (zza != null) {
                throw new IllegalStateException("init() already called");
            }
            zza = zzgaVar;
        }
    }
}
