package com.appsflyer.internal;

import com.google.android.gms.common.api.Api;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AFf1qSDK extends FilterInputStream {
    private final int AFLogger;
    private int AFLogger$LogLevel;
    private final byte[] AFVersionDeclaration;
    private final byte[] afDebugLog;
    private final int[] afErrorLog;
    private int afErrorLogForExcManagerOnly;
    private final int[] afInfoLog;
    private final byte[][] afRDLog;
    private int afWarnLog;
    private static final byte[] AFInAppEventParameterName = AFf1rSDK.values;
    private static final int[] values = AFf1rSDK.AFKeystoreWrapper;
    private static final int[] AFInAppEventType = AFf1rSDK.AFInAppEventType;
    private static final int[] valueOf = AFf1rSDK.AFInAppEventParameterName;
    private static final int[] AFKeystoreWrapper = AFf1rSDK.valueOf;

    public AFf1qSDK(InputStream inputStream, int i10, byte[] bArr, byte[][] bArr2) {
        super(inputStream);
        this.afInfoLog = new int[4];
        this.afDebugLog = new byte[16];
        this.AFVersionDeclaration = new byte[16];
        this.AFLogger$LogLevel = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.afWarnLog = 16;
        this.afErrorLogForExcManagerOnly = 16;
        this.AFLogger = i10;
        this.afErrorLog = AFf1rSDK.AFInAppEventParameterName(bArr, i10);
        this.afRDLog = AFKeystoreWrapper(bArr2);
    }

    private int AFInAppEventType() {
        if (this.AFLogger$LogLevel == Integer.MAX_VALUE) {
            this.AFLogger$LogLevel = ((FilterInputStream) this).in.read();
        }
        if (this.afWarnLog == 16) {
            byte[] bArr = this.afDebugLog;
            int i10 = this.AFLogger$LogLevel;
            bArr[0] = (byte) i10;
            if (i10 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i11 = 1;
            do {
                int read = ((FilterInputStream) this).in.read(this.afDebugLog, i11, 16 - i11);
                if (read <= 0) {
                    break;
                }
                i11 += read;
            } while (i11 < 16);
            if (i11 < 16) {
                throw new IllegalStateException("unexpected block size");
            }
            valueOf(this.afDebugLog, this.AFVersionDeclaration);
            int read2 = ((FilterInputStream) this).in.read();
            this.AFLogger$LogLevel = read2;
            this.afWarnLog = 0;
            this.afErrorLogForExcManagerOnly = read2 < 0 ? 16 - (this.AFVersionDeclaration[15] & UnsignedBytes.MAX_VALUE) : 16;
        }
        return this.afErrorLogForExcManagerOnly;
    }

    private static byte[][] AFKeystoreWrapper(byte[][] bArr) {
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

    private void valueOf(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.afInfoLog;
        char c10 = 1;
        int i10 = (bArr[0] << Ascii.CAN) | ((bArr[1] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[2] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[3] & UnsignedBytes.MAX_VALUE);
        int[] iArr2 = this.afErrorLog;
        iArr[0] = i10 ^ iArr2[0];
        iArr[1] = ((((bArr[4] << Ascii.CAN) | ((bArr[5] & UnsignedBytes.MAX_VALUE) << 16)) | ((bArr[6] & UnsignedBytes.MAX_VALUE) << 8)) | (bArr[7] & UnsignedBytes.MAX_VALUE)) ^ iArr2[1];
        iArr[2] = ((((bArr[8] << Ascii.CAN) | ((bArr[9] & UnsignedBytes.MAX_VALUE) << 16)) | ((bArr[10] & UnsignedBytes.MAX_VALUE) << 8)) | (bArr[11] & UnsignedBytes.MAX_VALUE)) ^ iArr2[2];
        iArr[3] = iArr2[3] ^ (((((bArr[13] & UnsignedBytes.MAX_VALUE) << 16) | (bArr[12] << Ascii.CAN)) | ((bArr[14] & UnsignedBytes.MAX_VALUE) << 8)) | (bArr[15] & UnsignedBytes.MAX_VALUE));
        int i11 = 1;
        int i12 = 4;
        while (i11 < this.AFLogger) {
            int[] iArr3 = values;
            int[] iArr4 = this.afInfoLog;
            byte[][] bArr3 = this.afRDLog;
            byte[] bArr4 = bArr3[0];
            int i13 = iArr3[iArr4[bArr4[0]] >>> 24];
            int[] iArr5 = AFInAppEventType;
            byte[] bArr5 = bArr3[c10];
            int i14 = i13 ^ iArr5[(iArr4[bArr5[0]] >>> 16) & j3.f23711c];
            int[] iArr6 = valueOf;
            byte[] bArr6 = bArr3[2];
            int i15 = iArr6[(iArr4[bArr6[0]] >>> 8) & j3.f23711c] ^ i14;
            int[] iArr7 = AFKeystoreWrapper;
            byte[] bArr7 = bArr3[3];
            int i16 = iArr7[iArr4[bArr7[0]] & j3.f23711c] ^ i15;
            int[] iArr8 = this.afErrorLog;
            int i17 = i16 ^ iArr8[i12];
            int i18 = ((iArr6[(iArr4[bArr6[c10]] >>> 8) & j3.f23711c] ^ (iArr3[iArr4[bArr4[c10]] >>> 24] ^ iArr5[(iArr4[bArr5[c10]] >>> 16) & j3.f23711c])) ^ iArr7[iArr4[bArr7[c10]] & j3.f23711c]) ^ iArr8[i12 + 1];
            int i19 = (((iArr5[(iArr4[bArr5[2]] >>> 16) & j3.f23711c] ^ iArr3[iArr4[bArr4[2]] >>> 24]) ^ iArr6[(iArr4[bArr6[2]] >>> 8) & j3.f23711c]) ^ iArr7[iArr4[bArr7[2]] & j3.f23711c]) ^ iArr8[i12 + 2];
            int i20 = (((iArr3[iArr4[bArr4[3]] >>> 24] ^ iArr5[(iArr4[bArr5[3]] >>> 16) & j3.f23711c]) ^ iArr6[(iArr4[bArr6[3]] >>> 8) & j3.f23711c]) ^ iArr7[iArr4[bArr7[3]] & j3.f23711c]) ^ iArr8[i12 + 3];
            iArr4[0] = i17;
            iArr4[1] = i18;
            iArr4[2] = i19;
            iArr4[3] = i20;
            i11++;
            i12 += 4;
            c10 = 1;
        }
        int[] iArr9 = this.afErrorLog;
        int i21 = iArr9[i12];
        byte[] bArr8 = AFInAppEventParameterName;
        int[] iArr10 = this.afInfoLog;
        byte[][] bArr9 = this.afRDLog;
        byte[] bArr10 = bArr9[0];
        bArr2[0] = (byte) (bArr8[iArr10[bArr10[0]] >>> 24] ^ (i21 >>> 24));
        byte[] bArr11 = bArr9[1];
        bArr2[1] = (byte) (bArr8[(iArr10[bArr11[0]] >>> 16) & j3.f23711c] ^ (i21 >>> 16));
        byte[] bArr12 = bArr9[2];
        bArr2[2] = (byte) (bArr8[(iArr10[bArr12[0]] >>> 8) & j3.f23711c] ^ (i21 >>> 8));
        byte[] bArr13 = bArr9[3];
        bArr2[3] = (byte) (bArr8[iArr10[bArr13[0]] & j3.f23711c] ^ i21);
        int i22 = iArr9[i12 + 1];
        bArr2[4] = (byte) (bArr8[iArr10[bArr10[1]] >>> 24] ^ (i22 >>> 24));
        bArr2[5] = (byte) (bArr8[(iArr10[bArr11[1]] >>> 16) & j3.f23711c] ^ (i22 >>> 16));
        bArr2[6] = (byte) (bArr8[(iArr10[bArr12[1]] >>> 8) & j3.f23711c] ^ (i22 >>> 8));
        bArr2[7] = (byte) (i22 ^ bArr8[iArr10[bArr13[1]] & j3.f23711c]);
        int i23 = iArr9[i12 + 2];
        bArr2[8] = (byte) (bArr8[iArr10[bArr10[2]] >>> 24] ^ (i23 >>> 24));
        bArr2[9] = (byte) (bArr8[(iArr10[bArr11[2]] >>> 16) & j3.f23711c] ^ (i23 >>> 16));
        bArr2[10] = (byte) (bArr8[(iArr10[bArr12[2]] >>> 8) & j3.f23711c] ^ (i23 >>> 8));
        bArr2[11] = (byte) (i23 ^ bArr8[iArr10[bArr13[2]] & j3.f23711c]);
        int i24 = iArr9[i12 + 3];
        bArr2[12] = (byte) (bArr8[iArr10[bArr10[3]] >>> 24] ^ (i24 >>> 24));
        bArr2[13] = (byte) (bArr8[(iArr10[bArr11[3]] >>> 16) & j3.f23711c] ^ (i24 >>> 16));
        bArr2[14] = (byte) (bArr8[(iArr10[bArr12[3]] >>> 8) & j3.f23711c] ^ (i24 >>> 8));
        bArr2[15] = (byte) (i24 ^ bArr8[iArr10[bArr13[3]] & j3.f23711c]);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        AFInAppEventType();
        return this.afErrorLogForExcManagerOnly - this.afWarnLog;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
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
    public final int read() {
        AFInAppEventType();
        int i10 = this.afWarnLog;
        if (i10 >= this.afErrorLogForExcManagerOnly) {
            return -1;
        }
        byte[] bArr = this.AFVersionDeclaration;
        this.afWarnLog = i10 + 1;
        return bArr[i10] & UnsignedBytes.MAX_VALUE;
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

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            AFInAppEventType();
            int i14 = this.afWarnLog;
            if (i14 >= this.afErrorLogForExcManagerOnly) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.AFVersionDeclaration;
            this.afWarnLog = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
    }
}
