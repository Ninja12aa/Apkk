package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.o4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0916o4 extends AbstractC0863j0 {
    private static final C0916o4 zzl;
    private static volatile I0 zzm;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C0916o4 c0916o4 = new C0916o4();
        zzl = c0916o4;
        AbstractC0863j0.o(C0916o4.class, c0916o4);
    }

    public static C0907n4 A() {
        return (C0907n4) zzl.j();
    }

    public static C0916o4 B() {
        return zzl;
    }

    public final /* synthetic */ void C(boolean z2) {
        this.zzb |= 1;
        this.zze = z2;
    }

    public final /* synthetic */ void D(boolean z2) {
        this.zzb |= 2;
        this.zzf = z2;
    }

    public final /* synthetic */ void E(boolean z2) {
        this.zzb |= 4;
        this.zzg = z2;
    }

    public final /* synthetic */ void F(boolean z2) {
        this.zzb |= 8;
        this.zzh = z2;
    }

    public final /* synthetic */ void G(boolean z2) {
        this.zzb |= 16;
        this.zzi = z2;
    }

    public final /* synthetic */ void H(boolean z2) {
        this.zzb |= 32;
        this.zzj = z2;
    }

    public final /* synthetic */ void I(boolean z2) {
        this.zzb |= 64;
        this.zzk = z2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i6 == 3) {
            return new C0916o4();
        }
        if (i6 == 4) {
            return new C0907n4(zzl);
        }
        if (i6 == 5) {
            return zzl;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzm;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0916o4.class) {
            try {
                i02 = zzm;
                if (i02 == null) {
                    i02 = new C0853i0(zzl);
                    zzm = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final boolean t() {
        return this.zze;
    }

    public final boolean u() {
        return this.zzf;
    }

    public final boolean v() {
        return this.zzg;
    }

    public final boolean w() {
        return this.zzh;
    }

    public final boolean x() {
        return this.zzi;
    }

    public final boolean y() {
        return this.zzj;
    }

    public final boolean z() {
        return this.zzk;
    }
}
