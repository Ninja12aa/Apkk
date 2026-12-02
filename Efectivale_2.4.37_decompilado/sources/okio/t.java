package okio;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class t implements Source {

    /* renamed from: b, reason: collision with root package name */
    private final InputStream f14243b;

    /* renamed from: e, reason: collision with root package name */
    private final w0 f14244e;

    public t(InputStream inputStream, w0 w0Var) {
        s5.h.f(inputStream, "input");
        s5.h.f(w0Var, "timeout");
        this.f14243b = inputStream;
        this.f14244e = w0Var;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14243b.close();
    }

    @Override // okio.Source
    public long read(e eVar, long j6) {
        s5.h.f(eVar, "sink");
        if (j6 == 0) {
            return 0L;
        }
        if (j6 >= 0) {
            try {
                this.f14244e.throwIfReached();
                t0 A0 = eVar.A0(1);
                int read = this.f14243b.read(A0.f14246a, A0.f14248c, (int) Math.min(j6, 8192 - A0.f14248c));
                if (read == -1) {
                    if (A0.f14247b == A0.f14248c) {
                        eVar.f14166b = A0.b();
                        u0.b(A0);
                        return -1L;
                    }
                    return -1L;
                }
                A0.f14248c += read;
                long j7 = read;
                eVar.x0(eVar.size() + j7);
                return j7;
            } catch (AssertionError e6) {
                if (c6.t.b(e6)) {
                    throw new IOException(e6);
                }
                throw e6;
            }
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }

    @Override // okio.Source
    public w0 timeout() {
        return this.f14244e;
    }

    public String toString() {
        return "source(" + this.f14243b + ')';
    }
}
