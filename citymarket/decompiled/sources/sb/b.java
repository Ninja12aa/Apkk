package sb;

import com.google.common.primitives.UnsignedBytes;
import java.io.InputStream;
import java.io.Reader;

/* loaded from: classes3.dex */
public final class b extends Reader {

    /* renamed from: a, reason: collision with root package name */
    protected final InputStream f33988a;

    /* renamed from: b, reason: collision with root package name */
    protected final byte[] f33989b;

    public b(InputStream inputStream, byte[] bArr) {
        this.f33988a = inputStream;
        this.f33989b = bArr;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f33988a.close();
    }

    @Override // java.io.Reader
    public void mark(int i10) {
        this.f33988a.mark(i10);
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return this.f33988a.markSupported();
    }

    @Override // java.io.Reader
    public int read() {
        return this.f33988a.read();
    }

    @Override // java.io.Reader
    public boolean ready() {
        return false;
    }

    @Override // java.io.Reader
    public void reset() {
        this.f33988a.reset();
    }

    @Override // java.io.Reader
    public long skip(long j10) {
        return this.f33988a.skip(j10);
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) {
        byte[] bArr = this.f33989b;
        if (i11 > bArr.length) {
            i11 = bArr.length;
        }
        int read = this.f33988a.read(bArr, 0, i11);
        for (int i12 = 0; i12 < read; i12++) {
            cArr[i10 + i12] = (char) (this.f33989b[i12] & UnsignedBytes.MAX_VALUE);
        }
        return read;
    }
}
