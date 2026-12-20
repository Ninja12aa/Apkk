package sb;

import com.google.common.primitives.UnsignedBytes;
import hc.j;
import java.io.InputStream;
import java.io.Reader;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class a extends Reader {

    /* renamed from: a, reason: collision with root package name */
    protected final InputStream f33984a;

    /* renamed from: b, reason: collision with root package name */
    protected final byte[] f33985b;

    /* renamed from: c, reason: collision with root package name */
    private final j f33986c;

    /* renamed from: d, reason: collision with root package name */
    private final Locale f33987d;

    public a(InputStream inputStream, byte[] bArr, j jVar, Locale locale) {
        this.f33984a = inputStream;
        this.f33985b = bArr;
        this.f33986c = jVar;
        this.f33987d = locale;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f33984a.close();
    }

    @Override // java.io.Reader
    public void mark(int i10) {
        this.f33984a.mark(i10);
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return this.f33984a.markSupported();
    }

    @Override // java.io.Reader
    public int read() {
        int read = this.f33984a.read();
        if (read < 128) {
            return read;
        }
        throw new c(this.f33986c, this.f33987d, "http://www.w3.org/TR/1998/REC-xml-19980210", "InvalidASCII", new Object[]{Integer.toString(read)});
    }

    @Override // java.io.Reader
    public boolean ready() {
        return false;
    }

    @Override // java.io.Reader
    public void reset() {
        this.f33984a.reset();
    }

    @Override // java.io.Reader
    public long skip(long j10) {
        return this.f33984a.skip(j10);
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) {
        byte[] bArr = this.f33985b;
        if (i11 > bArr.length) {
            i11 = bArr.length;
        }
        int read = this.f33984a.read(bArr, 0, i11);
        for (int i12 = 0; i12 < read; i12++) {
            byte b10 = this.f33985b[i12];
            if (b10 < 0) {
                throw new c(this.f33986c, this.f33987d, "http://www.w3.org/TR/1998/REC-xml-19980210", "InvalidASCII", new Object[]{Integer.toString(b10 & UnsignedBytes.MAX_VALUE)});
            }
            cArr[i10 + i12] = (char) b10;
        }
        return read;
    }
}
