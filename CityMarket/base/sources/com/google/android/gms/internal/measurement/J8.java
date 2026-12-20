package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J8 extends O1 implements InterfaceC1823q2 {
    private static final J8 zzj;
    private int zzb;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = "";
    private String zze = "";
    private Y1 zzi = A2.f17269e;

    static {
        J8 j10 = new J8();
        zzj = j10;
        O1.t(J8.class, j10);
    }

    private J8() {
    }

    public static I8 K() {
        return (I8) zzj.o();
    }

    public final boolean A() {
        return (this.zzb & 2) != 0;
    }

    public final String B() {
        return this.zze;
    }

    public final boolean C() {
        return (this.zzb & 4) != 0;
    }

    public final long D() {
        return this.zzf;
    }

    public final boolean E() {
        return (this.zzb & 8) != 0;
    }

    public final float F() {
        return this.zzg;
    }

    public final boolean G() {
        return (this.zzb & 16) != 0;
    }

    public final double H() {
        return this.zzh;
    }

    public final List I() {
        return this.zzi;
    }

    public final int J() {
        return this.zzi.size();
    }

    public final /* synthetic */ void L(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void M(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void N() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    public final /* synthetic */ void O(long j10) {
        this.zzb |= 4;
        this.zzf = j10;
    }

    public final /* synthetic */ void P() {
        this.zzb &= -5;
        this.zzf = 0L;
    }

    public final /* synthetic */ void Q(double d10) {
        this.zzb |= 16;
        this.zzh = d10;
    }

    public final /* synthetic */ void R() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    public final void S(J8 j10) {
        Y1 y10 = this.zzi;
        if (!y10.zza()) {
            this.zzi = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zzi.add(j10);
    }

    public final void T(ArrayList arrayList) {
        Y1 y10 = this.zzi;
        if (!y10.zza()) {
            this.zzi = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        Z0.i(arrayList, this.zzi);
    }

    public final void U() {
        this.zzi = A2.f17269e;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", J8.class});
        }
        if (i11 == 3) {
            return new J8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new I8(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(J8.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final String z() {
        return this.zzd;
    }
}
