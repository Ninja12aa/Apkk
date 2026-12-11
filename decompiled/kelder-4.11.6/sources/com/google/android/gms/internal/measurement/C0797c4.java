package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.c4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0797c4 extends AbstractC0863j0 {
    private static final C0797c4 zzw;
    private static volatile I0 zzx;
    private int zzb;
    private long zze;
    private String zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private int zzg;
    private InterfaceC0956t0 zzh;
    private InterfaceC0956t0 zzi;
    private InterfaceC0956t0 zzj;
    private String zzk;
    private boolean zzl;
    private InterfaceC0956t0 zzm;
    private InterfaceC0956t0 zzn;
    private String zzo;
    private String zzp;
    private X3 zzq;
    private C0817e4 zzr;
    private C0847h4 zzs;
    private C0827f4 zzt;
    private C0807d4 zzu;
    private InterfaceC0912o0 zzv;

    static {
        C0797c4 c0797c4 = new C0797c4();
        zzw = c0797c4;
        AbstractC0863j0.o(C0797c4.class, c0797c4);
    }

    public C0797c4() {
        L0 l02 = L0.f7017W;
        this.zzh = l02;
        this.zzi = l02;
        this.zzj = l02;
        this.zzk = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzm = l02;
        this.zzn = l02;
        this.zzo = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzp = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzv = C0873k0.f7406W;
    }

    public static C0787b4 K() {
        return (C0787b4) zzw.j();
    }

    public static C0797c4 L() {
        return zzw;
    }

    public final List A() {
        return this.zzj;
    }

    public final InterfaceC0956t0 B() {
        return this.zzm;
    }

    public final int C() {
        return this.zzm.size();
    }

    public final InterfaceC0956t0 D() {
        return this.zzn;
    }

    public final String E() {
        return this.zzo;
    }

    public final boolean F() {
        return (this.zzb & 128) != 0;
    }

    public final X3 G() {
        X3 x32 = this.zzq;
        return x32 == null ? X3.z() : x32;
    }

    public final boolean H() {
        return (this.zzb & 512) != 0;
    }

    public final C0847h4 I() {
        C0847h4 c0847h4 = this.zzs;
        return c0847h4 == null ? C0847h4.v() : c0847h4;
    }

    public final InterfaceC0912o0 J() {
        return this.zzv;
    }

    public final void M(int i5, C0777a4 c0777a4) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzi;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzi = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        this.zzi.set(i5, c0777a4);
    }

    public final void N() {
        this.zzj = L0.f7017W;
    }

    public final void O() {
        this.zzm = L0.f7017W;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzw, "\u0004\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0006\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b\u0014+", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", C0837g4.class, "zzi", C0777a4.class, "zzj", K3.class, "zzk", "zzl", "zzm", S4.class, "zzn", Y3.class, "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
        }
        if (i6 == 3) {
            return new C0797c4();
        }
        if (i6 == 4) {
            return new C0787b4(zzw);
        }
        if (i6 == 5) {
            return zzw;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzx;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0797c4.class) {
            try {
                i02 = zzx;
                if (i02 == null) {
                    i02 = new C0853i0(zzw);
                    zzx = i02;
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

    public final long u() {
        return this.zze;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final String w() {
        return this.zzf;
    }

    public final InterfaceC0956t0 x() {
        return this.zzh;
    }

    public final int y() {
        return this.zzi.size();
    }

    public final C0777a4 z(int i5) {
        return (C0777a4) this.zzi.get(i5);
    }
}
