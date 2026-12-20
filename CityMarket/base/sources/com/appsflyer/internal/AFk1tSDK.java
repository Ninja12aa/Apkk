package com.appsflyer.internal;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1tSDK extends FilterInputStream {
    private int AFInAppEventType;
    private int AFLogger;
    private final int[] areAllFieldsValid;
    private final int component1;
    private final byte[][] component2;
    private final int[] component3;
    private final byte[] component4;
    private int copy;
    private final byte[] copydefault;
    private final int equals;
    private final int hashCode;
    private int toString;
    private static final byte[] AFAdRevenueData = AFk1vSDK.AFAdRevenueData;
    private static final int[] getCurrencyIso4217Code = AFk1vSDK.getMediationNetwork;
    private static final int[] getRevenue = AFk1vSDK.getMonetizationNetwork;
    private static final int[] getMediationNetwork = AFk1vSDK.getRevenue;
    private static final int[] getMonetizationNetwork = AFk1vSDK.getCurrencyIso4217Code;

    public AFk1tSDK(InputStream inputStream, int i10, byte[] bArr, byte[][] bArr2) {
        this(inputStream, i10, bArr, bArr2, (byte) 0);
    }

    private AFk1tSDK(InputStream inputStream, int i10, byte[] bArr, byte[][] bArr2, byte b10) {
        super(new BufferedInputStream(inputStream, 4096));
        this.component3 = new int[4];
        this.component4 = new byte[16];
        this.copydefault = new byte[16];
        this.copy = 1;
        this.toString = Integer.MAX_VALUE;
        this.AFInAppEventType = 16;
        this.AFLogger = 16;
        this.component1 = i10;
        this.areAllFieldsValid = AFk1vSDK.getRevenue(bArr, i10);
        this.component2 = getMediationNetwork(bArr2);
        this.equals = 100;
        this.hashCode = 100;
    }

    private static byte[][] getMediationNetwork(byte[][] bArr) {
        byte[][] bArr2 = new byte[bArr.length][];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = new byte[bArr[i10].length];
            int i11 = 0;
            while (true) {
                byte[] bArr3 = bArr[i10];
                if (i11 < bArr3.length) {
                    bArr2[i10][bArr3[i11]] = (byte) i11;
                    i11++;
                }
            }
        }
        return bArr2;
    }

    private int getRevenue() throws IOException {
        if (this.toString == Integer.MAX_VALUE) {
            this.toString = ((FilterInputStream) this).in.read();
        }
        if (this.AFInAppEventType == 16) {
            byte[] bArr = this.component4;
            int i10 = this.toString;
            bArr[0] = (byte) i10;
            if (i10 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i11 = 1;
            do {
                int i12 = ((FilterInputStream) this).in.read(this.component4, i11, 16 - i11);
                if (i12 <= 0) {
                    break;
                }
                i11 += i12;
            } while (i11 < 16);
            if (i11 < 16) {
                throw new IllegalStateException("unexpected block size");
            }
            int i13 = this.equals;
            if (i13 == this.hashCode) {
                getRevenue(this.component4, this.copydefault);
            } else {
                if (this.copy <= i13) {
                    getRevenue(this.component4, this.copydefault);
                } else {
                    byte[] bArr2 = this.component4;
                    System.arraycopy(bArr2, 0, this.copydefault, 0, bArr2.length);
                }
                int i14 = this.copy;
                if (i14 < this.hashCode) {
                    this.copy = i14 + 1;
                } else {
                    this.copy = 1;
                }
            }
            int i15 = ((FilterInputStream) this).in.read();
            this.toString = i15;
            this.AFInAppEventType = 0;
            this.AFLogger = i15 < 0 ? 16 - (this.copydefault[15] & 255) : 16;
        }
        return this.AFLogger;
    }

    private void getRevenue(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.component3;
        char c10 = 1;
        int i10 = (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        int[] iArr2 = this.areAllFieldsValid;
        iArr[0] = i10 ^ iArr2[0];
        iArr[1] = ((((bArr[4] << 24) | ((bArr[5] & 255) << 16)) | ((bArr[6] & 255) << 8)) | (bArr[7] & 255)) ^ iArr2[1];
        iArr[2] = ((((bArr[8] << 24) | ((bArr[9] & 255) << 16)) | ((bArr[10] & 255) << 8)) | (bArr[11] & 255)) ^ iArr2[2];
        iArr[3] = iArr2[3] ^ (((((bArr[13] & 255) << 16) | (bArr[12] << 24)) | ((bArr[14] & 255) << 8)) | (bArr[15] & 255));
        int i11 = 4;
        int i12 = 1;
        while (i12 < this.component1) {
            int[] iArr3 = getCurrencyIso4217Code;
            int[] iArr4 = this.component3;
            byte[][] bArr3 = this.component2;
            byte[] bArr4 = bArr3[0];
            int i13 = iArr3[iArr4[bArr4[0]] >>> 24];
            int[] iArr5 = getRevenue;
            byte[] bArr5 = bArr3[c10];
            int i14 = i13 ^ iArr5[(iArr4[bArr5[0]] >>> 16) & C2606t1.f25309c];
            int[] iArr6 = getMediationNetwork;
            byte[] bArr6 = bArr3[2];
            int i15 = iArr6[(iArr4[bArr6[0]] >>> 8) & C2606t1.f25309c] ^ i14;
            int[] iArr7 = getMonetizationNetwork;
            byte[] bArr7 = bArr3[3];
            int i16 = iArr7[iArr4[bArr7[0]] & C2606t1.f25309c] ^ i15;
            int[] iArr8 = this.areAllFieldsValid;
            int i17 = i16 ^ iArr8[i11];
            int i18 = ((iArr6[(iArr4[bArr6[c10]] >>> 8) & C2606t1.f25309c] ^ (iArr3[iArr4[bArr4[c10]] >>> 24] ^ iArr5[(iArr4[bArr5[c10]] >>> 16) & C2606t1.f25309c])) ^ iArr7[iArr4[bArr7[c10]] & C2606t1.f25309c]) ^ iArr8[i11 + 1];
            int i19 = (((iArr5[(iArr4[bArr5[2]] >>> 16) & C2606t1.f25309c] ^ iArr3[iArr4[bArr4[2]] >>> 24]) ^ iArr6[(iArr4[bArr6[2]] >>> 8) & C2606t1.f25309c]) ^ iArr7[iArr4[bArr7[2]] & C2606t1.f25309c]) ^ iArr8[i11 + 2];
            int i20 = (((iArr3[iArr4[bArr4[3]] >>> 24] ^ iArr5[(iArr4[bArr5[3]] >>> 16) & C2606t1.f25309c]) ^ iArr6[(iArr4[bArr6[3]] >>> 8) & C2606t1.f25309c]) ^ iArr7[iArr4[bArr7[3]] & C2606t1.f25309c]) ^ iArr8[i11 + 3];
            iArr4[0] = i17;
            iArr4[1] = i18;
            iArr4[2] = i19;
            iArr4[3] = i20;
            i12++;
            i11 += 4;
            c10 = 1;
        }
        int[] iArr9 = this.areAllFieldsValid;
        int i21 = iArr9[i11];
        byte[] bArr8 = AFAdRevenueData;
        int[] iArr10 = this.component3;
        byte[][] bArr9 = this.component2;
        byte[] bArr10 = bArr9[0];
        bArr2[0] = (byte) (bArr8[iArr10[bArr10[0]] >>> 24] ^ (i21 >>> 24));
        byte[] bArr11 = bArr9[1];
        bArr2[1] = (byte) (bArr8[(iArr10[bArr11[0]] >>> 16) & C2606t1.f25309c] ^ (i21 >>> 16));
        byte[] bArr12 = bArr9[2];
        bArr2[2] = (byte) (bArr8[(iArr10[bArr12[0]] >>> 8) & C2606t1.f25309c] ^ (i21 >>> 8));
        byte[] bArr13 = bArr9[3];
        bArr2[3] = (byte) (bArr8[iArr10[bArr13[0]] & C2606t1.f25309c] ^ i21);
        int i22 = iArr9[i11 + 1];
        bArr2[4] = (byte) (bArr8[iArr10[bArr10[1]] >>> 24] ^ (i22 >>> 24));
        bArr2[5] = (byte) (bArr8[(iArr10[bArr11[1]] >>> 16) & C2606t1.f25309c] ^ (i22 >>> 16));
        bArr2[6] = (byte) (bArr8[(iArr10[bArr12[1]] >>> 8) & C2606t1.f25309c] ^ (i22 >>> 8));
        bArr2[7] = (byte) (i22 ^ bArr8[iArr10[bArr13[1]] & C2606t1.f25309c]);
        int i23 = iArr9[i11 + 2];
        bArr2[8] = (byte) (bArr8[iArr10[bArr10[2]] >>> 24] ^ (i23 >>> 24));
        bArr2[9] = (byte) (bArr8[(iArr10[bArr11[2]] >>> 16) & C2606t1.f25309c] ^ (i23 >>> 16));
        bArr2[10] = (byte) (bArr8[(iArr10[bArr12[2]] >>> 8) & C2606t1.f25309c] ^ (i23 >>> 8));
        bArr2[11] = (byte) (i23 ^ bArr8[iArr10[bArr13[2]] & C2606t1.f25309c]);
        int i24 = iArr9[i11 + 3];
        bArr2[12] = (byte) (bArr8[iArr10[bArr10[3]] >>> 24] ^ (i24 >>> 24));
        bArr2[13] = (byte) (bArr8[(iArr10[bArr11[3]] >>> 16) & C2606t1.f25309c] ^ (i24 >>> 16));
        bArr2[14] = (byte) (bArr8[(iArr10[bArr12[3]] >>> 8) & C2606t1.f25309c] ^ (i24 >>> 8));
        bArr2[15] = (byte) (i24 ^ bArr8[iArr10[bArr13[3]] & C2606t1.f25309c]);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getRevenue();
        return this.AFLogger - this.AFInAppEventType;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i10) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        getRevenue();
        int i10 = this.AFInAppEventType;
        if (i10 >= this.AFLogger) {
            return -1;
        }
        byte[] bArr = this.copydefault;
        this.AFInAppEventType = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            getRevenue();
            int i14 = this.AFInAppEventType;
            if (i14 >= this.AFLogger) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.copydefault;
            this.AFInAppEventType = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) {
        long j11 = 0;
        while (j11 < j10 && read() != -1) {
            j11++;
        }
        return j11;
    }
}
