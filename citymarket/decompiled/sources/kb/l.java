package kb;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class l implements d0 {

    /* renamed from: a, reason: collision with root package name */
    private final d0 f30252a;

    public l(d0 d0Var) {
        aa.k.f(d0Var, "delegate");
        this.f30252a = d0Var;
    }

    @Override // kb.d0
    public long G0(f fVar, long j10) {
        aa.k.f(fVar, "sink");
        return this.f30252a.G0(fVar, j10);
    }

    public final d0 a() {
        return this.f30252a;
    }

    @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30252a.close();
    }

    @Override // kb.d0
    public e0 m() {
        return this.f30252a.m();
    }

    public String toString() {
        return getClass().getSimpleName() + PolyshapeWriter.KEY_ARG_START + this.f30252a + PolyshapeWriter.KEY_ARG_END;
    }
}
