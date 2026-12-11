package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class H4 extends AbstractC0863j0 {
    private static final H4 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private int zze = 1;
    private InterfaceC0956t0 zzf = L0.f7017W;

    static {
        H4 h42 = new H4();
        zzg = h42;
        AbstractC0863j0.o(H4.class, h42);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zze", J.f6910l, "zzf", C1014z4.class});
        }
        if (i6 == 3) {
            return new H4();
        }
        if (i6 == 4) {
            return new P3(zzg);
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
        synchronized (H4.class) {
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
}
