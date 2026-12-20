package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzdv extends zzhr<zzdv, zzdu> implements zzix {
    private static final zzdv zzk;
    private int zza;
    private long zze;
    private String zzf = "";
    private String zzg = "";
    private long zzh;
    private float zzi;
    private double zzj;

    static {
        zzdv zzdvVar = new zzdv();
        zzk = zzdvVar;
        zzhr.zzby(zzdv.class, zzdvVar);
    }

    private zzdv() {
    }

    public static zzdu zzj() {
        return zzk.zzbt();
    }

    static /* synthetic */ void zzm(zzdv zzdvVar, long j10) {
        zzdvVar.zza |= 1;
        zzdvVar.zze = j10;
    }

    static /* synthetic */ void zzn(zzdv zzdvVar, String str) {
        str.getClass();
        zzdvVar.zza |= 2;
        zzdvVar.zzf = str;
    }

    static /* synthetic */ void zzo(zzdv zzdvVar, String str) {
        str.getClass();
        zzdvVar.zza |= 4;
        zzdvVar.zzg = str;
    }

    static /* synthetic */ void zzp(zzdv zzdvVar) {
        zzdvVar.zza &= -5;
        zzdvVar.zzg = zzk.zzg;
    }

    static /* synthetic */ void zzq(zzdv zzdvVar, long j10) {
        zzdvVar.zza |= 8;
        zzdvVar.zzh = j10;
    }

    static /* synthetic */ void zzr(zzdv zzdvVar) {
        zzdvVar.zza &= -9;
        zzdvVar.zzh = 0L;
    }

    static /* synthetic */ void zzs(zzdv zzdvVar, double d10) {
        zzdvVar.zza |= 32;
        zzdvVar.zzj = d10;
    }

    static /* synthetic */ void zzt(zzdv zzdvVar) {
        zzdvVar.zza &= -33;
        zzdvVar.zzj = 0.0d;
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final long zzb() {
        return this.zze;
    }

    public final String zzc() {
        return this.zzf;
    }

    public final boolean zzd() {
        return (this.zza & 4) != 0;
    }

    public final String zze() {
        return this.zzg;
    }

    public final boolean zzf() {
        return (this.zza & 8) != 0;
    }

    public final long zzg() {
        return this.zzh;
    }

    public final boolean zzh() {
        return (this.zza & 32) != 0;
    }

    public final double zzi() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zza", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzdv();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzdu(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzk;
    }
}
