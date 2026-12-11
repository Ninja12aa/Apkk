package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class V5 extends AbstractC0863j0 {
    private static final V5 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private long zzf;

    static {
        V5 v52 = new V5();
        zzg = v52;
        AbstractC0863j0.o(V5.class, v52);
    }

    public static V5 v() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new V5();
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
        synchronized (V5.class) {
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

    public final String t() {
        return this.zze;
    }

    public final long u() {
        return this.zzf;
    }
}
