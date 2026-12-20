package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.firebase.messaging.Constants;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
final class zzpz {
    private static final zzpz zza = new zzpz();
    private final ConcurrentMap<Class<?>, zzqc<?>> zzc = new ConcurrentHashMap();
    private final zzqd zzb = new zzpj();

    private zzpz() {
    }

    public static zzpz zza() {
        return zza;
    }

    public final <T> zzqc<T> zzb(Class<T> cls) {
        zzou.zzb(cls, Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
        zzqc<T> zzqcVar = (zzqc) this.zzc.get(cls);
        if (zzqcVar == null) {
            zzqcVar = this.zzb.zza(cls);
            zzou.zzb(cls, Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
            zzou.zzb(zzqcVar, "schema");
            zzqc<T> zzqcVar2 = (zzqc) this.zzc.putIfAbsent(cls, zzqcVar);
            if (zzqcVar2 != null) {
                return zzqcVar2;
            }
        }
        return zzqcVar;
    }
}
