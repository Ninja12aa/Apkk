package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzde extends zzhr<zzde, zzdd> implements zzix {
    private static final zzde zzg;
    private int zza;
    private String zze = "";
    private long zzf;

    static {
        zzde zzdeVar = new zzde();
        zzg = zzdeVar;
        zzhr.zzby(zzde.class, zzdeVar);
    }

    private zzde() {
    }

    public static zzdd zza() {
        return zzg.zzbt();
    }

    static /* synthetic */ void zzc(zzde zzdeVar, String str) {
        str.getClass();
        zzdeVar.zza |= 1;
        zzdeVar.zze = str;
    }

    static /* synthetic */ void zzd(zzde zzdeVar, long j10) {
        zzdeVar.zza |= 2;
        zzdeVar.zzf = j10;
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zza", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzde();
        }
        zzct zzctVar = null;
        if (i11 == 4) {
            return new zzdd(zzctVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzg;
    }
}
