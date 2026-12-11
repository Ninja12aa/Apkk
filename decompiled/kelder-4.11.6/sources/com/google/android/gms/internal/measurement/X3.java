package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class X3 extends AbstractC0863j0 {
    private static final X3 zzj;
    private static volatile I0 zzk;
    private int zzb;
    private InterfaceC0956t0 zze;
    private InterfaceC0956t0 zzf;
    private InterfaceC0956t0 zzg;
    private boolean zzh;
    private InterfaceC0956t0 zzi;

    static {
        X3 x32 = new X3();
        zzj = x32;
        AbstractC0863j0.o(X3.class, x32);
    }

    public X3() {
        L0 l02 = L0.f7017W;
        this.zze = l02;
        this.zzf = l02;
        this.zzg = l02;
        this.zzi = l02;
    }

    public static X3 z() {
        return zzj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zze", U3.class, "zzf", V3.class, "zzg", W3.class, "zzh", "zzi", U3.class});
        }
        if (i6 == 3) {
            return new X3();
        }
        if (i6 == 4) {
            return new P3(zzj);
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
        synchronized (X3.class) {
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

    public final List t() {
        return this.zze;
    }

    public final List u() {
        return this.zzf;
    }

    public final List v() {
        return this.zzg;
    }

    public final boolean w() {
        return (this.zzb & 1) != 0;
    }

    public final boolean x() {
        return this.zzh;
    }

    public final InterfaceC0956t0 y() {
        return this.zzi;
    }
}
