package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzhd {
    static final zzhd zza = new zzhd(true);
    private static volatile boolean zzb = false;
    private static volatile zzhd zzc;
    private static volatile zzhd zzd;
    private final Map<zzhc, zzhp<?, ?>> zze;

    zzhd() {
        this.zze = new HashMap();
    }

    public static zzhd zza() {
        zzhd zzhdVar = zzc;
        if (zzhdVar == null) {
            synchronized (zzhd.class) {
                try {
                    zzhdVar = zzc;
                    if (zzhdVar == null) {
                        zzhdVar = zza;
                        zzc = zzhdVar;
                    }
                } finally {
                }
            }
        }
        return zzhdVar;
    }

    public static zzhd zzb() {
        zzhd zzhdVar = zzd;
        if (zzhdVar != null) {
            return zzhdVar;
        }
        synchronized (zzhd.class) {
            try {
                zzhd zzhdVar2 = zzd;
                if (zzhdVar2 != null) {
                    return zzhdVar2;
                }
                zzhd zzb2 = zzhl.zzb(zzhd.class);
                zzd = zzb2;
                return zzb2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <ContainingType extends zziw> zzhp<ContainingType, ?> zzc(ContainingType containingtype, int i10) {
        return (zzhp) this.zze.get(new zzhc(containingtype, i10));
    }

    zzhd(boolean z10) {
        this.zze = Collections.emptyMap();
    }
}
