package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1946x7 extends O1 implements InterfaceC1823q2 {
    private static final C1946x7 zzi;
    private int zzb;
    private int zzd;
    private Y1 zze;
    private Y1 zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        C1946x7 c1946x7 = new C1946x7();
        zzi = c1946x7;
        O1.t(C1946x7.class, c1946x7);
    }

    private C1946x7() {
        A2 a10 = A2.f17269e;
        this.zze = a10;
        this.zzf = a10;
    }

    public final List A() {
        return this.zze;
    }

    public final int B() {
        return this.zze.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final G7 C(int i10) {
        return (G7) this.zze.get(i10);
    }

    public final Y1 D() {
        return this.zzf;
    }

    public final int E() {
        return this.zzf.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1980z7 F(int i10) {
        return (C1980z7) this.zzf.get(i10);
    }

    public final void G(int i10, G7 g10) {
        Y1 y10 = this.zze;
        if (!y10.zza()) {
            this.zze = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zze.set(i10, g10);
    }

    public final void H(int i10, C1980z7 c1980z7) {
        Y1 y10 = this.zzf;
        if (!y10.zza()) {
            this.zzf = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zzf.set(i10, c1980z7);
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", G7.class, "zzf", C1980z7.class, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C1946x7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1929w7(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1946x7.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final int z() {
        return this.zzd;
    }
}
