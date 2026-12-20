package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P3 extends AbstractC2272i1 implements O1 {
    private static final P3 zzb;
    private int zzd;
    private int zze;
    private J3 zzf;
    private C2299n3 zzg;
    private M2 zzh;
    private C2353y3 zzi;
    private C2269h3 zzj;
    private R2 zzk;
    private S3 zzl;
    private U2 zzm;
    private C2328t3 zzn;
    private C2343w3 zzo;
    private C2343w3 zzp;
    private C2343w3 zzq;
    private boolean zzr;
    private C2284k3 zzs;
    private int zzt = -1;
    private boolean zzu;
    private N3 zzv;
    private O2 zzw;

    static {
        P3 p10 = new P3();
        zzb = p10;
        AbstractC2272i1.j(P3.class, p10);
    }

    private P3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\n\u0007ဉ\u000b\bဉ\f\tဇ\r\nဉ\u0005\u000bဉ\u000e\fဉ\u0006\rဉ\u0007\u000eင\u000f\u000fဉ\b\u0010ဇ\u0010\u0011ဉ\u0011\u0012ဉ\t\u0013ဉ\u0012", new Object[]{"zzd", "zze", V2.f19198a, "zzf", "zzg", "zzh", "zzi", "zzo", "zzp", "zzq", "zzr", "zzj", "zzs", "zzk", "zzl", "zzt", "zzm", "zzu", "zzv", "zzn", "zzw"});
        }
        if (i11 == 3) {
            return new P3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new O3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
