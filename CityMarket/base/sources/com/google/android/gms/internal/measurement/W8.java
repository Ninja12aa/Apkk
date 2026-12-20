package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W8 extends O1 implements InterfaceC1823q2 {
    private static final W8 zzg;
    private X1 zzb;
    private X1 zzd;
    private Y1 zze;
    private Y1 zzf;

    static {
        W8 w10 = new W8();
        zzg = w10;
        O1.t(W8.class, w10);
    }

    private W8() {
        C1671h2 c1671h2 = C1671h2.f18040e;
        this.zzb = c1671h2;
        this.zzd = c1671h2;
        A2 a10 = A2.f17269e;
        this.zze = a10;
        this.zzf = a10;
    }

    public static V8 G() {
        return (V8) zzg.o();
    }

    public static W8 H() {
        return zzg;
    }

    public final List A() {
        return this.zzd;
    }

    public final int B() {
        return this.zzd.size();
    }

    public final Y1 C() {
        return this.zze;
    }

    public final int D() {
        return this.zze.size();
    }

    public final List E() {
        return this.zzf;
    }

    public final int F() {
        return this.zzf.size();
    }

    public final void I(List list) {
        List list2 = this.zzb;
        if (!((AbstractC1568b1) list2).f17892a) {
            int size = list2.size();
            this.zzb = ((C1671h2) list2).U0(size + size);
        }
        Z0.i(list, this.zzb);
    }

    public final void J() {
        this.zzb = C1671h2.f18040e;
    }

    public final void K(List list) {
        List list2 = this.zzd;
        if (!((AbstractC1568b1) list2).f17892a) {
            int size = list2.size();
            this.zzd = ((C1671h2) list2).U0(size + size);
        }
        Z0.i(list, this.zzd);
    }

    public final void L() {
        this.zzd = C1671h2.f18040e;
    }

    public final void M(ArrayList arrayList) {
        Y1 y10 = this.zze;
        if (!y10.zza()) {
            this.zze = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        Z0.i(arrayList, this.zze);
    }

    public final void N() {
        this.zze = A2.f17269e;
    }

    public final void O(List list) {
        Y1 y10 = this.zzf;
        if (!y10.zza()) {
            this.zzf = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        Z0.i(list, this.zzf);
    }

    public final void P() {
        this.zzf = A2.f17269e;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", D8.class, "zzf", Y8.class});
        }
        if (i11 == 3) {
            return new W8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new V8(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(W8.class);
    }

    public final List y() {
        return this.zzb;
    }

    public final int z() {
        return this.zzb.size();
    }
}
