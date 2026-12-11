package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.q4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0934q4 extends AbstractC0863j0 {
    private static final C0934q4 zzi;
    private static volatile I0 zzj;
    private int zzb;
    private int zze;
    private J4 zzf;
    private J4 zzg;
    private boolean zzh;

    static {
        C0934q4 c0934q4 = new C0934q4();
        zzi = c0934q4;
        AbstractC0863j0.o(C0934q4.class, c0934q4);
    }

    public static C0925p4 A() {
        return (C0925p4) zzi.j();
    }

    public final /* synthetic */ void B(int i5) {
        this.zzb |= 1;
        this.zze = i5;
    }

    public final /* synthetic */ void C(J4 j42) {
        this.zzf = j42;
        this.zzb |= 2;
    }

    public final /* synthetic */ void D(J4 j42) {
        this.zzg = j42;
        this.zzb |= 4;
    }

    public final /* synthetic */ void E(boolean z2) {
        this.zzb |= 8;
        this.zzh = z2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i6 == 3) {
            return new C0934q4();
        }
        if (i6 == 4) {
            return new C0925p4(zzi);
        }
        if (i6 == 5) {
            return zzi;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzj;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0934q4.class) {
            try {
                i02 = zzj;
                if (i02 == null) {
                    i02 = new C0853i0(zzi);
                    zzj = i02;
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

    public final int u() {
        return this.zze;
    }

    public final J4 v() {
        J4 j42 = this.zzf;
        return j42 == null ? J4.C() : j42;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final J4 x() {
        J4 j42 = this.zzg;
        return j42 == null ? J4.C() : j42;
    }

    public final boolean y() {
        return (this.zzb & 8) != 0;
    }

    public final boolean z() {
        return this.zzh;
    }
}
