package com.appsflyer.internal;

import com.google.android.gms.common.api.Api;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AFf1xSDK extends FilterInputStream {
    private byte[] AFInAppEventParameterName;
    private byte[] AFInAppEventType;
    private byte[] AFKeystoreWrapper;
    private int AFLogger;
    private int afDebugLog;
    private int[] afErrorLog;
    private int afInfoLog;
    private int afRDLog;
    private final int valueOf;
    private AFf1vSDK values;

    public AFf1xSDK(InputStream inputStream, int[] iArr, byte[] bArr, int i10, boolean z10, int i11) {
        super(inputStream);
        this.afDebugLog = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        int min = Math.min(Math.max(i10, 3), 16);
        this.valueOf = min;
        this.AFKeystoreWrapper = new byte[8];
        byte[] bArr2 = new byte[8];
        this.AFInAppEventParameterName = bArr2;
        this.AFInAppEventType = new byte[8];
        this.afErrorLog = new int[2];
        this.afRDLog = 8;
        this.afInfoLog = 8;
        this.AFLogger = i11;
        if (i11 == 2) {
            System.arraycopy(bArr, 0, bArr2, 0, 8);
        }
        this.values = new AFf1vSDK(iArr, min, true, false);
    }

    private void AFInAppEventType() {
        if (this.AFLogger == 2) {
            byte[] bArr = this.AFKeystoreWrapper;
            System.arraycopy(bArr, 0, this.AFInAppEventType, 0, bArr.length);
        }
        byte[] bArr2 = this.AFKeystoreWrapper;
        int i10 = ((bArr2[0] << Ascii.CAN) & (-16777216)) + ((bArr2[1] << Ascii.DLE) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & UnsignedBytes.MAX_VALUE);
        int i11 = ((-16777216) & (bArr2[4] << Ascii.CAN)) + (16711680 & (bArr2[5] << Ascii.DLE)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & UnsignedBytes.MAX_VALUE);
        int i12 = this.valueOf;
        AFf1vSDK aFf1vSDK = this.values;
        AFf1wSDK.AFInAppEventType(i10, i11, false, i12, aFf1vSDK.AFKeystoreWrapper, aFf1vSDK.valueOf, this.afErrorLog);
        int[] iArr = this.afErrorLog;
        int i13 = iArr[0];
        int i14 = iArr[1];
        byte[] bArr3 = this.AFKeystoreWrapper;
        bArr3[0] = (byte) (i13 >> 24);
        bArr3[1] = (byte) (i13 >> 16);
        bArr3[2] = (byte) (i13 >> 8);
        bArr3[3] = (byte) i13;
        bArr3[4] = (byte) (i14 >> 24);
        bArr3[5] = (byte) (i14 >> 16);
        bArr3[6] = (byte) (i14 >> 8);
        bArr3[7] = (byte) i14;
        if (this.AFLogger == 2) {
            for (int i15 = 0; i15 < 8; i15++) {
                byte[] bArr4 = this.AFKeystoreWrapper;
                bArr4[i15] = (byte) (bArr4[i15] ^ this.AFInAppEventParameterName[i15]);
            }
            byte[] bArr5 = this.AFInAppEventType;
            System.arraycopy(bArr5, 0, this.AFInAppEventParameterName, 0, bArr5.length);
        }
    }

    private int valueOf() {
        if (this.afDebugLog == Integer.MAX_VALUE) {
            this.afDebugLog = ((FilterInputStream) this).in.read();
        }
        if (this.afRDLog == 8) {
            byte[] bArr = this.AFKeystoreWrapper;
            int i10 = this.afDebugLog;
            bArr[0] = (byte) i10;
            if (i10 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i11 = 1;
            do {
                int read = ((FilterInputStream) this).in.read(this.AFKeystoreWrapper, i11, 8 - i11);
                if (read <= 0) {
                    break;
                }
                i11 += read;
            } while (i11 < 8);
            if (i11 < 8) {
                throw new IllegalStateException("unexpected block size");
            }
            AFInAppEventType();
            int read2 = ((FilterInputStream) this).in.read();
            this.afDebugLog = read2;
            this.afRDLog = 0;
            this.afInfoLog = read2 < 0 ? 8 - (this.AFKeystoreWrapper[7] & UnsignedBytes.MAX_VALUE) : 8;
        }
        return this.afInfoLog;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        valueOf();
        return this.afInfoLog - this.afRDLog;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        valueOf();
        int i10 = this.afRDLog;
        if (i10 >= this.afInfoLog) {
            return -1;
        }
        byte[] bArr = this.AFKeystoreWrapper;
        this.afRDLog = i10 + 1;
        return bArr[i10] & UnsignedBytes.MAX_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) {
        long j11 = 0;
        while (j11 < j10 && read() != -1) {
            j11++;
        }
        return j11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            valueOf();
            int i14 = this.afRDLog;
            if (i14 >= this.afInfoLog) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.AFKeystoreWrapper;
            this.afRDLog = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
    }
}
