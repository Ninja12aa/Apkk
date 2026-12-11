package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class U3 extends AbstractC0863j0 {
    private static final U3 zzh;
    private static volatile I0 zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        U3 u3 = new U3();
        zzh = u3;
        AbstractC0863j0.o(U3.class, u3);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", J.f6905f, "zzf", J.f6904e, "zzg", J.f6906g});
        }
        if (i6 == 3) {
            return new U3();
        }
        if (i6 == 4) {
            return new P3(zzh);
        }
        if (i6 == 5) {
            return zzh;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzi;
        if (i03 != null) {
            return i03;
        }
        synchronized (U3.class) {
            try {
                i02 = zzi;
                if (i02 == null) {
                    i02 = new C0853i0(zzh);
                    zzi = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final int t() {
        int a3 = AbstractC0926p5.a(this.zze);
        if (a3 == 0) {
            return 1;
        }
        return a3;
    }

    public final int u() {
        int i5;
        int i6 = this.zzf;
        if (i6 != 0) {
            i5 = 2;
            if (i6 != 1) {
                i5 = i6 != 2 ? 0 : 3;
            }
        } else {
            i5 = 1;
        }
        if (i5 == 0) {
            return 1;
        }
        return i5;
    }

    public final int v() {
        int i5;
        int i6 = this.zzg;
        if (i6 != 0) {
            i5 = 2;
            if (i6 != 1) {
                i5 = i6 != 2 ? 0 : 3;
            }
        } else {
            i5 = 1;
        }
        if (i5 == 0) {
            return 1;
        }
        return i5;
    }
}
