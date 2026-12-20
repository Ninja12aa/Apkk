package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class zzbx extends zzhr<zzbx, zzbw> implements zzix {
    private static final zzbx zzm;
    private int zza;
    private int zze;
    private String zzf = "";
    private zzhy<zzbz> zzg = zzhr.zzbE();
    private boolean zzh;
    private zzce zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        zzbx zzbxVar = new zzbx();
        zzm = zzbxVar;
        zzhr.zzby(zzbx.class, zzbxVar);
    }

    private zzbx() {
    }

    public static zzbw zzn() {
        return zzm.zzbt();
    }

    static /* synthetic */ void zzp(zzbx zzbxVar, String str) {
        zzbxVar.zza |= 2;
        zzbxVar.zzf = str;
    }

    static /* synthetic */ void zzq(zzbx zzbxVar, int i10, zzbz zzbzVar) {
        zzbzVar.getClass();
        zzhy<zzbz> zzhyVar = zzbxVar.zzg;
        if (!zzhyVar.zza()) {
            zzbxVar.zzg = zzhr.zzbF(zzhyVar);
        }
        zzbxVar.zzg.set(i10, zzbzVar);
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final int zzb() {
        return this.zze;
    }

    public final String zzc() {
        return this.zzf;
    }

    public final List<zzbz> zzd() {
        return this.zzg;
    }

    public final int zze() {
        return this.zzg.size();
    }

    public final zzbz zzf(int i10) {
        return this.zzg.get(i10);
    }

    public final boolean zzg() {
        return (this.zza & 8) != 0;
    }

    public final zzce zzh() {
        zzce zzceVar = this.zzi;
        return zzceVar == null ? zzce.zzk() : zzceVar;
    }

    public final boolean zzi() {
        return this.zzj;
    }

    public final boolean zzj() {
        return this.zzk;
    }

    public final boolean zzk() {
        return (this.zza & 64) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zza", "zze", "zzf", "zzg", zzbz.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new zzbx();
        }
        zzbt zzbtVar = null;
        if (i11 == 4) {
            return new zzbw(zzbtVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzm;
    }

    public final boolean zzm() {
        return this.zzl;
    }
}
