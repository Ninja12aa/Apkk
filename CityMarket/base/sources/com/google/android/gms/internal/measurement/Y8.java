package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y8 extends O1 implements InterfaceC1823q2 {
    private static final Y8 zzf;
    private int zzb;
    private int zzd;
    private X1 zze = C1671h2.f18040e;

    static {
        Y8 y10 = new Y8();
        zzf = y10;
        O1.t(Y8.class, y10);
    }

    private Y8() {
    }

    public static X8 D() {
        return (X8) zzf.o();
    }

    public final List A() {
        return this.zze;
    }

    public final int B() {
        return this.zze.size();
    }

    public final long C(int i10) {
        return ((C1671h2) this.zze).c(i10);
    }

    public final /* synthetic */ void E(int i10) {
        this.zzb |= 1;
        this.zzd = i10;
    }

    public final void F(List list) {
        List list2 = this.zze;
        if (!((AbstractC1568b1) list2).f17892a) {
            int size = list2.size();
            this.zze = ((C1671h2) list2).U0(size + size);
        }
        Z0.i(list, this.zze);
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new Y8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new X8(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(Y8.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final int z() {
        return this.zzd;
    }
}
