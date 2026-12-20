package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzeh extends zzhr<zzeh, zzed> implements zzix {
    private static final zzeh zzk;
    private int zza;
    private int zze;
    private zzhy<zzeh> zzf = zzhr.zzbE();
    private String zzg = "";
    private String zzh = "";
    private boolean zzi;
    private double zzj;

    static {
        zzeh zzehVar = new zzeh();
        zzk = zzehVar;
        zzhr.zzby(zzeh.class, zzehVar);
    }

    private zzeh() {
    }

    @Override // com.google.android.gms.internal.measurement.zzhr
    protected final Object zzl(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzhr.zzbz(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zza", "zze", zzeg.zzb(), "zzf", zzeh.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzeh();
        }
        zzdw zzdwVar = null;
        if (i11 == 4) {
            return new zzed(zzdwVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzk;
    }
}
