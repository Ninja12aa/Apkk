package p107gc;

import net.jcip.annotations.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class b5 extends Q4 {
    public b5(String str) {
        super(str);
    }

    public static b5 c(byte[] bArr) {
        int i10;
        String str;
        int length = bArr != null ? bArr.length : 0;
        if (length == 0) {
            str = "";
        } else {
            int i11 = length / 3;
            int i12 = i11 * 3;
            if (length == 0) {
                i10 = 0;
            } else {
                i10 = i11 << 2;
                int i13 = length % 3;
                if (i13 != 0) {
                    i10 = i10 + i13 + 1;
                }
            }
            byte[] bArr2 = new byte[i10];
            int i14 = 0;
            int i15 = 0;
            while (i14 < i12) {
                int i16 = i14 + 2;
                int i17 = ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14] & 255) << 16);
                i14 += 3;
                int i18 = i17 | (bArr[i16] & 255);
                bArr2[i15] = X4.c((i18 >>> 18) & 63);
                bArr2[i15 + 1] = X4.c((i18 >>> 12) & 63);
                int i19 = i15 + 3;
                bArr2[i15 + 2] = X4.c((i18 >>> 6) & 63);
                i15 += 4;
                bArr2[i19] = X4.c(i18 & 63);
            }
            int i20 = length - i12;
            if (i20 > 0) {
                int i21 = ((bArr[i12] & 255) << 10) | (i20 == 2 ? (bArr[length - 1] & 255) << 2 : 0);
                if (i20 == 2) {
                    bArr2[i10 - 3] = X4.c(i21 >> 12);
                    bArr2[i10 - 2] = X4.c((i21 >>> 6) & 63);
                    bArr2[i10 - 1] = X4.c(i21 & 63);
                } else {
                    bArr2[i10 - 2] = X4.c(i21 >> 12);
                    bArr2[i10 - 1] = X4.c((i21 >>> 6) & 63);
                }
            }
            str = new String(bArr2, C2760k.f28305a);
        }
        return new b5(str);
    }

    @Override // p107gc.Q4
    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof b5)) {
            if (this.f27951a.equals(obj.toString())) {
                return true;
            }
        }
        return false;
    }
}
