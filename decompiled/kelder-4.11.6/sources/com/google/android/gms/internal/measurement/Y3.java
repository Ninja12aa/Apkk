package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class Y3 extends AbstractC0863j0 {
    private static final Y3 zzh;
    private static volatile I0 zzi;
    private int zzb;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private InterfaceC0956t0 zzf = L0.f7017W;
    private boolean zzg;

    static {
        Y3 y32 = new Y3();
        zzh = y32;
        AbstractC0863j0.o(Y3.class, y32);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zze", "zzf", C0827f4.class, "zzg"});
        }
        if (i6 == 3) {
            return new Y3();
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
        synchronized (Y3.class) {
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

    public final String t() {
        return this.zze;
    }
}
