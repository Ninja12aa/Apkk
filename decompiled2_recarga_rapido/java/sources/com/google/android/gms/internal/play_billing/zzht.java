package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzht {
    private static final zzht zza = new zzht();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzhd zzb = new zzhd();

    private zzht() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzht zza() {
        return zza;
    }

    private <T> zzhw<T> zzc(Class<T> cls) {
        ConcurrentMap concurrentMap = this.zzc;
        zzhw<T> zza2 = this.zzb.zza(cls);
        zzhw<T> zzhwVar = (zzhw) concurrentMap.putIfAbsent(cls, zza2);
        return zzhwVar != null ? zzhwVar : zza2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzhw zzb(Class cls) {
        Object obj = this.zzc.get(cls);
        if (obj == null) {
            return zzc(cls);
        }
        return (zzhw) obj;
    }
}
