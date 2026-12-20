package com.appsflyer.internal;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1sSDK extends FilterInputStream {
    private final int AFAdRevenueData;
    private byte[] areAllFieldsValid;
    private int[] component1;
    private int component2;
    private byte[] component3;
    private byte[] component4;
    private int copydefault;
    private final int getCurrencyIso4217Code;
    private final int getMediationNetwork;
    private AFk1rSDK getMonetizationNetwork;
    private int getRevenue;
    private int hashCode;
    private int toString;

    public AFk1sSDK(InputStream inputStream, int[] iArr, byte[] bArr, int i10, boolean z10, int i11) {
        this(inputStream, iArr, bArr, i10, false, i11, (byte) 0);
    }

    private AFk1sSDK(InputStream inputStream, int[] iArr, byte[] bArr, int i10, boolean z10, int i11, byte b10) {
        super(new BufferedInputStream(inputStream, 4096));
        this.getRevenue = 1;
        this.hashCode = Integer.MAX_VALUE;
        int iMin = Math.min(Math.max(i10, 3), 16);
        this.AFAdRevenueData = iMin;
        this.areAllFieldsValid = new byte[8];
        byte[] bArr2 = new byte[8];
        this.component4 = bArr2;
        this.component3 = new byte[8];
        this.component1 = new int[2];
        this.component2 = 8;
        this.toString = 8;
        this.copydefault = i11;
        if (i11 == 2) {
            System.arraycopy(bArr, 0, bArr2, 0, 8);
        }
        this.getMonetizationNetwork = new AFk1rSDK(iArr, iMin, true, false);
        this.getCurrencyIso4217Code = 100;
        this.getMediationNetwork = 100;
    }

    private void AFAdRevenueData() {
        if (this.copydefault == 2) {
            byte[] bArr = this.areAllFieldsValid;
            System.arraycopy(bArr, 0, this.component3, 0, bArr.length);
        }
        byte[] bArr2 = this.areAllFieldsValid;
        int i10 = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i11 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i12 = this.AFAdRevenueData;
        AFk1rSDK aFk1rSDK = this.getMonetizationNetwork;
        AFk1uSDK.getMediationNetwork(i10, i11, false, i12, aFk1rSDK.AFAdRevenueData, aFk1rSDK.getCurrencyIso4217Code, this.component1);
        int[] iArr = this.component1;
        int i13 = iArr[0];
        int i14 = iArr[1];
        byte[] bArr3 = this.areAllFieldsValid;
        bArr3[0] = (byte) (i13 >> 24);
        bArr3[1] = (byte) (i13 >> 16);
        bArr3[2] = (byte) (i13 >> 8);
        bArr3[3] = (byte) i13;
        bArr3[4] = (byte) (i14 >> 24);
        bArr3[5] = (byte) (i14 >> 16);
        bArr3[6] = (byte) (i14 >> 8);
        bArr3[7] = (byte) i14;
        if (this.copydefault == 2) {
            for (int i15 = 0; i15 < 8; i15++) {
                byte[] bArr4 = this.areAllFieldsValid;
                bArr4[i15] = (byte) (bArr4[i15] ^ this.component4[i15]);
            }
            byte[] bArr5 = this.component3;
            System.arraycopy(bArr5, 0, this.component4, 0, bArr5.length);
        }
    }

    private int getMediationNetwork() throws IOException {
        if (this.hashCode == Integer.MAX_VALUE) {
            this.hashCode = ((FilterInputStream) this).in.read();
        }
        if (this.component2 == 8) {
            byte[] bArr = this.areAllFieldsValid;
            int i10 = this.hashCode;
            bArr[0] = (byte) i10;
            if (i10 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i11 = 1;
            do {
                int i12 = ((FilterInputStream) this).in.read(this.areAllFieldsValid, i11, 8 - i11);
                if (i12 <= 0) {
                    break;
                }
                i11 += i12;
            } while (i11 < 8);
            if (i11 < 8) {
                throw new IllegalStateException("unexpected block size");
            }
            int i13 = this.getCurrencyIso4217Code;
            if (i13 == this.getMediationNetwork) {
                AFAdRevenueData();
            } else {
                if (this.getRevenue <= i13) {
                    AFAdRevenueData();
                }
                int i14 = this.getRevenue;
                if (i14 < this.getMediationNetwork) {
                    this.getRevenue = i14 + 1;
                } else {
                    this.getRevenue = 1;
                }
            }
            int i15 = ((FilterInputStream) this).in.read();
            this.hashCode = i15;
            this.component2 = 0;
            this.toString = i15 < 0 ? 8 - (this.areAllFieldsValid[7] & 255) : 8;
        }
        return this.toString;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getMediationNetwork();
        return this.toString - this.component2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        getMediationNetwork();
        int i10 = this.component2;
        if (i10 >= this.toString) {
            return -1;
        }
        byte[] bArr = this.areAllFieldsValid;
        this.component2 = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            getMediationNetwork();
            int i14 = this.component2;
            if (i14 >= this.toString) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.areAllFieldsValid;
            this.component2 = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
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
