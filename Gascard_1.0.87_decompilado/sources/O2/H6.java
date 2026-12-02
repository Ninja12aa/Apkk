package O2;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class H6 {
    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 32) {
            long b6 = b(bArr, 0) & 67108863;
            int i6 = 3;
            long b7 = (b(bArr, 3) >> 2) & 67108611;
            long b8 = (b(bArr, 6) >> 4) & 67092735;
            long b9 = (b(bArr, 9) >> 6) & 66076671;
            long b10 = (b(bArr, 12) >> 8) & 1048575;
            long j = b7 * 5;
            long j6 = b8 * 5;
            long j7 = b9 * 5;
            long j8 = b10 * 5;
            byte[] bArr3 = new byte[17];
            long j9 = 0;
            long j10 = 0;
            long j11 = 0;
            long j12 = 0;
            long j13 = 0;
            int i7 = 0;
            while (i7 < bArr2.length) {
                int min = Math.min(16, bArr2.length - i7);
                System.arraycopy(bArr2, i7, bArr3, 0, min);
                bArr3[min] = 1;
                if (min != 16) {
                    Arrays.fill(bArr3, min + 1, 17, (byte) 0);
                }
                long b11 = j13 + (b(bArr3, 0) & 67108863);
                long b12 = j9 + ((b(bArr3, i6) >> 2) & 67108863);
                long b13 = j10 + ((b(bArr3, 6) >> 4) & 67108863);
                long b14 = j11 + ((b(bArr3, 9) >> 6) & 67108863);
                long j14 = b7;
                long b15 = j12 + (((b(bArr3, 12) >> 8) & 67108863) | (bArr3[16] << 24));
                long j15 = (b15 * j) + (b14 * j6) + (b13 * j7) + (b12 * j8) + (b11 * b6);
                long j16 = (b15 * j6) + (b14 * j7) + (b13 * j8) + (b12 * b6) + (b11 * j14);
                long j17 = (b15 * j7) + (b14 * j8) + (b13 * b6) + (b12 * j14) + (b11 * b8);
                long j18 = (b15 * j8) + (b14 * b6) + (b13 * j14) + (b12 * b8) + (b11 * b9);
                long j19 = b14 * j14;
                long j20 = b15 * b6;
                long j21 = j16 + (j15 >> 26);
                long j22 = j17 + (j21 >> 26);
                long j23 = j18 + (j22 >> 26);
                long j24 = j20 + j19 + (b13 * b8) + (b12 * b9) + (b11 * b10) + (j23 >> 26);
                long j25 = j24 >> 26;
                j12 = j24 & 67108863;
                long j26 = (j25 * 5) + (j15 & 67108863);
                i7 += 16;
                j10 = j22 & 67108863;
                j11 = j23 & 67108863;
                j13 = j26 & 67108863;
                j9 = (j21 & 67108863) + (j26 >> 26);
                b7 = j14;
                i6 = 3;
            }
            long j27 = j10 + (j9 >> 26);
            long j28 = j27 & 67108863;
            long j29 = j11 + (j27 >> 26);
            long j30 = j29 & 67108863;
            long j31 = j12 + (j29 >> 26);
            long j32 = j31 & 67108863;
            long j33 = ((j31 >> 26) * 5) + j13;
            long j34 = j33 >> 26;
            long j35 = j33 & 67108863;
            long j36 = (j9 & 67108863) + j34;
            long j37 = j35 + 5;
            long j38 = j37 & 67108863;
            long j39 = j36 + (j37 >> 26);
            long j40 = j28 + (j39 >> 26);
            long j41 = j30 + (j40 >> 26);
            long j42 = j41 & 67108863;
            long j43 = (j32 + (j41 >> 26)) - 67108864;
            long j44 = j43 >> 63;
            long j45 = j35 & j44;
            long j46 = j36 & j44;
            long j47 = j28 & j44;
            long j48 = j30 & j44;
            long j49 = j32 & j44;
            long j50 = ~j44;
            long j51 = j46 | (j39 & 67108863 & j50);
            long j52 = j47 | (j40 & 67108863 & j50);
            long j53 = j48 | (j42 & j50);
            long j54 = (j45 | (j38 & j50) | (j51 << 26)) & 4294967295L;
            long j55 = ((j51 >> 6) | (j52 << 20)) & 4294967295L;
            long j56 = ((j52 >> 12) | (j53 << 14)) & 4294967295L;
            long j57 = ((j53 >> 18) | ((j49 | (j43 & j50)) << 8)) & 4294967295L;
            long b16 = b(bArr, 16) + j54;
            long j58 = b16 & 4294967295L;
            long b17 = b(bArr, 20) + j55 + (b16 >> 32);
            long b18 = b(bArr, 24) + j56 + (b17 >> 32);
            long b19 = (b(bArr, 28) + j57 + (b18 >> 32)) & 4294967295L;
            byte[] bArr4 = new byte[16];
            c(0, j58, bArr4);
            c(4, b17 & 4294967295L, bArr4);
            c(8, b18 & 4294967295L, bArr4);
            c(12, b19, bArr4);
            return bArr4;
        }
        throw new IllegalArgumentException("The key length in bytes must be 32.");
    }

    public static long b(byte[] bArr, int i6) {
        return (((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16)) & 4294967295L;
    }

    public static void c(int i6, long j, byte[] bArr) {
        int i7 = 0;
        while (i7 < 4) {
            bArr[i6 + i7] = (byte) (255 & j);
            i7++;
            j >>= 8;
        }
    }
}
