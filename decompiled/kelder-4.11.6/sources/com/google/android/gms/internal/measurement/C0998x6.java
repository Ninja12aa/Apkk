package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.C0630m;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.gms.internal.measurement.x6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0998x6 extends AbstractC0863j0 {
    private static final C0998x6 zzl;
    private static volatile I0 zzm;
    private int zzb;
    private boolean zzf;
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private InterfaceC0956t0 zzg = L0.f7017W;

    static {
        C0998x6 c0998x6 = new C0998x6();
        zzl = c0998x6;
        AbstractC0863j0.o(C0998x6.class, c0998x6);
    }

    public static C0998x6 v(InputStream inputStream, C0783b0 c0783b0) {
        C0998x6 c0998x6 = zzl;
        X i5 = X.i(inputStream, 4096);
        AbstractC0863j0 i6 = c0998x6.i();
        try {
            N0 a3 = K0.f7001c.a(i6.getClass());
            C0630m c0630m = (C0630m) i5.f7182U;
            if (c0630m == null) {
                c0630m = new C0630m(i5);
            }
            a3.e(i6, c0630m, c0783b0);
            a3.g(i6);
            AbstractC0863j0.r(i6);
            return (C0998x6) i6;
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
            return new M0(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003\u001a\u0004᠌\u0002\u0005ဇ\u0003\u0006ဇ\u0005\u0007ဇ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", J.f6901b, "zzi", "zzk", "zzj"});
        }
        if (i6 == 3) {
            return new C0998x6();
        }
        if (i6 == 4) {
            return new P3(zzl);
        }
        if (i6 == 5) {
            return zzl;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzm;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0998x6.class) {
            try {
                i02 = zzm;
                if (i02 == null) {
                    i02 = new C0853i0(zzl);
                    zzm = i02;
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

    public final boolean u() {
        return this.zzf;
    }
}
