package l7;

import a1.C0355g;
import l0.AbstractActivityC0918A;
import q.f1;

/* loaded from: classes.dex */
public class c implements V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public b f14209a;

    /* renamed from: b, reason: collision with root package name */
    public Z6.f f14210b;

    /* renamed from: c, reason: collision with root package name */
    public W6.b f14211c;

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        this.f14211c = bVar;
        f1 f1Var = (f1) bVar;
        f1Var.a(this.f14209a);
        this.f14209a.f14205b = (AbstractActivityC0918A) f1Var.f15288a;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        Z6.f fVar = aVar.f7108c;
        C0355g c0355g = new C0355g(26);
        this.f14210b = fVar;
        b bVar = new b(aVar.f7106a, c0355g);
        this.f14209a = bVar;
        b.h(fVar, bVar);
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        ((f1) this.f14211c).i(this.f14209a);
        this.f14209a.f14205b = null;
        this.f14211c = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        ((f1) this.f14211c).i(this.f14209a);
        this.f14209a.f14205b = null;
        this.f14211c = null;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f14209a = null;
        Z6.f fVar = this.f14210b;
        if (fVar != null) {
            b.h(fVar, null);
            this.f14210b = null;
        }
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        this.f14211c = bVar;
        f1 f1Var = (f1) bVar;
        f1Var.a(this.f14209a);
        this.f14209a.f14205b = (AbstractActivityC0918A) f1Var.f15288a;
    }
}
