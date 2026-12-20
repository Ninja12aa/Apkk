package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1762m9 extends O1 implements InterfaceC1823q2 {
    private static final C1762m9 zzf;
    private int zzb;
    private Y1 zzd = A2.f17269e;
    private C1678h9 zze;

    static {
        C1762m9 c1762m9 = new C1762m9();
        zzf = c1762m9;
        O1.t(C1762m9.class, c1762m9);
    }

    private C1762m9() {
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", C1813p9.class, "zze"});
        }
        if (i11 == 3) {
            return new C1762m9();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1745l9(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1762m9.class);
    }

    public final List y() {
        return this.zzd;
    }

    public final C1678h9 z() {
        C1678h9 c1678h9 = this.zze;
        return c1678h9 == null ? C1678h9.A() : c1678h9;
    }
}
