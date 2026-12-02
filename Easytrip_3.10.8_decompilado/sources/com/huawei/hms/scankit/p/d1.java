package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.p.b8;

/* compiled from: DataBlock.java */
/* loaded from: classes5.dex */
final class d1 {
    private final int a;
    private final byte[] b;

    private d1(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d1[] a(byte[] bArr, b8 b8Var, b3 b3Var) {
        if (bArr.length == b8Var.e()) {
            b8.b a = b8Var.a(b3Var);
            b8.a[] a2 = a.a();
            int i = 0;
            for (b8.a aVar : a2) {
                i += aVar.a();
            }
            d1[] d1VarArr = new d1[i];
            int i2 = 0;
            for (b8.a aVar2 : a2) {
                int i3 = 0;
                while (i3 < aVar2.a()) {
                    int b = aVar2.b();
                    d1VarArr[i2] = new d1(b, new byte[a.b() + b]);
                    i3++;
                    i2++;
                }
            }
            int length = d1VarArr[0].b.length;
            int i4 = i - 1;
            while (i4 >= 0 && d1VarArr[i4].b.length != length) {
                i4--;
            }
            return a(d1VarArr, bArr, length, a, i2, i4 + 1);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.a;
    }

    private static d1[] a(d1[] d1VarArr, byte[] bArr, int i, b8.b bVar, int i2, int i3) {
        int b = i - bVar.b();
        int i4 = 0;
        for (int i5 = 0; i5 < b; i5++) {
            int i6 = 0;
            while (i6 < i2) {
                d1VarArr[i6].b[i5] = bArr[i4];
                i6++;
                i4++;
            }
        }
        int i7 = i3;
        while (i7 < i2) {
            d1VarArr[i7].b[b] = bArr[i4];
            i7++;
            i4++;
        }
        int length = d1VarArr[0].b.length;
        while (b < length) {
            int i8 = 0;
            while (i8 < i2) {
                int i9 = i8 < i3 ? b : b + 1;
                if (i8 >= 0 && i8 < d1VarArr.length && w7.a(d1VarArr[i8].b, i9) && w7.a(bArr, i4)) {
                    d1VarArr[i8].b[i9] = bArr[i4];
                    i8++;
                    i4++;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            b++;
        }
        return d1VarArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] a() {
        return this.b;
    }
}
