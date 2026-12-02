package com.google.android.gms.internal.measurement;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzlt {
    private static final zzlt zza = new zzlt();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzlx zzb = new zzld();

    private zzlt() {
    }

    public static zzlt zza() {
        return zza;
    }

    public final zzlw zzb(Class cls) {
        zzkm.zzf(cls, "messageType");
        zzlw zzlwVar = (zzlw) this.zzc.get(cls);
        if (zzlwVar == null) {
            zzlw zza2 = this.zzb.zza(cls);
            zzkm.zzf(cls, "messageType");
            zzkm.zzf(zza2, "schema");
            zzlw zzlwVar2 = (zzlw) this.zzc.putIfAbsent(cls, zza2);
            if (zzlwVar2 == null) {
                return zza2;
            }
            return zzlwVar2;
        }
        return zzlwVar;
    }
}
