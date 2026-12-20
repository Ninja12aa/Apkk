package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1609d8 extends O1 implements InterfaceC1823q2 {
    private static final C1609d8 zzd;
    private Y1 zzb = A2.f17269e;

    static {
        C1609d8 c1609d8 = new C1609d8();
        zzd = c1609d8;
        O1.t(C1609d8.class, c1609d8);
    }

    private C1609d8() {
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i11 == 3) {
            return new C1609d8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1592c8(bArr);
        }
        if (i11 == 5) {
            return zzd;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1609d8.class);
    }
}
