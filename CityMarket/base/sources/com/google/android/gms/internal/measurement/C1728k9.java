package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1728k9 extends O1 implements InterfaceC1823q2 {
    private static final C1728k9 zzf;
    private int zzb;
    private String zzd = "";
    private Y1 zze = A2.f17269e;

    static {
        C1728k9 c1728k9 = new C1728k9();
        zzf = c1728k9;
        O1.t(C1728k9.class, c1728k9);
    }

    private C1728k9() {
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", C1813p9.class});
        }
        if (i11 == 3) {
            return new C1728k9();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1695i9(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1728k9.class);
    }

    public final String y() {
        return this.zzd;
    }

    public final List z() {
        return this.zze;
    }
}
