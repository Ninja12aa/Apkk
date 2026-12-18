package a1;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d extends InputStream {

    /* renamed from: f, reason: collision with root package name */
    private static final Queue f33f = k.f(0);

    /* renamed from: b, reason: collision with root package name */
    private InputStream f34b;

    /* renamed from: e, reason: collision with root package name */
    private IOException f35e;

    d() {
    }

    public static d c(InputStream inputStream) {
        d dVar;
        Queue queue = f33f;
        synchronized (queue) {
            dVar = (d) queue.poll();
        }
        if (dVar == null) {
            dVar = new d();
        }
        dVar.m(inputStream);
        return dVar;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f34b.available();
    }

    public IOException b() {
        return this.f35e;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34b.close();
    }

    public void j() {
        this.f35e = null;
        this.f34b = null;
        Queue queue = f33f;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    void m(InputStream inputStream) {
        this.f34b = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i6) {
        this.f34b.mark(i6);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f34b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f34b.read();
        } catch (IOException e6) {
            this.f35e = e6;
            throw e6;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f34b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j6) {
        try {
            return this.f34b.skip(j6);
        } catch (IOException e6) {
            this.f35e = e6;
            throw e6;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f34b.read(bArr);
        } catch (IOException e6) {
            this.f35e = e6;
            throw e6;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) {
        try {
            return this.f34b.read(bArr, i6, i7);
        } catch (IOException e6) {
            this.f35e = e6;
            throw e6;
        }
    }
}
