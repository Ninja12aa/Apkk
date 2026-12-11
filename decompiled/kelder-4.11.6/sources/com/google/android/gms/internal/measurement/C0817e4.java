package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.e4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0817e4 extends AbstractC0863j0 {
    private static final C0817e4 zzj;
    private static volatile I0 zzk;
    private int zzb;
    private int zze = 14;
    private int zzf = 11;
    private int zzg = 60;
    private int zzh = 13;
    private int zzi = 11;

    static {
        C0817e4 c0817e4 = new C0817e4();
        zzj = c0817e4;
        AbstractC0863j0.o(C0817e4.class, c0817e4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i6 == 3) {
            return new C0817e4();
        }
        if (i6 == 4) {
            return new P3(zzj);
        }
        if (i6 == 5) {
            return zzj;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzk;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0817e4.class) {
            try {
                i02 = zzk;
                if (i02 == null) {
                    i02 = new C0853i0(zzj);
                    zzk = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }
}
