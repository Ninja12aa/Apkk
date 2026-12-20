package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzea extends zzhr<zzea, zzdz> implements zzix {
    private static final zzea zzg;
    private int zza;
    private String zze = "";
    private zzhy<zzeh> zzf = zzhr.zzbE();

    static {
        zzea zzeaVar = new zzea();
        zzg = zzeaVar;
        zzhr.zzby(zzea.class, zzeaVar);
    }

    private zzea() {
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zza", "zze", "zzf", zzeh.class});
        }
        if (i11 == 3) {
            return new zzea();
        }
        zzdw zzdwVar = null;
        if (i11 == 4) {
            return new zzdz(zzdwVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzg;
    }
}
