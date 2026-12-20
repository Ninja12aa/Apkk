package nc;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
class u1 extends z1 {

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f32028e = new byte[0];

    /* renamed from: c, reason: collision with root package name */
    private final int f32029c;

    /* renamed from: d, reason: collision with root package name */
    private int f32030d;

    u1(InputStream inputStream, int i10, int i11) {
        super(inputStream, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException("negative lengths not allowed");
        }
        this.f32029c = i10;
        this.f32030d = i10;
        if (i10 == 0) {
            b(true);
        }
    }

    int c() {
        return this.f32030d;
    }

    void d(byte[] bArr) {
        int i10 = this.f32030d;
        if (i10 != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        }
        if (i10 == 0) {
            return;
        }
        int a10 = a();
        int i11 = this.f32030d;
        if (i11 >= a10) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.f32030d + " >= " + a10);
        }
        int c10 = i11 - zd.a.c(this.f32052a, bArr);
        this.f32030d = c10;
        if (c10 == 0) {
            b(true);
            return;
        }
        throw new EOFException("DEF length " + this.f32029c + " object truncated by " + this.f32030d);
    }

    byte[] e() {
        if (this.f32030d == 0) {
            return f32028e;
        }
        int a10 = a();
        int i10 = this.f32030d;
        if (i10 >= a10) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.f32030d + " >= " + a10);
        }
        byte[] bArr = new byte[i10];
        int c10 = i10 - zd.a.c(this.f32052a, bArr);
        this.f32030d = c10;
        if (c10 == 0) {
            b(true);
            return bArr;
        }
        throw new EOFException("DEF length " + this.f32029c + " object truncated by " + this.f32030d);
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f32030d == 0) {
            return -1;
        }
        int read = this.f32052a.read();
        if (read >= 0) {
            int i10 = this.f32030d - 1;
            this.f32030d = i10;
            if (i10 == 0) {
                b(true);
            }
            return read;
        }
        throw new EOFException("DEF length " + this.f32029c + " object truncated by " + this.f32030d);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        int i12 = this.f32030d;
        if (i12 == 0) {
            return -1;
        }
        int read = this.f32052a.read(bArr, i10, Math.min(i11, i12));
        if (read >= 0) {
            int i13 = this.f32030d - read;
            this.f32030d = i13;
            if (i13 == 0) {
                b(true);
            }
            return read;
        }
        throw new EOFException("DEF length " + this.f32029c + " object truncated by " + this.f32030d);
    }
}
