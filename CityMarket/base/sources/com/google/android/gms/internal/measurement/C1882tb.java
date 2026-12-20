package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.tb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1882tb extends O1 implements InterfaceC1823q2 {
    private static final C1882tb zzo;
    private int zzb;
    private boolean zze;
    private Y1 zzg;
    private Y1 zzh;
    private T1 zzi;
    private C1916vb zzj;
    private boolean zzk;
    private boolean zzl;
    private C1798ob zzm;
    private boolean zzn;
    private AbstractC1754m1 zzd = AbstractC1754m1.f18152b;
    private String zzf = "";

    static {
        C1882tb c1882tb = new C1882tb();
        zzo = c1882tb;
        O1.t(C1882tb.class, c1882tb);
    }

    private C1882tb() {
        A2 a10 = A2.f17269e;
        this.zzg = a10;
        this.zzh = a10;
        this.zzi = P1.f17628e;
    }

    public static C1882tb y() {
        return zzo;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzo, "\u0004\u000b\u0000\u0001\u0001\r\u000b\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005\u001a\u0007ࠬ\bဉ\u0003\nဇ\u0004\u000bဇ\u0005\fဉ\u0006\rဇ\u0007", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzaea.zzc(), "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new C1882tb();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1865sb(bArr);
        }
        if (i11 == 5) {
            return zzo;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1882tb.class);
    }
}
