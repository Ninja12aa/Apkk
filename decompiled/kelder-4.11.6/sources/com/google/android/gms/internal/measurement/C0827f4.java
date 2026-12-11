package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.measurement.f4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0827f4 extends AbstractC0863j0 {
    private static final C0827f4 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C0827f4 c0827f4 = new C0827f4();
        zzg = c0827f4;
        AbstractC0863j0.o(C0827f4.class, c0827f4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new C0827f4();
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
        synchronized (C0827f4.class) {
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
}
