package com.google.android.gms.internal.p002firebaseauthapi;

import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
final class zzr {
    private static final zzs zza = new zzu();

    public static zzl zza(String str) {
        zzw.zza(str);
        return zza.zza(str);
    }

    public static String zzb(String str) {
        if (zzd(str)) {
            return null;
        }
        return str;
    }

    public static String zzc(String str) {
        return str == null ? StringUtils.EMPTY : str;
    }

    public static boolean zzd(String str) {
        return str == null || str.isEmpty();
    }

    public static String zza(String str, Object... objArr) {
        return zzae.zza(str, objArr);
    }

    public static String zza(Object obj) {
        return String.valueOf(obj);
    }
}
