package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T7 extends O1 implements InterfaceC1823q2 {
    private static final T7 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        T7 t10 = new T7();
        zzf = t10;
        O1.t(T7.class, t10);
    }

    private T7() {
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new T7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new S7(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(T7.class);
    }

    public final String y() {
        return this.zzd;
    }
}
