package com.google.android.gms.internal.measurement;

import java.io.FileInputStream;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ed, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1631ed extends O1 implements InterfaceC1823q2 {
    private static final C1631ed zzi;
    private int zzb;
    private long zzg;
    private String zzd = "";
    private AbstractC1754m1 zze = AbstractC1754m1.f18152b;
    private String zzf = "";
    private Y1 zzh = A2.f17269e;

    static {
        C1631ed c1631ed = new C1631ed();
        zzi = c1631ed;
        O1.t(C1631ed.class, c1631ed);
    }

    private C1631ed() {
    }

    public static C1631ed E(FileInputStream fileInputStream, A1 a10) throws C1603d2 {
        O1 o1J = O1.j(zzi, AbstractC1805p1.h(fileInputStream), a10);
        O1.w(o1J);
        return (C1631ed) o1J;
    }

    public static C1614dd F() {
        return (C1614dd) zzi.o();
    }

    public static C1631ed G() {
        return zzi;
    }

    public final String A() {
        return this.zzf;
    }

    public final long B() {
        return this.zzg;
    }

    public final Y1 C() {
        return this.zzh;
    }

    public final int D() {
        return this.zzh.size();
    }

    public final /* synthetic */ void H(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void I(AbstractC1754m1 abstractC1754m1) {
        Objects.requireNonNull(abstractC1754m1);
        this.zzb |= 2;
        this.zze = abstractC1754m1;
    }

    public final /* synthetic */ void J(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void K(long j10) {
        this.zzb |= 8;
        this.zzg = j10;
    }

    public final void L(C1665gd c1665gd) {
        Y1 y10 = this.zzh;
        if (!y10.zza()) {
            this.zzh = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zzh.add(c1665gd);
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", C1665gd.class});
        }
        if (i11 == 3) {
            return new C1631ed();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1614dd(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1631ed.class);
    }

    public final String y() {
        return this.zzd;
    }

    public final AbstractC1754m1 z() {
        return this.zze;
    }
}
