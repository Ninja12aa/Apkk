package com.google.android.gms.internal.mlkit_vision_common;

/* compiled from: com.google.mlkit:vision-common@@16.5.0 */
/* loaded from: classes.dex */
public final class zzig {
    private static zzif zza;

    public static synchronized zzhx zza(zzhr zzhrVar) {
        zzhx zzhxVar;
        synchronized (zzig.class) {
            if (zza == null) {
                zza = new zzif(null);
            }
            zzhxVar = zza.get(zzhrVar);
        }
        return zzhxVar;
    }

    public static synchronized zzhx zzb(String str) {
        zzhx zza2;
        synchronized (zzig.class) {
            zza2 = zza(zzhr.zzd("vision-common").zzd());
        }
        return zza2;
    }
}
