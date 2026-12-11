package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class A5 extends AbstractC0863j0 {
    private static final A5 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        A5 a52 = new A5();
        zzg = a52;
        AbstractC0863j0.o(A5.class, a52);
    }

    public static C1015z5 t() {
        return (C1015z5) zzg.j();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new A5();
        }
        if (i6 == 4) {
            return new C1015z5(zzg);
        }
        if (i6 == 5) {
            return zzg;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzh;
        if (i03 != null) {
            return i03;
        }
        synchronized (A5.class) {
            try {
                i02 = zzh;
                if (i02 == null) {
                    i02 = new C0853i0(zzg);
                    zzh = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final /* synthetic */ void u(int i5) {
        this.zze = i5 - 2;
        this.zzb |= 1;
    }

    public final /* synthetic */ void v(int i5) {
        if (i5 == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        this.zzf = i5 - 2;
        this.zzb |= 2;
    }
}
