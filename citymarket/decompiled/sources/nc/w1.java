package nc;

import java.io.EOFException;
import java.io.InputStream;

/* loaded from: classes3.dex */
class w1 extends z1 {

    /* renamed from: c, reason: collision with root package name */
    private int f32036c;

    /* renamed from: d, reason: collision with root package name */
    private int f32037d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f32038e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f32039f;

    w1(InputStream inputStream, int i10) {
        super(inputStream, i10);
        this.f32038e = false;
        this.f32039f = true;
        this.f32036c = inputStream.read();
        int read = inputStream.read();
        this.f32037d = read;
        if (read < 0) {
            throw new EOFException();
        }
        c();
    }

    private boolean c() {
        if (!this.f32038e && this.f32039f && this.f32036c == 0 && this.f32037d == 0) {
            this.f32038e = true;
            b(true);
        }
        return this.f32038e;
    }

    void d(boolean z10) {
        this.f32039f = z10;
        c();
    }

    @Override // java.io.InputStream
    public int read() {
        if (c()) {
            return -1;
        }
        int read = this.f32052a.read();
        if (read < 0) {
            throw new EOFException();
        }
        int i10 = this.f32036c;
        this.f32036c = this.f32037d;
        this.f32037d = read;
        return i10;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (this.f32039f || i11 < 3) {
            return super.read(bArr, i10, i11);
        }
        if (this.f32038e) {
            return -1;
        }
        int read = this.f32052a.read(bArr, i10 + 2, i11 - 2);
        if (read < 0) {
            throw new EOFException();
        }
        bArr[i10] = (byte) this.f32036c;
        bArr[i10 + 1] = (byte) this.f32037d;
        this.f32036c = this.f32052a.read();
        int read2 = this.f32052a.read();
        this.f32037d = read2;
        if (read2 >= 0) {
            return read + 2;
        }
        throw new EOFException();
    }
}
