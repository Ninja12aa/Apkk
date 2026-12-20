package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1575b8 extends O1 implements InterfaceC1823q2 {
    private static final C1575b8 zzv;
    private int zzb;
    private long zzd;
    private String zze = "";
    private int zzf;
    private Y1 zzg;
    private Y1 zzh;
    private Y1 zzi;
    private String zzj;
    private boolean zzk;
    private Y1 zzl;
    private Y1 zzm;
    private String zzn;
    private String zzo;
    private V7 zzp;
    private C1643f8 zzq;
    private C1744l8 zzr;
    private C1677h8 zzs;
    private C1609d8 zzt;
    private T1 zzu;

    static {
        C1575b8 c1575b8 = new C1575b8();
        zzv = c1575b8;
        O1.t(C1575b8.class, c1575b8);
    }

    private C1575b8() {
        A2 a10 = A2.f17269e;
        this.zzg = a10;
        this.zzh = a10;
        this.zzi = a10;
        this.zzj = "";
        this.zzl = a10;
        this.zzm = a10;
        this.zzn = "";
        this.zzo = "";
        this.zzu = P1.f17628e;
    }

    public static C1558a8 S() {
        return (C1558a8) zzv.o();
    }

    public static C1575b8 T() {
        return zzv;
    }

    public final long A() {
        return this.zzd;
    }

    public final boolean B() {
        return (this.zzb & 2) != 0;
    }

    public final String C() {
        return this.zze;
    }

    public final Y1 D() {
        return this.zzg;
    }

    public final int E() {
        return this.zzg.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1710j8 F(int i10) {
        return (C1710j8) this.zzg.get(i10);
    }

    public final int G() {
        return this.zzh.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Z7 H(int i10) {
        return (Z7) this.zzh.get(i10);
    }

    public final List I() {
        return this.zzi;
    }

    public final List J() {
        return this.zzl;
    }

    public final int K() {
        return this.zzl.size();
    }

    public final Y1 L() {
        return this.zzm;
    }

    public final String M() {
        return this.zzn;
    }

    public final boolean N() {
        return (this.zzb & 128) != 0;
    }

    public final V7 O() {
        V7 v10 = this.zzp;
        return v10 == null ? V7.E() : v10;
    }

    public final boolean P() {
        return (this.zzb & 512) != 0;
    }

    public final C1744l8 Q() {
        C1744l8 c1744l8 = this.zzr;
        return c1744l8 == null ? C1744l8.A() : c1744l8;
    }

    public final T1 R() {
        return this.zzu;
    }

    public final void U(int i10, C1710j8 c1710j8) {
        Y1 y10 = this.zzg;
        if (!y10.zza()) {
            this.zzg = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zzg.set(i10, c1710j8);
    }

    public final void V(int i10, Z7 z10) {
        Y1 y10 = this.zzh;
        if (!y10.zza()) {
            this.zzh = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zzh.set(i10, z10);
    }

    public final void W() {
        this.zzi = A2.f17269e;
    }

    public final void X() {
        this.zzl = A2.f17269e;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzv, "\u0004\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0006\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b\u0014+", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C1710j8.class, "zzh", Z7.class, "zzi", C1946x7.class, "zzj", "zzk", "zzl", C1762m9.class, "zzm", X7.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
        }
        if (i11 == 3) {
            return new C1575b8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1558a8(bArr);
        }
        if (i11 == 5) {
            return zzv;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1575b8.class);
    }

    public final boolean z() {
        return (this.zzb & 1) != 0;
    }
}
