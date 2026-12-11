package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class F5 extends AbstractC0863j0 {
    private static final F5 zzh;
    private static volatile I0 zzi;
    private int zzb;
    private Object zzf;
    private int zze = 0;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        F5 f52 = new F5();
        zzh = f52;
        AbstractC0863j0.o(F5.class, f52);
    }

    public static F5 A() {
        return zzh;
    }

    public static E5 z() {
        return (E5) zzh.j();
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzg = str;
    }

    public final /* synthetic */ void C(long j) {
        this.zze = 1;
        this.zzf = Long.valueOf(j);
    }

    public final /* synthetic */ void D(boolean z2) {
        this.zze = 2;
        this.zzf = Boolean.valueOf(z2);
    }

    public final /* synthetic */ void E(double d4) {
        this.zze = 3;
        this.zzf = Double.valueOf(d4);
    }

    public final /* synthetic */ void F(String str) {
        str.getClass();
        this.zze = 4;
        this.zzf = str;
    }

    public final /* synthetic */ void G(T t3) {
        t3.getClass();
        this.zze = 5;
        this.zzf = t3;
    }

    public final int H() {
        int i5 = this.zze;
        if (i5 == 0) {
            return 6;
        }
        int i6 = 1;
        if (i5 != 1) {
            i6 = 2;
            if (i5 != 2) {
                i6 = 3;
                if (i5 != 3) {
                    i6 = 4;
                    if (i5 != 4) {
                        i6 = 5;
                        if (i5 != 5) {
                            return 0;
                        }
                    }
                }
            }
        }
        return i6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzh, "\u0004\u0006\u0001\u0001\u0001\n\u0006\u0000\u0000\u0000\u00018\u0000\u0002:\u0000\u00033\u0000\u0004;\u0000\u0005=\u0000\nဈ\u0000", new Object[]{"zzf", "zze", "zzb", "zzg"});
        }
        if (i6 == 3) {
            return new F5();
        }
        if (i6 == 4) {
            return new E5(zzh);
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
        synchronized (F5.class) {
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

    public final String t() {
        return this.zzg;
    }

    public final long u() {
        if (this.zze == 1) {
            return ((Long) this.zzf).longValue();
        }
        return 0L;
    }

    public final boolean v() {
        if (this.zze == 2) {
            return ((Boolean) this.zzf).booleanValue();
        }
        return false;
    }

    public final double w() {
        if (this.zze == 3) {
            return ((Double) this.zzf).doubleValue();
        }
        return 0.0d;
    }

    public final String x() {
        return this.zze == 4 ? (String) this.zzf : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    public final U y() {
        return this.zze == 5 ? (U) this.zzf : U.f7135T;
    }
}
