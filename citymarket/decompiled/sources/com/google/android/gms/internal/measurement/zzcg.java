package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzcg extends zzhr<zzcg, zzcf> implements zzix {
    private static final zzcg zzk;
    private int zza;
    private int zze;
    private String zzf = "";
    private zzbz zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        zzcg zzcgVar = new zzcg();
        zzk = zzcgVar;
        zzhr.zzby(zzcg.class, zzcgVar);
    }

    private zzcg() {
    }

    public static zzcf zzi() {
        return zzk.zzbt();
    }

    static /* synthetic */ void zzk(zzcg zzcgVar, String str) {
        zzcgVar.zza |= 2;
        zzcgVar.zzf = str;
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

    public final zzbz zzd() {
        zzbz zzbzVar = this.zzg;
        return zzbzVar == null ? zzbz.zzi() : zzbzVar;
    }

    public final boolean zze() {
        return this.zzh;
    }

    public final boolean zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return (this.zza & 32) != 0;
    }

    public final boolean zzh() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zza", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzcg();
        }
        zzbt zzbtVar = null;
        if (i11 == 4) {
            return new zzcf(zzbtVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzk;
    }
}
