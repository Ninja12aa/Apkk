package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class Q4 extends AbstractC0863j0 {
    private static final Q4 zze;
    private static volatile I0 zzf;
    private InterfaceC0956t0 zzb = L0.f7017W;

    static {
        Q4 q42 = new Q4();
        zze = q42;
        AbstractC0863j0.o(Q4.class, q42);
    }

    public static Q4 v() {
        return zze;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", R4.class});
        }
        if (i6 == 3) {
            return new Q4();
        }
        if (i6 == 4) {
            return new P3(zze);
        }
        if (i6 == 5) {
            return zze;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzf;
        if (i03 != null) {
            return i03;
        }
        synchronized (Q4.class) {
            try {
                i02 = zzf;
                if (i02 == null) {
                    i02 = new C0853i0(zze);
                    zzf = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final List t() {
        return this.zzb;
    }

    public final int u() {
        return this.zzb.size();
    }
}
