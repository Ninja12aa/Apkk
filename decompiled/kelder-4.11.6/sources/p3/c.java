package p3;

import X2.E4;

/* loaded from: classes.dex */
public final class c extends d {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            r0 = 61
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            p3.a r1 = new p3.a
            char[] r4 = r4.toCharArray()
            r1.<init>(r3, r4)
            r2.<init>(r1, r0)
            char[] r3 = r1.f11510b
            int r3 = r3.length
            r4 = 64
            if (r3 != r4) goto L1b
            r3 = 1
            goto L1c
        L1b:
            r3 = 0
        L1c:
            X2.E4.b(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.c.<init>(java.lang.String, java.lang.String):void");
    }

    @Override // p3.d
    public final void c(StringBuilder sb, byte[] bArr, int i5) {
        int i6 = 0;
        E4.h(0, i5, bArr.length);
        for (int i7 = i5; i7 >= 3; i7 -= 3) {
            int i8 = i6 + 2;
            int i9 = ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6] & 255) << 16);
            i6 += 3;
            int i10 = i9 | (bArr[i8] & 255);
            C1682a c1682a = this.f11518a;
            sb.append(c1682a.f11510b[i10 >>> 18]);
            char[] cArr = c1682a.f11510b;
            sb.append(cArr[(i10 >>> 12) & 63]);
            sb.append(cArr[(i10 >>> 6) & 63]);
            sb.append(cArr[i10 & 63]);
        }
        if (i6 < i5) {
            b(i6, i5 - i6, sb, bArr);
        }
    }
}
