package com.google.android.gms.internal.measurement;

import android.os.Build;
import com.facebook.appevents.codeless.internal.Constants;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* loaded from: classes.dex */
public final class G4 extends AbstractC0863j0 {
    private static final G4 zzaw;
    private static volatile I0 zzax;
    private long zzA;
    private int zzB;
    private String zzC;
    private String zzD;
    private boolean zzE;
    private InterfaceC0956t0 zzF;
    private String zzG;
    private int zzH;
    private int zzI;
    private int zzJ;
    private String zzK;
    private long zzL;
    private long zzM;
    private String zzN;
    private String zzO;
    private int zzP;
    private String zzQ;
    private H4 zzR;
    private InterfaceC0912o0 zzS;
    private long zzT;
    private long zzU;
    private String zzV;
    private String zzW;
    private int zzX;
    private boolean zzY;
    private String zzZ;
    private boolean zzaa;
    private C4 zzab;
    private String zzac;
    private InterfaceC0956t0 zzad;
    private String zzae;
    private long zzaf;
    private boolean zzag;
    private String zzah;
    private boolean zzai;
    private String zzaj;
    private int zzak;
    private String zzal;
    private C0916o4 zzam;
    private int zzan;
    private C0887l4 zzao;
    private String zzap;
    private N4 zzaq;
    private long zzar;
    private String zzas;
    private C0969u4 zzat;
    private String zzau;
    private InterfaceC0956t0 zzav;
    private int zzb;
    private int zze;
    private int zzf;
    private InterfaceC0956t0 zzg;
    private InterfaceC0956t0 zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private String zzn;
    private String zzo;
    private String zzp;
    private String zzq;
    private int zzr;
    private String zzs;
    private String zzt;
    private String zzu;
    private long zzv;
    private long zzw;
    private String zzx;
    private boolean zzy;
    private String zzz;

    static {
        G4 g42 = new G4();
        zzaw = g42;
        AbstractC0863j0.o(G4.class, g42);
    }

    public G4() {
        L0 l02 = L0.f7017W;
        this.zzg = l02;
        this.zzh = l02;
        this.zzn = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzo = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzp = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzq = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzs = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzt = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzu = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzx = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzz = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzC = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzD = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzF = l02;
        this.zzG = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzK = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzN = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzO = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzQ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzS = C0873k0.f7406W;
        this.zzV = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzW = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzZ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzac = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzad = l02;
        this.zzae = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzah = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzaj = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzal = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzap = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzas = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzau = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zzav = l02;
    }

    public static F4 Y() {
        return (F4) zzaw.j();
    }

    public static F4 Z(G4 g42) {
        AbstractC0843h0 j = zzaw.j();
        j.i(g42);
        return (F4) j;
    }

    public final boolean A() {
        return (this.zzb & 131072) != 0;
    }

    public final String A0() {
        return this.zzac;
    }

    public final /* synthetic */ void A1(long j) {
        this.zzb |= 16384;
        this.zzv = j;
    }

    public final boolean B() {
        return this.zzy;
    }

    public final boolean B0() {
        return (this.zze & 32768) != 0;
    }

    public final /* synthetic */ void B1() {
        this.zzb |= 32768;
        this.zzw = 161000L;
    }

    public final String C() {
        return this.zzz;
    }

    public final long C0() {
        return this.zzaf;
    }

    public final /* synthetic */ void C1(String str) {
        str.getClass();
        this.zzb |= 65536;
        this.zzx = str;
    }

    public final boolean D() {
        return (this.zzb & 524288) != 0;
    }

    public final boolean D0() {
        return this.zzag;
    }

    public final /* synthetic */ void D1() {
        this.zzb &= -65537;
        this.zzx = zzaw.zzx;
    }

    public final long E() {
        return this.zzA;
    }

    public final boolean E0() {
        return (this.zze & 131072) != 0;
    }

    public final /* synthetic */ void E1(boolean z2) {
        this.zzb |= 131072;
        this.zzy = z2;
    }

    public final boolean F() {
        return (this.zzb & 1048576) != 0;
    }

    public final String F0() {
        return this.zzah;
    }

    public final /* synthetic */ void F1() {
        this.zzb &= -131073;
        this.zzy = false;
    }

    public final int G() {
        return this.zzB;
    }

    public final boolean G0() {
        return (this.zze & 262144) != 0;
    }

    public final /* synthetic */ void G1(String str) {
        this.zzb |= 262144;
        this.zzz = str;
    }

    public final String H() {
        return this.zzC;
    }

    public final boolean H0() {
        return this.zzai;
    }

    public final /* synthetic */ void H1() {
        this.zzb &= -262145;
        this.zzz = zzaw.zzz;
    }

    public final String I() {
        return this.zzD;
    }

    public final boolean I0() {
        return (this.zze & 524288) != 0;
    }

    public final /* synthetic */ void I1(long j) {
        this.zzb |= 524288;
        this.zzA = j;
    }

    public final boolean J() {
        return (this.zzb & 8388608) != 0;
    }

    public final String J0() {
        return this.zzaj;
    }

    public final /* synthetic */ void J1(int i5) {
        this.zzb |= 1048576;
        this.zzB = i5;
    }

    public final boolean K() {
        return this.zzE;
    }

    public final int K0() {
        return this.zzak;
    }

    public final /* synthetic */ void K1(String str) {
        this.zzb |= 2097152;
        this.zzC = str;
    }

    public final InterfaceC0956t0 L() {
        return this.zzF;
    }

    public final boolean L0() {
        return (this.zze & 4194304) != 0;
    }

    public final /* synthetic */ void L1() {
        this.zzb &= -2097153;
        this.zzC = zzaw.zzC;
    }

    public final String M() {
        return this.zzG;
    }

    public final C0916o4 M0() {
        C0916o4 c0916o4 = this.zzam;
        return c0916o4 == null ? C0916o4.B() : c0916o4;
    }

    public final /* synthetic */ void M1(String str) {
        str.getClass();
        this.zzb |= 4194304;
        this.zzD = str;
    }

    public final boolean N() {
        return (this.zzb & 33554432) != 0;
    }

    public final boolean N0() {
        return (this.zze & 8388608) != 0;
    }

    public final /* synthetic */ void N1() {
        this.zzb |= 8388608;
        this.zzE = false;
    }

    public final int O() {
        return this.zzH;
    }

    public final int O0() {
        return this.zzan;
    }

    public final void O1(ArrayList arrayList) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzF;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzF = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        M.d(arrayList, this.zzF);
    }

    public final boolean P() {
        return (this.zzb & 536870912) != 0;
    }

    public final boolean P0() {
        return (this.zze & 16777216) != 0;
    }

    public final void P1() {
        this.zzF = L0.f7017W;
    }

    public final long Q() {
        return this.zzL;
    }

    public final C0887l4 Q0() {
        C0887l4 c0887l4 = this.zzao;
        return c0887l4 == null ? C0887l4.Z() : c0887l4;
    }

    public final /* synthetic */ void Q1(String str) {
        this.zzb |= 16777216;
        this.zzG = str;
    }

    public final boolean R() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final boolean R0() {
        return (this.zze & 67108864) != 0;
    }

    public final /* synthetic */ void R1(int i5) {
        this.zzb |= 33554432;
        this.zzH = i5;
    }

    public final String S() {
        return this.zzN;
    }

    public final N4 S0() {
        N4 n4 = this.zzaq;
        return n4 == null ? N4.v() : n4;
    }

    public final /* synthetic */ void S1() {
        this.zzb &= -268435457;
        this.zzK = zzaw.zzK;
    }

    public final boolean T() {
        return (this.zzb & 1) != 0;
    }

    public final int T0() {
        return this.zzf;
    }

    public final List T1() {
        return this.zzg;
    }

    public final boolean U() {
        return (this.zze & 134217728) != 0;
    }

    public final /* synthetic */ void U0(long j) {
        this.zzb |= 536870912;
        this.zzL = j;
    }

    public final void U1() {
        InterfaceC0956t0 interfaceC0956t0 = this.zzg;
        if (((N) interfaceC0956t0).f7042S) {
            return;
        }
        this.zzg = android.support.v4.media.session.a.h(interfaceC0956t0);
    }

    public final long V() {
        return this.zzar;
    }

    public final /* synthetic */ void V0(String str) {
        str.getClass();
        this.zzb |= Integer.MIN_VALUE;
        this.zzN = str;
    }

    public final void V1() {
        InterfaceC0956t0 interfaceC0956t0 = this.zzh;
        if (((N) interfaceC0956t0).f7042S) {
            return;
        }
        this.zzh = android.support.v4.media.session.a.h(interfaceC0956t0);
    }

    public final boolean W() {
        return (this.zze & 536870912) != 0;
    }

    public final /* synthetic */ void W0() {
        this.zzb &= Integer.MAX_VALUE;
        this.zzN = zzaw.zzN;
    }

    public final void W1(List list) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzav;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzav = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        M.d(list, this.zzav);
    }

    public final C0969u4 X() {
        C0969u4 c0969u4 = this.zzat;
        return c0969u4 == null ? C0969u4.v() : c0969u4;
    }

    public final /* synthetic */ void X0(int i5) {
        this.zze |= 2;
        this.zzP = i5;
    }

    public final int X1() {
        return this.zzg.size();
    }

    public final void Y0(List list) {
        RandomAccess randomAccess = this.zzS;
        if (!((N) randomAccess).f7042S) {
            C0873k0 c0873k0 = (C0873k0) randomAccess;
            int i5 = c0873k0.f7408U;
            this.zzS = c0873k0.k(i5 + i5);
        }
        M.d(list, this.zzS);
    }

    public final C1005y4 Y1(int i5) {
        return (C1005y4) this.zzg.get(i5);
    }

    public final /* synthetic */ void Z0(long j) {
        this.zze |= 16;
        this.zzT = j;
    }

    public final InterfaceC0956t0 Z1() {
        return this.zzh;
    }

    public final /* synthetic */ void a0() {
        this.zzb |= 1;
        this.zzf = 1;
    }

    public final /* synthetic */ void a1(long j) {
        this.zze |= 32;
        this.zzU = j;
    }

    public final int a2() {
        return this.zzh.size();
    }

    public final /* synthetic */ void b0(int i5, C1005y4 c1005y4) {
        U1();
        this.zzg.set(i5, c1005y4);
    }

    public final /* synthetic */ void b1(String str) {
        this.zze |= 128;
        this.zzW = str;
    }

    public final P4 b2(int i5) {
        return (P4) this.zzh.get(i5);
    }

    public final /* synthetic */ void c0(C1005y4 c1005y4) {
        U1();
        this.zzg.add(c1005y4);
    }

    public final /* synthetic */ void c1(String str) {
        str.getClass();
        this.zze |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
        this.zzac = str;
    }

    public final boolean c2() {
        return (this.zzb & 2) != 0;
    }

    public final /* synthetic */ void d0(List list) {
        U1();
        M.d(list, this.zzg);
    }

    public final /* synthetic */ void d1() {
        this.zze &= -8193;
        this.zzac = zzaw.zzac;
    }

    public final long d2() {
        return this.zzi;
    }

    public final void e0() {
        this.zzg = L0.f7017W;
    }

    public final void e1(Set set) {
        InterfaceC0956t0 interfaceC0956t0 = this.zzad;
        if (!((N) interfaceC0956t0).f7042S) {
            this.zzad = android.support.v4.media.session.a.h(interfaceC0956t0);
        }
        M.d(set, this.zzad);
    }

    public final boolean e2() {
        return (this.zzb & 4) != 0;
    }

    public final /* synthetic */ void f0(int i5) {
        U1();
        this.zzg.remove(i5);
    }

    public final /* synthetic */ void f1(String str) {
        str.getClass();
        this.zze |= 16384;
        this.zzae = str;
    }

    public final long f2() {
        return this.zzj;
    }

    public final /* synthetic */ void g0(int i5, P4 p42) {
        V1();
        this.zzh.set(i5, p42);
    }

    public final /* synthetic */ void g1(long j) {
        this.zze |= 32768;
        this.zzaf = j;
    }

    public final boolean g2() {
        return (this.zzb & 8) != 0;
    }

    public final /* synthetic */ void h0(P4 p42) {
        V1();
        this.zzh.add(p42);
    }

    public final /* synthetic */ void h1(boolean z2) {
        this.zze |= 65536;
        this.zzag = z2;
    }

    public final long h2() {
        return this.zzk;
    }

    public final /* synthetic */ void i0(int i5) {
        V1();
        this.zzh.remove(i5);
    }

    public final /* synthetic */ void i1(String str) {
        this.zze |= 131072;
        this.zzah = str;
    }

    public final boolean i2() {
        return (this.zzb & 16) != 0;
    }

    public final /* synthetic */ void j0(long j) {
        this.zzb |= 2;
        this.zzi = j;
    }

    public final /* synthetic */ void j1(boolean z2) {
        this.zze |= 262144;
        this.zzai = z2;
    }

    public final long j2() {
        return this.zzl;
    }

    public final /* synthetic */ void k0() {
        this.zzb &= -3;
        this.zzi = 0L;
    }

    public final /* synthetic */ void k1(String str) {
        str.getClass();
        this.zze |= 524288;
        this.zzaj = str;
    }

    public final boolean k2() {
        return (this.zzb & 32) != 0;
    }

    public final /* synthetic */ void l0(long j) {
        this.zzb |= 4;
        this.zzj = j;
    }

    public final /* synthetic */ void l1(int i5) {
        this.zze |= 1048576;
        this.zzak = i5;
    }

    public final long l2() {
        return this.zzm;
    }

    public final /* synthetic */ void m0(long j) {
        this.zzb |= 8;
        this.zzk = j;
    }

    public final /* synthetic */ void m1(C0916o4 c0916o4) {
        this.zzam = c0916o4;
        this.zze |= 4194304;
    }

    public final String m2() {
        return this.zzn;
    }

    public final /* synthetic */ void n0(long j) {
        this.zzb |= 16;
        this.zzl = j;
    }

    public final /* synthetic */ void n1(int i5) {
        this.zze |= 8388608;
        this.zzan = i5;
    }

    public final String n2() {
        return this.zzo;
    }

    public final /* synthetic */ void o0() {
        this.zzb &= -17;
        this.zzl = 0L;
    }

    public final /* synthetic */ void o1(C0887l4 c0887l4) {
        this.zzao = c0887l4;
        this.zze |= 16777216;
    }

    public final String o2() {
        return this.zzp;
    }

    public final /* synthetic */ void p0(long j) {
        this.zzb |= 32;
        this.zzm = j;
    }

    public final /* synthetic */ void p1(N4 n4) {
        this.zzaq = n4;
        this.zze |= 67108864;
    }

    public final String p2() {
        return this.zzq;
    }

    public final /* synthetic */ void q0() {
        this.zzb &= -33;
        this.zzm = 0L;
    }

    public final /* synthetic */ void q1(long j) {
        this.zze |= 134217728;
        this.zzar = j;
    }

    public final boolean q2() {
        return (this.zzb & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0;
    }

    public final /* synthetic */ void r0() {
        this.zzb |= 64;
        this.zzn = Constants.PLATFORM;
    }

    public final /* synthetic */ void r1(C0969u4 c0969u4) {
        this.zzat = c0969u4;
        this.zze |= 536870912;
    }

    public final int r2() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0863j0
    public final Object s(int i5) {
        I0 i02;
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new M0(zzaw, "\u0004E\u0000\u0002\u0001YE\u0000\u0006\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=Xဈ>Y\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", C1005y4.class, "zzh", P4.class, "zzi", "zzj", "zzk", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzl", "zzE", "zzF", C0934q4.class, "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", J.f6907h, "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", I3.class});
        }
        if (i6 == 3) {
            return new G4();
        }
        if (i6 == 4) {
            return new F4(zzaw);
        }
        if (i6 == 5) {
            return zzaw;
        }
        if (i6 != 6) {
            throw null;
        }
        I0 i03 = zzax;
        if (i03 != null) {
            return i03;
        }
        synchronized (G4.class) {
            try {
                i02 = zzax;
                if (i02 == null) {
                    i02 = new C0853i0(zzaw);
                    zzax = i02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i02;
    }

    public final /* synthetic */ void s0(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzo = str;
    }

    public final /* synthetic */ void s1(String str) {
        this.zze |= 1073741824;
        this.zzau = str;
    }

    public final String s2() {
        return this.zzs;
    }

    public final String t() {
        return this.zzt;
    }

    public final boolean t0() {
        return (this.zze & 2) != 0;
    }

    public final /* synthetic */ void t1() {
        String str = Build.MODEL;
        str.getClass();
        this.zzb |= 256;
        this.zzp = str;
    }

    public final String u() {
        return this.zzu;
    }

    public final int u0() {
        return this.zzP;
    }

    public final /* synthetic */ void u1() {
        this.zzb &= -257;
        this.zzp = zzaw.zzp;
    }

    public final boolean v() {
        return (this.zzb & 16384) != 0;
    }

    public final boolean v0() {
        return (this.zze & 16) != 0;
    }

    public final /* synthetic */ void v1(String str) {
        str.getClass();
        this.zzb |= 512;
        this.zzq = str;
    }

    public final long w() {
        return this.zzv;
    }

    public final long w0() {
        return this.zzT;
    }

    public final /* synthetic */ void w1(int i5) {
        this.zzb |= UserMetadata.MAX_ATTRIBUTE_SIZE;
        this.zzr = i5;
    }

    public final boolean x() {
        return (this.zzb & 32768) != 0;
    }

    public final boolean x0() {
        return (this.zze & 128) != 0;
    }

    public final /* synthetic */ void x1(String str) {
        str.getClass();
        this.zzb |= 2048;
        this.zzs = str;
    }

    public final long y() {
        return this.zzw;
    }

    public final String y0() {
        return this.zzW;
    }

    public final /* synthetic */ void y1(String str) {
        str.getClass();
        this.zzb |= 4096;
        this.zzt = str;
    }

    public final String z() {
        return this.zzx;
    }

    public final boolean z0() {
        return (this.zze & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0;
    }

    public final /* synthetic */ void z1(String str) {
        str.getClass();
        this.zzb |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
        this.zzu = str;
    }
}
