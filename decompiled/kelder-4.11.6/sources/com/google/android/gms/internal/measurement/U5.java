package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class U5 extends AbstractC0863j0 {
    private static final U5 zzo;
    private static volatile I0 zzp;
    private int zzb;
    private boolean zzf;
    private InterfaceC0956t0 zzh;
    private InterfaceC0956t0 zzi;
    private InterfaceC0912o0 zzj;
    private V5 zzk;
    private boolean zzl;
    private boolean zzm;
    private R5 zzn;
    private U zze = U.f7135T;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        U5 u5 = new U5();
        zzo = u5;
        AbstractC0863j0.o(U5.class, u5);
    }

    public U5() {
        L0 l02 = L0.f7017W;
        this.zzh = l02;
        this.zzi = l02;
        this.zzj = C0873k0.f7406W;
    }

    public static U5 t() {
        return zzo;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzo, "\u0004\n\u0000\u0001\u0001\f\n\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005\u001a\u0007ࠬ\bဉ\u0003\nဇ\u0004\u000bဇ\u0005\fဉ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", J.f6901b, "zzk", "zzl", "zzm", "zzn"});
        }
        if (i6 == 3) {
            return new U5();
        }
        if (i6 == 4) {
            return new P3(zzo);
        }
        if (i6 == 5) {
            return zzo;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzp;
        if (i03 != null) {
            return i03;
        }
        synchronized (U5.class) {
            try {
                i02 = zzp;
                if (i02 == null) {
                    i02 = new C0853i0(zzo);
                    zzp = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }
}
