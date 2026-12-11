package o3;

import X2.F4;

/* renamed from: o3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1664b {

    /* renamed from: S, reason: collision with root package name */
    public static final char[] f11422S = "0123456789abcdef".toCharArray();

    public final boolean equals(Object obj) {
        boolean z2;
        if (obj instanceof AbstractC1664b) {
            AbstractC1664b abstractC1664b = (AbstractC1664b) obj;
            byte[] bArr = ((C1663a) this).f11421T;
            if (bArr.length * 8 == ((C1663a) abstractC1664b).f11421T.length * 8) {
                int length = bArr.length;
                byte[] bArr2 = ((C1663a) abstractC1664b).f11421T;
                if (length != bArr2.length) {
                    z2 = false;
                } else {
                    z2 = true;
                    for (int i5 = 0; i5 < bArr.length; i5++) {
                        z2 &= bArr[i5] == bArr2[i5];
                    }
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        byte[] bArr = ((C1663a) this).f11421T;
        if (bArr.length * 8 >= 32) {
            boolean z2 = bArr.length >= 4;
            int length = bArr.length;
            if (z2) {
                return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
            }
            throw new IllegalStateException(F4.a("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }
        int i5 = bArr[0] & 255;
        for (int i6 = 1; i6 < bArr.length; i6++) {
            i5 |= (bArr[i6] & 255) << (i6 * 8);
        }
        return i5;
    }

    public final String toString() {
        byte[] bArr = ((C1663a) this).f11421T;
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            char[] cArr = f11422S;
            sb.append(cArr[(b2 >> 4) & 15]);
            sb.append(cArr[b2 & 15]);
        }
        return sb.toString();
    }
}
