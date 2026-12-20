package ya;

import java.io.IOException;
import kb.b0;
import kb.f;
import kb.k;
import z9.l;

/* loaded from: classes3.dex */
public class e extends k {

    /* renamed from: b, reason: collision with root package name */
    private boolean f36637b;

    /* renamed from: c, reason: collision with root package name */
    private final l f36638c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b0 b0Var, l lVar) {
        super(b0Var);
        aa.k.f(b0Var, "delegate");
        aa.k.f(lVar, "onException");
        this.f36638c = lVar;
    }

    @Override // kb.k, kb.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f36637b) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.f36637b = true;
            this.f36638c.j(e10);
        }
    }

    @Override // kb.k, kb.b0, java.io.Flushable
    public void flush() {
        if (this.f36637b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.f36637b = true;
            this.f36638c.j(e10);
        }
    }

    @Override // kb.k, kb.b0
    public void s0(f fVar, long j10) {
        aa.k.f(fVar, "source");
        if (this.f36637b) {
            fVar.skip(j10);
            return;
        }
        try {
            super.s0(fVar, j10);
        } catch (IOException e10) {
            this.f36637b = true;
            this.f36638c.j(e10);
        }
    }
}
