package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c0 extends FilterInputStream {

    /* renamed from: b, reason: collision with root package name */
    private volatile byte[] f6536b;

    /* renamed from: e, reason: collision with root package name */
    private int f6537e;

    /* renamed from: f, reason: collision with root package name */
    private int f6538f;

    /* renamed from: g, reason: collision with root package name */
    private int f6539g;

    /* renamed from: h, reason: collision with root package name */
    private int f6540h;

    /* renamed from: i, reason: collision with root package name */
    private final ArrayPool f6541i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    public c0(InputStream inputStream, ArrayPool arrayPool) {
        this(inputStream, arrayPool, 65536);
    }

    private int b(InputStream inputStream, byte[] bArr) {
        int i6 = this.f6539g;
        if (i6 != -1) {
            int i7 = this.f6540h - i6;
            int i8 = this.f6538f;
            if (i7 < i8) {
                if (i6 == 0 && i8 > bArr.length && this.f6537e == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i8) {
                        i8 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f6541i.d(i8, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f6536b = bArr2;
                    this.f6541i.put(bArr);
                    bArr = bArr2;
                } else if (i6 > 0) {
                    System.arraycopy(bArr, i6, bArr, 0, bArr.length - i6);
                }
                int i9 = this.f6540h - this.f6539g;
                this.f6540h = i9;
                this.f6539g = 0;
                this.f6537e = 0;
                int read = inputStream.read(bArr, i9, bArr.length - i9);
                int i10 = this.f6540h;
                if (read > 0) {
                    i10 += read;
                }
                this.f6537e = i10;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f6539g = -1;
            this.f6540h = 0;
            this.f6537e = read2;
        }
        return read2;
    }

    private static IOException m() {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f6536b != null && inputStream != null) {
        } else {
            throw m();
        }
        return (this.f6537e - this.f6540h) + inputStream.available();
    }

    public synchronized void c() {
        this.f6538f = this.f6536b.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f6536b != null) {
            this.f6541i.put(this.f6536b);
            this.f6536b = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public synchronized void j() {
        if (this.f6536b != null) {
            this.f6541i.put(this.f6536b);
            this.f6536b = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i6) {
        this.f6538f = Math.max(this.f6538f, i6);
        this.f6539g = this.f6540h;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f6536b;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr != null && inputStream != null) {
            if (this.f6540h >= this.f6537e && b(inputStream, bArr) == -1) {
                return -1;
            }
            if (bArr != this.f6536b && (bArr = this.f6536b) == null) {
                throw m();
            }
            int i6 = this.f6537e;
            int i7 = this.f6540h;
            if (i6 - i7 <= 0) {
                return -1;
            }
            this.f6540h = i7 + 1;
            return bArr[i7] & 255;
        }
        throw m();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f6536b != null) {
            int i6 = this.f6539g;
            if (-1 != i6) {
                this.f6540h = i6;
            } else {
                throw new a("Mark has been invalidated, pos: " + this.f6540h + " markLimit: " + this.f6538f);
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j6) {
        if (j6 < 1) {
            return 0L;
        }
        byte[] bArr = this.f6536b;
        if (bArr != null) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                int i6 = this.f6537e;
                int i7 = this.f6540h;
                if (i6 - i7 >= j6) {
                    this.f6540h = (int) (i7 + j6);
                    return j6;
                }
                long j7 = i6 - i7;
                this.f6540h = i6;
                if (this.f6539g != -1 && j6 <= this.f6538f) {
                    if (b(inputStream, bArr) == -1) {
                        return j7;
                    }
                    int i8 = this.f6537e;
                    int i9 = this.f6540h;
                    if (i8 - i9 >= j6 - j7) {
                        this.f6540h = (int) ((i9 + j6) - j7);
                        return j6;
                    }
                    long j8 = (j7 + i8) - i9;
                    this.f6540h = i8;
                    return j8;
                }
                long skip = inputStream.skip(j6 - j7);
                if (skip > 0) {
                    this.f6539g = -1;
                }
                return j7 + skip;
            }
            throw m();
        }
        throw m();
    }

    c0(InputStream inputStream, ArrayPool arrayPool, int i6) {
        super(inputStream);
        this.f6539g = -1;
        this.f6541i = arrayPool;
        this.f6536b = (byte[]) arrayPool.d(i6, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        byte[] bArr2 = this.f6536b;
        if (bArr2 == null) {
            throw m();
        }
        if (i7 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i10 = this.f6540h;
            int i11 = this.f6537e;
            if (i10 < i11) {
                int i12 = i11 - i10 >= i7 ? i7 : i11 - i10;
                System.arraycopy(bArr2, i10, bArr, i6, i12);
                this.f6540h += i12;
                if (i12 == i7 || inputStream.available() == 0) {
                    return i12;
                }
                i6 += i12;
                i8 = i7 - i12;
            } else {
                i8 = i7;
            }
            while (true) {
                if (this.f6539g == -1 && i8 >= bArr2.length) {
                    i9 = inputStream.read(bArr, i6, i8);
                    if (i9 == -1) {
                        return i8 != i7 ? i7 - i8 : -1;
                    }
                } else {
                    if (b(inputStream, bArr2) == -1) {
                        return i8 != i7 ? i7 - i8 : -1;
                    }
                    if (bArr2 != this.f6536b && (bArr2 = this.f6536b) == null) {
                        throw m();
                    }
                    int i13 = this.f6537e;
                    int i14 = this.f6540h;
                    i9 = i13 - i14 >= i8 ? i8 : i13 - i14;
                    System.arraycopy(bArr2, i14, bArr, i6, i9);
                    this.f6540h += i9;
                }
                i8 -= i9;
                if (i8 == 0) {
                    return i7;
                }
                if (inputStream.available() == 0) {
                    return i7 - i8;
                }
                i6 += i9;
            }
        } else {
            throw m();
        }
    }
}
