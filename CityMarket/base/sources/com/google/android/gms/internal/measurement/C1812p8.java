package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1812p8 extends O1 implements InterfaceC1823q2 {
    private static final C1812p8 zzo;
    private int zzb;
    private String zzd;
    private String zze;
    private String zzf;
    private long zzg;
    private String zzh;
    private String zzi;
    private String zzj;
    private long zzk;
    private C1721k2 zzl;
    private C1721k2 zzm;
    private String zzn;

    static {
        C1812p8 c1812p8 = new C1812p8();
        zzo = c1812p8;
        O1.t(C1812p8.class, c1812p8);
    }

    private C1812p8() {
        C1721k2 c1721k2 = C1721k2.f18110b;
        this.zzl = c1721k2;
        this.zzm = c1721k2;
        this.zzd = "";
        this.zze = "";
        this.zzf = "";
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
        this.zzn = "";
    }

    public static C1795o8 e0() {
        return (C1795o8) zzo.o();
    }

    public static C1812p8 f0() {
        return zzo;
    }

    public final /* synthetic */ void A(String str) {
        this.zzb |= 16;
        this.zzh = str;
    }

    public final /* synthetic */ void B() {
        this.zzb &= -17;
        this.zzh = zzo.zzh;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 32;
        this.zzi = str;
    }

    public final /* synthetic */ void D() {
        this.zzb &= -33;
        this.zzi = zzo.zzi;
    }

    public final /* synthetic */ void E(String str) {
        this.zzb |= 64;
        this.zzj = str;
    }

    public final /* synthetic */ void F() {
        this.zzb &= -65;
        this.zzj = zzo.zzj;
    }

    public final /* synthetic */ void G(long j10) {
        this.zzb |= 128;
        this.zzk = j10;
    }

    public final C1721k2 H() {
        C1721k2 c1721k2 = this.zzl;
        if (!c1721k2.f18111a) {
            this.zzl = c1721k2.c();
        }
        return this.zzl;
    }

    public final C1721k2 I() {
        C1721k2 c1721k2 = this.zzm;
        if (!c1721k2.f18111a) {
            this.zzm = c1721k2.c();
        }
        return this.zzm;
    }

    public final /* synthetic */ void J(String str) {
        this.zzb |= 256;
        this.zzn = str;
    }

    public final /* synthetic */ void K() {
        this.zzb &= -257;
        this.zzn = zzo.zzn;
    }

    public final boolean M() {
        return (this.zzb & 1) != 0;
    }

    public final String N() {
        return this.zzd;
    }

    public final boolean O() {
        return (this.zzb & 2) != 0;
    }

    public final String P() {
        return this.zze;
    }

    public final boolean Q() {
        return (this.zzb & 4) != 0;
    }

    public final String R() {
        return this.zzf;
    }

    public final boolean S() {
        return (this.zzb & 8) != 0;
    }

    public final long T() {
        return this.zzg;
    }

    public final boolean U() {
        return (this.zzb & 16) != 0;
    }

    public final String V() {
        return this.zzh;
    }

    public final boolean W() {
        return (this.zzb & 32) != 0;
    }

    public final String X() {
        return this.zzi;
    }

    public final boolean Y() {
        return (this.zzb & 64) != 0;
    }

    public final String Z() {
        return this.zzj;
    }

    public final boolean a0() {
        return (this.zzb & 128) != 0;
    }

    public final long b0() {
        return this.zzk;
    }

    public final boolean c0() {
        return (this.zzb & 256) != 0;
    }

    public final String d0() {
        return this.zzn;
    }

    public final /* synthetic */ void g0(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void h0() {
        this.zzb &= -2;
        this.zzd = zzo.zzd;
    }

    public final /* synthetic */ void i0(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void j0() {
        this.zzb &= -3;
        this.zze = zzo.zze;
    }

    public final /* synthetic */ void k0(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            zzaig zzaigVar = zzaig.zzi;
            return new B2(zzo, "\u0004\u000b\u0000\u0001\u0001\u000b\u000b\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2\u000bဈ\b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", C1704j2.a(zzaigVar, zzaigVar, ""), "zzm", C1704j2.a(zzaigVar, zzaigVar, ""), "zzn"});
        }
        if (i11 == 3) {
            return new C1812p8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1795o8(bArr);
        }
        if (i11 == 5) {
            return zzo;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1812p8.class);
    }

    public final /* synthetic */ void y() {
        this.zzb &= -5;
        this.zzf = zzo.zzf;
    }

    public final /* synthetic */ void z(long j10) {
        this.zzb |= 8;
        this.zzg = j10;
    }
}
