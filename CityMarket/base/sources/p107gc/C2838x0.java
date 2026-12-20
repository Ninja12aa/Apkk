package p107gc;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: gc.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2838x0 extends E {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28501f;

    public C2838x0(InputStream inputStream, int i10) throws IOException {
        super(inputStream, i10);
        this.f28500e = false;
        this.f28501f = true;
        this.f28498c = inputStream.read();
        int i11 = inputStream.read();
        this.f28499d = i11;
        if (i11 < 0) {
            throw new EOFException();
        }
        e();
    }

    public final void c(boolean z10) {
        this.f28501f = z10;
        e();
    }

    public final boolean e() {
        if (!this.f28500e && this.f28501f && this.f28498c == 0 && this.f28499d == 0) {
            this.f28500e = true;
            b();
        }
        return this.f28500e;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (e()) {
            return -1;
        }
        int i10 = this.f27683a.read();
        if (i10 < 0) {
            throw new EOFException();
        }
        int i11 = this.f28498c;
        this.f28498c = this.f28499d;
        this.f28499d = i10;
        return i11;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f28501f || i11 < 3) {
            return super.read(bArr, i10, i11);
        }
        if (this.f28500e) {
            return -1;
        }
        InputStream inputStream = this.f27683a;
        int i12 = inputStream.read(bArr, i10 + 2, i11 - 2);
        if (i12 < 0) {
            throw new EOFException();
        }
        bArr[i10] = (byte) this.f28498c;
        bArr[i10 + 1] = (byte) this.f28499d;
        this.f28498c = inputStream.read();
        int i13 = inputStream.read();
        this.f28499d = i13;
        if (i13 >= 0) {
            return i12 + 2;
        }
        throw new EOFException();
    }
}
