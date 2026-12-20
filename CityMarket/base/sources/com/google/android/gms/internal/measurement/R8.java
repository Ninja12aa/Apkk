package com.google.android.gms.internal.measurement;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R8 extends O1 implements InterfaceC1823q2 {
    private static final R8 zzaw;
    private int zzA;
    private String zzB;
    private String zzC;
    private boolean zzD;
    private Y1 zzE;
    private String zzF;
    private int zzG;
    private int zzH;
    private int zzI;
    private String zzJ;
    private long zzK;
    private long zzL;
    private String zzM;
    private String zzN;
    private int zzO;
    private String zzP;
    private U8 zzQ;
    private T1 zzR;
    private long zzS;
    private long zzT;
    private String zzU;
    private String zzV;
    private int zzW;
    private boolean zzX;
    private String zzY;
    private boolean zzZ;
    private M8 zzaa;
    private String zzab;
    private Y1 zzac;
    private String zzad;
    private long zzae;
    private boolean zzaf;
    private String zzag;
    private boolean zzah;
    private String zzai;
    private int zzaj;
    private String zzak;
    private C1879t8 zzal;
    private int zzam;
    private C1812p8 zzan;
    private String zzao;
    private C1610d9 zzap;
    private long zzaq;
    private String zzar;
    private B8 zzas;
    private String zzat;
    private Y1 zzau;
    private long zzav;
    private int zzb;
    private int zzd;
    private int zze;
    private Y1 zzf;
    private Y1 zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private String zzm;
    private String zzn;
    private String zzo;
    private String zzp;
    private int zzq;
    private String zzr;
    private String zzs;
    private String zzt;
    private long zzu;
    private long zzv;
    private String zzw;
    private boolean zzx;
    private String zzy;
    private long zzz;

    static {
        R8 r10 = new R8();
        zzaw = r10;
        O1.t(R8.class, r10);
    }

    private R8() {
        A2 a10 = A2.f17269e;
        this.zzf = a10;
        this.zzg = a10;
        this.zzm = "";
        this.zzn = "";
        this.zzo = "";
        this.zzp = "";
        this.zzr = "";
        this.zzs = "";
        this.zzt = "";
        this.zzw = "";
        this.zzy = "";
        this.zzB = "";
        this.zzC = "";
        this.zzE = a10;
        this.zzF = "";
        this.zzJ = "";
        this.zzM = "";
        this.zzN = "";
        this.zzP = "";
        this.zzR = P1.f17628e;
        this.zzU = "";
        this.zzV = "";
        this.zzY = "";
        this.zzab = "";
        this.zzac = a10;
        this.zzad = "";
        this.zzag = "";
        this.zzai = "";
        this.zzak = "";
        this.zzao = "";
        this.zzar = "";
        this.zzat = "";
        this.zzau = a10;
    }

    public static Q8 e0() {
        return (Q8) zzaw.o();
    }

    public static Q8 f0(R8 r10) {
        J1 j1O = zzaw.o();
        j1O.q(r10);
        return (Q8) j1O;
    }

    public final boolean A() {
        return (this.zzb & Http2.INITIAL_MAX_FRAME_SIZE) != 0;
    }

    public final T1 A0() {
        return this.zzR;
    }

    public final /* synthetic */ void A1(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 512;
        this.zzp = str;
    }

    public final long B() {
        return this.zzu;
    }

    public final int B0() {
        return this.zzR.size();
    }

    public final /* synthetic */ void B1(int i10) {
        this.zzb |= 1024;
        this.zzq = i10;
    }

    public final boolean C() {
        return (this.zzb & RecognitionOptions.TEZ_CODE) != 0;
    }

    public final boolean C0() {
        return (this.zzd & 16) != 0;
    }

    public final /* synthetic */ void C1(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2048;
        this.zzr = str;
    }

    public final long D() {
        return this.zzv;
    }

    public final long D0() {
        return this.zzS;
    }

    public final /* synthetic */ void D1(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4096;
        this.zzs = str;
    }

    public final String E() {
        return this.zzw;
    }

    public final boolean E0() {
        return (this.zzd & 128) != 0;
    }

    public final /* synthetic */ void E1(String str) {
        Objects.requireNonNull(str);
        this.zzb |= Segment.SIZE;
        this.zzt = str;
    }

    public final boolean F() {
        return (this.zzb & 131072) != 0;
    }

    public final String F0() {
        return this.zzV;
    }

    public final /* synthetic */ void F1(long j10) {
        this.zzb |= Http2.INITIAL_MAX_FRAME_SIZE;
        this.zzu = j10;
    }

    public final boolean G() {
        return this.zzx;
    }

    public final boolean G0() {
        return (this.zzd & Segment.SIZE) != 0;
    }

    public final /* synthetic */ void G1() {
        this.zzb |= RecognitionOptions.TEZ_CODE;
        this.zzv = 192000L;
    }

    public final String H() {
        return this.zzy;
    }

    public final String H0() {
        return this.zzab;
    }

    public final /* synthetic */ void H1(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 65536;
        this.zzw = str;
    }

    public final boolean I() {
        return (this.zzb & 524288) != 0;
    }

    public final boolean I0() {
        return (this.zzd & RecognitionOptions.TEZ_CODE) != 0;
    }

    public final /* synthetic */ void I1() {
        this.zzb &= -65537;
        this.zzw = zzaw.zzw;
    }

    public final long J() {
        return this.zzz;
    }

    public final long J0() {
        return this.zzae;
    }

    public final /* synthetic */ void J1(boolean z10) {
        this.zzb |= 131072;
        this.zzx = z10;
    }

    public final boolean K() {
        return (this.zzb & 1048576) != 0;
    }

    public final boolean K0() {
        return (this.zzd & 131072) != 0;
    }

    public final /* synthetic */ void K1() {
        this.zzb &= -131073;
        this.zzx = false;
    }

    public final int L() {
        return this.zzA;
    }

    public final String L0() {
        return this.zzag;
    }

    public final /* synthetic */ void L1(String str) {
        this.zzb |= 262144;
        this.zzy = str;
    }

    public final String M() {
        return this.zzB;
    }

    public final boolean M0() {
        return (this.zzd & 262144) != 0;
    }

    public final /* synthetic */ void M1() {
        this.zzb &= -262145;
        this.zzy = zzaw.zzy;
    }

    public final String N() {
        return this.zzC;
    }

    public final boolean N0() {
        return this.zzah;
    }

    public final /* synthetic */ void N1(long j10) {
        this.zzb |= 524288;
        this.zzz = j10;
    }

    public final boolean O() {
        return (this.zzb & 8388608) != 0;
    }

    public final boolean O0() {
        return (this.zzd & 524288) != 0;
    }

    public final /* synthetic */ void O1(int i10) {
        this.zzb |= 1048576;
        this.zzA = i10;
    }

    public final boolean P() {
        return this.zzD;
    }

    public final String P0() {
        return this.zzai;
    }

    public final /* synthetic */ void P1(String str) {
        this.zzb |= 2097152;
        this.zzB = str;
    }

    public final Y1 Q() {
        return this.zzE;
    }

    public final int Q0() {
        return this.zzaj;
    }

    public final /* synthetic */ void Q1() {
        this.zzb &= -2097153;
        this.zzB = zzaw.zzB;
    }

    public final String R() {
        return this.zzF;
    }

    public final boolean R0() {
        return (this.zzd & 4194304) != 0;
    }

    public final /* synthetic */ void R1(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4194304;
        this.zzC = str;
    }

    public final boolean S() {
        return (this.zzb & 33554432) != 0;
    }

    public final C1879t8 S0() {
        C1879t8 c1879t8 = this.zzal;
        return c1879t8 == null ? C1879t8.F() : c1879t8;
    }

    public final /* synthetic */ void S1() {
        this.zzb |= 8388608;
        this.zzD = false;
    }

    public final int T() {
        return this.zzG;
    }

    public final boolean T0() {
        return (this.zzd & 8388608) != 0;
    }

    public final void T1(ArrayList arrayList) {
        Y1 y10 = this.zzE;
        if (!y10.zza()) {
            this.zzE = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        Z0.i(arrayList, this.zzE);
    }

    public final boolean U() {
        return (this.zzb & 536870912) != 0;
    }

    public final int U0() {
        return this.zzam;
    }

    public final void U1() {
        this.zzE = A2.f17269e;
    }

    public final long V() {
        return this.zzK;
    }

    public final boolean V0() {
        return (this.zzd & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0;
    }

    public final /* synthetic */ void V1(String str) {
        this.zzb |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        this.zzF = str;
    }

    public final boolean W() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final C1812p8 W0() {
        C1812p8 c1812p8 = this.zzan;
        return c1812p8 == null ? C1812p8.f0() : c1812p8;
    }

    public final /* synthetic */ void W1(int i10) {
        this.zzb |= 33554432;
        this.zzG = i10;
    }

    public final String X() {
        return this.zzM;
    }

    public final boolean X0() {
        return (this.zzd & 67108864) != 0;
    }

    public final List X1() {
        return this.zzf;
    }

    public final boolean Y() {
        return (this.zzb & 1) != 0;
    }

    public final int Y0() {
        return this.zze;
    }

    public final void Y1() {
        Y1 y10 = this.zzf;
        if (y10.zza()) {
            return;
        }
        this.zzf = androidx.camera.camera2.pipe.internal.j.i(y10);
    }

    public final C1610d9 Z() {
        C1610d9 c1610d9 = this.zzap;
        return c1610d9 == null ? C1610d9.A() : c1610d9;
    }

    public final /* synthetic */ void Z0() {
        this.zzb &= -268435457;
        this.zzJ = zzaw.zzJ;
    }

    public final void Z1() {
        Y1 y10 = this.zzg;
        if (y10.zza()) {
            return;
        }
        this.zzg = androidx.camera.camera2.pipe.internal.j.i(y10);
    }

    public final boolean a0() {
        return (this.zzd & 134217728) != 0;
    }

    public final /* synthetic */ void a1(long j10) {
        this.zzb |= 536870912;
        this.zzK = j10;
    }

    public final int a2() {
        return this.zzf.size();
    }

    public final long b0() {
        return this.zzaq;
    }

    public final /* synthetic */ void b1(String str) {
        Objects.requireNonNull(str);
        this.zzb |= Integer.MIN_VALUE;
        this.zzM = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final F8 b2(int i10) {
        return (F8) this.zzf.get(i10);
    }

    public final boolean c0() {
        return (this.zzd & 536870912) != 0;
    }

    public final /* synthetic */ void c1() {
        this.zzb &= Integer.MAX_VALUE;
        this.zzM = zzaw.zzM;
    }

    public final Y1 c2() {
        return this.zzg;
    }

    public final B8 d0() {
        B8 b10 = this.zzas;
        return b10 == null ? B8.z() : b10;
    }

    public final /* synthetic */ void d1(int i10) {
        this.zzd |= 2;
        this.zzO = i10;
    }

    public final int d2() {
        return this.zzg.size();
    }

    public final void e1(List list) {
        List list2 = this.zzR;
        if (!((AbstractC1568b1) list2).f17892a) {
            int size = list2.size();
            this.zzR = ((P1) list2).U0(size + size);
        }
        Z0.i(list, this.zzR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1644f9 e2(int i10) {
        return (C1644f9) this.zzg.get(i10);
    }

    public final /* synthetic */ void f1(long j10) {
        this.zzd |= 16;
        this.zzS = j10;
    }

    public final boolean f2() {
        return (this.zzb & 2) != 0;
    }

    public final /* synthetic */ void g0() {
        this.zzb |= 1;
        this.zze = 1;
    }

    public final /* synthetic */ void g1(long j10) {
        this.zzd |= 32;
        this.zzT = j10;
    }

    public final long g2() {
        return this.zzh;
    }

    public final /* synthetic */ void h0(int i10, F8 f10) {
        Y1();
        this.zzf.set(i10, f10);
    }

    public final /* synthetic */ void h1(String str) {
        Objects.requireNonNull(str);
        this.zzd |= 128;
        this.zzV = str;
    }

    public final boolean h2() {
        return (this.zzb & 4) != 0;
    }

    public final /* synthetic */ void i0(F8 f10) {
        Y1();
        this.zzf.add(f10);
    }

    public final /* synthetic */ void i1(String str) {
        Objects.requireNonNull(str);
        this.zzd |= Segment.SIZE;
        this.zzab = str;
    }

    public final long i2() {
        return this.zzi;
    }

    public final /* synthetic */ void j0(ArrayList arrayList) {
        Y1();
        Z0.i(arrayList, this.zzf);
    }

    public final /* synthetic */ void j1() {
        this.zzd &= -8193;
        this.zzab = zzaw.zzab;
    }

    public final boolean j2() {
        return (this.zzb & 8) != 0;
    }

    public final void k0() {
        this.zzf = A2.f17269e;
    }

    public final void k1(Set set) {
        Y1 y10 = this.zzac;
        if (!y10.zza()) {
            this.zzac = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        Z0.i(set, this.zzac);
    }

    public final long k2() {
        return this.zzj;
    }

    public final /* synthetic */ void l0(int i10) {
        Y1();
        this.zzf.remove(i10);
    }

    public final /* synthetic */ void l1(String str) {
        Objects.requireNonNull(str);
        this.zzd |= Http2.INITIAL_MAX_FRAME_SIZE;
        this.zzad = str;
    }

    public final boolean l2() {
        return (this.zzb & 16) != 0;
    }

    public final /* synthetic */ void m0(int i10, C1644f9 c1644f9) {
        Z1();
        this.zzg.set(i10, c1644f9);
    }

    public final /* synthetic */ void m1(long j10) {
        this.zzd |= RecognitionOptions.TEZ_CODE;
        this.zzae = j10;
    }

    public final long m2() {
        return this.zzk;
    }

    public final /* synthetic */ void n0(C1644f9 c1644f9) {
        Z1();
        this.zzg.add(c1644f9);
    }

    public final /* synthetic */ void n1(String str) {
        Objects.requireNonNull(str);
        this.zzd |= 131072;
        this.zzag = str;
    }

    public final boolean n2() {
        return (this.zzb & 32) != 0;
    }

    public final /* synthetic */ void o0(int i10) {
        Z1();
        this.zzg.remove(i10);
    }

    public final /* synthetic */ void o1(boolean z10) {
        this.zzd |= 262144;
        this.zzah = z10;
    }

    public final long o2() {
        return this.zzl;
    }

    public final /* synthetic */ void p0(long j10) {
        this.zzb |= 2;
        this.zzh = j10;
    }

    public final /* synthetic */ void p1(String str) {
        Objects.requireNonNull(str);
        this.zzd |= 524288;
        this.zzai = str;
    }

    public final String p2() {
        return this.zzm;
    }

    public final /* synthetic */ void q0() {
        this.zzb &= -3;
        this.zzh = 0L;
    }

    public final /* synthetic */ void q1(int i10) {
        this.zzd |= 8388608;
        this.zzam = i10;
    }

    public final String q2() {
        return this.zzn;
    }

    public final /* synthetic */ void r0(long j10) {
        this.zzb |= 4;
        this.zzi = j10;
    }

    public final /* synthetic */ void r1(C1812p8 c1812p8) {
        this.zzan = c1812p8;
        this.zzd |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
    }

    public final String r2() {
        return this.zzo;
    }

    public final /* synthetic */ void s0(long j10) {
        this.zzb |= 8;
        this.zzj = j10;
    }

    public final /* synthetic */ void s1(C1610d9 c1610d9) {
        Objects.requireNonNull(c1610d9);
        this.zzap = c1610d9;
        this.zzd |= 67108864;
    }

    public final String s2() {
        return this.zzp;
    }

    public final /* synthetic */ void t0(long j10) {
        this.zzb |= 16;
        this.zzk = j10;
    }

    public final /* synthetic */ void t1(long j10) {
        this.zzd |= 134217728;
        this.zzaq = j10;
    }

    public final boolean t2() {
        return (this.zzb & 1024) != 0;
    }

    public final /* synthetic */ void u0() {
        this.zzb &= -17;
        this.zzk = 0L;
    }

    public final /* synthetic */ void u1(String str) {
        Objects.requireNonNull(str);
        this.zzd |= 1073741824;
        this.zzat = str;
    }

    public final int u2() {
        return this.zzq;
    }

    public final /* synthetic */ void v0(long j10) {
        this.zzb |= 32;
        this.zzl = j10;
    }

    public final void v1(List list) {
        Y1 y10 = this.zzau;
        if (!y10.zza()) {
            this.zzau = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        Z0.i(list, this.zzau);
    }

    public final String v2() {
        return this.zzr;
    }

    public final /* synthetic */ void w0() {
        this.zzb &= -33;
        this.zzl = 0L;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzaw, "\u0004F\u0000\u0002\u0001[F\u0000\u0006\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=Xဈ>Y\u001b[ဂ?", new Object[]{"zzb", "zzd", "zze", "zzf", F8.class, "zzg", C1644f9.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzk", "zzD", "zzE", C1913v8.class, "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", C1778n8.f18183a, "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", C1912v7.class, "zzav"});
        }
        if (i11 == 3) {
            return new R8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new Q8(bArr);
        }
        if (i11 == 5) {
            return zzaw;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(R8.class);
    }

    public final /* synthetic */ void x0() {
        this.zzb |= 64;
        this.zzm = "android";
    }

    public final /* synthetic */ void x1(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 128;
        this.zzn = str;
    }

    public final String y() {
        return this.zzs;
    }

    public final boolean y0() {
        return (this.zzd & 2) != 0;
    }

    public final /* synthetic */ void y1(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 256;
        this.zzo = str;
    }

    public final String z() {
        return this.zzt;
    }

    public final int z0() {
        return this.zzO;
    }

    public final /* synthetic */ void z1() {
        this.zzb &= -257;
        this.zzo = zzaw.zzo;
    }
}
