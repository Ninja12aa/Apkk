package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class O3 extends AbstractC0863j0 {
    private static final O3 zzi;
    private static volatile I0 zzj;
    private int zzb;
    private T3 zze;
    private Q3 zzf;
    private boolean zzg;
    private String zzh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        O3 o32 = new O3();
        zzi = o32;
        AbstractC0863j0.o(O3.class, o32);
    }

    public static O3 B() {
        return zzi;
    }

    public final String A() {
        return this.zzh;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 8;
        this.zzh = str;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i6 == 3) {
            return new O3();
        }
        if (i6 == 4) {
            return new N3(zzi);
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
        synchronized (O3.class) {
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

    public final T3 u() {
        T3 t3 = this.zze;
        return t3 == null ? T3.A() : t3;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final Q3 w() {
        Q3 q32 = this.zzf;
        return q32 == null ? Q3.C() : q32;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final boolean y() {
        return this.zzg;
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
