package X6;

import io.flutter.embedding.android.KeyboardMap;
import java.util.Arrays;

/* JADX INFO: compiled from: Poly1305.java */
/* JADX INFO: loaded from: classes.dex */
public class r {
    private r() {
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        byte b10 = 0;
        long jB = b(0, bArr) & 67108863;
        long jB2 = (b(3, bArr) >> 2) & 67108611;
        long jB3 = (b(6, bArr) >> 4) & 67092735;
        long jB4 = (b(9, bArr) >> 6) & 66076671;
        long jB5 = (b(12, bArr) >> 8) & 1048575;
        long j10 = jB2 * 5;
        long j11 = jB3 * 5;
        long j12 = jB4 * 5;
        long j13 = jB5 * 5;
        int i10 = 17;
        byte[] bArr3 = new byte[17];
        long j14 = 0;
        int i11 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        while (i11 < bArr2.length) {
            int iMin = Math.min(16, bArr2.length - i11);
            System.arraycopy(bArr2, i11, bArr3, b10, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, i10, b10);
            }
            long jB6 = j18 + (b(b10, bArr3) & 67108863);
            long jB7 = j14 + ((b(3, bArr3) >> 2) & 67108863);
            long jB8 = j15 + ((b(6, bArr3) >> 4) & 67108863);
            long jB9 = j16 + ((b(9, bArr3) >> 6) & 67108863);
            long jB10 = j17 + (((b(12, bArr3) >> 8) & 67108863) | ((long) (bArr3[16] << 24)));
            long j19 = (jB10 * j10) + (jB9 * j11) + (jB8 * j12) + (jB7 * j13) + (jB6 * jB);
            long j20 = (jB10 * j11) + (jB9 * j12) + (jB8 * j13) + (jB7 * jB) + (jB6 * jB2);
            long j21 = (jB10 * j12) + (jB9 * j13) + (jB8 * jB) + (jB7 * jB2) + (jB6 * jB3);
            long j22 = (jB10 * j13) + (jB9 * jB) + (jB8 * jB2) + (jB7 * jB3) + (jB6 * jB4);
            long j23 = jB9 * jB2;
            long j24 = jB10 * jB;
            long j25 = j20 + (j19 >> 26);
            long j26 = j21 + (j25 >> 26);
            long j27 = j22 + (j26 >> 26);
            long j28 = j24 + j23 + (jB8 * jB3) + (jB7 * jB4) + (jB6 * jB5) + (j27 >> 26);
            long j29 = j28 >> 26;
            j17 = j28 & 67108863;
            long j30 = (j29 * 5) + (j19 & 67108863);
            long j31 = j30 & 67108863;
            j14 = (j25 & 67108863) + (j30 >> 26);
            i11 += 16;
            j15 = j26 & 67108863;
            j16 = j27 & 67108863;
            b10 = 0;
            i10 = 17;
            j18 = j31;
        }
        long j32 = j15 + (j14 >> 26);
        long j33 = j32 & 67108863;
        long j34 = j16 + (j32 >> 26);
        long j35 = j34 & 67108863;
        long j36 = j17 + (j34 >> 26);
        long j37 = j36 & 67108863;
        long j38 = ((j36 >> 26) * 5) + j18;
        long j39 = j38 >> 26;
        long j40 = j38 & 67108863;
        long j41 = (j14 & 67108863) + j39;
        long j42 = j40 + 5;
        long j43 = j42 & 67108863;
        long j44 = j41 + (j42 >> 26);
        long j45 = j33 + (j44 >> 26);
        long j46 = j35 + (j45 >> 26);
        long j47 = (j37 + (j46 >> 26)) - 67108864;
        long j48 = j47 >> 63;
        long j49 = ~j48;
        long j50 = (j41 & j48) | (j44 & 67108863 & j49);
        long j51 = (j33 & j48) | (j45 & 67108863 & j49);
        long j52 = (j35 & j48) | (j46 & 67108863 & j49);
        long j53 = ((j40 & j48) | (j43 & j49) | (j50 << 26)) & KeyboardMap.kValueMask;
        long j54 = ((j50 >> 6) | (j51 << 20)) & KeyboardMap.kValueMask;
        long j55 = ((j51 >> 12) | (j52 << 14)) & KeyboardMap.kValueMask;
        long j56 = ((((j47 & j49) | (j37 & j48)) << 8) | (j52 >> 18)) & KeyboardMap.kValueMask;
        long jB11 = b(16, bArr) + j53;
        long j57 = jB11 & KeyboardMap.kValueMask;
        long jB12 = b(20, bArr) + j54 + (jB11 >> 32);
        long j58 = jB12 & KeyboardMap.kValueMask;
        long jB13 = b(24, bArr) + j55 + (jB12 >> 32);
        long j59 = jB13 & KeyboardMap.kValueMask;
        long jB14 = (b(28, bArr) + j56 + (jB13 >> 32)) & KeyboardMap.kValueMask;
        byte[] bArr4 = new byte[16];
        c(bArr4, 0, j57);
        c(bArr4, 4, j58);
        c(bArr4, 8, j59);
        c(bArr4, 12, jB14);
        return bArr4;
    }

    public static long b(int i10, byte[] bArr) {
        return ((long) (((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16))) & KeyboardMap.kValueMask;
    }

    public static void c(byte[] bArr, int i10, long j10) {
        int i11 = 0;
        while (i11 < 4) {
            bArr[i10 + i11] = (byte) (255 & j10);
            i11++;
            j10 >>= 8;
        }
    }
}
