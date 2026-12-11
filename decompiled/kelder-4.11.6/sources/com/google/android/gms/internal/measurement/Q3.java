package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class Q3 extends AbstractC0863j0 {
    private static final Q3 zzj;
    private static volatile I0 zzk;
    private int zzb;
    private int zze;
    private boolean zzf;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        Q3 q32 = new Q3();
        zzj = q32;
        AbstractC0863j0.o(Q3.class, q32);
    }

    public static Q3 C() {
        return zzj;
    }

    public final boolean A() {
        return (this.zzb & 16) != 0;
    }

    public final String B() {
        return this.zzi;
    }

    public final int D() {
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
            return new M0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zze", J.f6902c, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i6 == 3) {
            return new Q3();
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
        synchronized (Q3.class) {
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

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final boolean v() {
        return this.zzf;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final String x() {
        return this.zzg;
    }

    public final boolean y() {
        return (this.zzb & 8) != 0;
    }

    public final String z() {
        return this.zzh;
    }
}
