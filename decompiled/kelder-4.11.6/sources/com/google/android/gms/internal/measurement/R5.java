package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class R5 extends AbstractC0863j0 {
    private static final R5 zzf;
    private static volatile I0 zzg;
    private int zzb;
    private boolean zze;

    static {
        R5 r52 = new R5();
        zzf = r52;
        AbstractC0863j0.o(R5.class, r52);
    }

    public static R5 u() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzf, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i6 == 3) {
            return new R5();
        }
        if (i6 == 4) {
            return new P3(zzf);
        }
        if (i6 == 5) {
            return zzf;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzg;
        if (i03 != null) {
            return i03;
        }
        synchronized (R5.class) {
            try {
                i02 = zzg;
                if (i02 == null) {
                    i02 = new C0853i0(zzf);
                    zzg = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final boolean t() {
        return this.zze;
    }
}
