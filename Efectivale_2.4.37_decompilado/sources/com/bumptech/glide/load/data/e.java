package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e extends FilterInputStream {

    /* renamed from: f, reason: collision with root package name */
    private static final byte[] f6026f;

    /* renamed from: g, reason: collision with root package name */
    private static final int f6027g;

    /* renamed from: h, reason: collision with root package name */
    private static final int f6028h;

    /* renamed from: b, reason: collision with root package name */
    private final byte f6029b;

    /* renamed from: e, reason: collision with root package name */
    private int f6030e;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f6026f = bArr;
        int length = bArr.length;
        f6027g = length;
        f6028h = length + 2;
    }

    public e(InputStream inputStream, int i6) {
        super(inputStream);
        if (i6 >= -1 && i6 <= 8) {
            this.f6029b = (byte) i6;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i6);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int read;
        int i6;
        int i7 = this.f6030e;
        if (i7 < 2 || i7 > (i6 = f6028h)) {
            read = super.read();
        } else if (i7 == i6) {
            read = this.f6029b;
        } else {
            read = f6026f[i7 - 2] & 255;
        }
        if (read != -1) {
            this.f6030e++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j6) {
        long skip = super.skip(j6);
        if (skip > 0) {
            this.f6030e = (int) (this.f6030e + skip);
        }
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) {
        int i8;
        int i9 = this.f6030e;
        int i10 = f6028h;
        if (i9 > i10) {
            i8 = super.read(bArr, i6, i7);
        } else if (i9 == i10) {
            bArr[i6] = this.f6029b;
            i8 = 1;
        } else if (i9 < 2) {
            i8 = super.read(bArr, i6, 2 - i9);
        } else {
            int min = Math.min(i10 - i9, i7);
            System.arraycopy(f6026f, this.f6030e - 2, bArr, i6, min);
            i8 = min;
        }
        if (i8 > 0) {
            this.f6030e += i8;
        }
        return i8;
    }
}
