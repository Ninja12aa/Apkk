package h8;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public final class f extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public volatile ByteArrayInputStream f12400a;

    /* renamed from: b, reason: collision with root package name */
    public volatile byte[] f12401b;

    /* renamed from: c, reason: collision with root package name */
    public int f12402c;

    /* renamed from: d, reason: collision with root package name */
    public int f12403d;

    /* renamed from: e, reason: collision with root package name */
    public int f12404e;

    /* renamed from: f, reason: collision with root package name */
    public int f12405f;

    public final int a(ByteArrayInputStream byteArrayInputStream, byte[] bArr) {
        int i9 = this.f12404e;
        if (i9 != -1) {
            int i10 = this.f12405f - i9;
            int i11 = this.f12403d;
            if (i10 < i11) {
                if (i9 == 0 && i11 > bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i11) {
                        i11 = length;
                    }
                    byte[] bArr2 = new byte[i11];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f12401b = bArr2;
                    bArr = bArr2;
                } else if (i9 > 0) {
                    System.arraycopy(bArr, i9, bArr, 0, bArr.length - i9);
                }
                int i12 = this.f12405f - this.f12404e;
                this.f12405f = i12;
                this.f12404e = 0;
                this.f12402c = 0;
                int read = byteArrayInputStream.read(bArr, i12, bArr.length - i12);
                int i13 = this.f12405f;
                if (read > 0) {
                    i13 += read;
                }
                this.f12402c = i13;
                return read;
            }
        }
        int read2 = byteArrayInputStream.read(bArr);
        if (read2 > 0) {
            this.f12404e = -1;
            this.f12405f = 0;
            this.f12402c = read2;
        }
        return read2;
    }

    @Override // java.io.InputStream
    public final int available() {
        ByteArrayInputStream byteArrayInputStream = this.f12400a;
        if (this.f12401b == null || byteArrayInputStream == null) {
            throw new IOException("Stream is closed");
        }
        return byteArrayInputStream.available() + (this.f12402c - this.f12405f);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12401b = null;
        ByteArrayInputStream byteArrayInputStream = this.f12400a;
        this.f12400a = null;
        if (byteArrayInputStream != null) {
            byteArrayInputStream.close();
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i9) {
        this.f12403d = i9;
        this.f12404e = this.f12405f;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final void reset() {
        if (this.f12401b == null) {
            throw new IOException("Stream is closed");
        }
        int i9 = this.f12404e;
        if (-1 == i9) {
            throw new IOException("Mark has been invalidated");
        }
        this.f12405f = i9;
    }

    @Override // java.io.InputStream
    public final long skip(long j9) {
        byte[] bArr = this.f12401b;
        ByteArrayInputStream byteArrayInputStream = this.f12400a;
        if (bArr == null) {
            throw new IOException("Stream is closed");
        }
        if (j9 < 1) {
            return 0L;
        }
        if (byteArrayInputStream == null) {
            throw new IOException("Stream is closed");
        }
        int i9 = this.f12402c;
        int i10 = this.f12405f;
        int i11 = i9 - i10;
        long j10 = i11;
        if (j10 >= j9) {
            this.f12405f = i10 + ((int) j9);
            return j9;
        }
        this.f12405f = i9;
        if (this.f12404e == -1 || j9 > this.f12403d) {
            return byteArrayInputStream.skip(j9 - j10) + j10;
        }
        if (a(byteArrayInputStream, bArr) == -1) {
            return j10;
        }
        int i12 = this.f12402c;
        int i13 = this.f12405f;
        if (i12 - i13 >= j9 - j10) {
            this.f12405f = (((int) j9) - i11) + i13;
            return j9;
        }
        this.f12405f = i12;
        return r2 + i11;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f12401b;
        ByteArrayInputStream byteArrayInputStream = this.f12400a;
        if (bArr == null || byteArrayInputStream == null) {
            throw new IOException("Stream is closed");
        }
        if (this.f12405f < this.f12402c || a(byteArrayInputStream, bArr) != -1) {
            if (bArr != this.f12401b && (bArr = this.f12401b) == null) {
                throw new IOException("Stream is closed");
            }
            int i9 = this.f12402c;
            int i10 = this.f12405f;
            if (i9 - i10 > 0) {
                this.f12405f = i10 + 1;
                return bArr[i10] & ForkServer.ERROR;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0052, code lost:
    
        return -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077 A[SYNTHETIC] */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(byte[] bArr, int i9, int i10) {
        int i11;
        int i12;
        byte[] bArr2 = this.f12401b;
        if (bArr2 != null) {
            if (i9 > bArr.length - i10 || i9 < 0 || i10 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i10 == 0) {
                return 0;
            }
            ByteArrayInputStream byteArrayInputStream = this.f12400a;
            if (byteArrayInputStream != null) {
                int i13 = this.f12405f;
                int i14 = this.f12402c;
                if (i13 < i14) {
                    int i15 = i14 - i13;
                    if (i15 >= i10) {
                        i15 = i10;
                    }
                    System.arraycopy(bArr2, i13, bArr, i9, i15);
                    this.f12405f += i15;
                    if (i15 == i10 || byteArrayInputStream.available() == 0) {
                        return i15;
                    }
                    i9 += i15;
                    i11 = i10 - i15;
                } else {
                    i11 = i10;
                }
                while (true) {
                    if (this.f12404e == -1 && i11 >= bArr2.length) {
                        i12 = byteArrayInputStream.read(bArr, i9, i11);
                        if (i12 == -1) {
                            if (i11 != i10) {
                                return i10 - i11;
                            }
                        }
                        i11 -= i12;
                        if (i11 != 0) {
                        }
                    } else if (a(byteArrayInputStream, bArr2) == -1) {
                        if (i11 != i10) {
                            return i10 - i11;
                        }
                    } else {
                        if (bArr2 != this.f12401b && (bArr2 = this.f12401b) == null) {
                            throw new IOException("Stream is closed");
                        }
                        int i16 = this.f12402c;
                        int i17 = this.f12405f;
                        i12 = i16 - i17;
                        if (i12 >= i11) {
                            i12 = i11;
                        }
                        System.arraycopy(bArr2, i17, bArr, i9, i12);
                        this.f12405f += i12;
                        i11 -= i12;
                        if (i11 != 0) {
                            return i10;
                        }
                        if (byteArrayInputStream.available() == 0) {
                            return i10 - i11;
                        }
                        i9 += i12;
                    }
                }
            } else {
                throw new IOException("Stream is closed");
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }
}
