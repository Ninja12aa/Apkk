package jb;

import aa.k;
import java.io.Closeable;
import java.util.zip.Deflater;
import kb.b0;
import kb.f;
import kb.i;
import kb.j;

/* loaded from: classes3.dex */
public final class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final kb.f f29775a;

    /* renamed from: b, reason: collision with root package name */
    private final Deflater f29776b;

    /* renamed from: c, reason: collision with root package name */
    private final j f29777c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f29778d;

    public a(boolean z10) {
        this.f29778d = z10;
        kb.f fVar = new kb.f();
        this.f29775a = fVar;
        Deflater deflater = new Deflater(-1, true);
        this.f29776b = deflater;
        this.f29777c = new j((b0) fVar, deflater);
    }

    private final boolean b(kb.f fVar, i iVar) {
        return fVar.y(fVar.N() - iVar.t(), iVar);
    }

    public final void a(kb.f fVar) {
        i iVar;
        k.f(fVar, "buffer");
        if (!(this.f29775a.N() == 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.f29778d) {
            this.f29776b.reset();
        }
        this.f29777c.s0(fVar, fVar.N());
        this.f29777c.flush();
        kb.f fVar2 = this.f29775a;
        iVar = b.f29779a;
        if (b(fVar2, iVar)) {
            long N = this.f29775a.N() - 4;
            f.a r10 = kb.f.r(this.f29775a, null, 1, null);
            try {
                r10.b(N);
                x9.c.a(r10, null);
            } finally {
            }
        } else {
            this.f29775a.writeByte(0);
        }
        kb.f fVar3 = this.f29775a;
        fVar.s0(fVar3, fVar3.N());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29777c.close();
    }
}
