package kb;

import java.util.zip.Deflater;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class j implements b0 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f30248a;

    /* renamed from: b, reason: collision with root package name */
    private final g f30249b;

    /* renamed from: c, reason: collision with root package name */
    private final Deflater f30250c;

    public j(g gVar, Deflater deflater) {
        aa.k.f(gVar, "sink");
        aa.k.f(deflater, "deflater");
        this.f30249b = gVar;
        this.f30250c = deflater;
    }

    private final void a(boolean z10) {
        y X;
        f l10 = this.f30249b.l();
        while (true) {
            X = l10.X(1);
            Deflater deflater = this.f30250c;
            byte[] bArr = X.f30286a;
            int i10 = X.f30288c;
            int i11 = 8192 - i10;
            int deflate = z10 ? deflater.deflate(bArr, i10, i11, 2) : deflater.deflate(bArr, i10, i11);
            if (deflate > 0) {
                X.f30288c += deflate;
                l10.M(l10.N() + deflate);
                this.f30249b.Q();
            } else if (this.f30250c.needsInput()) {
                break;
            }
        }
        if (X.f30287b == X.f30288c) {
            l10.f30232a = X.b();
            z.b(X);
        }
    }

    public final void b() {
        this.f30250c.finish();
        a(false);
    }

    @Override // kb.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f30248a) {
            return;
        }
        try {
            b();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f30250c.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f30249b.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f30248a = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // kb.b0, java.io.Flushable
    public void flush() {
        a(true);
        this.f30249b.flush();
    }

    @Override // kb.b0
    public e0 m() {
        return this.f30249b.m();
    }

    @Override // kb.b0
    public void s0(f fVar, long j10) {
        aa.k.f(fVar, "source");
        c.b(fVar.N(), 0L, j10);
        while (j10 > 0) {
            y yVar = fVar.f30232a;
            aa.k.c(yVar);
            int min = (int) Math.min(j10, yVar.f30288c - yVar.f30287b);
            this.f30250c.setInput(yVar.f30286a, yVar.f30287b, min);
            a(false);
            long j11 = min;
            fVar.M(fVar.N() - j11);
            int i10 = yVar.f30287b + min;
            yVar.f30287b = i10;
            if (i10 == yVar.f30288c) {
                fVar.f30232a = yVar.b();
                z.b(yVar);
            }
            j10 -= j11;
        }
    }

    public String toString() {
        return "DeflaterSink(" + this.f30249b + PolyshapeWriter.KEY_ARG_END;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(b0 b0Var, Deflater deflater) {
        this(q.c(b0Var), deflater);
        aa.k.f(b0Var, "sink");
        aa.k.f(deflater, "deflater");
    }
}
