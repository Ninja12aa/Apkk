package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B8 extends O1 implements InterfaceC1823q2 {
    private static final B8 zzd;
    private Y1 zzb = A2.f17269e;

    static {
        B8 b10 = new B8();
        zzd = b10;
        O1.t(B8.class, b10);
    }

    private B8() {
    }

    public static B8 z() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C1981z8.class});
        }
        if (i11 == 3) {
            return new B8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1930w8(bArr);
        }
        if (i11 == 5) {
            return zzd;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(B8.class);
    }

    public final List y() {
        return this.zzb;
    }
}
