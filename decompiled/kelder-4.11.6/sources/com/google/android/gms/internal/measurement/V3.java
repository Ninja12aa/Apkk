package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class V3 extends AbstractC0863j0 {
    private static final V3 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        V3 v3 = new V3();
        zzg = v3;
        AbstractC0863j0.o(V3.class, v3);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            J j = J.f6905f;
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", j, "zzf", j});
        }
        if (i6 == 3) {
            return new V3();
        }
        if (i6 == 4) {
            return new P3(zzg);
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
        synchronized (V3.class) {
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

    public final int t() {
        int a3 = AbstractC0926p5.a(this.zze);
        if (a3 == 0) {
            return 1;
        }
        return a3;
    }

    public final int u() {
        int a3 = AbstractC0926p5.a(this.zzf);
        if (a3 == 0) {
            return 1;
        }
        return a3;
    }
}
