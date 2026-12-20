package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ra extends O1 implements InterfaceC1823q2 {
    private static final Ra zzk;
    private int zzb;
    private String zzd = "";
    private AbstractC1754m1 zze = AbstractC1754m1.f18152b;
    private String zzf = "";
    private Y1 zzg;
    private Y1 zzh;
    private boolean zzi;
    private long zzj;

    static {
        Ra ra2 = new Ra();
        zzk = ra2;
        O1.t(Ra.class, ra2);
    }

    private Ra() {
        A2 a10 = A2.f17269e;
        this.zzg = a10;
        this.zzh = a10;
    }

    public static Qa E() {
        return (Qa) zzk.o();
    }

    public final AbstractC1754m1 A() {
        return this.zze;
    }

    public final String B() {
        return this.zzf;
    }

    public final Y1 C() {
        return this.zzg;
    }

    public final long D() {
        return this.zzj;
    }

    public final /* synthetic */ void F(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void G(C1737l1 c1737l1) {
        Objects.requireNonNull(c1737l1);
        this.zzb |= 2;
        this.zze = c1737l1;
    }

    public final /* synthetic */ void H(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    public final void I(Ta ta2) {
        Y1 y10 = this.zzg;
        if (!y10.zza()) {
            this.zzg = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zzg.add(ta2);
    }

    public final void J(String str) {
        Objects.requireNonNull(str);
        Y1 y10 = this.zzh;
        if (!y10.zza()) {
            this.zzh = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zzh.add(str);
    }

    public final /* synthetic */ void K(boolean z10) {
        this.zzb |= 8;
        this.zzi = z10;
    }

    public final /* synthetic */ void L(long j10) {
        this.zzb |= 16;
        this.zzj = j10;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzk, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဈ\u0002\u0002ဈ\u0000\u0003ည\u0001\u0004\u001b\u0005\u001a\bဇ\u0003\tဂ\u0004", new Object[]{"zzb", "zzf", "zzd", "zze", "zzg", Ta.class, "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new Ra();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new Qa(bArr);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(Ra.class);
    }

    public final String y() {
        return this.zzd;
    }

    public final boolean z() {
        return (this.zzb & 2) != 0;
    }
}
