package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzqg extends zznd implements zzoj {
    private static final zzqg zzb;
    private static volatile zzoq zzd;
    private int zze;
    private zzml zzf;
    private int zzg;

    static {
        zzqg zzqgVar = new zzqg();
        zzb = zzqgVar;
        zznd.zzI(zzqg.class, zzqgVar);
    }

    private zzqg() {
    }

    @Override // com.google.android.recaptcha.internal.zznd
    public final Object zzh(int i9, Object obj, Object obj2) {
        zzoq zzoqVar;
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zznd.zzF(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzqg();
        }
        zzqf zzqfVar = null;
        if (i10 == 4) {
            return new zzqe(zzqfVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            return null;
        }
        zzoq zzoqVar2 = zzd;
        if (zzoqVar2 != null) {
            return zzoqVar2;
        }
        synchronized (zzqg.class) {
            try {
                zzoqVar = zzd;
                if (zzoqVar == null) {
                    zzoqVar = new zzmy(zzb);
                    zzd = zzoqVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzoqVar;
    }
}
