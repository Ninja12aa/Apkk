package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1980z7 extends O1 implements InterfaceC1823q2 {
    private static final C1980z7 zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private Y1 zzf = A2.f17269e;
    private boolean zzg;
    private E7 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C1980z7 c1980z7 = new C1980z7();
        zzl = c1980z7;
        O1.t(C1980z7.class, c1980z7);
    }

    private C1980z7() {
    }

    public static C1963y7 K() {
        return (C1963y7) zzl.o();
    }

    public final String A() {
        return this.zze;
    }

    public final Y1 B() {
        return this.zzf;
    }

    public final int C() {
        return this.zzf.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final B7 D(int i10) {
        return (B7) this.zzf.get(i10);
    }

    public final boolean E() {
        return (this.zzb & 8) != 0;
    }

    public final E7 F() {
        E7 e10 = this.zzh;
        return e10 == null ? E7.H() : e10;
    }

    public final boolean G() {
        return this.zzi;
    }

    public final boolean H() {
        return this.zzj;
    }

    public final boolean I() {
        return (this.zzb & 64) != 0;
    }

    public final boolean J() {
        return this.zzk;
    }

    public final /* synthetic */ void L(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final void M(int i10, B7 b10) {
        Y1 y10 = this.zzf;
        if (!y10.zza()) {
            this.zzf = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zzf.set(i10, b10);
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", B7.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C1980z7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1963y7(bArr);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1980z7.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final int z() {
        return this.zzd;
    }
}
