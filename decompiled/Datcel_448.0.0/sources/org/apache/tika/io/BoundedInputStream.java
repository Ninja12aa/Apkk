package org.apache.tika.io;

import d8.d;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class BoundedInputStream extends InputStream {
    private static final int EOF = -1;
    private final InputStream in;
    private final long max;
    private long pos;

    public BoundedInputStream(long j9, InputStream inputStream) {
        this.max = j9;
        this.in = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.in.available();
    }

    public long getPos() {
        return this.pos;
    }

    public boolean hasHitBound() {
        return this.pos >= this.max;
    }

    @Override // java.io.InputStream
    public void mark(int i9) {
        this.in.mark(i9);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.in.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        long j9 = this.max;
        if (j9 >= 0 && this.pos >= j9) {
            return -1;
        }
        int read = this.in.read();
        this.pos++;
        return read;
    }

    @Override // java.io.InputStream
    public byte[] readNBytes(int i9) {
        byte[] readNBytes;
        readNBytes = this.in.readNBytes(i9);
        return readNBytes;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.in.reset();
        this.pos = 0L;
    }

    @Override // java.io.InputStream
    public long skip(long j9) {
        long j10 = this.max;
        if (j10 >= 0) {
            j9 = Math.min(j9, j10 - this.pos);
        }
        long skip = this.in.skip(j9);
        this.pos += skip;
        return skip;
    }

    @Override // java.io.InputStream
    public long transferTo(OutputStream outputStream) {
        return d.b(this, outputStream);
    }

    @Override // java.io.InputStream
    public int readNBytes(byte[] bArr, int i9, int i10) {
        int readNBytes;
        readNBytes = this.in.readNBytes(bArr, i9, i10);
        return readNBytes;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) {
        long j9 = this.max;
        if (j9 >= 0 && this.pos >= j9) {
            return -1;
        }
        int read = this.in.read(bArr, i9, (int) (j9 >= 0 ? Math.min(i10, j9 - this.pos) : i10));
        if (read == -1) {
            return -1;
        }
        this.pos += read;
        return read;
    }
}
