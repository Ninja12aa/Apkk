package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.measurement.l4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0887l4 extends AbstractC0863j0 {
    private static final C0887l4 zzp;
    private static volatile I0 zzq;
    private int zzb;
    private String zze;
    private String zzf;
    private String zzg;
    private long zzh;
    private String zzi;
    private String zzj;
    private String zzk;
    private long zzl;
    private A0 zzm;
    private A0 zzn;
    private String zzo;

    static {
        C0887l4 c0887l4 = new C0887l4();
        zzp = c0887l4;
        AbstractC0863j0.o(C0887l4.class, c0887l4);
    }

    public C0887l4() {
        A0 a02 = A0.f6724T;
        this.zzm = a02;
        this.zzn = a02;
        this.zze = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzj = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzk = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzo = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    public static C0857i4 Y() {
        return (C0857i4) zzp.j();
    }

    public static C0887l4 Z() {
        return zzp;
    }

    public final /* synthetic */ void A() {
        this.zzb &= -65;
        this.zzk = zzp.zzk;
    }

    public final /* synthetic */ void B(long j) {
        this.zzb |= 128;
        this.zzl = j;
    }

    public final A0 C() {
        A0 a02 = this.zzm;
        if (!a02.f6725S) {
            this.zzm = a02.b();
        }
        return this.zzm;
    }

    public final A0 D() {
        A0 a02 = this.zzn;
        if (!a02.f6725S) {
            this.zzn = a02.b();
        }
        return this.zzn;
    }

    public final /* synthetic */ void E(String str) {
        this.zzb |= 256;
        this.zzo = str;
    }

    public final /* synthetic */ void F() {
        this.zzb &= -257;
        this.zzo = zzp.zzo;
    }

    public final boolean G() {
        return (this.zzb & 1) != 0;
    }

    public final String H() {
        return this.zze;
    }

    public final boolean I() {
        return (this.zzb & 2) != 0;
    }

    public final String J() {
        return this.zzf;
    }

    public final boolean K() {
        return (this.zzb & 4) != 0;
    }

    public final String L() {
        return this.zzg;
    }

    public final boolean M() {
        return (this.zzb & 8) != 0;
    }

    public final long N() {
        return this.zzh;
    }

    public final boolean O() {
        return (this.zzb & 16) != 0;
    }

    public final String P() {
        return this.zzi;
    }

    public final boolean Q() {
        return (this.zzb & 32) != 0;
    }

    public final String R() {
        return this.zzj;
    }

    public final boolean S() {
        return (this.zzb & 64) != 0;
    }

    public final String T() {
        return this.zzk;
    }

    public final boolean U() {
        return (this.zzb & 128) != 0;
    }

    public final long V() {
        return this.zzl;
    }

    public final boolean W() {
        return (this.zzb & 256) != 0;
    }

    public final String X() {
        return this.zzo;
    }

    public final /* synthetic */ void a0(String str) {
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void b0() {
        this.zzb &= -2;
        this.zze = zzp.zze;
    }

    public final /* synthetic */ void c0(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void d0() {
        this.zzb &= -3;
        this.zzf = zzp.zzf;
    }

    public final /* synthetic */ void e0(String str) {
        this.zzb |= 4;
        this.zzg = str;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzp, "\u0004\u000b\u0000\u0001\u0001\u000b\u000b\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2\u000bဈ\b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", AbstractC0867j4.f7395a, "zzn", AbstractC0877k4.f7416a, "zzo"});
        }
        if (i6 == 3) {
            return new C0887l4();
        }
        if (i6 == 4) {
            return new C0857i4(zzp);
        }
        if (i6 == 5) {
            return zzp;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzq;
        if (i03 != null) {
            return i03;
        }
        synchronized (C0887l4.class) {
            try {
                i02 = zzq;
                if (i02 == null) {
                    i02 = new C0853i0(zzp);
                    zzq = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final /* synthetic */ void t() {
        this.zzb &= -5;
        this.zzg = zzp.zzg;
    }

    public final /* synthetic */ void u(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }

    public final /* synthetic */ void v(String str) {
        this.zzb |= 16;
        this.zzi = str;
    }

    public final /* synthetic */ void w() {
        this.zzb &= -17;
        this.zzi = zzp.zzi;
    }

    public final /* synthetic */ void x(String str) {
        this.zzb |= 32;
        this.zzj = str;
    }

    public final /* synthetic */ void y() {
        this.zzb &= -33;
        this.zzj = zzp.zzj;
    }

    public final /* synthetic */ void z(String str) {
        this.zzb |= 64;
        this.zzk = str;
    }
}
