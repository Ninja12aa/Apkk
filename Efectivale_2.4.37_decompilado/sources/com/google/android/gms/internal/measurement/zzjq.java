package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzjq {
    static final zzjq zza = new zzjq(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzjq zzd;
    private final Map zze;

    zzjq() {
        this.zze = new HashMap();
    }

    public static zzjq zza() {
        zzjq zzjqVar = zzd;
        if (zzjqVar != null) {
            return zzjqVar;
        }
        synchronized (zzjq.class) {
            try {
                zzjq zzjqVar2 = zzd;
                if (zzjqVar2 != null) {
                    return zzjqVar2;
                }
                zzjq zzb2 = zzjy.zzb(zzjq.class);
                zzd = zzb2;
                return zzb2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzkc zzb(zzll zzllVar, int i6) {
        return (zzkc) this.zze.get(new zzjp(zzllVar, i6));
    }

    zzjq(boolean z6) {
        this.zze = Collections.EMPTY_MAP;
    }
}
