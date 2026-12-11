package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class P6 extends AbstractC0863j0 {
    private static final P6 zzh;
    private static volatile I0 zzi;
    private int zzb;
    private Object zzf;
    private int zze = 0;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        P6 p6 = new P6();
        zzh = p6;
        AbstractC0863j0.o(P6.class, p6);
    }

    public static O6 z() {
        return (O6) zzh.j();
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzg = str;
    }

    public final /* synthetic */ void B(long j) {
        this.zze = 2;
        this.zzf = Long.valueOf(j);
    }

    public final /* synthetic */ void C(boolean z2) {
        this.zze = 3;
        this.zzf = Boolean.valueOf(z2);
    }

    public final /* synthetic */ void D(double d4) {
        this.zze = 4;
        this.zzf = Double.valueOf(d4);
    }

    public final /* synthetic */ void E(String str) {
        str.getClass();
        this.zze = 5;
        this.zzf = str;
    }

    public final /* synthetic */ void F(U u3) {
        u3.getClass();
        this.zze = 6;
        this.zzf = u3;
    }

    public final int G() {
        int i5 = this.zze;
        if (i5 == 0) {
            return 6;
        }
        if (i5 == 2) {
            return 1;
        }
        if (i5 == 3) {
            return 2;
        }
        if (i5 == 4) {
            return 3;
        }
        if (i5 != 5) {
            return i5 != 6 ? 0 : 5;
        }
        return 4;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzh, "\u0004\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u00025\u0000\u0003:\u0000\u00043\u0000\u0005;\u0000\u0006=\u0000", new Object[]{"zzf", "zze", "zzb", "zzg"});
        }
        if (i6 == 3) {
            return new P6();
        }
        if (i6 == 4) {
            return new O6(zzh);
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
        synchronized (P6.class) {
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
        if (this.zze == 2) {
            return ((Long) this.zzf).longValue();
        }
        return 0L;
    }

    public final boolean v() {
        if (this.zze == 3) {
            return ((Boolean) this.zzf).booleanValue();
        }
        return false;
    }

    public final double w() {
        if (this.zze == 4) {
            return ((Double) this.zzf).doubleValue();
        }
        return 0.0d;
    }

    public final String x() {
        return this.zze == 5 ? (String) this.zzf : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    public final U y() {
        return this.zze == 6 ? (U) this.zzf : U.f7135T;
    }
}
