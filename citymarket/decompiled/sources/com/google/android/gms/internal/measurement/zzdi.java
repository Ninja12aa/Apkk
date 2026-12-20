package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class zzdi extends zzhr<zzdi, zzdh> implements zzix {
    private static final zzdi zze;
    private zzhy<zzdk> zza = zzhr.zzbE();

    static {
        zzdi zzdiVar = new zzdi();
        zze = zzdiVar;
        zzhr.zzby(zzdi.class, zzdiVar);
    }

    private zzdi() {
    }

    public static zzdh zzc() {
        return zze.zzbt();
    }

    static /* synthetic */ void zze(zzdi zzdiVar, zzdk zzdkVar) {
        zzdkVar.getClass();
        zzhy<zzdk> zzhyVar = zzdiVar.zza;
        if (!zzhyVar.zza()) {
            zzdiVar.zza = zzhr.zzbF(zzhyVar);
        }
        zzdiVar.zza.add(zzdkVar);
    }

    public final List<zzdk> zza() {
        return this.zza;
    }

    public final zzdk zzb(int i10) {
        return this.zza.get(0);
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", zzdk.class});
        }
        if (i11 == 3) {
            return new zzdi();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzdh(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zze;
    }
}
