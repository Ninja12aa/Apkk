package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U8 extends O1 implements InterfaceC1823q2 {
    private static final U8 zzf;
    private int zzb;
    private int zzd = 1;
    private Y1 zze = A2.f17269e;

    static {
        U8 u10 = new U8();
        zzf = u10;
        O1.t(U8.class, u10);
    }

    private U8() {
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", T8.f17717a, "zze", H8.class});
        }
        if (i11 == 3) {
            return new U8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new S8(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(U8.class);
    }
}
