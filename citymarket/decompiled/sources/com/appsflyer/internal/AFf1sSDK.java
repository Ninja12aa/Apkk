package com.appsflyer.internal;

import com.google.android.gms.common.api.Api;
import com.google.common.primitives.UnsignedBytes;
import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AFf1sSDK extends FilterInputStream {
    private long[] AFInAppEventParameterName;
    private short AFInAppEventType;
    private byte[] AFKeystoreWrapper;
    private int AFLogger;
    private int afDebugLog;
    private int afInfoLog;
    private long[] valueOf;
    private final int values;

    public AFf1sSDK(InputStream inputStream, int i10, int i11, short s10, int i12, int i13) {
        super(inputStream);
        this.afInfoLog = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        int min = Math.min(Math.max((int) s10, 4), 8);
        this.values = min;
        this.AFKeystoreWrapper = new byte[min];
        this.valueOf = new long[4];
        this.AFInAppEventParameterName = new long[4];
        this.AFLogger = min;
        this.afDebugLog = min;
        this.valueOf = AFf1tSDK.AFInAppEventType(i10 ^ i13, min ^ i13);
        this.AFInAppEventParameterName = AFf1tSDK.AFInAppEventType(i11 ^ i13, i12 ^ i13);
    }

    private int AFInAppEventType() {
        int i10;
        if (this.afInfoLog == Integer.MAX_VALUE) {
            this.afInfoLog = ((FilterInputStream) this).in.read();
        }
        if (this.AFLogger == this.values) {
            byte[] bArr = this.AFKeystoreWrapper;
            int i11 = this.afInfoLog;
            bArr[0] = (byte) i11;
            if (i11 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i12 = 1;
            do {
                int read = ((FilterInputStream) this).in.read(this.AFKeystoreWrapper, i12, this.values - i12);
                if (read <= 0) {
                    break;
                }
                i12 += read;
            } while (i12 < this.values);
            if (i12 < this.values) {
                throw new IllegalStateException("unexpected block size");
            }
            AFKeystoreWrapper();
            int read2 = ((FilterInputStream) this).in.read();
            this.afInfoLog = read2;
            this.AFLogger = 0;
            if (read2 < 0) {
                int i13 = this.values;
                i10 = i13 - (this.AFKeystoreWrapper[i13 - 1] & UnsignedBytes.MAX_VALUE);
            } else {
                i10 = this.values;
            }
            this.afDebugLog = i10;
        }
        return this.afDebugLog;
    }

    private void AFKeystoreWrapper() {
        long[] jArr = this.valueOf;
        long[] jArr2 = this.AFInAppEventParameterName;
        short s10 = this.AFInAppEventType;
        long j10 = jArr[s10 % 4] * 2147483085;
        long j11 = jArr2[(s10 + 2) % 4];
        int i10 = (s10 + 3) % 4;
        jArr2[i10] = ((jArr[i10] * 2147483085) + j11) / 2147483647L;
        jArr[i10] = (j10 + j11) % 2147483647L;
        for (int i11 = 0; i11 < this.values; i11++) {
            this.AFKeystoreWrapper[i11] = (byte) (r1[i11] ^ ((this.valueOf[this.AFInAppEventType] >> (i11 << 3)) & 255));
        }
        this.AFInAppEventType = (short) ((this.AFInAppEventType + 1) % 4);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        AFInAppEventType();
        return this.afDebugLog - this.AFLogger;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        AFInAppEventType();
        int i10 = this.AFLogger;
        if (i10 >= this.afDebugLog) {
            return -1;
        }
        byte[] bArr = this.AFKeystoreWrapper;
        this.AFLogger = i10 + 1;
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
            AFInAppEventType();
            int i14 = this.AFLogger;
            if (i14 >= this.afDebugLog) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.AFKeystoreWrapper;
            this.AFLogger = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
    }
}
