package rb;

import com.google.common.base.Ascii;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f33488a = new byte[128];

    /* renamed from: b, reason: collision with root package name */
    private static final char[] f33489b = new char[64];

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 128; i11++) {
            f33488a[i11] = -1;
        }
        for (int i12 = 90; i12 >= 65; i12--) {
            f33488a[i12] = (byte) (i12 - 65);
        }
        for (int i13 = 122; i13 >= 97; i13--) {
            f33488a[i13] = (byte) (i13 - 71);
        }
        for (int i14 = 57; i14 >= 48; i14--) {
            f33488a[i14] = (byte) (i14 + 4);
        }
        byte[] bArr = f33488a;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i15 = 0; i15 <= 25; i15++) {
            f33489b[i15] = (char) (i15 + 65);
        }
        int i16 = 26;
        int i17 = 0;
        while (i16 <= 51) {
            f33489b[i16] = (char) (i17 + 97);
            i16++;
            i17++;
        }
        int i18 = 52;
        while (i18 <= 61) {
            f33489b[i18] = (char) (i10 + 48);
            i18++;
            i10++;
        }
        char[] cArr = f33489b;
        cArr[62] = '+';
        cArr[63] = '/';
    }

    public static byte[] a(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int e10 = e(charArray);
        if (e10 % 4 != 0) {
            return null;
        }
        int i10 = e10 / 4;
        if (i10 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i10 * 3];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < i10 - 1) {
            int i14 = i12 + 1;
            char c10 = charArray[i12];
            if (b(c10)) {
                int i15 = i12 + 2;
                char c11 = charArray[i14];
                if (b(c11)) {
                    int i16 = i12 + 3;
                    char c12 = charArray[i15];
                    if (b(c12)) {
                        i12 += 4;
                        char c13 = charArray[i16];
                        if (b(c13)) {
                            byte[] bArr2 = f33488a;
                            byte b10 = bArr2[c10];
                            byte b11 = bArr2[c11];
                            byte b12 = bArr2[c12];
                            byte b13 = bArr2[c13];
                            bArr[i13] = (byte) ((b10 << 2) | (b11 >> 4));
                            int i17 = i13 + 2;
                            bArr[i13 + 1] = (byte) (((b11 & Ascii.SI) << 4) | ((b12 >> 2) & 15));
                            i13 += 3;
                            bArr[i17] = (byte) ((b12 << 6) | b13);
                            i11++;
                        }
                    }
                }
            }
            return null;
        }
        int i18 = i12 + 1;
        char c14 = charArray[i12];
        if (!b(c14)) {
            return null;
        }
        int i19 = i12 + 2;
        char c15 = charArray[i18];
        if (!b(c15)) {
            return null;
        }
        byte[] bArr3 = f33488a;
        byte b14 = bArr3[c14];
        byte b15 = bArr3[c15];
        char c16 = charArray[i19];
        char c17 = charArray[i12 + 3];
        if (b(c16) && b(c17)) {
            byte b16 = bArr3[c16];
            byte b17 = bArr3[c17];
            bArr[i13] = (byte) ((b14 << 2) | (b15 >> 4));
            bArr[i13 + 1] = (byte) (((b15 & Ascii.SI) << 4) | ((b16 >> 2) & 15));
            bArr[i13 + 2] = (byte) (b17 | (b16 << 6));
            return bArr;
        }
        if (c(c16) && c(c17)) {
            if ((b15 & Ascii.SI) != 0) {
                return null;
            }
            int i20 = i11 * 3;
            byte[] bArr4 = new byte[i20 + 1];
            System.arraycopy(bArr, 0, bArr4, 0, i20);
            bArr4[i13] = (byte) ((b14 << 2) | (b15 >> 4));
            return bArr4;
        }
        if (c(c16) || !c(c17)) {
            return null;
        }
        byte b18 = bArr3[c16];
        if ((b18 & 3) != 0) {
            return null;
        }
        int i21 = i11 * 3;
        byte[] bArr5 = new byte[i21 + 2];
        System.arraycopy(bArr, 0, bArr5, 0, i21);
        bArr5[i13] = (byte) ((b14 << 2) | (b15 >> 4));
        bArr5[i13 + 1] = (byte) (((b18 >> 2) & 15) | ((b15 & Ascii.SI) << 4));
        return bArr5;
    }

    protected static boolean b(char c10) {
        return c10 < 128 && f33488a[c10] != -1;
    }

    protected static boolean c(char c10) {
        return c10 == '=';
    }

    protected static boolean d(char c10) {
        return c10 == ' ' || c10 == '\r' || c10 == '\n' || c10 == '\t';
    }

    protected static int e(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (!d(cArr[i11])) {
                cArr[i10] = cArr[i11];
                i10++;
            }
        }
        return i10;
    }
}
