package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class zzdr extends zzhr<zzdr, zzdq> implements zzix {
    private static final zzdr zzh;
    private zzhx zza = zzhr.zzbC();
    private zzhx zze = zzhr.zzbC();
    private zzhy<zzda> zzf = zzhr.zzbE();
    private zzhy<zzdt> zzg = zzhr.zzbE();

    static {
        zzdr zzdrVar = new zzdr();
        zzh = zzdrVar;
        zzhr.zzby(zzdr.class, zzdrVar);
    }

    private zzdr() {
    }

    public static zzdq zzk() {
        return zzh.zzbt();
    }

    public static zzdr zzm() {
        return zzh;
    }

    static /* synthetic */ void zzo(zzdr zzdrVar, Iterable iterable) {
        zzhx zzhxVar = zzdrVar.zza;
        if (!zzhxVar.zza()) {
            zzdrVar.zza = zzhr.zzbD(zzhxVar);
        }
        zzgc.zzbs(iterable, zzdrVar.zza);
    }

    static /* synthetic */ void zzq(zzdr zzdrVar, Iterable iterable) {
        zzhx zzhxVar = zzdrVar.zze;
        if (!zzhxVar.zza()) {
            zzdrVar.zze = zzhr.zzbD(zzhxVar);
        }
        zzgc.zzbs(iterable, zzdrVar.zze);
    }

    static /* synthetic */ void zzs(zzdr zzdrVar, Iterable iterable) {
        zzdrVar.zzw();
        zzgc.zzbs(iterable, zzdrVar.zzf);
    }

    static /* synthetic */ void zzt(zzdr zzdrVar, int i10) {
        zzdrVar.zzw();
        zzdrVar.zzf.remove(i10);
    }

    static /* synthetic */ void zzu(zzdr zzdrVar, Iterable iterable) {
        zzdrVar.zzx();
        zzgc.zzbs(iterable, zzdrVar.zzg);
    }

    static /* synthetic */ void zzv(zzdr zzdrVar, int i10) {
        zzdrVar.zzx();
        zzdrVar.zzg.remove(i10);
    }

    private final void zzw() {
        zzhy<zzda> zzhyVar = this.zzf;
        if (zzhyVar.zza()) {
            return;
        }
        this.zzf = zzhr.zzbF(zzhyVar);
    }

    private final void zzx() {
        zzhy<zzdt> zzhyVar = this.zzg;
        if (zzhyVar.zza()) {
            return;
        }
        this.zzg = zzhr.zzbF(zzhyVar);
    }

    public final List<Long> zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zza.size();
    }

    public final List<Long> zzc() {
        return this.zze;
    }

    public final int zzd() {
        return this.zze.size();
    }

    public final List<zzda> zze() {
        return this.zzf;
    }

    public final int zzf() {
        return this.zzf.size();
    }

    public final zzda zzg(int i10) {
        return this.zzf.get(i10);
    }

    public final List<zzdt> zzh() {
        return this.zzg;
    }

    public final int zzi() {
        return this.zzg.size();
    }

    public final zzdt zzj(int i10) {
        return this.zzg.get(i10);
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzh, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zza", "zze", "zzf", zzda.class, "zzg", zzdt.class});
        }
        if (i11 == 3) {
            return new zzdr();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzdq(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzh;
    }
}
