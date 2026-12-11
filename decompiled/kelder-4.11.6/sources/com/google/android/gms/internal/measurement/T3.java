package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class T3 extends AbstractC0863j0 {
    private static final T3 zzi;
    private static volatile I0 zzj;
    private int zzb;
    private int zze;
    private boolean zzg;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private InterfaceC0956t0 zzh = L0.f7017W;

    static {
        T3 t3 = new T3();
        zzi = t3;
        AbstractC0863j0.o(T3.class, t3);
    }

    public static T3 A() {
        return zzi;
    }

    public final int B() {
        int i5;
        switch (this.zze) {
            case 0:
                i5 = 1;
                break;
            case 1:
                i5 = 2;
                break;
            case 2:
                i5 = 3;
                break;
            case 3:
                i5 = 4;
                break;
            case 4:
                i5 = 5;
                break;
            case 5:
                i5 = 6;
                break;
            case 6:
                i5 = 7;
                break;
            default:
                i5 = 0;
                break;
        }
        if (i5 == 0) {
            return 1;
        }
        return i5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zze", J.f6903d, "zzf", "zzg", "zzh"});
        }
        if (i6 == 3) {
            return new T3();
        }
        if (i6 == 4) {
            return new P3(zzi);
        }
        if (i6 == 5) {
            return zzi;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzj;
        if (i03 != null) {
            return i03;
        }
        synchronized (T3.class) {
            try {
                i02 = zzj;
                if (i02 == null) {
                    i02 = new C0853i0(zzi);
                    zzj = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final String v() {
        return this.zzf;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final boolean x() {
        return this.zzg;
    }

    public final InterfaceC0956t0 y() {
        return this.zzh;
    }

    public final int z() {
        return this.zzh.size();
    }
}
