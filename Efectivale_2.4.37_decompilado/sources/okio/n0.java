package okio;

import java.io.OutputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n0 implements Sink {

    /* renamed from: b, reason: collision with root package name */
    private final OutputStream f14205b;

    /* renamed from: e, reason: collision with root package name */
    private final w0 f14206e;

    public n0(OutputStream outputStream, w0 w0Var) {
        s5.h.f(outputStream, "out");
        s5.h.f(w0Var, "timeout");
        this.f14205b = outputStream;
        this.f14206e = w0Var;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14205b.close();
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
        this.f14205b.flush();
    }

    @Override // okio.Sink
    public w0 timeout() {
        return this.f14206e;
    }

    public String toString() {
        return "sink(" + this.f14205b + ')';
    }

    @Override // okio.Sink
    public void write(e eVar, long j6) {
        s5.h.f(eVar, "source");
        b.b(eVar.size(), 0L, j6);
        while (j6 > 0) {
            this.f14206e.throwIfReached();
            t0 t0Var = eVar.f14166b;
            s5.h.c(t0Var);
            int min = (int) Math.min(j6, t0Var.f14248c - t0Var.f14247b);
            this.f14205b.write(t0Var.f14246a, t0Var.f14247b, min);
            t0Var.f14247b += min;
            long j7 = min;
            j6 -= j7;
            eVar.x0(eVar.size() - j7);
            if (t0Var.f14247b == t0Var.f14248c) {
                eVar.f14166b = t0Var.b();
                u0.b(t0Var);
            }
        }
    }
}
