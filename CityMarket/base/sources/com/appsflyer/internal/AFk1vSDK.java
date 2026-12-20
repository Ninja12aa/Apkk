package com.appsflyer.internal;

import com.medallia.digital.mobilesdk.C2606t1;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1vSDK {
    private static byte[] component3 = new byte[256];
    static final byte[] AFAdRevenueData = new byte[256];
    static final int[] getMediationNetwork = new int[256];
    static final int[] getMonetizationNetwork = new int[256];
    static final int[] getRevenue = new int[256];
    static final int[] getCurrencyIso4217Code = new int[256];
    private static int[] areAllFieldsValid = new int[10];

    static {
        byte[] bArr;
        int i10;
        byte b10 = 1;
        byte b11 = 1;
        do {
            b10 = (byte) (((b10 & 128) != 0 ? 27 : 0) ^ ((b10 << 1) ^ b10));
            byte b12 = (byte) (b11 ^ (b11 << 1));
            byte b13 = (byte) (b12 ^ (b12 << 2));
            byte b14 = (byte) (b13 ^ (b13 << 4));
            b11 = (byte) (b14 ^ ((b14 & 128) != 0 ? (byte) 9 : (byte) 0));
            bArr = component3;
            i10 = b10 & 255;
            int i11 = b11 & 255;
            bArr[i10] = (byte) (((((b11 ^ 99) ^ ((i11 << 1) | (i11 >> 7))) ^ ((i11 << 2) | (i11 >> 6))) ^ ((i11 << 3) | (i11 >> 5))) ^ ((i11 >> 4) | (i11 << 4)));
        } while (i10 != 1);
        bArr[0] = 99;
        for (int i12 = 0; i12 < 256; i12++) {
            int i13 = component3[i12] & 255;
            AFAdRevenueData[i13] = (byte) i12;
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
            getMediationNetwork[i13] = i18;
            getMonetizationNetwork[i13] = (i18 >>> 8) | (i18 << 24);
            getRevenue[i13] = (i18 >>> 16) | (i18 << 16);
            getCurrencyIso4217Code[i13] = (i18 << 8) | (i18 >>> 24);
        }
        areAllFieldsValid[0] = 16777216;
        int i19 = 1;
        for (int i20 = 1; i20 < 10; i20++) {
            i19 <<= 1;
            if (i19 >= 256) {
                i19 ^= 283;
            }
            areAllFieldsValid[i20] = i19 << 24;
        }
    }

    public static byte[][] getMediationNetwork(int i10) {
        byte[][] bArr = new byte[4][];
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = i10 >>> (i11 << 3);
            bArr[i11] = new byte[]{(byte) (i12 & 3), (byte) ((i12 >> 2) & 3), (byte) ((i12 >> 4) & 3), (byte) ((i12 >> 6) & 3)};
        }
        return bArr;
    }

    public static int[] getRevenue(byte[] bArr, int i10) {
        int i11 = i10;
        if (bArr.length != 16) {
            throw new IllegalArgumentException();
        }
        int i12 = 4;
        int i13 = (i11 + 1) * 4;
        int[] iArr = new int[i13];
        int i14 = 0;
        for (int i15 = 0; i15 < 4; i15++) {
            int i16 = i14 + 3;
            int i17 = ((bArr[i14 + 1] & 255) << 16) | (bArr[i14] << 24) | ((bArr[i14 + 2] & 255) << 8);
            i14 += 4;
            iArr[i15] = i17 | (bArr[i16] & 255);
        }
        int i18 = 4;
        int i19 = 0;
        int i20 = 0;
        while (i18 < i13) {
            int i21 = iArr[i18 - 1];
            if (i19 == 0) {
                byte[] bArr2 = component3;
                i21 = ((bArr2[i21 >>> 24] & 255) | (((bArr2[(i21 >>> 16) & C2606t1.f25309c] << 24) | ((bArr2[(i21 >>> 8) & C2606t1.f25309c] & 255) << 16)) | ((bArr2[i21 & C2606t1.f25309c] & 255) << 8))) ^ areAllFieldsValid[i20];
                i19 = 4;
                i20++;
            }
            iArr[i18] = i21 ^ iArr[i18 - 4];
            i18++;
            i19--;
        }
        if (bArr.length != 16) {
            throw new IllegalArgumentException();
        }
        int[] iArr2 = new int[i13];
        int i22 = i11 * 4;
        iArr2[0] = iArr[i22];
        int i23 = 1;
        iArr2[1] = iArr[i22 + 1];
        iArr2[2] = iArr[i22 + 2];
        iArr2[3] = iArr[i22 + 3];
        int i24 = i22 - 4;
        while (i23 < i11) {
            int i25 = iArr[i24];
            int[] iArr3 = getMediationNetwork;
            byte[] bArr3 = component3;
            int i26 = iArr3[bArr3[i25 >>> 24] & 255];
            int[] iArr4 = getMonetizationNetwork;
            int i27 = i26 ^ iArr4[bArr3[(i25 >>> 16) & C2606t1.f25309c] & 255];
            int[] iArr5 = getRevenue;
            int i28 = i27 ^ iArr5[bArr3[(i25 >>> 8) & C2606t1.f25309c] & 255];
            int[] iArr6 = getCurrencyIso4217Code;
            iArr2[i12] = iArr6[bArr3[i25 & C2606t1.f25309c] & 255] ^ i28;
            int i29 = iArr[i24 + 1];
            iArr2[i12 + 1] = ((iArr4[bArr3[(i29 >>> 16) & C2606t1.f25309c] & 255] ^ iArr3[bArr3[i29 >>> 24] & 255]) ^ iArr5[bArr3[(i29 >>> 8) & C2606t1.f25309c] & 255]) ^ iArr6[bArr3[i29 & C2606t1.f25309c] & 255];
            int i30 = iArr[i24 + 2];
            int i31 = i12 + 3;
            iArr2[i12 + 2] = iArr6[bArr3[i30 & C2606t1.f25309c] & 255] ^ ((iArr3[bArr3[i30 >>> 24] & 255] ^ iArr4[bArr3[(i30 >>> 16) & C2606t1.f25309c] & 255]) ^ iArr5[bArr3[(i30 >>> 8) & C2606t1.f25309c] & 255]);
            int i32 = iArr[i24 + 3];
            i12 += 4;
            iArr2[i31] = iArr6[bArr3[i32 & C2606t1.f25309c] & 255] ^ ((iArr3[bArr3[i32 >>> 24] & 255] ^ iArr4[bArr3[(i32 >>> 16) & C2606t1.f25309c] & 255]) ^ iArr5[bArr3[(i32 >>> 8) & C2606t1.f25309c] & 255]);
            i24 -= 4;
            i23++;
            i11 = i10;
        }
        iArr2[i12] = iArr[i24];
        iArr2[i12 + 1] = iArr[i24 + 1];
        iArr2[i12 + 2] = iArr[i24 + 2];
        iArr2[i12 + 3] = iArr[i24 + 3];
        return iArr2;
    }
}
