package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class L4 extends AbstractC0863j0 {
    private static final L4 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private int zze;
    private InterfaceC0947s0 zzf = C1001y0.f7671W;

    static {
        L4 l42 = new L4();
        zzg = l42;
        AbstractC0863j0.o(L4.class, l42);
    }

    public static K4 y() {
        return (K4) zzg.j();
    }

    public final void A(List list) {
        RandomAccess randomAccess = this.zzf;
        if (!((N) randomAccess).f7042S) {
            C1001y0 c1001y0 = (C1001y0) randomAccess;
            int i5 = c1001y0.f7673U;
            this.zzf = c1001y0.k(i5 + i5);
        }
        M.d(list, this.zzf);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new L4();
        }
        if (i6 == 4) {
            return new K4(zzg);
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
        synchronized (L4.class) {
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

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zze;
    }

    public final List v() {
        return this.zzf;
    }

    public final int w() {
        return ((C1001y0) this.zzf).size();
    }

    public final long x(int i5) {
        return ((C1001y0) this.zzf).b(i5);
    }

    public final /* synthetic */ void z(int i5) {
        this.zzb |= 1;
        this.zze = i5;
    }
}
