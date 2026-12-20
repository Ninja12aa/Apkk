package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D8 extends O1 implements InterfaceC1823q2 {
    private static final D8 zzf;
    private int zzb;
    private int zzd;
    private long zze;

    static {
        D8 d10 = new D8();
        zzf = d10;
        O1.t(D8.class, d10);
    }

    private D8() {
    }

    public static C8 C() {
        return (C8) zzf.o();
    }

    public final boolean A() {
        return (this.zzb & 2) != 0;
    }

    public final long B() {
        return this.zze;
    }

    public final /* synthetic */ void D(int i10) {
        this.zzb |= 1;
        this.zzd = i10;
    }

    public final /* synthetic */ void E(long j10) {
        this.zzb |= 2;
        this.zze = j10;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new D8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C8(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(D8.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final int z() {
        return this.zzd;
    }
}
