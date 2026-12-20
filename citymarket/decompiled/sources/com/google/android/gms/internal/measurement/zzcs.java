package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzcs extends zzhr<zzcs, zzcr> implements zzix {
    private static final zzcs zzg;
    private int zza;
    private String zze = "";
    private String zzf = "";

    static {
        zzcs zzcsVar = new zzcs();
        zzg = zzcsVar;
        zzhr.zzby(zzcs.class, zzcsVar);
    }

    private zzcs() {
    }

    public final String zza() {
        return this.zze;
    }

    public final String zzb() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zza", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzcs();
        }
        zzcm zzcmVar = null;
        if (i11 == 4) {
            return new zzcr(zzcmVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzg;
    }
}
