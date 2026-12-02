package com.huawei.hms.scankit.p;

/* compiled from: OtsuBinarizer.java */
/* loaded from: classes5.dex */
public final class k5 extends q3 {
    private s e;
    private p4 f;

    public k5(p4 p4Var) {
        super(p4Var);
        this.f = p4Var;
    }

    @Override // com.huawei.hms.scankit.p.q3, com.huawei.hms.scankit.p.o
    public s a() {
        s sVar = this.e;
        if (sVar != null) {
            return sVar;
        }
        p4 c = c();
        int c2 = c.c();
        int a = c.a();
        byte[] b = c.b();
        s sVar2 = new s(c2, a);
        byte[] b2 = this.f.b();
        int c3 = this.f.c();
        int a2 = this.f.a();
        int i = 256;
        int[] iArr = new int[256];
        for (int i2 = 0; i2 < a2; i2++) {
            int i3 = i2 * c3;
            for (int i4 = 0; i4 < c3; i4++) {
                int i5 = b2[i3 + i4] & 255;
                iArr[i5] = iArr[i5] + 1;
            }
        }
        int i6 = 0;
        int i7 = 0;
        double d = 0.0d;
        while (i6 < i) {
            int i8 = 0;
            int i9 = 0;
            double d2 = 0.0d;
            while (i8 < i6) {
                i9 += iArr[i8];
                d2 += r12 * i8;
                i8++;
                iArr = iArr;
                i = 256;
            }
            int[] iArr2 = iArr;
            int i10 = 0;
            double d3 = 0.0d;
            int i11 = i6;
            for (int i12 = i; i11 < i12; i12 = 256) {
                i10 += iArr2[i11];
                d3 += r12 * i11;
                i11++;
                i9 = i9;
            }
            int i13 = i9;
            double d4 = i13;
            int i14 = c3;
            int i15 = a2;
            double d5 = c3 * a2;
            double d6 = d4 / d5;
            byte[] bArr = b;
            double d7 = i10;
            double d8 = d7 / d5;
            double d9 = i13 > 0 ? d2 / d4 : 0.0d;
            double d10 = i10 > 0 ? d3 / d7 : 0.0d;
            double d11 = (d6 * d9) + (d8 * d10);
            double d12 = d9 - d11;
            double d13 = d10 - d11;
            double d14 = (d6 * d12 * d12) + (d8 * d13 * d13);
            if (d14 > d) {
                i7 = i6;
                d = d14;
            }
            i6++;
            b = bArr;
            c3 = i14;
            iArr = iArr2;
            a2 = i15;
            i = 256;
        }
        byte[] bArr2 = b;
        for (int i16 = 0; i16 < a; i16++) {
            int i17 = i16 * c2;
            for (int i18 = 0; i18 < c2; i18++) {
                if ((bArr2[i17 + i18] & 255) <= i7) {
                    sVar2.c(i18, i16);
                }
            }
        }
        this.e = sVar2;
        return sVar2;
    }
}
