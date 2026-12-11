package p3;

import X2.E4;

/* loaded from: classes.dex */
public final class b extends d {

    /* renamed from: d, reason: collision with root package name */
    public final char[] f11516d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b() {
        /*
            r5 = this;
            p3.a r0 = new p3.a
            java.lang.String r1 = "0123456789ABCDEF"
            char[] r1 = r1.toCharArray()
            java.lang.String r2 = "base16()"
            r0.<init>(r2, r1)
            r1 = 0
            r5.<init>(r0, r1)
            r1 = 512(0x200, float:7.17E-43)
            char[] r1 = new char[r1]
            r5.f11516d = r1
            char[] r0 = r0.f11510b
            int r1 = r0.length
            r2 = 16
            r3 = 0
            if (r1 != r2) goto L21
            r1 = 1
            goto L22
        L21:
            r1 = r3
        L22:
            X2.E4.b(r1)
        L25:
            r1 = 256(0x100, float:3.59E-43)
            if (r3 >= r1) goto L3c
            char[] r1 = r5.f11516d
            int r2 = r3 >>> 4
            char r2 = r0[r2]
            r1[r3] = r2
            r2 = r3 | 256(0x100, float:3.59E-43)
            r4 = r3 & 15
            char r4 = r0[r4]
            r1[r2] = r4
            int r3 = r3 + 1
            goto L25
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.b.<init>():void");
    }

    @Override // p3.d
    public final void c(StringBuilder sb, byte[] bArr, int i5) {
        E4.h(0, i5, bArr.length);
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = bArr[i6] & 255;
            char[] cArr = this.f11516d;
            sb.append(cArr[i7]);
            sb.append(cArr[i7 | 256]);
        }
    }
}
