package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzec extends zzhr<zzec, zzeb> implements zzix {
    private static final zzec zzg;
    private int zza;
    private zzhy<zzeh> zze = zzhr.zzbE();
    private zzdy zzf;

    static {
        zzec zzecVar = new zzec();
        zzg = zzecVar;
        zzhr.zzby(zzec.class, zzecVar);
    }

    private zzec() {
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zze", zzeh.class, "zzf"});
        }
        if (i11 == 3) {
            return new zzec();
        }
        zzdw zzdwVar = null;
        if (i11 == 4) {
            return new zzeb(zzdwVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzg;
    }
}
