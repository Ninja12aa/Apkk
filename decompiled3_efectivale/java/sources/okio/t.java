package okio;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class t implements Source {

    /* renamed from: b, reason: collision with root package name */
    private final InputStream f14240b;

    /* renamed from: e, reason: collision with root package name */
    private final w0 f14241e;

    public t(InputStream inputStream, w0 w0Var) {
        s5.h.f(inputStream, "input");
        s5.h.f(w0Var, "timeout");
        this.f14240b = inputStream;
        this.f14241e = w0Var;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14240b.close();
    }

    @Override // okio.Source
    public long read(e eVar, long j6) {
        s5.h.f(eVar, "sink");
        if (j6 == 0) {
            return 0L;
        }
        if (j6 >= 0) {
            try {
                this.f14241e.throwIfReached();
                t0 A0 = eVar.A0(1);
                int read = this.f14240b.read(A0.f14243a, A0.f14245c, (int) Math.min(j6, 8192 - A0.f14245c));
                if (read == -1) {
                    if (A0.f14244b == A0.f14245c) {
                        eVar.f14163b = A0.b();
                        u0.b(A0);
                        return -1L;
                    }
                    return -1L;
                }
                A0.f14245c += read;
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
        return this.f14241e;
    }

    public String toString() {
        return "source(" + this.f14240b + ')';
    }
}
