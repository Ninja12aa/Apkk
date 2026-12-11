package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0807d4 extends AbstractC0863j0 {
    private static final C0807d4 zze;
    private static volatile I0 zzf;
    private InterfaceC0956t0 zzb = L0.f7017W;

    static {
        C0807d4 c0807d4 = new C0807d4();
        zze = c0807d4;
        AbstractC0863j0.o(C0807d4.class, c0807d4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i6 == 3) {
            return new C0807d4();
        }
        if (i6 == 4) {
            return new P3(zze);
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
        synchronized (C0807d4.class) {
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
}
