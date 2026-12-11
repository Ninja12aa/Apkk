package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.t4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0960t4 extends AbstractC0863j0 {
    private static final C0960t4 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        C0960t4 c0960t4 = new C0960t4();
        zzg = c0960t4;
        AbstractC0863j0.o(C0960t4.class, c0960t4);
    }

    public static C0951s4 t() {
        return (C0951s4) zzg.j();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", J.f6908i, "zzf", J.j});
        }
        if (i6 == 3) {
            return new C0960t4();
        }
        if (i6 == 4) {
            return new C0951s4(zzg);
        }
        if (i6 == 5) {
            return zzg;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzh;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0960t4.class) {
            try {
                i02 = zzh;
                if (i02 == null) {
                    i02 = new C0853i0(zzg);
                    zzh = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final int u() {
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

    public final int v() {
        int i5;
        int i6 = this.zzf;
        if (i6 != 0) {
            i5 = 2;
            if (i6 != 1) {
                i5 = i6 != 2 ? 0 : 3;
            }
        } else {
            i5 = 1;
        }
        if (i5 == 0) {
            return 1;
        }
        return i5;
    }

    public final /* synthetic */ void w(int i5) {
        this.zze = i5 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void x(int i5) {
        this.zzf = i5 - 1;
        this.zzb |= 2;
    }
}
