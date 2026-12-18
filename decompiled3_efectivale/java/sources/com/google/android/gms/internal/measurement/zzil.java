package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class zzil {
    public static zzih zza(zzih zzihVar) {
        if (!(zzihVar instanceof zzij)) {
            if (zzihVar instanceof zzii) {
                return zzihVar;
            }
            if (zzihVar instanceof Serializable) {
                return new zzii(zzihVar);
            }
            return new zzij(zzihVar);
        }
        return zzihVar;
    }

    public static zzih zzb(Object obj) {
        return new zzik(obj);
    }
}
