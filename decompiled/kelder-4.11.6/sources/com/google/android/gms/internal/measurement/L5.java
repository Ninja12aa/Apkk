package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.DataFormatException;

/* loaded from: classes.dex */
public final class L5 extends InputStream {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7021S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f7022T;

    public L5(M5 m52) {
        this.f7022T = m52;
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.f7021S) {
            case 0:
                byte[] bArr = new byte[1];
                if (read(bArr, 0, 1) == -1) {
                    return -1;
                }
                return bArr[0];
            default:
                byte[] bArr2 = new byte[1];
                if (((X) this.f7022T).g(bArr2, 0, 1) == -1) {
                    return -1;
                }
                return bArr2[0];
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        switch (this.f7021S) {
            case 1:
                if (j <= 0) {
                    return 0L;
                }
                int i5 = j > 2147483647L ? Integer.MAX_VALUE : (int) j;
                ((X) this.f7022T).h(i5);
                return i5;
            default:
                return super.skip(j);
        }
    }

    public L5(M5 m52, X x6) {
        this.f7022T = x6;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        switch (this.f7021S) {
            case 0:
                M5 m52 = (M5) this.f7022T;
                try {
                    int inflate = m52.f7038S.inflate(bArr, i5, i6);
                    if (inflate > 0) {
                        return inflate;
                    }
                    if (i6 == 0) {
                        return 0;
                    }
                    if (m52.f7038S.getRemaining() == 0) {
                        return -1;
                    }
                    int remaining = m52.f7038S.getRemaining();
                    StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 70 + String.valueOf(remaining).length());
                    sb.append("Read no bytes (requested up to ");
                    sb.append(i6);
                    sb.append(") but did not reach end of stream, had ");
                    sb.append(remaining);
                    throw new IOException(sb.toString());
                } catch (DataFormatException e6) {
                    throw new IOException(e6);
                }
            default:
                return ((X) this.f7022T).g(bArr, i5, i6);
        }
    }
}
