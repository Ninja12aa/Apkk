package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1813p9 extends O1 implements InterfaceC1823q2 {
    private static final C1813p9 zzj;
    private int zzb;
    private int zzd;
    private Y1 zze = A2.f17269e;
    private String zzf = "";
    private String zzg = "";
    private boolean zzh;
    private double zzi;

    static {
        C1813p9 c1813p9 = new C1813p9();
        zzj = c1813p9;
        O1.t(C1813p9.class, c1813p9);
    }

    private C1813p9() {
    }

    public final boolean A() {
        return (this.zzb & 4) != 0;
    }

    public final String B() {
        return this.zzg;
    }

    public final boolean C() {
        return (this.zzb & 8) != 0;
    }

    public final boolean D() {
        return this.zzh;
    }

    public final boolean E() {
        return (this.zzb & 16) != 0;
    }

    public final double F() {
        return this.zzi;
    }

    public final int H() {
        int i10;
        int i11 = this.zzd;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                if (i11 != 2) {
                    i10 = 4;
                    if (i11 != 3) {
                        i10 = i11 != 4 ? 0 : 5;
                    }
                } else {
                    i10 = 3;
                }
            }
        } else {
            i10 = 1;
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
            return new B2(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zzd", C1796o9.f18208a, "zze", C1813p9.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C1813p9();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1779n9(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1813p9.class);
    }

    public final List y() {
        return this.zze;
    }

    public final String z() {
        return this.zzf;
    }
}
