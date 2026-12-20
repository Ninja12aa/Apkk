package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1644f9 extends O1 implements InterfaceC1823q2 {
    private static final C1644f9 zzj;
    private int zzb;
    private long zzd;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private float zzh;
    private double zzi;

    static {
        C1644f9 c1644f9 = new C1644f9();
        zzj = c1644f9;
        O1.t(C1644f9.class, c1644f9);
    }

    private C1644f9() {
    }

    public static C1627e9 H() {
        return (C1627e9) zzj.o();
    }

    public final String A() {
        return this.zze;
    }

    public final boolean B() {
        return (this.zzb & 4) != 0;
    }

    public final String C() {
        return this.zzf;
    }

    public final boolean D() {
        return (this.zzb & 8) != 0;
    }

    public final long E() {
        return this.zzg;
    }

    public final boolean F() {
        return (this.zzb & 32) != 0;
    }

    public final double G() {
        return this.zzi;
    }

    public final /* synthetic */ void I(long j10) {
        this.zzb |= 1;
        this.zzd = j10;
    }

    public final /* synthetic */ void J(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void K(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void L() {
        this.zzb &= -5;
        this.zzf = zzj.zzf;
    }

    public final /* synthetic */ void M(long j10) {
        this.zzb |= 8;
        this.zzg = j10;
    }

    public final /* synthetic */ void N() {
        this.zzb &= -9;
        this.zzg = 0L;
    }

    public final /* synthetic */ void O(double d10) {
        this.zzb |= 32;
        this.zzi = d10;
    }

    public final /* synthetic */ void P() {
        this.zzb &= -33;
        this.zzi = 0.0d;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C1644f9();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1627e9(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1644f9.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final long z() {
        return this.zzd;
    }
}
