package com.huawei.hms.scankit.p;

import java.util.Map;

/* compiled from: Decoder.java */
/* loaded from: classes5.dex */
public final class t1 {
    private z7 b = null;
    private final p6 a = new p6(o3.m);

    public w1 a(s sVar, Map<l1, ?> map) throws a {
        v vVar = new v(sVar);
        z7 a = vVar.a();
        this.b = a;
        e1[] a2 = e1.a(vVar.b(), a);
        int i = 0;
        for (e1 e1Var : a2) {
            i += e1Var.b();
        }
        byte[] bArr = new byte[i];
        int length = a2.length;
        for (int i2 = 0; i2 < length; i2++) {
            e1 e1Var2 = a2[i2];
            byte[] a3 = e1Var2.a();
            int b = e1Var2.b();
            a(a3, b);
            for (int i3 = 0; i3 < b; i3++) {
                bArr[(i3 * length) + i2] = a3[i3];
            }
        }
        return o1.a(bArr, map);
    }

    private void a(byte[] bArr, int i) throws a {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (a unused) {
            throw a.a();
        }
    }

    public z7 a() {
        return this.b;
    }
}
