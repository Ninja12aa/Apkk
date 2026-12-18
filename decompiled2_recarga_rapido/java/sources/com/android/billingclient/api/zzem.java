package com.android.billingclient.api;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public final class zzem {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized double zza(final Context context) {
        double doubleValue;
        synchronized (zzem.class) {
            doubleValue = ((Double) zze(new zzel(context) { // from class: com.android.billingclient.api.zzek
                @Override // com.android.billingclient.api.zzel
                public final Object zza() {
                    return Double.valueOf(2.0d);
                }
            }, Double.valueOf(2.0d))).doubleValue();
        }
        return doubleValue;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized long zzb(final Context context) {
        long longValue;
        synchronized (zzem.class) {
            longValue = ((Long) zze(new zzel(context) { // from class: com.android.billingclient.api.zzej
                @Override // com.android.billingclient.api.zzel
                public final Object zza() {
                    return 3L;
                }
            }, 3L)).longValue();
        }
        return longValue;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized long zzc(final Context context) {
        long longValue;
        synchronized (zzem.class) {
            longValue = ((Long) zze(new zzel(context) { // from class: com.android.billingclient.api.zzeh
                @Override // com.android.billingclient.api.zzel
                public final Object zza() {
                    return 100L;
                }
            }, 100L)).longValue();
        }
        return longValue;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized long zzd(final Context context) {
        long longValue;
        synchronized (zzem.class) {
            longValue = ((Long) zze(new zzel(context) { // from class: com.android.billingclient.api.zzei
                @Override // com.android.billingclient.api.zzel
                public final Object zza() {
                    return 60000L;
                }
            }, 60000L)).longValue();
        }
        return longValue;
    }

    private static Object zze(zzel zzelVar, Object obj) {
        try {
            return zzelVar.zza();
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.zzo("RuntimeFlags", "Fail to get the runtime flags: ".concat(e.toString()));
            return obj;
        }
    }
}
