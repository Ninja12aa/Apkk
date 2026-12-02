package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class s implements Source {

    /* renamed from: b, reason: collision with root package name */
    private final BufferedSource f14235b;

    /* renamed from: e, reason: collision with root package name */
    private final Inflater f14236e;

    /* renamed from: f, reason: collision with root package name */
    private int f14237f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f14238g;

    public s(BufferedSource bufferedSource, Inflater inflater) {
        s5.h.f(bufferedSource, "source");
        s5.h.f(inflater, "inflater");
        this.f14235b = bufferedSource;
        this.f14236e = inflater;
    }

    private final void j() {
        int i6 = this.f14237f;
        if (i6 == 0) {
            return;
        }
        int remaining = i6 - this.f14236e.getRemaining();
        this.f14237f -= remaining;
        this.f14235b.skip(remaining);
    }

    public final long b(e eVar, long j6) {
        s5.h.f(eVar, "sink");
        if (j6 >= 0) {
            if (!this.f14238g) {
                if (j6 == 0) {
                    return 0L;
                }
                try {
                    t0 A0 = eVar.A0(1);
                    int min = (int) Math.min(j6, 8192 - A0.f14248c);
                    c();
                    int inflate = this.f14236e.inflate(A0.f14246a, A0.f14248c, min);
                    j();
                    if (inflate > 0) {
                        A0.f14248c += inflate;
                        long j7 = inflate;
                        eVar.x0(eVar.size() + j7);
                        return j7;
                    }
                    if (A0.f14247b == A0.f14248c) {
                        eVar.f14166b = A0.b();
                        u0.b(A0);
                    }
                    return 0L;
                } catch (DataFormatException e6) {
                    throw new IOException(e6);
                }
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }

    public final boolean c() {
        if (!this.f14236e.needsInput()) {
            return false;
        }
        if (this.f14235b.u()) {
            return true;
        }
        t0 t0Var = this.f14235b.a().f14166b;
        s5.h.c(t0Var);
        int i6 = t0Var.f14248c;
        int i7 = t0Var.f14247b;
        int i8 = i6 - i7;
        this.f14237f = i8;
        this.f14236e.setInput(t0Var.f14246a, i7, i8);
        return false;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f14238g) {
            return;
        }
        this.f14236e.end();
        this.f14238g = true;
        this.f14235b.close();
    }

    @Override // okio.Source
    public long read(e eVar, long j6) {
        s5.h.f(eVar, "sink");
        do {
            long b7 = b(eVar, j6);
            if (b7 > 0) {
                return b7;
            }
            if (this.f14236e.finished() || this.f14236e.needsDictionary()) {
                return -1L;
            }
        } while (!this.f14235b.u());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // okio.Source
    public w0 timeout() {
        return this.f14235b.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(Source source, Inflater inflater) {
        this(j0.c(source), inflater);
        s5.h.f(source, "source");
        s5.h.f(inflater, "inflater");
    }
}
