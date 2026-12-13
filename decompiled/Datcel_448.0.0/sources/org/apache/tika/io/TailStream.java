package org.apache.tika.io;

import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public class TailStream extends FilterInputStream {
    private static final int SKIP_SIZE = 4096;
    private long bytesRead;
    private int currentIndex;
    private byte[] markBuffer;
    private long markBytesRead;
    private int markIndex;
    private final byte[] tailBuffer;
    private final int tailSize;

    public TailStream(InputStream inputStream, int i9) {
        super(inputStream);
        this.tailSize = i9;
        this.tailBuffer = new byte[i9];
    }

    private void appendBuf(byte[] bArr, int i9, int i10) {
        if (i10 >= this.tailSize) {
            replaceTailBuffer(bArr, i9, i10);
        } else {
            copyToTailBuffer(bArr, i9, i10);
        }
        this.bytesRead += i10;
    }

    private void appendByte(byte b9) {
        byte[] bArr = this.tailBuffer;
        int i9 = this.currentIndex;
        int i10 = i9 + 1;
        this.currentIndex = i10;
        bArr[i9] = b9;
        if (i10 >= this.tailSize) {
            this.currentIndex = 0;
        }
        this.bytesRead++;
    }

    private void copyToTailBuffer(byte[] bArr, int i9, int i10) {
        int min = Math.min(this.tailSize - this.currentIndex, i10);
        System.arraycopy(bArr, i9, this.tailBuffer, this.currentIndex, min);
        System.arraycopy(bArr, i9 + min, this.tailBuffer, 0, i10 - min);
        this.currentIndex = (this.currentIndex + i10) % this.tailSize;
    }

    private void replaceTailBuffer(byte[] bArr, int i9, int i10) {
        int i11 = i9 + i10;
        int i12 = this.tailSize;
        System.arraycopy(bArr, i11 - i12, this.tailBuffer, 0, i12);
        this.currentIndex = 0;
    }

    public byte[] getTail() {
        int min = (int) Math.min(this.tailSize, this.bytesRead);
        byte[] bArr = new byte[min];
        byte[] bArr2 = this.tailBuffer;
        int i9 = this.currentIndex;
        System.arraycopy(bArr2, i9, bArr, 0, min - i9);
        byte[] bArr3 = this.tailBuffer;
        int i10 = this.currentIndex;
        System.arraycopy(bArr3, 0, bArr, min - i10, i10);
        return bArr;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i9) {
        int i10 = this.tailSize;
        byte[] bArr = new byte[i10];
        this.markBuffer = bArr;
        System.arraycopy(this.tailBuffer, 0, bArr, 0, i10);
        this.markIndex = this.currentIndex;
        this.markBytesRead = this.bytesRead;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int read = super.read();
        if (read != -1) {
            appendByte((byte) read);
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        byte[] bArr = this.markBuffer;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.tailBuffer, 0, this.tailSize);
            this.currentIndex = this.markIndex;
            this.bytesRead = this.markBytesRead;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j9) {
        int min = (int) Math.min(j9, 4096L);
        byte[] bArr = new byte[min];
        long j10 = 0;
        int i9 = 0;
        while (j10 < j9 && i9 != -1) {
            i9 = read(bArr, 0, (int) Math.min(min, j9 - j10));
            if (i9 != -1) {
                j10 += i9;
            }
        }
        if (i9 >= 0 || j10 != 0) {
            return j10;
        }
        return -1L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        int read = super.read(bArr);
        if (read > 0) {
            appendBuf(bArr, 0, read);
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) {
        int read = super.read(bArr, i9, i10);
        if (read > 0) {
            appendBuf(bArr, i9, read);
        }
        return read;
    }
}
