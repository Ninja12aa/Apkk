package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzco extends zzhr<zzco, zzcn> implements zzix {
    private static final zzco zzi;
    private int zza;
    private String zze = "";
    private boolean zzf;
    private boolean zzg;
    private int zzh;

    static {
        zzco zzcoVar = new zzco();
        zzi = zzcoVar;
        zzhr.zzby(zzco.class, zzcoVar);
    }

    private zzco() {
    }

    static /* synthetic */ void zzg(zzco zzcoVar, String str) {
        str.getClass();
        zzcoVar.zza |= 1;
        zzcoVar.zze = str;
    }

    public final String zza() {
        return this.zze;
    }

    public final boolean zzb() {
        return this.zzf;
    }

    public final boolean zzc() {
        return this.zzg;
    }

    public final boolean zzd() {
        return (this.zza & 8) != 0;
    }

    public final int zze() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zza", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzco();
        }
        zzcm zzcmVar = null;
        if (i11 == 4) {
            return new zzcn(zzcmVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzi;
    }
}
