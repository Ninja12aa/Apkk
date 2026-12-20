package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.gd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1665gd extends O1 implements InterfaceC1823q2 {
    private static final C1665gd zzg;
    private int zzb;
    private Object zze;
    private int zzd = 0;
    private String zzf = "";

    static {
        C1665gd c1665gd = new C1665gd();
        zzg = c1665gd;
        O1.t(C1665gd.class, c1665gd);
    }

    private C1665gd() {
    }

    public static C1648fd E() {
        return (C1648fd) zzg.o();
    }

    public final boolean A() {
        if (this.zzd == 3) {
            return ((Boolean) this.zze).booleanValue();
        }
        return false;
    }

    public final double B() {
        if (this.zzd == 4) {
            return ((Double) this.zze).doubleValue();
        }
        return 0.0d;
    }

    public final String C() {
        return this.zzd == 5 ? (String) this.zze : "";
    }

    public final AbstractC1754m1 D() {
        return this.zzd == 6 ? (AbstractC1754m1) this.zze : AbstractC1754m1.f18152b;
    }

    public final /* synthetic */ void F(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void G(long j10) {
        this.zzd = 2;
        this.zze = Long.valueOf(j10);
    }

    public final /* synthetic */ void H(boolean z10) {
        this.zzd = 3;
        this.zze = Boolean.valueOf(z10);
    }

    public final /* synthetic */ void I(double d10) {
        this.zzd = 4;
        this.zze = Double.valueOf(d10);
    }

    public final /* synthetic */ void J(String str) {
        Objects.requireNonNull(str);
        this.zzd = 5;
        this.zze = str;
    }

    public final /* synthetic */ void K(AbstractC1754m1 abstractC1754m1) {
        Objects.requireNonNull(abstractC1754m1);
        this.zzd = 6;
        this.zze = abstractC1754m1;
    }

    public final int M() {
        int i10 = this.zzd;
        if (i10 == 0) {
            return 6;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 != 5) {
            return i10 != 6 ? 0 : 5;
        }
        return 4;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzg, "\u0004\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u00025\u0000\u0003:\u0000\u00043\u0000\u0005;\u0000\u0006=\u0000", new Object[]{"zze", "zzd", "zzb", "zzf"});
        }
        if (i11 == 3) {
            return new C1665gd();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1648fd(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1665gd.class);
    }

    public final String y() {
        return this.zzf;
    }

    public final long z() {
        if (this.zzd == 2) {
            return ((Long) this.zze).longValue();
        }
        return 0L;
    }
}
