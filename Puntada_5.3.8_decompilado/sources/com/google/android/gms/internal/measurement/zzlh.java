package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlh {
    private static final zzlh zza = new zzlh();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzlk zzb = new zzkh();

    public static zzlh zza() {
        return zza;
    }

    public final zzll zza(Class cls) {
        zzjm.zza(cls, "messageType");
        zzll zzllVar = (zzll) this.zzc.get(cls);
        if (zzllVar != null) {
            return zzllVar;
        }
        zzll zza2 = this.zzb.zza(cls);
        zzjm.zza(cls, "messageType");
        zzjm.zza(zza2, "schema");
        zzll zzllVar2 = (zzll) this.zzc.putIfAbsent(cls, zza2);
        return zzllVar2 != null ? zzllVar2 : zza2;
    }

    public final zzll zza(Object obj) {
        return zza((Class) obj.getClass());
    }

    private zzlh() {
    }
}
