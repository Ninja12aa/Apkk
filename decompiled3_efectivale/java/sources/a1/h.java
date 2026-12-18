package a1;

import java.io.FilterInputStream;
import java.io.InputStream;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class h extends FilterInputStream {

    /* renamed from: b, reason: collision with root package name */
    private int f46b;

    public h(InputStream inputStream) {
        super(inputStream);
        this.f46b = Integer.MIN_VALUE;
    }

    private long b(long j6) {
        int i6 = this.f46b;
        if (i6 == 0) {
            return -1L;
        }
        if (i6 != Integer.MIN_VALUE && j6 > i6) {
            return i6;
        }
        return j6;
    }

    private void c(long j6) {
        int i6 = this.f46b;
        if (i6 != Integer.MIN_VALUE && j6 != -1) {
            this.f46b = (int) (i6 - j6);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i6 = this.f46b;
        if (i6 == Integer.MIN_VALUE) {
            return super.available();
        }
        return Math.min(i6, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i6) {
        super.mark(i6);
        this.f46b = i6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (b(1L) == -1) {
            return -1;
        }
        int read = super.read();
        c(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f46b = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j6) {
        long b7 = b(j6);
        if (b7 == -1) {
            return 0L;
        }
        long skip = super.skip(b7);
        c(skip);
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) {
        int b7 = (int) b(i7);
        if (b7 == -1) {
            return -1;
        }
        int read = super.read(bArr, i6, b7);
        c(read);
        return read;
    }
}
