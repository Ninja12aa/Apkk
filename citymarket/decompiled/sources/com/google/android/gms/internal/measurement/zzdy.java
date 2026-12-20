package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzdy extends zzhr<zzdy, zzdx> implements zzix {
    private static final zzdy zze;
    private zzhy<zzea> zza = zzhr.zzbE();

    static {
        zzdy zzdyVar = new zzdy();
        zze = zzdyVar;
        zzhr.zzby(zzdy.class, zzdyVar);
    }

    private zzdy() {
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", zzea.class});
        }
        if (i11 == 3) {
            return new zzdy();
        }
        zzdw zzdwVar = null;
        if (i11 == 4) {
            return new zzdx(zzdwVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zze;
    }
}
