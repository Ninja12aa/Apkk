package org.apache.tika.io;

import java.io.InputStream;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public class LookaheadInputStream extends InputStream {
    private final byte[] buffer;
    private InputStream stream;
    private int buffered = 0;
    private int position = 0;
    private int mark = 0;

    public LookaheadInputStream(InputStream inputStream, int i9) {
        this.stream = inputStream;
        this.buffer = new byte[i9];
        if (inputStream != null) {
            inputStream.mark(i9);
        }
    }

    private void fill() {
        InputStream inputStream;
        if (available() == 0) {
            int i9 = this.buffered;
            byte[] bArr = this.buffer;
            if (i9 >= bArr.length || (inputStream = this.stream) == null) {
                return;
            }
            int read = inputStream.read(bArr, i9, bArr.length - i9);
            if (read != -1) {
                this.buffered += read;
            } else {
                close();
            }
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.buffered - this.position;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = this.stream;
        if (inputStream != null) {
            inputStream.reset();
            this.stream = null;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i9) {
        this.mark = this.position;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        fill();
        int i9 = this.buffered;
        int i10 = this.position;
        if (i9 <= i10) {
            return -1;
        }
        byte[] bArr = this.buffer;
        this.position = i10 + 1;
        return bArr[i10] & ForkServer.ERROR;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.position = this.mark;
    }

    @Override // java.io.InputStream
    public long skip(long j9) {
        fill();
        long min = Math.min(j9, available());
        this.position = (int) (this.position + min);
        return min;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) {
        fill();
        int i11 = this.buffered;
        int i12 = this.position;
        if (i11 <= i12) {
            return -1;
        }
        int min = Math.min(i10, i11 - i12);
        System.arraycopy(this.buffer, this.position, bArr, i9, min);
        this.position += min;
        return min;
    }
}
