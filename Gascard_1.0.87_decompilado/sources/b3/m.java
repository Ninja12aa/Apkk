package b3;

import B0.RunnableC0053p;
import O2.RunnableC0225h0;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements n, f, e, c {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f6240H;

    /* renamed from: L, reason: collision with root package name */
    public final Executor f6241L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f6242M;

    /* renamed from: Q, reason: collision with root package name */
    public final Object f6243Q;

    public m(Executor executor, c cVar) {
        this.f6240H = 0;
        this.f6242M = new Object();
        this.f6241L = executor;
        this.f6243Q = cVar;
    }

    @Override // b3.c
    public void B() {
        ((o) this.f6243Q).q();
    }

    @Override // b3.e
    public void P(Exception exc) {
        ((o) this.f6243Q).o(exc);
    }

    @Override // b3.n
    public final void a(i iVar) {
        switch (this.f6240H) {
            case 0:
                if (((o) iVar).f6247d) {
                    synchronized (this.f6242M) {
                    }
                    this.f6241L.execute(new RunnableC0053p(13, this));
                    return;
                }
                return;
            case 1:
                synchronized (this.f6242M) {
                }
                this.f6241L.execute(new RunnableC0225h0(this, iVar, 3, false));
                return;
            case 2:
                if (!iVar.g() && !((o) iVar).f6247d) {
                    synchronized (this.f6242M) {
                    }
                    this.f6241L.execute(new K.h(this, iVar, 4, false));
                    return;
                }
                return;
            case 3:
                if (iVar.g()) {
                    synchronized (this.f6242M) {
                    }
                    this.f6241L.execute(new RunnableC0225h0(this, iVar, 4, false));
                    return;
                }
                return;
            default:
                this.f6241L.execute(new K.h(this, iVar, 5, false));
                return;
        }
    }

    @Override // b3.f
    public void c(Object obj) {
        ((o) this.f6243Q).p(obj);
    }

    public m(Executor executor, d dVar) {
        this.f6240H = 1;
        this.f6242M = new Object();
        this.f6241L = executor;
        this.f6243Q = dVar;
    }

    public m(Executor executor, e eVar) {
        this.f6240H = 2;
        this.f6242M = new Object();
        this.f6241L = executor;
        this.f6243Q = eVar;
    }

    public m(Executor executor, f fVar) {
        this.f6240H = 3;
        this.f6242M = new Object();
        this.f6241L = executor;
        this.f6243Q = fVar;
    }

    public m(Executor executor, h hVar, o oVar) {
        this.f6240H = 4;
        this.f6241L = executor;
        this.f6242M = hVar;
        this.f6243Q = oVar;
    }
}
