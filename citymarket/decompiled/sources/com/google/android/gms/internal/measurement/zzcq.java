package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class zzcq extends zzhr<zzcq, zzcp> implements zzix {
    private static final zzcq zzn;
    private int zza;
    private long zze;
    private int zzg;
    private boolean zzl;
    private String zzf = "";
    private zzhy<zzcs> zzh = zzhr.zzbE();
    private zzhy<zzco> zzi = zzhr.zzbE();
    private zzhy<zzbv> zzj = zzhr.zzbE();
    private String zzk = "";
    private zzhy<zzec> zzm = zzhr.zzbE();

    static {
        zzcq zzcqVar = new zzcq();
        zzn = zzcqVar;
        zzhr.zzby(zzcq.class, zzcqVar);
    }

    private zzcq() {
    }

    public static zzcp zzj() {
        return zzn.zzbt();
    }

    public static zzcq zzk() {
        return zzn;
    }

    static /* synthetic */ void zzn(zzcq zzcqVar, int i10, zzco zzcoVar) {
        zzcoVar.getClass();
        zzhy<zzco> zzhyVar = zzcqVar.zzi;
        if (!zzhyVar.zza()) {
            zzcqVar.zzi = zzhr.zzbF(zzhyVar);
        }
        zzcqVar.zzi.set(i10, zzcoVar);
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final long zzb() {
        return this.zze;
    }

    public final boolean zzc() {
        return (this.zza & 2) != 0;
    }

    public final String zzd() {
        return this.zzf;
    }

    public final List<zzcs> zze() {
        return this.zzh;
    }

    public final int zzf() {
        return this.zzi.size();
    }

    public final zzco zzg(int i10) {
        return this.zzi.get(i10);
    }

    public final List<zzbv> zzh() {
        return this.zzj;
    }

    public final boolean zzi() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0004\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b", new Object[]{"zza", "zze", "zzf", "zzg", "zzh", zzcs.class, "zzi", zzco.class, "zzj", zzbv.class, "zzk", "zzl", "zzm", zzec.class});
        }
        if (i11 == 3) {
            return new zzcq();
        }
        zzcm zzcmVar = null;
        if (i11 == 4) {
            return new zzcp(zzcmVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzn;
    }
}
