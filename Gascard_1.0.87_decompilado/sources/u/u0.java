package u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class u0 implements a0.k {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13397H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ x0 f13398L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ L.a f13399M;

    public /* synthetic */ u0(x0 x0Var, L.a aVar, int i6) {
        this.f13397H = i6;
        this.f13398L = x0Var;
        this.f13399M = aVar;
    }

    @Override // a0.k
    public final Object d(final a0.i iVar) {
        switch (this.f13397H) {
            case 0:
                final x0 x0Var = this.f13398L;
                J.i iVar2 = x0Var.f13407b;
                final int i6 = 0;
                final L.a aVar = this.f13399M;
                iVar2.execute(new Runnable() { // from class: u.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                x0Var.b(iVar, aVar);
                                return;
                            default:
                                x0Var.b(iVar, aVar);
                                return;
                        }
                    }
                });
                return "setZoomRatio";
            default:
                final x0 x0Var2 = this.f13398L;
                J.i iVar3 = x0Var2.f13407b;
                final int i7 = 1;
                final L.a aVar2 = this.f13399M;
                iVar3.execute(new Runnable() { // from class: u.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                x0Var2.b(iVar, aVar2);
                                return;
                            default:
                                x0Var2.b(iVar, aVar2);
                                return;
                        }
                    }
                });
                return "setLinearZoom";
        }
    }
}
