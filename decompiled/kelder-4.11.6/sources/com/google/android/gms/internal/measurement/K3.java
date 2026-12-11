package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class K3 extends AbstractC0863j0 {
    private static final K3 zzj;
    private static volatile I0 zzk;
    private int zzb;
    private int zze;
    private InterfaceC0956t0 zzf;
    private InterfaceC0956t0 zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        K3 k32 = new K3();
        zzj = k32;
        AbstractC0863j0.o(K3.class, k32);
    }

    public K3() {
        L0 l02 = L0.f7017W;
        this.zzf = l02;
        this.zzg = l02;
    }

    public final M3 A(int i5) {
        return (M3) this.zzg.get(i5);
    }

    public final void B(int i5, S3 s32) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzf;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzf = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        this.zzf.set(i5, s32);
    }

    public final void C(int i5, M3 m32) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzg;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzg = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        this.zzg.set(i5, m32);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zze", "zzf", S3.class, "zzg", M3.class, "zzh", "zzi"});
        }
        if (i6 == 3) {
            return new K3();
        }
        if (i6 == 4) {
            return new J3(zzj);
        }
        if (i6 == 5) {
            return zzj;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzk;
        if (i03 != null) {
            return i03;
        }
        synchronized (K3.class) {
            try {
                i02 = zzk;
                if (i02 == null) {
                    i02 = new C0853i0(zzj);
                    zzk = i02;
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
        return this.zzf.size();
    }

    public final S3 x(int i5) {
        return (S3) this.zzf.get(i5);
    }

    public final InterfaceC0956t0 y() {
        return this.zzg;
    }

    public final int z() {
        return this.zzg.size();
    }
}
