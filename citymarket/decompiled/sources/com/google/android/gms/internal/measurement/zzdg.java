package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class zzdg extends zzhr<zzdg, zzdf> implements zzix {
    private static final zzdg zzk;
    private int zza;
    private long zzg;
    private float zzh;
    private double zzi;
    private String zze = "";
    private String zzf = "";
    private zzhy<zzdg> zzj = zzhr.zzbE();

    static {
        zzdg zzdgVar = new zzdg();
        zzk = zzdgVar;
        zzhr.zzby(zzdg.class, zzdgVar);
    }

    private zzdg() {
    }

    public static zzdf zzn() {
        return zzk.zzbt();
    }

    static /* synthetic */ void zzp(zzdg zzdgVar, String str) {
        str.getClass();
        zzdgVar.zza |= 1;
        zzdgVar.zze = str;
    }

    static /* synthetic */ void zzq(zzdg zzdgVar, String str) {
        str.getClass();
        zzdgVar.zza |= 2;
        zzdgVar.zzf = str;
    }

    static /* synthetic */ void zzr(zzdg zzdgVar) {
        zzdgVar.zza &= -3;
        zzdgVar.zzf = zzk.zzf;
    }

    static /* synthetic */ void zzs(zzdg zzdgVar, long j10) {
        zzdgVar.zza |= 4;
        zzdgVar.zzg = j10;
    }

    static /* synthetic */ void zzt(zzdg zzdgVar) {
        zzdgVar.zza &= -5;
        zzdgVar.zzg = 0L;
    }

    static /* synthetic */ void zzu(zzdg zzdgVar, double d10) {
        zzdgVar.zza |= 16;
        zzdgVar.zzi = d10;
    }

    static /* synthetic */ void zzv(zzdg zzdgVar) {
        zzdgVar.zza &= -17;
        zzdgVar.zzi = 0.0d;
    }

    static /* synthetic */ void zzw(zzdg zzdgVar, zzdg zzdgVar2) {
        zzdgVar2.getClass();
        zzdgVar.zzz();
        zzdgVar.zzj.add(zzdgVar2);
    }

    static /* synthetic */ void zzx(zzdg zzdgVar, Iterable iterable) {
        zzdgVar.zzz();
        zzgc.zzbs(iterable, zzdgVar.zzj);
    }

    private final void zzz() {
        zzhy<zzdg> zzhyVar = this.zzj;
        if (zzhyVar.zza()) {
            return;
        }
        this.zzj = zzhr.zzbF(zzhyVar);
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final String zzb() {
        return this.zze;
    }

    public final boolean zzc() {
        return (this.zza & 2) != 0;
    }

    public final String zzd() {
        return this.zzf;
    }

    public final boolean zze() {
        return (this.zza & 4) != 0;
    }

    public final long zzf() {
        return this.zzg;
    }

    public final boolean zzg() {
        return (this.zza & 8) != 0;
    }

    public final float zzh() {
        return this.zzh;
    }

    public final boolean zzi() {
        return (this.zza & 16) != 0;
    }

    public final double zzj() {
        return this.zzi;
    }

    public final List<zzdg> zzk() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zza", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzdg.class});
        }
        if (i11 == 3) {
            return new zzdg();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzdf(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzk;
    }

    public final int zzm() {
        return this.zzj.size();
    }
}
