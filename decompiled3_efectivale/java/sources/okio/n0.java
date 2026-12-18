package okio;

import java.io.OutputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class n0 implements Sink {

    /* renamed from: b, reason: collision with root package name */
    private final OutputStream f14202b;

    /* renamed from: e, reason: collision with root package name */
    private final w0 f14203e;

    public n0(OutputStream outputStream, w0 w0Var) {
        s5.h.f(outputStream, "out");
        s5.h.f(w0Var, "timeout");
        this.f14202b = outputStream;
        this.f14203e = w0Var;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14202b.close();
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
        this.f14202b.flush();
    }

    @Override // okio.Sink
    public w0 timeout() {
        return this.f14203e;
    }

    public String toString() {
        return "sink(" + this.f14202b + ')';
    }

    @Override // okio.Sink
    public void write(e eVar, long j6) {
        s5.h.f(eVar, "source");
        b.b(eVar.size(), 0L, j6);
        while (j6 > 0) {
            this.f14203e.throwIfReached();
            t0 t0Var = eVar.f14163b;
            s5.h.c(t0Var);
            int min = (int) Math.min(j6, t0Var.f14245c - t0Var.f14244b);
            this.f14202b.write(t0Var.f14243a, t0Var.f14244b, min);
            t0Var.f14244b += min;
            long j7 = min;
            j6 -= j7;
            eVar.x0(eVar.size() - j7);
            if (t0Var.f14244b == t0Var.f14245c) {
                eVar.f14163b = t0Var.b();
                u0.b(t0Var);
            }
        }
    }
}
