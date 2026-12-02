package b3;

import O2.RunnableC0225h0;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements n, f, e, c {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f6236H;

    /* renamed from: L, reason: collision with root package name */
    public final Executor f6237L;

    /* renamed from: M, reason: collision with root package name */
    public final InterfaceC0734a f6238M;

    /* renamed from: Q, reason: collision with root package name */
    public final o f6239Q;

    public /* synthetic */ l(Executor executor, InterfaceC0734a interfaceC0734a, o oVar, int i6) {
        this.f6236H = i6;
        this.f6237L = executor;
        this.f6238M = interfaceC0734a;
        this.f6239Q = oVar;
    }

    @Override // b3.c
    public void B() {
        this.f6239Q.q();
    }

    @Override // b3.e
    public void P(Exception exc) {
        this.f6239Q.o(exc);
    }

    @Override // b3.n
    public final void a(i iVar) {
        switch (this.f6236H) {
            case 0:
                this.f6237L.execute(new RunnableC0225h0(this, iVar, 2, false));
                return;
            default:
                this.f6237L.execute(new K.h(this, iVar, 3, false));
                return;
        }
    }

    @Override // b3.f
    public void c(Object obj) {
        this.f6239Q.p(obj);
    }
}
