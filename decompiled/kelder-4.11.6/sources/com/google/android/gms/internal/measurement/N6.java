package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class N6 extends AbstractC0863j0 {
    private static final N6 zzj;
    private static volatile I0 zzk;
    private int zzb;
    private long zzh;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private U zzf = U.f7135T;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private InterfaceC0956t0 zzi = L0.f7017W;

    static {
        N6 n6 = new N6();
        zzj = n6;
        AbstractC0863j0.o(N6.class, n6);
    }

    public static N6 A() {
        return zzj;
    }

    public static M6 z() {
        return (M6) zzj.j();
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void C(U u3) {
        u3.getClass();
        this.zzb |= 2;
        this.zzf = u3;
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void E(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }

    public final void F(P6 p6) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzi;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzi = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        this.zzi.add(p6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", P6.class});
        }
        if (i6 == 3) {
            return new N6();
        }
        if (i6 == 4) {
            return new M6(zzj);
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
        synchronized (N6.class) {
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

    public final InterfaceC0956t0 x() {
        return this.zzi;
    }

    public final int y() {
        return this.zzi.size();
    }
}
