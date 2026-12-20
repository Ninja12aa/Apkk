package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class zzbv extends zzhr<zzbv, zzbu> implements zzix {
    private static final zzbv zzj;
    private int zza;
    private int zze;
    private zzhy<zzcg> zzf = zzhr.zzbE();
    private zzhy<zzbx> zzg = zzhr.zzbE();
    private boolean zzh;
    private boolean zzi;

    static {
        zzbv zzbvVar = new zzbv();
        zzj = zzbvVar;
        zzhr.zzby(zzbv.class, zzbvVar);
    }

    private zzbv() {
    }

    static /* synthetic */ void zzj(zzbv zzbvVar, int i10, zzcg zzcgVar) {
        zzcgVar.getClass();
        zzhy<zzcg> zzhyVar = zzbvVar.zzf;
        if (!zzhyVar.zza()) {
            zzbvVar.zzf = zzhr.zzbF(zzhyVar);
        }
        zzbvVar.zzf.set(i10, zzcgVar);
    }

    static /* synthetic */ void zzk(zzbv zzbvVar, int i10, zzbx zzbxVar) {
        zzbxVar.getClass();
        zzhy<zzbx> zzhyVar = zzbvVar.zzg;
        if (!zzhyVar.zza()) {
            zzbvVar.zzg = zzhr.zzbF(zzhyVar);
        }
        zzbvVar.zzg.set(i10, zzbxVar);
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final int zzb() {
        return this.zze;
    }

    public final List<zzcg> zzc() {
        return this.zzf;
    }

    public final int zzd() {
        return this.zzf.size();
    }

    public final zzcg zze(int i10) {
        return this.zzf.get(i10);
    }

    public final List<zzbx> zzf() {
        return this.zzg;
    }

    public final int zzg() {
        return this.zzg.size();
    }

    public final zzbx zzh(int i10) {
        return this.zzg.get(i10);
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zza", "zze", "zzf", zzcg.class, "zzg", zzbx.class, "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzbv();
        }
        zzbt zzbtVar = null;
        if (i11 == 4) {
            return new zzbu(zzbtVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzj;
    }
}
