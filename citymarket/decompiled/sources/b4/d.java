package b4;

import aa.k;
import java.io.IOException;
import java.io.InputStream;
import kb.d0;
import kb.q;
import va.c0;
import va.y;
import y3.n0;

/* loaded from: classes.dex */
public final class d extends c0 {

    /* renamed from: b, reason: collision with root package name */
    private final InputStream f5245b;

    /* renamed from: c, reason: collision with root package name */
    private final long f5246c;

    /* renamed from: d, reason: collision with root package name */
    private final y f5247d;

    /* renamed from: e, reason: collision with root package name */
    private final n0 f5248e;

    public d(InputStream inputStream, long j10, y yVar, n0 n0Var) {
        k.f(inputStream, "inputStream");
        k.f(yVar, "mediaType");
        this.f5245b = inputStream;
        this.f5246c = j10;
        this.f5247d = yVar;
        this.f5248e = n0Var;
    }

    private final void g(kb.g gVar) {
        d0 d0Var = null;
        try {
            d0Var = q.k(this.f5245b);
            gVar.S0(d0Var);
        } finally {
            k.c(d0Var);
            wa.c.j(d0Var);
        }
    }

    @Override // va.c0
    public long a() {
        try {
            return this.f5245b.available();
        } catch (IOException unused) {
            return 0L;
        }
    }

    @Override // va.c0
    public y b() {
        return this.f5247d;
    }

    @Override // va.c0
    public void f(kb.g gVar) {
        k.f(gVar, "sink");
        if (this.f5248e == null) {
            g(gVar);
            return;
        }
        kb.g c10 = q.c(q.g(new e(gVar.R0(), this.f5248e, a())));
        g(c10);
        c10.flush();
    }
}
