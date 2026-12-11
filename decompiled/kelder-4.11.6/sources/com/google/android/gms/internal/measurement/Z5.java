package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* loaded from: classes.dex */
public final class Z5 extends AbstractC0863j0 {
    private static final Z5 zzg;
    private static volatile I0 zzh;
    private int zzb;
    private InterfaceC0956t0 zze = L0.f7017W;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        Z5 z52 = new Z5();
        zzg = z52;
        AbstractC0863j0.o(Z5.class, z52);
    }

    public static Z5 u() {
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
            return new M0(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new Z5();
        }
        if (i6 == 4) {
            return new Y5(zzg);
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
        synchronized (Z5.class) {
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

    public final List t() {
        return this.zze;
    }

    public final void v(String str) {
        InterfaceC0956t0 interfaceC0956t0 = this.zze;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zze = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        this.zze.add(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
    }

    public final /* synthetic */ void w(String str) {
        this.zzb |= 1;
        this.zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }
}
