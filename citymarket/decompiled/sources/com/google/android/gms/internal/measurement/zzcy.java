package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzcy extends zzhr<zzcy, zzcx> implements zzix {
    private static final zzcy zzi;
    private int zza;
    private int zze;
    private zzdr zzf;
    private zzdr zzg;
    private boolean zzh;

    static {
        zzcy zzcyVar = new zzcy();
        zzi = zzcyVar;
        zzhr.zzby(zzcy.class, zzcyVar);
    }

    private zzcy() {
    }

    public static zzcx zzh() {
        return zzi.zzbt();
    }

    static /* synthetic */ void zzj(zzcy zzcyVar, int i10) {
        zzcyVar.zza |= 1;
        zzcyVar.zze = i10;
    }

    static /* synthetic */ void zzk(zzcy zzcyVar, zzdr zzdrVar) {
        zzdrVar.getClass();
        zzcyVar.zzf = zzdrVar;
        zzcyVar.zza |= 2;
    }

    static /* synthetic */ void zzm(zzcy zzcyVar, zzdr zzdrVar) {
        zzcyVar.zzg = zzdrVar;
        zzcyVar.zza |= 4;
    }

    static /* synthetic */ void zzn(zzcy zzcyVar, boolean z10) {
        zzcyVar.zza |= 8;
        zzcyVar.zzh = z10;
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final int zzb() {
        return this.zze;
    }

    public final zzdr zzc() {
        zzdr zzdrVar = this.zzf;
        return zzdrVar == null ? zzdr.zzm() : zzdrVar;
    }

    public final boolean zzd() {
        return (this.zza & 4) != 0;
    }

    public final zzdr zze() {
        zzdr zzdrVar = this.zzg;
        return zzdrVar == null ? zzdr.zzm() : zzdrVar;
    }

    public final boolean zzf() {
        return (this.zza & 8) != 0;
    }

    public final boolean zzg() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zza", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzcy();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzcx(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzi;
    }
}
