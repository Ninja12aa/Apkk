package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class S4 extends AbstractC0863j0 {
    private static final S4 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private InterfaceC0956t0 zze = L0.f7017W;
    private Q4 zzf;

    static {
        S4 s42 = new S4();
        zzg = s42;
        AbstractC0863j0.o(S4.class, s42);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zze", T4.class, "zzf"});
        }
        if (i6 == 3) {
            return new S4();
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
        synchronized (S4.class) {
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

    public final List t() {
        return this.zze;
    }

    public final Q4 u() {
        Q4 q42 = this.zzf;
        return q42 == null ? Q4.v() : q42;
    }
}
