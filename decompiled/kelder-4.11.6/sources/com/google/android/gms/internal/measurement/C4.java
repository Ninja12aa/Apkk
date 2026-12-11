package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class C4 extends AbstractC0863j0 {
    private static final C4 zzh;
    private static volatile I0 zzi;
    private int zzb;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private C0897m4 zzg;

    static {
        C4 c42 = new C4();
        zzh = c42;
        AbstractC0863j0.o(C4.class, c42);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i6 == 3) {
            return new C4();
        }
        if (i6 == 4) {
            return new P3(zzh);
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
        synchronized (C4.class) {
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
}
