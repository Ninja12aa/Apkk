package com.huawei.hms.scankit.p;

/* compiled from: BinaryBitmap.java */
/* loaded from: classes5.dex */
public final class p {
    private final o a;
    private s b;

    public p(o oVar) {
        if (oVar != null) {
            this.a = oVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    public r a(int i, int i2) throws a {
        int i3;
        int e = e();
        if (e >= 45) {
            r rVar = new r(e);
            byte[] bArr = new byte[e];
            a().c().a(i, bArr);
            int[] iArr = new int[e];
            int[] iArr2 = new int[e];
            int i4 = bArr[0] & 255;
            iArr[0] = i4;
            iArr2[0] = i4 * i4;
            for (int i5 = 1; i5 < e; i5++) {
                iArr[i5] = iArr[i5 - 1] + (bArr[i5] & 255);
            }
            if (i2 == 0) {
                int i6 = 23;
                while (true) {
                    i3 = e - 22;
                    if (i6 >= i3) {
                        break;
                    }
                    if ((bArr[i6] & 255) + 5 < (iArr[i6 + 22] - iArr[i6 - 23]) / 45) {
                        rVar.g(i6);
                    }
                    i6++;
                }
                if (rVar.b(23)) {
                    rVar.c(0, 23);
                }
                if (rVar.b(e - 23)) {
                    rVar.c(i3, e);
                }
                return rVar;
            }
            return a(45, e, iArr, iArr2, bArr, 22);
        }
        throw a.a();
    }

    public s b() throws a {
        if (this.b == null) {
            this.b = this.a.a();
        }
        return this.b;
    }

    public int c() {
        return this.a.b();
    }

    public byte[] d() {
        return this.a.c().b();
    }

    public int e() {
        return this.a.d();
    }

    private r a(int i, int i2, int[] iArr, int[] iArr2, byte[] bArr, int i3) {
        int i4;
        r rVar = new r(i2);
        for (int i5 = 1; i5 < i2; i5++) {
            int i6 = iArr2[i5 - 1];
            byte b = bArr[i5];
            iArr2[i5] = i6 + ((b & 255) * (b & 255));
        }
        int i7 = i3 + 1;
        int i8 = i7;
        while (true) {
            i4 = i2 - i3;
            if (i8 >= i4) {
                break;
            }
            double d = iArr[i8 + i3] - iArr[(i8 - i3) - 1];
            double d2 = i;
            if ((bArr[i8] & 255) <= (d / d2) * ((0.5f * (Math.sqrt(((iArr2[r6] - iArr2[r8]) - ((d * d) / d2)) / (i - 1)) / 127)) + 1.0d)) {
                rVar.g(i8);
            }
            i8++;
        }
        if (rVar.b(i7)) {
            rVar.c(0, i7);
        }
        if (rVar.b(i4 - 1)) {
            rVar.c(i4, i2);
        }
        return rVar;
    }

    public r a(int i, r rVar) throws a {
        return this.a.a(i, rVar);
    }

    public void a(s sVar) {
        this.b = sVar;
    }

    public p a(int i, int i2, int i3, int i4) {
        return new p(this.a.a(this.a.c().a(i, i2, i3, i4)));
    }

    public o a() {
        return this.a;
    }
}
