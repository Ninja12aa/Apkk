package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Oa extends O1 implements InterfaceC1823q2 {
    private static final Oa zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        Oa oa2 = new Oa();
        zzf = oa2;
        O1.t(Oa.class, oa2);
    }

    private Oa() {
    }

    public static Na y() {
        return (Na) zzf.o();
    }

    public final /* synthetic */ void A(int i10) {
        this.zzd = i10 - 2;
        this.zzb |= 1;
    }

    public final void B(int i10) {
        if (i10 == 1) {
            byte[] bArr = W1.f17788a;
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        this.zze = i10 - 2;
        this.zzb |= 2;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new Oa();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new Na(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(Oa.class);
    }
}
