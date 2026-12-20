package sb;

import com.google.common.primitives.UnsignedBytes;
import hc.j;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class e extends Reader {

    /* renamed from: a, reason: collision with root package name */
    protected final InputStream f33999a;

    /* renamed from: b, reason: collision with root package name */
    protected final byte[] f34000b;

    /* renamed from: c, reason: collision with root package name */
    protected final boolean f34001c;

    /* renamed from: d, reason: collision with root package name */
    private final j f34002d;

    /* renamed from: e, reason: collision with root package name */
    private final Locale f34003e;

    public e(InputStream inputStream, byte[] bArr, boolean z10, j jVar, Locale locale) {
        this.f33999a = inputStream;
        this.f34000b = bArr;
        this.f34001c = z10;
        this.f34002d = jVar;
        this.f34003e = locale;
    }

    private void a() {
        throw new c(this.f34002d, this.f34003e, "http://www.w3.org/TR/1998/REC-xml-19980210", "ExpectedByte", new Object[]{"2", "2"});
    }

    private void b(char[] cArr, int i10, int i11) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            byte[] bArr = this.f34000b;
            int i14 = i13 + 1;
            int i15 = bArr[i13] & UnsignedBytes.MAX_VALUE;
            i13 += 2;
            cArr[i10] = (char) ((bArr[i14] & UnsignedBytes.MAX_VALUE) | (i15 << 8));
            i12++;
            i10++;
        }
    }

    private void c(char[] cArr, int i10, int i11) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            byte[] bArr = this.f34000b;
            int i14 = i13 + 1;
            int i15 = bArr[i13] & UnsignedBytes.MAX_VALUE;
            i13 += 2;
            cArr[i10] = (char) (((bArr[i14] & UnsignedBytes.MAX_VALUE) << 8) | i15);
            i12++;
            i10++;
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f33999a.close();
    }

    @Override // java.io.Reader
    public void mark(int i10) {
        throw new IOException(this.f34002d.a(this.f34003e, "OperationNotSupported", new Object[]{"mark()", "UTF-16"}));
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.Reader
    public int read() {
        int read = this.f33999a.read();
        if (read == -1) {
            return -1;
        }
        int read2 = this.f33999a.read();
        if (read2 == -1) {
            a();
        }
        return this.f34001c ? (read << 8) | read2 : read | (read2 << 8);
    }

    @Override // java.io.Reader
    public boolean ready() {
        return false;
    }

    @Override // java.io.Reader
    public void reset() {
    }

    @Override // java.io.Reader
    public long skip(long j10) {
        long skip = this.f33999a.skip(j10 << 1);
        if ((skip & 1) != 0) {
            if (this.f33999a.read() == -1) {
                a();
            }
            skip++;
        }
        return skip >> 1;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) {
        int i12 = i11 << 1;
        byte[] bArr = this.f34000b;
        if (i12 > bArr.length) {
            i12 = bArr.length;
        }
        int read = this.f33999a.read(bArr, 0, i12);
        if (read == -1) {
            return -1;
        }
        if ((read & 1) != 0) {
            int read2 = this.f33999a.read();
            if (read2 == -1) {
                a();
            }
            this.f34000b[read] = (byte) read2;
            read++;
        }
        int i13 = read >> 1;
        if (this.f34001c) {
            b(cArr, i10, i13);
        } else {
            c(cArr, i10, i13);
        }
        return i13;
    }
}
