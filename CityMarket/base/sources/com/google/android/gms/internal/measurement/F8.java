package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F8 extends O1 implements InterfaceC1823q2 {
    private static final F8 zzl;
    private int zzb;
    private Y1 zzd = A2.f17269e;
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;
    private long zzj;
    private long zzk;

    static {
        F8 f10 = new F8();
        zzl = f10;
        O1.t(F8.class, f10);
    }

    private F8() {
    }

    public static E8 P() {
        return (E8) zzl.o();
    }

    public final void A() {
        Y1 y10 = this.zzd;
        if (y10.zza()) {
            return;
        }
        this.zzd = androidx.camera.camera2.pipe.internal.j.i(y10);
    }

    public final List B() {
        return this.zzd;
    }

    public final int C() {
        return this.zzd.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final J8 D(int i10) {
        return (J8) this.zzd.get(i10);
    }

    public final String E() {
        return this.zze;
    }

    public final boolean F() {
        return (this.zzb & 2) != 0;
    }

    public final long G() {
        return this.zzf;
    }

    public final boolean H() {
        return (this.zzb & 4) != 0;
    }

    public final long I() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zzb & 8) != 0;
    }

    public final int K() {
        return this.zzh;
    }

    public final boolean L() {
        return (this.zzb & 32) != 0;
    }

    public final long M() {
        return this.zzj;
    }

    public final boolean N() {
        return (this.zzb & 64) != 0;
    }

    public final long O() {
        return this.zzk;
    }

    public final /* synthetic */ void Q(int i10, J8 j10) {
        A();
        this.zzd.set(i10, j10);
    }

    public final /* synthetic */ void R(J8 j10) {
        Objects.requireNonNull(j10);
        A();
        this.zzd.add(j10);
    }

    public final /* synthetic */ void S(Iterable iterable) {
        A();
        Z0.i(iterable, this.zzd);
    }

    public final void T() {
        this.zzd = A2.f17269e;
    }

    public final /* synthetic */ void U(int i10) {
        A();
        this.zzd.remove(i10);
    }

    public final /* synthetic */ void V(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void W(long j10) {
        this.zzb |= 2;
        this.zzf = j10;
    }

    public final /* synthetic */ void X(long j10) {
        this.zzb |= 4;
        this.zzg = j10;
    }

    public final /* synthetic */ void Y(long j10) {
        this.zzb |= 16;
        this.zzi = j10;
    }

    public final /* synthetic */ void Z(long j10) {
        this.zzb |= 32;
        this.zzj = j10;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zzd", J8.class, "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new F8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new E8(bArr);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(F8.class);
    }

    public final /* synthetic */ void y(long j10) {
        this.zzb |= 64;
        this.zzk = j10;
    }
}
