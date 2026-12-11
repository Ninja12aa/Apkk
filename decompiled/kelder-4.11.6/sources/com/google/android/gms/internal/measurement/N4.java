package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class N4 extends AbstractC0863j0 {
    private static final N4 zzh;
    private static volatile I0 zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        N4 n4 = new N4();
        zzh = n4;
        AbstractC0863j0.o(N4.class, n4);
    }

    public static M4 u() {
        return (M4) zzh.j();
    }

    public static N4 v() {
        return zzh;
    }

    public final /* synthetic */ void A(int i5) {
        this.zzg = i5 - 1;
        this.zzb |= 4;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", J.f6913o, "zzf", J.f6911m, "zzg", J.f6912n});
        }
        if (i6 == 3) {
            return new N4();
        }
        if (i6 == 4) {
            return new M4(zzh);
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
        synchronized (N4.class) {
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

    public final int t() {
        int c6 = android.support.v4.media.session.a.c(this.zzf);
        if (c6 == 0) {
            return 1;
        }
        return c6;
    }

    public final void w(int i5) {
        this.zzf = android.support.v4.media.session.a.d(i5);
        this.zzb |= 2;
    }

    public final int x() {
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

    public final int y() {
        int i5;
        int i6 = this.zzg;
        if (i6 != 0) {
            i5 = 2;
            if (i6 != 1) {
                int i7 = 3;
                if (i6 != 2) {
                    i5 = 4;
                    if (i6 != 3) {
                        i7 = 5;
                        if (i6 != 4) {
                            i5 = i6 != 5 ? 0 : 6;
                        }
                    }
                }
                i5 = i7;
            }
        } else {
            i5 = 1;
        }
        if (i5 == 0) {
            return 1;
        }
        return i5;
    }

    public final /* synthetic */ void z(int i5) {
        this.zze = i5 - 1;
        this.zzb |= 1;
    }
}
