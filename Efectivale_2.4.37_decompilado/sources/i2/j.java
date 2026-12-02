package i2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class j extends FilterInputStream {

    /* renamed from: b, reason: collision with root package name */
    private long f11992b;

    /* renamed from: e, reason: collision with root package name */
    private long f11993e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(InputStream inputStream, long j6) {
        super(inputStream);
        this.f11993e = -1L;
        inputStream.getClass();
        this.f11992b = 1048577L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return (int) Math.min(((FilterInputStream) this).in.available(), this.f11992b);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i6) {
        ((FilterInputStream) this).in.mark(i6);
        this.f11993e = this.f11992b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (this.f11992b == 0) {
            return -1;
        }
        int read = ((FilterInputStream) this).in.read();
        if (read != -1) {
            this.f11992b--;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (((FilterInputStream) this).in.markSupported()) {
            if (this.f11993e != -1) {
                ((FilterInputStream) this).in.reset();
                this.f11992b = this.f11993e;
            } else {
                throw new IOException("Mark not set");
            }
        } else {
            throw new IOException("Mark not supported");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j6) {
        long skip = ((FilterInputStream) this).in.skip(Math.min(j6, this.f11992b));
        this.f11992b -= skip;
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        long j6 = this.f11992b;
        if (j6 == 0) {
            return -1;
        }
        int read = ((FilterInputStream) this).in.read(bArr, i6, (int) Math.min(i7, j6));
        if (read != -1) {
            this.f11992b -= read;
        }
        return read;
    }
}
