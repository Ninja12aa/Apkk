package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class S3 extends AbstractC0863j0 {
    private static final S3 zzk;
    private static volatile I0 zzl;
    private int zzb;
    private int zze;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private O3 zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        S3 s32 = new S3();
        zzk = s32;
        AbstractC0863j0.o(S3.class, s32);
    }

    public static R3 B() {
        return (R3) zzk.j();
    }

    public final boolean A() {
        return this.zzj;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i6 == 3) {
            return new S3();
        }
        if (i6 == 4) {
            return new R3(zzk);
        }
        if (i6 == 5) {
            return zzk;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzl;
        if (i03 != null) {
            return i03;
        }
        synchronized (S3.class) {
            try {
                i02 = zzl;
                if (i02 == null) {
                    i02 = new C0853i0(zzk);
                    zzl = i02;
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

    public final int u() {
        return this.zze;
    }

    public final String v() {
        return this.zzf;
    }

    public final O3 w() {
        O3 o32 = this.zzg;
        return o32 == null ? O3.B() : o32;
    }

    public final boolean x() {
        return this.zzh;
    }

    public final boolean y() {
        return this.zzi;
    }

    public final boolean z() {
        return (this.zzb & 32) != 0;
    }
}
