package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzdp extends zzhr<zzdp, zzdl> implements zzix {
    private static final zzdp zzg;
    private int zza;
    private int zze = 1;
    private zzhy<zzde> zzf = zzhr.zzbE();

    static {
        zzdp zzdpVar = new zzdp();
        zzg = zzdpVar;
        zzhr.zzby(zzdp.class, zzdpVar);
    }

    private zzdp() {
    }

    public static zzdl zza() {
        return zzg.zzbt();
    }

    static /* synthetic */ void zzc(zzdp zzdpVar, zzde zzdeVar) {
        zzdeVar.getClass();
        zzhy<zzde> zzhyVar = zzdpVar.zzf;
        if (!zzhyVar.zza()) {
            zzdpVar.zzf = zzhr.zzbF(zzhyVar);
        }
        zzdpVar.zzf.add(zzdeVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zza", "zze", zzdo.zzb(), "zzf", zzde.class});
        }
        if (i11 == 3) {
            return new zzdp();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzdl(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzg;
    }
}
