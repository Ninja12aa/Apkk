package okio;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class r0 implements BufferedSink {

    /* renamed from: b, reason: collision with root package name */
    public final Sink f14229b;

    /* renamed from: e, reason: collision with root package name */
    public final e f14230e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14231f;

    public r0(Sink sink) {
        s5.h.f(sink, "sink");
        this.f14229b = sink;
        this.f14230e = new e();
    }

    @Override // okio.BufferedSink
    public BufferedSink H(String str) {
        s5.h.f(str, "string");
        if (!this.f14231f) {
            this.f14230e.H(str);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink N(String str, int i6, int i7) {
        s5.h.f(str, "string");
        if (!this.f14231f) {
            this.f14230e.N(str, i6, i7);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public long O(Source source) {
        s5.h.f(source, "source");
        long j6 = 0;
        while (true) {
            long read = source.read(this.f14230e, 8192L);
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
        if (!this.f14231f) {
            this.f14230e.P(j6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public e a() {
        return this.f14230e;
    }

    public BufferedSink b(int i6) {
        if (!this.f14231f) {
            this.f14230e.I0(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f14231f) {
            try {
                if (this.f14230e.size() > 0) {
                    Sink sink = this.f14229b;
                    e eVar = this.f14230e;
                    sink.write(eVar, eVar.size());
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f14229b.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.f14231f = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // okio.BufferedSink
    public BufferedSink e0(f fVar) {
        s5.h.f(fVar, "byteString");
        if (!this.f14231f) {
            this.f14230e.e0(fVar);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
        if (!this.f14231f) {
            if (this.f14230e.size() > 0) {
                Sink sink = this.f14229b;
                e eVar = this.f14230e;
                sink.write(eVar, eVar.size());
            }
            this.f14229b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f14231f;
    }

    @Override // okio.BufferedSink
    public BufferedSink n(int i6) {
        if (!this.f14231f) {
            this.f14230e.n(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink o0(long j6) {
        if (!this.f14231f) {
            this.f14230e.o0(j6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Sink
    public w0 timeout() {
        return this.f14229b.timeout();
    }

    public String toString() {
        return "buffer(" + this.f14229b + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        s5.h.f(byteBuffer, "source");
        if (!this.f14231f) {
            int write = this.f14230e.write(byteBuffer);
            z();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink writeByte(int i6) {
        if (!this.f14231f) {
            this.f14230e.writeByte(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink writeInt(int i6) {
        if (!this.f14231f) {
            this.f14230e.writeInt(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink writeShort(int i6) {
        if (!this.f14231f) {
            this.f14230e.writeShort(i6);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink z() {
        if (!this.f14231f) {
            long j6 = this.f14230e.j();
            if (j6 > 0) {
                this.f14229b.write(this.f14230e, j6);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Sink
    public void write(e eVar, long j6) {
        s5.h.f(eVar, "source");
        if (!this.f14231f) {
            this.f14230e.write(eVar, j6);
            z();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink write(byte[] bArr) {
        s5.h.f(bArr, "source");
        if (!this.f14231f) {
            this.f14230e.write(bArr);
            return z();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink write(byte[] bArr, int i6, int i7) {
        s5.h.f(bArr, "source");
        if (!this.f14231f) {
            this.f14230e.write(bArr, i6, i7);
            return z();
        }
        throw new IllegalStateException("closed");
    }
}
