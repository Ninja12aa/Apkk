package com.appsflyer.internal;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
public final class AFf1rSDK {
    private static byte[] afRDLog = new byte[256];
    static final byte[] values = new byte[256];
    static final int[] AFKeystoreWrapper = new int[256];
    static final int[] AFInAppEventType = new int[256];
    static final int[] AFInAppEventParameterName = new int[256];
    static final int[] valueOf = new int[256];
    private static int[] AFLogger = new int[10];

    static {
        byte[] bArr;
        int i10;
        byte b10 = 1;
        byte b11 = 1;
        do {
            b10 = (byte) (((b10 & UnsignedBytes.MAX_POWER_OF_TWO) != 0 ? 27 : 0) ^ ((b10 << 1) ^ b10));
            byte b12 = (byte) (b11 ^ (b11 << 1));
            byte b13 = (byte) (b12 ^ (b12 << 2));
            byte b14 = (byte) (b13 ^ (b13 << 4));
            b11 = (byte) (b14 ^ ((b14 & UnsignedBytes.MAX_POWER_OF_TWO) != 0 ? (byte) 9 : (byte) 0));
            bArr = afRDLog;
            i10 = b10 & UnsignedBytes.MAX_VALUE;
            int i11 = b11 & UnsignedBytes.MAX_VALUE;
            bArr[i10] = (byte) (((((b11 ^ 99) ^ ((i11 << 1) | (i11 >> 7))) ^ ((i11 << 2) | (i11 >> 6))) ^ ((i11 << 3) | (i11 >> 5))) ^ ((i11 >> 4) | (i11 << 4)));
        } while (i10 != 1);
        bArr[0] = 99;
        for (int i12 = 0; i12 < 256; i12++) {
            int i13 = afRDLog[i12] & UnsignedBytes.MAX_VALUE;
            values[i13] = (byte) i12;
            int i14 = i12 << 1;
            if (i14 >= 256) {
                i14 ^= 283;
            }
            int i15 = i14 << 1;
            if (i15 >= 256) {
                i15 ^= 283;
            }
            int i16 = i15 << 1;
            if (i16 >= 256) {
                i16 ^= 283;
            }
            int i17 = i16 ^ i12;
            int i18 = ((i14 ^ (i15 ^ i16)) << 24) | (i17 << 16) | ((i17 ^ i15) << 8) | (i17 ^ i14);
            AFKeystoreWrapper[i13] = i18;
            AFInAppEventType[i13] = (i18 >>> 8) | (i18 << 24);
            AFInAppEventParameterName[i13] = (i18 >>> 16) | (i18 << 16);
            valueOf[i13] = (i18 << 8) | (i18 >>> 24);
        }
        AFLogger[0] = 16777216;
        int i19 = 1;
        for (int i20 = 1; i20 < 10; i20++) {
            i19 <<= 1;
            if (i19 >= 256) {
                i19 ^= 283;
            }
            AFLogger[i20] = i19 << 24;
        }
    }

    static int[] AFInAppEventParameterName(byte[] bArr, int i10) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException();
        }
        int i11 = (i10 + 1) * 4;
        int[] iArr = new int[i11];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < 4; i14++) {
            int i15 = i13 + 3;
            int i16 = ((bArr[i13 + 1] & UnsignedBytes.MAX_VALUE) << 16) | (bArr[i13] << Ascii.CAN) | ((bArr[i13 + 2] & UnsignedBytes.MAX_VALUE) << 8);
            i13 += 4;
            iArr[i14] = i16 | (bArr[i15] & UnsignedBytes.MAX_VALUE);
        }
        int i17 = 0;
        int i18 = 4;
        while (i18 < i11) {
            int i19 = iArr[i18 - 1];
            if (i12 == 0) {
                byte[] bArr2 = afRDLog;
                i19 = ((bArr2[i19 >>> 24] & UnsignedBytes.MAX_VALUE) | (((bArr2[(i19 >>> 16) & j3.f23711c] << Ascii.CAN) | ((bArr2[(i19 >>> 8) & j3.f23711c] & UnsignedBytes.MAX_VALUE) << 16)) | ((bArr2[i19 & j3.f23711c] & UnsignedBytes.MAX_VALUE) << 8))) ^ AFLogger[i17];
                i17++;
                i12 = 4;
            }
            iArr[i18] = i19 ^ iArr[i18 - 4];
            i18++;
            i12--;
        }
        return AFKeystoreWrapper(bArr, iArr, i10);
    }

    private static int[] AFKeystoreWrapper(byte[] bArr, int[] iArr, int i10) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException();
        }
        int i11 = 4;
        int[] iArr2 = new int[(i10 + 1) * 4];
        int i12 = i10 * 4;
        iArr2[0] = iArr[i12];
        iArr2[1] = iArr[i12 + 1];
        iArr2[2] = iArr[i12 + 2];
        iArr2[3] = iArr[i12 + 3];
        int i13 = i12 - 4;
        for (int i14 = 1; i14 < i10; i14++) {
            int i15 = iArr[i13];
            int[] iArr3 = AFKeystoreWrapper;
            byte[] bArr2 = afRDLog;
            int i16 = iArr3[bArr2[i15 >>> 24] & UnsignedBytes.MAX_VALUE];
            int[] iArr4 = AFInAppEventType;
            int i17 = i16 ^ iArr4[bArr2[(i15 >>> 16) & j3.f23711c] & UnsignedBytes.MAX_VALUE];
            int[] iArr5 = AFInAppEventParameterName;
            int i18 = i17 ^ iArr5[bArr2[(i15 >>> 8) & j3.f23711c] & UnsignedBytes.MAX_VALUE];
            int[] iArr6 = valueOf;
            iArr2[i11] = iArr6[bArr2[i15 & j3.f23711c] & UnsignedBytes.MAX_VALUE] ^ i18;
            int i19 = iArr[i13 + 1];
            iArr2[i11 + 1] = iArr6[bArr2[i19 & j3.f23711c] & UnsignedBytes.MAX_VALUE] ^ ((iArr4[bArr2[(i19 >>> 16) & j3.f23711c] & UnsignedBytes.MAX_VALUE] ^ iArr3[bArr2[i19 >>> 24] & UnsignedBytes.MAX_VALUE]) ^ iArr5[bArr2[(i19 >>> 8) & j3.f23711c] & UnsignedBytes.MAX_VALUE]);
            int i20 = iArr[i13 + 2];
            int i21 = i11 + 3;
            iArr2[i11 + 2] = iArr6[bArr2[i20 & j3.f23711c] & UnsignedBytes.MAX_VALUE] ^ ((iArr3[bArr2[i20 >>> 24] & UnsignedBytes.MAX_VALUE] ^ iArr4[bArr2[(i20 >>> 16) & j3.f23711c] & UnsignedBytes.MAX_VALUE]) ^ iArr5[bArr2[(i20 >>> 8) & j3.f23711c] & UnsignedBytes.MAX_VALUE]);
            int i22 = iArr[i13 + 3];
            i11 += 4;
            iArr2[i21] = iArr6[bArr2[i22 & j3.f23711c] & UnsignedBytes.MAX_VALUE] ^ ((iArr3[bArr2[i22 >>> 24] & UnsignedBytes.MAX_VALUE] ^ iArr4[bArr2[(i22 >>> 16) & j3.f23711c] & UnsignedBytes.MAX_VALUE]) ^ iArr5[bArr2[(i22 >>> 8) & j3.f23711c] & UnsignedBytes.MAX_VALUE]);
            i13 -= 4;
        }
        iArr2[i11] = iArr[i13];
        iArr2[i11 + 1] = iArr[i13 + 1];
        iArr2[i11 + 2] = iArr[i13 + 2];
        iArr2[i11 + 3] = iArr[i13 + 3];
        return iArr2;
    }

    public static byte[][] AFInAppEventParameterName(int i10) {
        byte[][] bArr = new byte[4][];
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = i10 >>> (i11 << 3);
            bArr[i11] = new byte[]{(byte) (i12 & 3), (byte) ((i12 >> 2) & 3), (byte) ((i12 >> 4) & 3), (byte) ((i12 >> 6) & 3)};
        }
        return bArr;
    }
}
