package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.p.a8;

/* compiled from: DataBlock.java */
/* loaded from: classes5.dex */
final class c1 {
    private final int a;
    private final byte[] b;

    private c1(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c1[] a(byte[] bArr, a8 a8Var, c3 c3Var) {
        if (bArr.length == a8Var.l()) {
            a8.b a = a8Var.a(c3Var);
            a8.a[] a2 = a.a();
            int i = 0;
            for (a8.a aVar : a2) {
                i += aVar.a();
            }
            c1[] c1VarArr = new c1[i];
            int i2 = 0;
            for (a8.a aVar2 : a2) {
                int i3 = 0;
                while (i3 < aVar2.a()) {
                    int b = aVar2.b();
                    c1VarArr[i2] = new c1(b, new byte[a.b() + b]);
                    i3++;
                    i2++;
                }
            }
            int length = c1VarArr[0].b.length;
            int i4 = i - 1;
            while (i4 >= 0 && c1VarArr[i4].b.length != length) {
                i4--;
            }
            int i5 = i4 + 1;
            int b2 = length - a.b();
            int i6 = 0;
            for (int i7 = 0; i7 < b2; i7++) {
                int i8 = 0;
                while (i8 < i2) {
                    c1VarArr[i8].b[i7] = bArr[i6];
                    i8++;
                    i6++;
                }
            }
            int i9 = i5;
            while (i9 < i2) {
                c1VarArr[i9].b[b2] = bArr[i6];
                i9++;
                i6++;
            }
            int length2 = c1VarArr[0].b.length;
            while (b2 < length2) {
                int i10 = 0;
                while (i10 < i2) {
                    c1VarArr[i10].b[i10 < i5 ? b2 : b2 + 1] = bArr[i6];
                    i10++;
                    i6++;
                }
                b2++;
            }
            return c1VarArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] a() {
        return this.b;
    }
}
