package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class zzdc extends zzhr<zzdc, zzdb> implements zzix {
    private static final zzdc zzj;
    private int zza;
    private zzhy<zzdg> zze = zzhr.zzbE();
    private String zzf = "";
    private long zzg;
    private long zzh;
    private int zzi;

    static {
        zzdc zzdcVar = new zzdc();
        zzj = zzdcVar;
        zzhr.zzby(zzdc.class, zzdcVar);
    }

    private zzdc() {
    }

    public static zzdb zzk() {
        return zzj.zzbt();
    }

    static /* synthetic */ void zzn(zzdc zzdcVar, int i10, zzdg zzdgVar) {
        zzdgVar.getClass();
        zzdcVar.zzv();
        zzdcVar.zze.set(i10, zzdgVar);
    }

    static /* synthetic */ void zzo(zzdc zzdcVar, zzdg zzdgVar) {
        zzdgVar.getClass();
        zzdcVar.zzv();
        zzdcVar.zze.add(zzdgVar);
    }

    static /* synthetic */ void zzp(zzdc zzdcVar, Iterable iterable) {
        zzdcVar.zzv();
        zzgc.zzbs(iterable, zzdcVar.zze);
    }

    static /* synthetic */ void zzr(zzdc zzdcVar, int i10) {
        zzdcVar.zzv();
        zzdcVar.zze.remove(i10);
    }

    static /* synthetic */ void zzs(zzdc zzdcVar, String str) {
        str.getClass();
        zzdcVar.zza |= 1;
        zzdcVar.zzf = str;
    }

    static /* synthetic */ void zzt(zzdc zzdcVar, long j10) {
        zzdcVar.zza |= 2;
        zzdcVar.zzg = j10;
    }

    static /* synthetic */ void zzu(zzdc zzdcVar, long j10) {
        zzdcVar.zza |= 4;
        zzdcVar.zzh = j10;
    }

    private final void zzv() {
        zzhy<zzdg> zzhyVar = this.zze;
        if (zzhyVar.zza()) {
            return;
        }
        this.zze = zzhr.zzbF(zzhyVar);
    }

    public final List<zzdg> zza() {
        return this.zze;
    }

    public final int zzb() {
        return this.zze.size();
    }

    public final zzdg zzc(int i10) {
        return this.zze.get(i10);
    }

    public final String zzd() {
        return this.zzf;
    }

    public final boolean zze() {
        return (this.zza & 2) != 0;
    }

    public final long zzf() {
        return this.zzg;
    }

    public final boolean zzg() {
        return (this.zza & 4) != 0;
    }

    public final long zzh() {
        return this.zzh;
    }

    public final boolean zzi() {
        return (this.zza & 8) != 0;
    }

    public final int zzj() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zza", "zze", zzdg.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzdc();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzdb(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzj;
    }
}
