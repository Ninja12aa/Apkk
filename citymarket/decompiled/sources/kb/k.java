package kb;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class k implements b0 {

    /* renamed from: a, reason: collision with root package name */
    private final b0 f30251a;

    public k(b0 b0Var) {
        aa.k.f(b0Var, "delegate");
        this.f30251a = b0Var;
    }

    @Override // kb.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30251a.close();
    }

    @Override // kb.b0, java.io.Flushable
    public void flush() {
        this.f30251a.flush();
    }

    @Override // kb.b0
    public e0 m() {
        return this.f30251a.m();
    }

    @Override // kb.b0
    public void s0(f fVar, long j10) {
        aa.k.f(fVar, "source");
        this.f30251a.s0(fVar, j10);
    }

    public String toString() {
        return getClass().getSimpleName() + PolyshapeWriter.KEY_ARG_START + this.f30251a + PolyshapeWriter.KEY_ARG_END;
    }
}
