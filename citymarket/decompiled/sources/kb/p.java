package kb;

import java.io.IOException;
import java.io.InputStream;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
final class p implements d0 {

    /* renamed from: a, reason: collision with root package name */
    private final InputStream f30263a;

    /* renamed from: b, reason: collision with root package name */
    private final e0 f30264b;

    public p(InputStream inputStream, e0 e0Var) {
        aa.k.f(inputStream, "input");
        aa.k.f(e0Var, "timeout");
        this.f30263a = inputStream;
        this.f30264b = e0Var;
    }

    @Override // kb.d0
    public long G0(f fVar, long j10) {
        aa.k.f(fVar, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        try {
            this.f30264b.f();
            y X = fVar.X(1);
            int read = this.f30263a.read(X.f30286a, X.f30288c, (int) Math.min(j10, 8192 - X.f30288c));
            if (read != -1) {
                X.f30288c += read;
                long j11 = read;
                fVar.M(fVar.N() + j11);
                return j11;
            }
            if (X.f30287b != X.f30288c) {
                return -1L;
            }
            fVar.f30232a = X.b();
            z.b(X);
            return -1L;
        } catch (AssertionError e10) {
            if (q.e(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30263a.close();
    }

    @Override // kb.d0
    public e0 m() {
        return this.f30264b;
    }

    public String toString() {
        return "source(" + this.f30263a + PolyshapeWriter.KEY_ARG_END;
    }
}
