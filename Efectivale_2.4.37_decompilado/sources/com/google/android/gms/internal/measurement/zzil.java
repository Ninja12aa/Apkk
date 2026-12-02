package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
