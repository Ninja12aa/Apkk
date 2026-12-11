package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class J4 extends AbstractC0863j0 {
    private static final J4 zzh;
    private static volatile I0 zzi;
    private InterfaceC0947s0 zzb;
    private InterfaceC0947s0 zze;
    private InterfaceC0956t0 zzf;
    private InterfaceC0956t0 zzg;

    static {
        J4 j42 = new J4();
        zzh = j42;
        AbstractC0863j0.o(J4.class, j42);
    }

    public J4() {
        C1001y0 c1001y0 = C1001y0.f7671W;
        this.zzb = c1001y0;
        this.zze = c1001y0;
        L0 l02 = L0.f7017W;
        this.zzf = l02;
        this.zzg = l02;
    }

    public static I4 B() {
        return (I4) zzh.j();
    }

    public static J4 C() {
        return zzh;
    }

    public final int A() {
        return this.zzg.size();
    }

    public final void D(List list) {
        RandomAccess randomAccess = this.zzb;
        if (!((N) randomAccess).f7042S) {
            C1001y0 c1001y0 = (C1001y0) randomAccess;
            int i5 = c1001y0.f7673U;
            this.zzb = c1001y0.k(i5 + i5);
        }
        M.d(list, this.zzb);
    }

    public final void E() {
        this.zzb = C1001y0.f7671W;
    }

    public final void F(List list) {
        RandomAccess randomAccess = this.zze;
        if (!((N) randomAccess).f7042S) {
            C1001y0 c1001y0 = (C1001y0) randomAccess;
            int i5 = c1001y0.f7673U;
            this.zze = c1001y0.k(i5 + i5);
        }
        M.d(list, this.zze);
    }

    public final void G() {
        this.zze = C1001y0.f7671W;
    }

    public final void H(ArrayList arrayList) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzf;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzf = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        M.d(arrayList, this.zzf);
    }

    public final void I() {
        this.zzf = L0.f7017W;
    }

    public final void J(List list) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzg;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzg = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        M.d(list, this.zzg);
    }

    public final void K() {
        this.zzg = L0.f7017W;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzh, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zze", "zzf", C0987w4.class, "zzg", L4.class});
        }
        if (i6 == 3) {
            return new J4();
        }
        if (i6 == 4) {
            return new I4(zzh);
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
        synchronized (J4.class) {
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

    public final List t() {
        return this.zzb;
    }

    public final int u() {
        return ((C1001y0) this.zzb).size();
    }

    public final List v() {
        return this.zze;
    }

    public final int w() {
        return ((C1001y0) this.zze).size();
    }

    public final InterfaceC0956t0 x() {
        return this.zzf;
    }

    public final int y() {
        return this.zzf.size();
    }

    public final InterfaceC0956t0 z() {
        return this.zzg;
    }
}
