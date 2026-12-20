package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1913v8 extends O1 implements InterfaceC1823q2 {
    private static final C1913v8 zzh;
    private int zzb;
    private int zzd;
    private W8 zze;
    private W8 zzf;
    private boolean zzg;

    static {
        C1913v8 c1913v8 = new C1913v8();
        zzh = c1913v8;
        O1.t(C1913v8.class, c1913v8);
    }

    private C1913v8() {
    }

    public static C1896u8 F() {
        return (C1896u8) zzh.o();
    }

    public final W8 A() {
        W8 w10 = this.zze;
        return w10 == null ? W8.H() : w10;
    }

    public final boolean B() {
        return (this.zzb & 4) != 0;
    }

    public final W8 C() {
        W8 w10 = this.zzf;
        return w10 == null ? W8.H() : w10;
    }

    public final boolean D() {
        return (this.zzb & 8) != 0;
    }

    public final boolean E() {
        return this.zzg;
    }

    public final /* synthetic */ void G(int i10) {
        this.zzb |= 1;
        this.zzd = i10;
    }

    public final /* synthetic */ void H(W8 w10) {
        this.zze = w10;
        this.zzb |= 2;
    }

    public final /* synthetic */ void I(W8 w10) {
        Objects.requireNonNull(w10);
        this.zzf = w10;
        this.zzb |= 4;
    }

    public final /* synthetic */ void J(boolean z10) {
        this.zzb |= 8;
        this.zzg = z10;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C1913v8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1896u8(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1913v8.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final int z() {
        return this.zzd;
    }
}
