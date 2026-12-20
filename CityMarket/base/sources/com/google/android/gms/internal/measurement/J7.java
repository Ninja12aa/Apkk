package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J7 extends O1 implements InterfaceC1823q2 {
    private static final J7 zzh;
    private int zzb;
    private int zzd;
    private boolean zzf;
    private String zze = "";
    private Y1 zzg = A2.f17269e;

    static {
        J7 j10 = new J7();
        zzh = j10;
        O1.t(J7.class, j10);
    }

    private J7() {
    }

    public static J7 F() {
        return zzh;
    }

    public final String A() {
        return this.zze;
    }

    public final boolean B() {
        return (this.zzb & 4) != 0;
    }

    public final boolean C() {
        return this.zzf;
    }

    public final Y1 D() {
        return this.zzg;
    }

    public final int E() {
        return this.zzg.size();
    }

    public final int H() {
        int i10;
        switch (this.zzd) {
            case 0:
                i10 = 1;
                break;
            case 1:
                i10 = 2;
                break;
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 5;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 7;
                break;
            default:
                i10 = 0;
                break;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", I7.f17486a, "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new J7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new H7(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(J7.class);
    }

    public final boolean y() {
        return (this.zzb & 1) != 0;
    }

    public final boolean z() {
        return (this.zzb & 2) != 0;
    }
}
