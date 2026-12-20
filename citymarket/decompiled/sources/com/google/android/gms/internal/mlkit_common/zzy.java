package com.google.android.gms.internal.mlkit_common;

import java.util.logging.Logger;

/* loaded from: classes.dex */
final class zzy {
    private static final Logger zza = Logger.getLogger(zzy.class.getName());
    private static final zzx zzb = new zzx(null);

    private zzy() {
    }

    static boolean zza(String str) {
        return str == null || str.isEmpty();
    }

    static String zzb(String str) {
        return str == null ? "" : str;
    }
}
