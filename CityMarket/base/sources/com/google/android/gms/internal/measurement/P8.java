package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P8 extends O1 implements InterfaceC1823q2 {
    private static final P8 zzh;
    private int zzb;
    private Y1 zzd = A2.f17269e;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        P8 p10 = new P8();
        zzh = p10;
        O1.t(P8.class, p10);
    }

    private P8() {
    }

    public static N8 F() {
        return (N8) zzh.o();
    }

    public static N8 G(P8 p10) {
        J1 j1O = zzh.o();
        j1O.q(p10);
        return (N8) j1O;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final R8 A(int i10) {
        return (R8) this.zzd.get(i10);
    }

    public final boolean B() {
        return (this.zzb & 1) != 0;
    }

    public final String C() {
        return this.zze;
    }

    public final boolean D() {
        return (this.zzb & 2) != 0;
    }

    public final String E() {
        return this.zzf;
    }

    public final /* synthetic */ void H(int i10, R8 r10) {
        O();
        this.zzd.set(i10, r10);
    }

    public final /* synthetic */ void I(R8 r10) {
        O();
        this.zzd.add(r10);
    }

    public final /* synthetic */ void J(ArrayList arrayList) {
        O();
        Z0.i(arrayList, this.zzd);
    }

    public final void K() {
        this.zzd = A2.f17269e;
    }

    public final /* synthetic */ void L(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void M(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void O() {
        Y1 y10 = this.zzd;
        if (y10.zza()) {
            return;
        }
        this.zzd = androidx.camera.camera2.pipe.internal.j.i(y10);
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", R8.class, "zze", "zzf", "zzg", O8.f17617a});
        }
        if (i11 == 3) {
            return new P8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new N8(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(P8.class);
    }

    public final List y() {
        return this.zzd;
    }

    public final int z() {
        return this.zzd.size();
    }
}
