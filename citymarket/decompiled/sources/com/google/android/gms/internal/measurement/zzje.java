package com.google.android.gms.internal.measurement;

import com.google.firebase.messaging.Constants;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
final class zzje {
    private static final zzje zza = new zzje();
    private final ConcurrentMap<Class<?>, zzjh<?>> zzc = new ConcurrentHashMap();
    private final zzji zzb = new zzio();

    private zzje() {
    }

    public static zzje zza() {
        return zza;
    }

    public final <T> zzjh<T> zzb(Class<T> cls) {
        zzhz.zzb(cls, Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
        zzjh<T> zzjhVar = (zzjh) this.zzc.get(cls);
        if (zzjhVar == null) {
            zzjhVar = this.zzb.zza(cls);
            zzhz.zzb(cls, Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
            zzhz.zzb(zzjhVar, "schema");
            zzjh<T> zzjhVar2 = (zzjh) this.zzc.putIfAbsent(cls, zzjhVar);
            if (zzjhVar2 != null) {
                return zzjhVar2;
            }
        }
        return zzjhVar;
    }
}
