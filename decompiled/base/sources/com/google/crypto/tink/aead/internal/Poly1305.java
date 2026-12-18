package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.subtle.Bytes;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class Poly1305 {
    private static long load32(byte[] bArr, int i) {
        return (((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16)) & 4294967295L;
    }

    private static long load26(byte[] bArr, int i, int i2) {
        return (load32(bArr, i) >> i2) & 67108863;
    }

    private static void toByteArray(byte[] bArr, long j, int i) {
        int i2 = 0;
        while (i2 < 4) {
            bArr[i + i2] = (byte) (255 & j);
            i2++;
            j >>= 8;
        }
    }

    private static void copyBlockSize(byte[] bArr, byte[] bArr2, int i) {
        int min = Math.min(16, bArr2.length - i);
        System.arraycopy(bArr2, i, bArr, 0, min);
        bArr[min] = 1;
        if (min != 16) {
            Arrays.fill(bArr, min + 1, bArr.length, (byte) 0);
        }
    }

    public static byte[] computeMac(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long load26 = load26(bArr, 0, 0) & 67108863;
        int i = 3;
        int i2 = 2;
        long load262 = load26(bArr, 3, 2) & 67108611;
        long load263 = load26(bArr, 6, 4) & 67092735;
        long load264 = load26(bArr, 9, 6) & 66076671;
        long load265 = load26(bArr, 12, 8) & 1048575;
        long j = load262 * 5;
        long j2 = load263 * 5;
        long j3 = load264 * 5;
        long j4 = load265 * 5;
        byte[] bArr3 = new byte[17];
        long j5 = 0;
        int i3 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        while (i3 < bArr2.length) {
            copyBlockSize(bArr3, bArr2, i3);
            long load266 = j9 + load26(bArr3, 0, 0);
            long load267 = j5 + load26(bArr3, i, i2);
            long load268 = j6 + load26(bArr3, 6, 4);
            long load269 = j7 + load26(bArr3, 9, 6);
            long j10 = load262;
            long load2610 = j8 + (load26(bArr3, 12, 8) | (bArr3[16] << 24));
            long j11 = (load266 * load26) + (load267 * j4) + (load268 * j3) + (load269 * j2) + (load2610 * j);
            long j12 = (load266 * j10) + (load267 * load26) + (load268 * j4) + (load269 * j3) + (load2610 * j2);
            long j13 = (load266 * load263) + (load267 * j10) + (load268 * load26) + (load269 * j4) + (load2610 * j3);
            long j14 = (load266 * load264) + (load267 * load263) + (load268 * j10) + (load269 * load26) + (load2610 * j4);
            long j15 = (load266 * load265) + (load267 * load264) + (load268 * load263) + (load269 * j10) + (load2610 * load26);
            long j16 = j12 + (j11 >> 26);
            long j17 = j13 + (j16 >> 26);
            j6 = j17 & 67108863;
            long j18 = j14 + (j17 >> 26);
            j7 = j18 & 67108863;
            long j19 = j15 + (j18 >> 26);
            j8 = j19 & 67108863;
            long j20 = (j11 & 67108863) + ((j19 >> 26) * 5);
            j9 = j20 & 67108863;
            j5 = (j16 & 67108863) + (j20 >> 26);
            i3 += 16;
            load262 = j10;
            i = 3;
            i2 = 2;
        }
        long j21 = j6 + (j5 >> 26);
        long j22 = j21 & 67108863;
        long j23 = j7 + (j21 >> 26);
        long j24 = j23 & 67108863;
        long j25 = j8 + (j23 >> 26);
        long j26 = j25 & 67108863;
        long j27 = j9 + ((j25 >> 26) * 5);
        long j28 = j27 & 67108863;
        long j29 = (j5 & 67108863) + (j27 >> 26);
        long j30 = j28 + 5;
        long j31 = j30 & 67108863;
        long j32 = (j30 >> 26) + j29;
        long j33 = j22 + (j32 >> 26);
        long j34 = j24 + (j33 >> 26);
        long j35 = j34 & 67108863;
        long j36 = (j26 + (j34 >> 26)) - 67108864;
        long j37 = j36 >> 63;
        long j38 = j28 & j37;
        long j39 = j29 & j37;
        long j40 = j22 & j37;
        long j41 = j24 & j37;
        long j42 = j26 & j37;
        long j43 = ~j37;
        long j44 = (j32 & 67108863 & j43) | j39;
        long j45 = (j33 & 67108863 & j43) | j40;
        long j46 = (j35 & j43) | j41;
        long j47 = j42 | (j36 & j43);
        long j48 = (j38 | (j31 & j43) | (j44 << 26)) & 4294967295L;
        long j49 = ((j44 >> 6) | (j45 << 20)) & 4294967295L;
        long j50 = ((j45 >> 12) | (j46 << 14)) & 4294967295L;
        long j51 = ((j46 >> 18) | (j47 << 8)) & 4294967295L;
        long load32 = j48 + load32(bArr, 16);
        long j52 = load32 & 4294967295L;
        long load322 = j49 + load32(bArr, 20) + (load32 >> 32);
        long j53 = load322 & 4294967295L;
        long load323 = j50 + load32(bArr, 24) + (load322 >> 32);
        long j54 = load323 & 4294967295L;
        long load324 = (j51 + load32(bArr, 28) + (load323 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        toByteArray(bArr4, j52, 0);
        toByteArray(bArr4, j53, 4);
        toByteArray(bArr4, j54, 8);
        toByteArray(bArr4, load324, 12);
        return bArr4;
    }

    public static void verifyMac(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (!Bytes.equal(computeMac(bArr, bArr2), bArr3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
