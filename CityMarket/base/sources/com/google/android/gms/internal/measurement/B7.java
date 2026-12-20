package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B7 extends O1 implements InterfaceC1823q2 {
    private static final B7 zzh;
    private int zzb;
    private J7 zzd;
    private E7 zze;
    private boolean zzf;
    private String zzg = "";

    static {
        B7 b10 = new B7();
        zzh = b10;
        O1.t(B7.class, b10);
    }

    private B7() {
    }

    public static B7 G() {
        return zzh;
    }

    public final boolean A() {
        return (this.zzb & 2) != 0;
    }

    public final E7 B() {
        E7 e10 = this.zze;
        return e10 == null ? E7.H() : e10;
    }

    public final boolean C() {
        return (this.zzb & 4) != 0;
    }

    public final boolean D() {
        return this.zzf;
    }

    public final boolean E() {
        return (this.zzb & 8) != 0;
    }

    public final String F() {
        return this.zzg;
    }

    public final /* synthetic */ void H(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new B7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new A7(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(B7.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final J7 z() {
        J7 j10 = this.zzd;
        return j10 == null ? J7.F() : j10;
    }
}
