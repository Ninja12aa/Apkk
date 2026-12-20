package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class zzdt extends zzhr<zzdt, zzds> implements zzix {
    private static final zzdt zzg;
    private int zza;
    private int zze;
    private zzhx zzf = zzhr.zzbC();

    static {
        zzdt zzdtVar = new zzdt();
        zzg = zzdtVar;
        zzhr.zzby(zzdt.class, zzdtVar);
    }

    private zzdt() {
    }

    public static zzds zzf() {
        return zzg.zzbt();
    }

    static /* synthetic */ void zzh(zzdt zzdtVar, int i10) {
        zzdtVar.zza |= 1;
        zzdtVar.zze = i10;
    }

    static /* synthetic */ void zzi(zzdt zzdtVar, Iterable iterable) {
        zzhx zzhxVar = zzdtVar.zzf;
        if (!zzhxVar.zza()) {
            zzdtVar.zzf = zzhr.zzbD(zzhxVar);
        }
        zzgc.zzbs(iterable, zzdtVar.zzf);
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final int zzb() {
        return this.zze;
    }

    public final List<Long> zzc() {
        return this.zzf;
    }

    public final int zzd() {
        return this.zzf.size();
    }

    public final long zze(int i10) {
        return this.zzf.zzc(i10);
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zza", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzdt();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzds(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzg;
    }
}
