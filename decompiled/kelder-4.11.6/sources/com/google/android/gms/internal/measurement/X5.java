package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class X5 extends AbstractC0863j0 {
    private static final X5 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private T5 zze;
    private U5 zzf;

    static {
        X5 x52 = new X5();
        zzg = x52;
        AbstractC0863j0.o(X5.class, x52);
    }

    public static X5 v(byte[] bArr, C0783b0 c0783b0) {
        return (X5) AbstractC0863j0.e(zzg, bArr, c0783b0);
    }

    public static W5 w() {
        return (W5) zzg.j();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new X5();
        }
        if (i6 == 4) {
            return new W5(zzg);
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
        synchronized (X5.class) {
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

    public final T5 t() {
        T5 t52 = this.zze;
        return t52 == null ? T5.H() : t52;
    }

    public final U5 u() {
        U5 u5 = this.zzf;
        return u5 == null ? U5.t() : u5;
    }

    public final /* synthetic */ void x(T5 t52) {
        this.zze = t52;
        this.zzb |= 1;
    }
}
