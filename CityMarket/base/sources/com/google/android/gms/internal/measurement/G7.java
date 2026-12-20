package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G7 extends O1 implements InterfaceC1823q2 {
    private static final G7 zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private B7 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        G7 g10 = new G7();
        zzj = g10;
        O1.t(G7.class, g10);
    }

    private G7() {
    }

    public static F7 G() {
        return (F7) zzj.o();
    }

    public final String A() {
        return this.zze;
    }

    public final B7 B() {
        B7 b10 = this.zzf;
        return b10 == null ? B7.G() : b10;
    }

    public final boolean C() {
        return this.zzg;
    }

    public final boolean D() {
        return this.zzh;
    }

    public final boolean E() {
        return (this.zzb & 32) != 0;
    }

    public final boolean F() {
        return this.zzi;
    }

    public final /* synthetic */ void H(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new G7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new F7(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(G7.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final int z() {
        return this.zzd;
    }
}
