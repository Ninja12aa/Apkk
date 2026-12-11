package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* loaded from: classes.dex */
public final class M3 extends AbstractC0863j0 {
    private static final M3 zzm;
    private static volatile I0 zzn;
    private int zzb;
    private int zze;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private InterfaceC0956t0 zzg = L0.f7017W;
    private boolean zzh;
    private Q3 zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        M3 m32 = new M3();
        zzm = m32;
        AbstractC0863j0.o(M3.class, m32);
    }

    public static L3 F() {
        return (L3) zzm.j();
    }

    public final Q3 A() {
        Q3 q32 = this.zzi;
        return q32 == null ? Q3.C() : q32;
    }

    public final boolean B() {
        return this.zzj;
    }

    public final boolean C() {
        return this.zzk;
    }

    public final boolean D() {
        return (this.zzb & 64) != 0;
    }

    public final boolean E() {
        return this.zzl;
    }

    public final /* synthetic */ void G(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void H(int i5, O3 o32) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzg;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzg = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        this.zzg.set(i5, o32);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzm, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", O3.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i6 == 3) {
            return new M3();
        }
        if (i6 == 4) {
            return new L3(zzm);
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
        synchronized (M3.class) {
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

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zze;
    }

    public final String v() {
        return this.zzf;
    }

    public final List w() {
        return this.zzg;
    }

    public final int x() {
        return this.zzg.size();
    }

    public final O3 y(int i5) {
        return (O3) this.zzg.get(i5);
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
