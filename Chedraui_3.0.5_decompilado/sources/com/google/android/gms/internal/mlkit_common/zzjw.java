package com.google.android.gms.internal.mlkit_common;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzjw {
    private static zzjv zza;

    public static synchronized zzjl zza(zzje zzjeVar) {
        zzjl zzjlVar;
        synchronized (zzjw.class) {
            if (zza == null) {
                zza = new zzjv(null);
            }
            zzjlVar = zza.get(zzjeVar);
        }
        return zzjlVar;
    }

    public static synchronized zzjl zzb(String str) {
        zzjl zza2;
        synchronized (zzjw.class) {
            zza2 = zza(zzje.zzd("common").zzd());
        }
        return zza2;
    }
}
