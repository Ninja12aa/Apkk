package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.C0630m;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class K5 extends AbstractC0863j0 {
    private static final K5 zzj;
    private static volatile I0 zzk;
    private int zzb;
    private long zzh;
    private A0 zzi = A0.f6724T;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private U zzf = U.f7135T;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        K5 k52 = new K5();
        zzj = k52;
        AbstractC0863j0.o(K5.class, k52);
    }

    public static K5 A() {
        return zzj;
    }

    public static K5 z(X x6, C0783b0 c0783b0) {
        AbstractC0863j0 i5 = zzj.i();
        try {
            N0 a3 = K0.f7001c.a(i5.getClass());
            C0630m c0630m = (C0630m) x6.f7182U;
            if (c0630m == null) {
                c0630m = new C0630m(x6);
            }
            a3.e(i5, c0630m, c0783b0);
            a3.g(i5);
            AbstractC0863j0.r(i5);
            return (K5) i5;
        } catch (R0 e6) {
            throw e6.a();
        } catch (C0974v0 e7) {
            if (e7.f7604S) {
                throw new C0974v0(e7.getMessage(), e7);
            }
            throw e7;
        } catch (IOException e8) {
            if (e8.getCause() instanceof C0974v0) {
                throw ((C0974v0) e8.getCause());
            }
            throw new C0974v0(e8.getMessage(), e8);
        } catch (RuntimeException e9) {
            if (e9.getCause() instanceof C0974v0) {
                throw ((C0974v0) e9.getCause());
            }
            throw e9;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u00052", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", J5.f6978a});
        }
        if (i6 == 3) {
            return new K5();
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
        synchronized (K5.class) {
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

    public final String t() {
        return this.zze;
    }

    public final U u() {
        return this.zzf;
    }

    public final String v() {
        return this.zzg;
    }

    public final long w() {
        return this.zzh;
    }

    public final int x() {
        return this.zzi.size();
    }

    public final Map y() {
        return Collections.unmodifiableMap(this.zzi);
    }
}
