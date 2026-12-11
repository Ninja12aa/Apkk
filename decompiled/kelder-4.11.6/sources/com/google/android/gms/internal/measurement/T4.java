package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* loaded from: classes.dex */
public final class T4 extends AbstractC0863j0 {
    private static final T4 zzk;
    private static volatile I0 zzl;
    private int zzb;
    private int zze;
    private InterfaceC0956t0 zzf = L0.f7017W;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private boolean zzi;
    private double zzj;

    static {
        T4 t42 = new T4();
        zzk = t42;
        AbstractC0863j0.o(T4.class, t42);
    }

    public final double A() {
        return this.zzj;
    }

    public final int B() {
        int i5;
        int i6 = this.zze;
        if (i6 != 0) {
            i5 = 2;
            if (i6 != 1) {
                if (i6 != 2) {
                    i5 = 4;
                    if (i6 != 3) {
                        i5 = i6 != 4 ? 0 : 5;
                    }
                } else {
                    i5 = 3;
                }
            }
        } else {
            i5 = 1;
        }
        if (i5 == 0) {
            return 1;
        }
        return i5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zze", J.f6914p, "zzf", T4.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i6 == 3) {
            return new T4();
        }
        if (i6 == 4) {
            return new P3(zzk);
        }
        if (i6 == 5) {
            return zzk;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzl;
        if (i03 != null) {
            return i03;
        }
        synchronized (T4.class) {
            try {
                i02 = zzl;
                if (i02 == null) {
                    i02 = new C0853i0(zzk);
                    zzl = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final List t() {
        return this.zzf;
    }

    public final String u() {
        return this.zzg;
    }

    public final boolean v() {
        return (this.zzb & 4) != 0;
    }

    public final String w() {
        return this.zzh;
    }

    public final boolean x() {
        return (this.zzb & 8) != 0;
    }

    public final boolean y() {
        return this.zzi;
    }

    public final boolean z() {
        return (this.zzb & 16) != 0;
    }
}
