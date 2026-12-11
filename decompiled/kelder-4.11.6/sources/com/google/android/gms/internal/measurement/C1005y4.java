package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.y4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1005y4 extends AbstractC0863j0 {
    private static final C1005y4 zzm;
    private static volatile I0 zzn;
    private int zzb;
    private InterfaceC0956t0 zze = L0.f7017W;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    static {
        C1005y4 c1005y4 = new C1005y4();
        zzm = c1005y4;
        AbstractC0863j0.o(C1005y4.class, c1005y4);
    }

    public static C0996x4 J() {
        return (C0996x4) zzm.j();
    }

    public final long A() {
        return this.zzg;
    }

    public final boolean B() {
        return (this.zzb & 4) != 0;
    }

    public final long C() {
        return this.zzh;
    }

    public final boolean D() {
        return (this.zzb & 8) != 0;
    }

    public final int E() {
        return this.zzi;
    }

    public final boolean F() {
        return (this.zzb & 32) != 0;
    }

    public final long G() {
        return this.zzk;
    }

    public final boolean H() {
        return (this.zzb & 64) != 0;
    }

    public final long I() {
        return this.zzl;
    }

    public final /* synthetic */ void K(int i5, B4 b4) {
        u();
        this.zze.set(i5, b4);
    }

    public final /* synthetic */ void L(B4 b4) {
        b4.getClass();
        u();
        this.zze.add(b4);
    }

    public final /* synthetic */ void M(Iterable iterable) {
        u();
        M.d(iterable, this.zze);
    }

    public final void N() {
        this.zze = L0.f7017W;
    }

    public final /* synthetic */ void O(int i5) {
        u();
        this.zze.remove(i5);
    }

    public final /* synthetic */ void P(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void Q(long j) {
        this.zzb |= 2;
        this.zzg = j;
    }

    public final /* synthetic */ void R(long j) {
        this.zzb |= 4;
        this.zzh = j;
    }

    public final /* synthetic */ void S(long j) {
        this.zzb |= 16;
        this.zzj = j;
    }

    public final /* synthetic */ void T(long j) {
        this.zzb |= 32;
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
            return new M0(zzm, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zze", B4.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i6 == 3) {
            return new C1005y4();
        }
        if (i6 == 4) {
            return new C0996x4(zzm);
        }
        if (i6 == 5) {
            return zzm;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzn;
        if (i03 != null) {
            return i03;
        }
        synchronized (C1005y4.class) {
            try {
                i02 = zzn;
                if (i02 == null) {
                    i02 = new C0853i0(zzm);
                    zzn = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final /* synthetic */ void t(long j) {
        this.zzb |= 64;
        this.zzl = j;
    }

    public final void u() {
        InterfaceC0956t0 interfaceC0956t0 = this.zze;
        if (((N) interfaceC0956t0).f7042S) {
            return;
        }
        this.zze = android.support.v4.media.session.a.h(interfaceC0956t0);
    }

    public final List v() {
        return this.zze;
    }

    public final int w() {
        return this.zze.size();
    }

    public final B4 x(int i5) {
        return (B4) this.zze.get(i5);
    }

    public final String y() {
        return this.zzf;
    }

    public final boolean z() {
        return (this.zzb & 2) != 0;
    }
}
