package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class I3 extends AbstractC0863j0 {
    private static final I3 zzi;
    private static volatile I0 zzj;
    private int zzb;
    private boolean zzf;
    private long zzh;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        I3 i32 = new I3();
        zzi = i32;
        AbstractC0863j0.o(I3.class, i32);
    }

    public static H3 t() {
        return (H3) zzi.j();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i6 == 3) {
            return new I3();
        }
        if (i6 == 4) {
            return new H3(zzi);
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
        synchronized (I3.class) {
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

    public final /* synthetic */ void u(String str) {
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void v() {
        this.zzb |= 2;
        this.zzf = true;
    }

    public final /* synthetic */ void w(String str) {
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void x(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }
}
