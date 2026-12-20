package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzbz extends zzhr<zzbz, zzby> implements zzix {
    private static final zzbz zzi;
    private int zza;
    private zzcl zze;
    private zzce zzf;
    private boolean zzg;
    private String zzh = "";

    static {
        zzbz zzbzVar = new zzbz();
        zzi = zzbzVar;
        zzhr.zzby(zzbz.class, zzbzVar);
    }

    private zzbz() {
    }

    public static zzbz zzi() {
        return zzi;
    }

    static /* synthetic */ void zzk(zzbz zzbzVar, String str) {
        zzbzVar.zza |= 8;
        zzbzVar.zzh = str;
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final zzcl zzb() {
        zzcl zzclVar = this.zze;
        return zzclVar == null ? zzcl.zzi() : zzclVar;
    }

    public final boolean zzc() {
        return (this.zza & 2) != 0;
    }

    public final zzce zzd() {
        zzce zzceVar = this.zzf;
        return zzceVar == null ? zzce.zzk() : zzceVar;
    }

    public final boolean zze() {
        return (this.zza & 4) != 0;
    }

    public final boolean zzf() {
        return this.zzg;
    }

    public final boolean zzg() {
        return (this.zza & 8) != 0;
    }

    public final String zzh() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zza", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzbz();
        }
        zzbt zzbtVar = null;
        if (i11 == 4) {
            return new zzby(zzbtVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzi;
    }
}
