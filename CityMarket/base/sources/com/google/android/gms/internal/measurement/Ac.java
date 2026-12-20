package com.google.android.gms.internal.measurement;

import java.io.InputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ac extends O1 implements InterfaceC1823q2 {
    private static final Ac zzk;
    private int zzb;
    private boolean zze;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private String zzd = "";
    private Y1 zzf = A2.f17269e;

    static {
        Ac ac2 = new Ac();
        zzk = ac2;
        O1.t(Ac.class, ac2);
    }

    private Ac() {
    }

    public static Ac B(InputStream inputStream, A1 a10) throws C1603d2 {
        O1 o1J = O1.j(zzk, AbstractC1805p1.h(inputStream), a10);
        O1.w(o1J);
        return (Ac) o1J;
    }

    public final void A() {
        zzaea.zzb(this.zzg);
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003\u001a\u0004᠌\u0002\u0005ဇ\u0003\u0006ဇ\u0005\u0007ဇ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", zzaea.zzc(), "zzh", "zzj", "zzi"});
        }
        if (i11 == 3) {
            return new Ac();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1985zc(bArr);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(Ac.class);
    }

    public final String y() {
        return this.zzd;
    }

    public final boolean z() {
        return this.zze;
    }
}
