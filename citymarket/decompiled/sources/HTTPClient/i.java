package HTTPClient;

import com.google.common.primitives.UnsignedBytes;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
class i extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    byte[] f105a;

    /* renamed from: b, reason: collision with root package name */
    private long f106b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f107c;

    i(InputStream inputStream) {
        super(inputStream);
        this.f105a = new byte[1];
        this.f106b = -1L;
        this.f107c = false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        if (this.f107c) {
            return 0;
        }
        long j10 = this.f106b;
        if (j10 != -1) {
            return ((int) j10) + ((FilterInputStream) this).in.available();
        }
        return ((FilterInputStream) this).in.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        if (read(this.f105a, 0, 1) != 1) {
            return -1;
        }
        return this.f105a[0] & UnsignedBytes.MAX_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) {
        int i10 = (int) j10;
        int read = read(new byte[i10], 0, i10);
        if (read <= 0) {
            return 0L;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        if (this.f107c) {
            return -1;
        }
        if (this.f106b == -1) {
            try {
                this.f106b = j.e(((FilterInputStream) this).in);
            } catch (i0 e10) {
                throw new IOException(e10.toString());
            }
        }
        long j10 = this.f106b;
        if (j10 <= 0) {
            new m0(new k0(null, null, null, null, null, null, false), null).s(((FilterInputStream) this).in);
            this.f107c = true;
            return -1;
        }
        if (i11 > j10) {
            i11 = (int) j10;
        }
        int read = ((FilterInputStream) this).in.read(bArr, i10, i11);
        if (read == -1) {
            throw new EOFException("Premature EOF encountered");
        }
        long j11 = this.f106b - read;
        this.f106b = j11;
        if (j11 == 0) {
            ((FilterInputStream) this).in.read();
            ((FilterInputStream) this).in.read();
            this.f106b = -1L;
        }
        return read;
    }
}
