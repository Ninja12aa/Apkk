package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1677h8 extends O1 implements InterfaceC1823q2 {
    private static final C1677h8 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        C1677h8 c1677h8 = new C1677h8();
        zzf = c1677h8;
        O1.t(C1677h8.class, c1677h8);
    }

    private C1677h8() {
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C1677h8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1660g8(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1677h8.class);
    }
}
