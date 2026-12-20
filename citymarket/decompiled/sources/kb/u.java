package kb;

import java.io.OutputStream;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
final class u implements b0 {

    /* renamed from: a, reason: collision with root package name */
    private final OutputStream f30269a;

    /* renamed from: b, reason: collision with root package name */
    private final e0 f30270b;

    public u(OutputStream outputStream, e0 e0Var) {
        aa.k.f(outputStream, "out");
        aa.k.f(e0Var, "timeout");
        this.f30269a = outputStream;
        this.f30270b = e0Var;
    }

    @Override // kb.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30269a.close();
    }

    @Override // kb.b0, java.io.Flushable
    public void flush() {
        this.f30269a.flush();
    }

    @Override // kb.b0
    public e0 m() {
        return this.f30270b;
    }

    @Override // kb.b0
    public void s0(f fVar, long j10) {
        aa.k.f(fVar, "source");
        c.b(fVar.N(), 0L, j10);
        while (j10 > 0) {
            this.f30270b.f();
            y yVar = fVar.f30232a;
            aa.k.c(yVar);
            int min = (int) Math.min(j10, yVar.f30288c - yVar.f30287b);
            this.f30269a.write(yVar.f30286a, yVar.f30287b, min);
            yVar.f30287b += min;
            long j11 = min;
            j10 -= j11;
            fVar.M(fVar.N() - j11);
            if (yVar.f30287b == yVar.f30288c) {
                fVar.f30232a = yVar.b();
                z.b(yVar);
            }
        }
    }

    public String toString() {
        return "sink(" + this.f30269a + PolyshapeWriter.KEY_ARG_END;
    }
}
