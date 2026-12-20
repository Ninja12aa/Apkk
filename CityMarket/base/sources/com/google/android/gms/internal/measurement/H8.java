package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H8 extends O1 implements InterfaceC1823q2 {
    private static final H8 zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        H8 h10 = new H8();
        zzf = h10;
        O1.t(H8.class, h10);
    }

    private H8() {
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new H8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new G8(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(H8.class);
    }
}
