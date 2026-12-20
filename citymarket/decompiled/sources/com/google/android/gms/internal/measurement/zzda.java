package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzda extends zzhr<zzda, zzcz> implements zzix {
    private static final zzda zzg;
    private int zza;
    private int zze;
    private long zzf;

    static {
        zzda zzdaVar = new zzda();
        zzg = zzdaVar;
        zzhr.zzby(zzda.class, zzdaVar);
    }

    private zzda() {
    }

    public static zzcz zze() {
        return zzg.zzbt();
    }

    static /* synthetic */ void zzg(zzda zzdaVar, int i10) {
        zzdaVar.zza |= 1;
        zzdaVar.zze = i10;
    }

    static /* synthetic */ void zzh(zzda zzdaVar, long j10) {
        zzdaVar.zza |= 2;
        zzdaVar.zzf = j10;
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final int zzb() {
        return this.zze;
    }

    public final boolean zzc() {
        return (this.zza & 2) != 0;
    }

    public final long zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zza", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzda();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzcz(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzg;
    }
}
