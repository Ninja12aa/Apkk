package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V7 extends O1 implements InterfaceC1823q2 {
    private static final V7 zzi;
    private int zzb;
    private Y1 zzd;
    private Y1 zze;
    private Y1 zzf;
    private boolean zzg;
    private Y1 zzh;

    static {
        V7 v10 = new V7();
        zzi = v10;
        O1.t(V7.class, v10);
    }

    private V7() {
        A2 a10 = A2.f17269e;
        this.zzd = a10;
        this.zze = a10;
        this.zzf = a10;
        this.zzh = a10;
    }

    public static V7 E() {
        return zzi;
    }

    public final List A() {
        return this.zzf;
    }

    public final boolean B() {
        return (this.zzb & 1) != 0;
    }

    public final boolean C() {
        return this.zzg;
    }

    public final Y1 D() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", M7.class, "zze", P7.class, "zzf", T7.class, "zzg", "zzh", M7.class});
        }
        if (i11 == 3) {
            return new V7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new K7(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(V7.class);
    }

    public final List y() {
        return this.zzd;
    }

    public final List z() {
        return this.zze;
    }
}
