package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Pa extends O1 implements InterfaceC1823q2 {
    private static final Pa zzg;
    private int zzb;
    private Oa zze;
    private String zzd = "";
    private String zzf = "";

    static {
        Pa pa2 = new Pa();
        zzg = pa2;
        O1.t(Pa.class, pa2);
    }

    private Pa() {
    }

    public static Ma z() {
        return (Ma) zzg.o();
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void B(Oa oa2) {
        this.zze = oa2;
        this.zzb |= 2;
    }

    public final /* synthetic */ void C(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new Pa();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new Ma(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(Pa.class);
    }

    public final String y() {
        return this.zzd;
    }
}
