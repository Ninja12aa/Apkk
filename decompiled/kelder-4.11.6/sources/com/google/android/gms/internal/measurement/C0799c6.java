package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.c6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0799c6 extends AbstractC0863j0 {
    private static final C0799c6 zze;
    private static volatile I0 zzf;
    private A0 zzb = A0.f6724T;

    static {
        C0799c6 c0799c6 = new C0799c6();
        zze = c0799c6;
        AbstractC0863j0.o(C0799c6.class, c0799c6);
    }

    public static C0799c6 u() {
        return zze;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zze, "\u0004\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"zzb", AbstractC0779a6.f7238a});
        }
        if (i6 == 3) {
            return new C0799c6();
        }
        if (i6 == 4) {
            return new C0789b6(zze);
        }
        if (i6 == 5) {
            return zze;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzf;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0799c6.class) {
            try {
                i02 = zzf;
                if (i02 == null) {
                    i02 = new C0853i0(zze);
                    zzf = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final Z5 t(String str, Z5 z52) {
        str.getClass();
        Z5 z53 = (Z5) this.zzb.get(str);
        return z53 != null ? z53 : z52;
    }

    public final A0 v() {
        A0 a02 = this.zzb;
        if (!a02.f6725S) {
            this.zzb = a02.b();
        }
        return this.zzb;
    }
}
