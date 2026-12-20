package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M7 extends O1 implements InterfaceC1823q2 {
    private static final M7 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        M7 m10 = new M7();
        zzg = m10;
        O1.t(M7.class, m10);
    }

    private M7() {
    }

    public final int A() {
        int i10;
        int i11 = this.zze;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                i10 = i11 != 2 ? 0 : 3;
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
            return new B2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", R7.f17669a, "zze", Q7.f17650a, "zzf", U7.f17741a});
        }
        if (i11 == 3) {
            return new M7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new L7(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(M7.class);
    }

    public final int z() {
        int iW = B8.h.w(this.zzd);
        if (iW == 0) {
            return 1;
        }
        return iW;
    }
}
