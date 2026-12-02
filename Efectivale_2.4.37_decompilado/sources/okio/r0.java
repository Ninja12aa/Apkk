package okio;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class r0 implements BufferedSink {

    /* renamed from: b, reason: collision with root package name */
    public final Sink f14232b;

    /* renamed from: e, reason: collision with root package name */
    public final e f14233e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14234f;

    public r0(Sink sink) {
        s5.h.f(sink, "sink");
        this.f14232b = sink;
        this.f14233e = new e();
    }

    @Override // okio.BufferedSink
    public BufferedSink H(String str) {
        s5.h.f(str, "string");
        if (!this.f14234f) {
            this.f14233e.H(str);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink N(String str, int i6, int i7) {
        s5.h.f(str, "string");
        if (!this.f14234f) {
            this.f14233e.N(str, i6, i7);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public long O(Source source) {
        s5.h.f(source, "source");
        long j6 = 0;
        while (true) {
            long read = source.read(this.f14233e, 8192L);
            if (read != -1) {
                j6 += read;
                z();
            } else {
                return j6;
            }
        }
    }

    @Override // okio.BufferedSink
    public BufferedSink P(long j6) {
        if (!this.f14234f) {
            this.f14233e.P(j6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public e a() {
        return this.f14233e;
    }

    public BufferedSink b(int i6) {
        if (!this.f14234f) {
            this.f14233e.I0(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f14234f) {
            try {
                if (this.f14233e.size() > 0) {
                    Sink sink = this.f14232b;
                    e eVar = this.f14233e;
                    sink.write(eVar, eVar.size());
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f14232b.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.f14234f = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // okio.BufferedSink
    public BufferedSink e0(f fVar) {
        s5.h.f(fVar, "byteString");
        if (!this.f14234f) {
            this.f14233e.e0(fVar);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
        if (!this.f14234f) {
            if (this.f14233e.size() > 0) {
                Sink sink = this.f14232b;
                e eVar = this.f14233e;
                sink.write(eVar, eVar.size());
            }
            this.f14232b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f14234f;
    }

    @Override // okio.BufferedSink
    public BufferedSink n(int i6) {
        if (!this.f14234f) {
            this.f14233e.n(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink o0(long j6) {
        if (!this.f14234f) {
            this.f14233e.o0(j6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Sink
    public w0 timeout() {
        return this.f14232b.timeout();
    }

    public String toString() {
        return "buffer(" + this.f14232b + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        s5.h.f(byteBuffer, "source");
        if (!this.f14234f) {
            int write = this.f14233e.write(byteBuffer);
            z();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink writeByte(int i6) {
        if (!this.f14234f) {
            this.f14233e.writeByte(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink writeInt(int i6) {
        if (!this.f14234f) {
            this.f14233e.writeInt(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink writeShort(int i6) {
        if (!this.f14234f) {
            this.f14233e.writeShort(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink z() {
        if (!this.f14234f) {
            long j6 = this.f14233e.j();
            if (j6 > 0) {
                this.f14232b.write(this.f14233e, j6);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Sink
    public void write(e eVar, long j6) {
        s5.h.f(eVar, "source");
        if (!this.f14234f) {
            this.f14233e.write(eVar, j6);
            z();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink write(byte[] bArr) {
        s5.h.f(bArr, "source");
        if (!this.f14234f) {
            this.f14233e.write(bArr);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink write(byte[] bArr, int i6, int i7) {
        s5.h.f(bArr, "source");
        if (!this.f14234f) {
            this.f14233e.write(bArr, i6, i7);
            return z();
        }
        throw new IllegalStateException("closed");
    }
}
