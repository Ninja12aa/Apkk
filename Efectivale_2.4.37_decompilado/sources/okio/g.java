package okio;

import java.io.IOException;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g implements Sink {

    /* renamed from: b, reason: collision with root package name */
    private final BufferedSink f14183b;

    /* renamed from: e, reason: collision with root package name */
    private final Deflater f14184e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14185f;

    public g(BufferedSink bufferedSink, Deflater deflater) {
        s5.h.f(bufferedSink, "sink");
        s5.h.f(deflater, "deflater");
        this.f14183b = bufferedSink;
        this.f14184e = deflater;
    }

    private final void b(boolean z6) {
        t0 A0;
        int deflate;
        e a7 = this.f14183b.a();
        while (true) {
            A0 = a7.A0(1);
            if (z6) {
                try {
                    Deflater deflater = this.f14184e;
                    byte[] bArr = A0.f14246a;
                    int i6 = A0.f14248c;
                    deflate = deflater.deflate(bArr, i6, 8192 - i6, 2);
                } catch (NullPointerException e6) {
                    throw new IOException("Deflater already closed", e6);
                }
            } else {
                Deflater deflater2 = this.f14184e;
                byte[] bArr2 = A0.f14246a;
                int i7 = A0.f14248c;
                deflate = deflater2.deflate(bArr2, i7, 8192 - i7);
            }
            if (deflate > 0) {
                A0.f14248c += deflate;
                a7.x0(a7.size() + deflate);
                this.f14183b.z();
            } else if (this.f14184e.needsInput()) {
                break;
            }
        }
        if (A0.f14247b == A0.f14248c) {
            a7.f14166b = A0.b();
            u0.b(A0);
        }
    }

    public final void c() {
        this.f14184e.finish();
        b(false);
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f14185f) {
            try {
                c();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f14184e.end();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            try {
                this.f14183b.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.f14185f = true;
            if (th == null) {
            } else {
                throw th;
            }
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
        b(true);
        this.f14183b.flush();
    }

    @Override // okio.Sink
    public w0 timeout() {
        return this.f14183b.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f14183b + ')';
    }

    @Override // okio.Sink
    public void write(e eVar, long j6) {
        s5.h.f(eVar, "source");
        b.b(eVar.size(), 0L, j6);
        while (j6 > 0) {
            t0 t0Var = eVar.f14166b;
            s5.h.c(t0Var);
            int min = (int) Math.min(j6, t0Var.f14248c - t0Var.f14247b);
            this.f14184e.setInput(t0Var.f14246a, t0Var.f14247b, min);
            b(false);
            long j7 = min;
            eVar.x0(eVar.size() - j7);
            int i6 = t0Var.f14247b + min;
            t0Var.f14247b = i6;
            if (i6 == t0Var.f14248c) {
                eVar.f14166b = t0Var.b();
                u0.b(t0Var);
            }
            j6 -= j7;
        }
        this.f14184e.setInput(c6.u.c(), 0, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(Sink sink, Deflater deflater) {
        this(j0.b(sink), deflater);
        s5.h.f(sink, "sink");
        s5.h.f(deflater, "deflater");
    }
}
