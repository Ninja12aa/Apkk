package a1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* renamed from: b, reason: collision with root package name */
    private final long f31b;

    /* renamed from: e, reason: collision with root package name */
    private int f32e;

    private c(InputStream inputStream, long j6) {
        super(inputStream);
        this.f31b = j6;
    }

    private int b(int i6) {
        if (i6 >= 0) {
            this.f32e += i6;
            return i6;
        }
        if (this.f31b - this.f32e <= 0) {
            return i6;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f31b + ", but read: " + this.f32e);
    }

    public static InputStream c(InputStream inputStream, long j6) {
        return new c(inputStream, j6);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f31b - this.f32e, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        b(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i6, int i7) {
        return b(super.read(bArr, i6, i7));
    }
}
