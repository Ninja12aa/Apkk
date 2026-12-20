package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ta extends O1 implements InterfaceC1823q2 {
    private static final Ta zzg;
    private int zzb;
    private Object zze;
    private int zzd = 0;
    private String zzf = "";

    static {
        Ta ta2 = new Ta();
        zzg = ta2;
        O1.t(Ta.class, ta2);
    }

    private Ta() {
    }

    public static Sa E() {
        return (Sa) zzg.o();
    }

    public static Ta F() {
        return zzg;
    }

    public final boolean A() {
        if (this.zzd == 2) {
            return ((Boolean) this.zze).booleanValue();
        }
        return false;
    }

    public final double B() {
        if (this.zzd == 3) {
            return ((Double) this.zze).doubleValue();
        }
        return 0.0d;
    }

    public final String C() {
        return this.zzd == 4 ? (String) this.zze : "";
    }

    public final AbstractC1754m1 D() {
        return this.zzd == 5 ? (AbstractC1754m1) this.zze : AbstractC1754m1.f18152b;
    }

    public final /* synthetic */ void G(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void H(long j10) {
        this.zzd = 1;
        this.zze = Long.valueOf(j10);
    }

    public final /* synthetic */ void I(boolean z10) {
        this.zzd = 2;
        this.zze = Boolean.valueOf(z10);
    }

    public final /* synthetic */ void J(double d10) {
        this.zzd = 3;
        this.zze = Double.valueOf(d10);
    }

    public final /* synthetic */ void K(String str) {
        Objects.requireNonNull(str);
        this.zzd = 4;
        this.zze = str;
    }

    public final /* synthetic */ void L(C1737l1 c1737l1) {
        Objects.requireNonNull(c1737l1);
        this.zzd = 5;
        this.zze = c1737l1;
    }

    public final int N() {
        int i10 = this.zzd;
        if (i10 == 0) {
            return 6;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                    if (i10 != 4) {
                        i11 = 5;
                        if (i10 != 5) {
                            return 0;
                        }
                    }
                }
            }
        }
        return i11;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzg, "\u0004\u0006\u0001\u0001\u0001\n\u0006\u0000\u0000\u0000\u00018\u0000\u0002:\u0000\u00033\u0000\u0004;\u0000\u0005=\u0000\nဈ\u0000", new Object[]{"zze", "zzd", "zzb", "zzf"});
        }
        if (i11 == 3) {
            return new Ta();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new Sa(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(Ta.class);
    }

    public final String y() {
        return this.zzf;
    }

    public final long z() {
        if (this.zzd == 1) {
            return ((Long) this.zze).longValue();
        }
        return 0L;
    }
}
