package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class B4 extends AbstractC0863j0 {
    private static final B4 zzk;
    private static volatile I0 zzl;
    private int zzb;
    private long zzg;
    private float zzh;
    private double zzi;
    private String zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private InterfaceC0956t0 zzj = L0.f7017W;

    static {
        B4 b4 = new B4();
        zzk = b4;
        AbstractC0863j0.o(B4.class, b4);
    }

    public static A4 F() {
        return (A4) zzk.j();
    }

    public final float A() {
        return this.zzh;
    }

    public final boolean B() {
        return (this.zzb & 16) != 0;
    }

    public final double C() {
        return this.zzi;
    }

    public final InterfaceC0956t0 D() {
        return this.zzj;
    }

    public final int E() {
        return this.zzj.size();
    }

    public final /* synthetic */ void G(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void H(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void I() {
        this.zzb &= -3;
        this.zzf = zzk.zzf;
    }

    public final /* synthetic */ void J(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    public final /* synthetic */ void K() {
        this.zzb &= -5;
        this.zzg = 0L;
    }

    public final /* synthetic */ void L(double d4) {
        this.zzb |= 16;
        this.zzi = d4;
    }

    public final /* synthetic */ void M() {
        this.zzb &= -17;
        this.zzi = 0.0d;
    }

    public final void N(B4 b4) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzj;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzj = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        this.zzj.add(b4);
    }

    public final void O(ArrayList arrayList) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzj;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzj = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        M.d(arrayList, this.zzj);
    }

    public final void P() {
        this.zzj = L0.f7017W;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", B4.class});
        }
        if (i6 == 3) {
            return new B4();
        }
        if (i6 == 4) {
            return new A4(zzk);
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
        synchronized (B4.class) {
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

    public final String u() {
        return this.zze;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final String w() {
        return this.zzf;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final long y() {
        return this.zzg;
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
