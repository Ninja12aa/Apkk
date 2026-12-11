package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class D5 extends AbstractC0863j0 {
    private static final D5 zzl;
    private static volatile I0 zzm;
    private int zzb;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private U zzf = U.f7135T;
    private String zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private InterfaceC0956t0 zzh;
    private InterfaceC0956t0 zzi;
    private boolean zzj;
    private long zzk;

    static {
        D5 d52 = new D5();
        zzl = d52;
        AbstractC0863j0.o(D5.class, d52);
    }

    public D5() {
        L0 l02 = L0.f7017W;
        this.zzh = l02;
        this.zzi = l02;
    }

    public static C5 z() {
        return (C5) zzl.j();
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void B(T t3) {
        t3.getClass();
        this.zzb |= 2;
        this.zzf = t3;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final void D(F5 f52) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzh;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzh = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        this.zzh.add(f52);
    }

    public final void E(String str) {
        str.getClass();
        InterfaceC0956t0 interfaceC0956t0 = this.zzi;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzi = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        this.zzi.add(str);
    }

    public final /* synthetic */ void F(boolean z2) {
        this.zzb |= 8;
        this.zzj = z2;
    }

    public final /* synthetic */ void G(long j) {
        this.zzb |= 16;
        this.zzk = j;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzl, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဈ\u0002\u0002ဈ\u0000\u0003ည\u0001\u0004\u001b\u0005\u001a\bဇ\u0003\tဂ\u0004", new Object[]{"zzb", "zzg", "zze", "zzf", "zzh", F5.class, "zzi", "zzj", "zzk"});
        }
        if (i6 == 3) {
            return new D5();
        }
        if (i6 == 4) {
            return new C5(zzl);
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
        synchronized (D5.class) {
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
        return (this.zzb & 2) != 0;
    }

    public final U v() {
        return this.zzf;
    }

    public final String w() {
        return this.zzg;
    }

    public final InterfaceC0956t0 x() {
        return this.zzh;
    }

    public final long y() {
        return this.zzk;
    }
}
