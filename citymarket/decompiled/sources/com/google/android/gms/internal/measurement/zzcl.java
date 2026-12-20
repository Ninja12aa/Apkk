package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class zzcl extends zzhr<zzcl, zzch> implements zzix {
    private static final zzcl zzi;
    private int zza;
    private int zze;
    private boolean zzg;
    private String zzf = "";
    private zzhy<String> zzh = zzhr.zzbE();

    static {
        zzcl zzclVar = new zzcl();
        zzi = zzclVar;
        zzhr.zzby(zzcl.class, zzclVar);
    }

    private zzcl() {
    }

    public static zzcl zzi() {
        return zzi;
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final zzck zzb() {
        zzck zza = zzck.zza(this.zze);
        return zza == null ? zzck.UNKNOWN_MATCH_TYPE : zza;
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

    public final boolean zzf() {
        return this.zzg;
    }

    public final List<String> zzg() {
        return this.zzh;
    }

    public final int zzh() {
        return this.zzh.size();
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zza", "zze", zzck.zzb(), "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzcl();
        }
        zzbt zzbtVar = null;
        if (i11 == 4) {
            return new zzch(zzbtVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzi;
    }
}
