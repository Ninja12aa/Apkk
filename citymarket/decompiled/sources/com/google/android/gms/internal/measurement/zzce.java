package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzce extends zzhr<zzce, zzca> implements zzix {
    private static final zzce zzj;
    private int zza;
    private int zze;
    private boolean zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        zzce zzceVar = new zzce();
        zzj = zzceVar;
        zzhr.zzby(zzce.class, zzceVar);
    }

    private zzce() {
    }

    public static zzce zzk() {
        return zzj;
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final zzcd zzb() {
        zzcd zza = zzcd.zza(this.zze);
        return zza == null ? zzcd.UNKNOWN_COMPARISON_TYPE : zza;
    }

    public final boolean zzc() {
        return (this.zza & 2) != 0;
    }

    public final boolean zzd() {
        return this.zzf;
    }

    public final boolean zze() {
        return (this.zza & 4) != 0;
    }

    public final String zzf() {
        return this.zzg;
    }

    public final boolean zzg() {
        return (this.zza & 8) != 0;
    }

    public final String zzh() {
        return this.zzh;
    }

    public final boolean zzi() {
        return (this.zza & 16) != 0;
    }

    public final String zzj() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zza", "zze", zzcd.zzb(), "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzce();
        }
        zzbt zzbtVar = null;
        if (i11 == 4) {
            return new zzca(zzbtVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzj;
    }
}
