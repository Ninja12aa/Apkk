package kb;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes3.dex */
public final class o implements d0 {

    /* renamed from: a, reason: collision with root package name */
    private int f30259a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f30260b;

    /* renamed from: c, reason: collision with root package name */
    private final h f30261c;

    /* renamed from: d, reason: collision with root package name */
    private final Inflater f30262d;

    public o(h hVar, Inflater inflater) {
        aa.k.f(hVar, "source");
        aa.k.f(inflater, "inflater");
        this.f30261c = hVar;
        this.f30262d = inflater;
    }

    private final void c() {
        int i10 = this.f30259a;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f30262d.getRemaining();
        this.f30259a -= remaining;
        this.f30261c.skip(remaining);
    }

    @Override // kb.d0
    public long G0(f fVar, long j10) {
        aa.k.f(fVar, "sink");
        do {
            long a10 = a(fVar, j10);
            if (a10 > 0) {
                return a10;
            }
            if (this.f30262d.finished() || this.f30262d.needsDictionary()) {
                return -1L;
            }
        } while (!this.f30261c.K());
        throw new EOFException("source exhausted prematurely");
    }

    public final long a(f fVar, long j10) {
        aa.k.f(fVar, "sink");
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (!(!this.f30260b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            y X = fVar.X(1);
            int min = (int) Math.min(j10, 8192 - X.f30288c);
            b();
            int inflate = this.f30262d.inflate(X.f30286a, X.f30288c, min);
            c();
            if (inflate > 0) {
                X.f30288c += inflate;
                long j11 = inflate;
                fVar.M(fVar.N() + j11);
                return j11;
            }
            if (X.f30287b == X.f30288c) {
                fVar.f30232a = X.b();
                z.b(X);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean b() {
        if (!this.f30262d.needsInput()) {
            return false;
        }
        if (this.f30261c.K()) {
            return true;
        }
        y yVar = this.f30261c.l().f30232a;
        aa.k.c(yVar);
        int i10 = yVar.f30288c;
        int i11 = yVar.f30287b;
        int i12 = i10 - i11;
        this.f30259a = i12;
        this.f30262d.setInput(yVar.f30286a, i11, i12);
        return false;
    }

    @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f30260b) {
            return;
        }
        this.f30262d.end();
        this.f30260b = true;
        this.f30261c.close();
    }

    @Override // kb.d0
    public e0 m() {
        return this.f30261c.m();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(d0 d0Var, Inflater inflater) {
        this(q.d(d0Var), inflater);
        aa.k.f(d0Var, "source");
        aa.k.f(inflater, "inflater");
    }
}
