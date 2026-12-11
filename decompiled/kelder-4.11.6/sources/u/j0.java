package u;

/* loaded from: classes.dex */
public final /* synthetic */ class j0 implements androidx.concurrent.futures.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11996S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ boolean f11997T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f11998U;

    public /* synthetic */ j0(Object obj, boolean z2, int i5) {
        this.f11996S = i5;
        this.f11998U = obj;
        this.f11997T = z2;
    }

    @Override // androidx.concurrent.futures.l
    public final Object s(androidx.concurrent.futures.k kVar) {
        switch (this.f11996S) {
            case 0:
                l0 l0Var = (l0) this.f11998U;
                l0Var.getClass();
                l0Var.f12027b.execute(new io.flutter.plugins.firebase.analytics.g(2, l0Var, kVar, this.f11997T));
                return "enableExternalFlashAeMode";
            default:
                y0 y0Var = (y0) this.f11998U;
                y0Var.getClass();
                boolean z2 = this.f11997T;
                y0Var.f12160d.execute(new io.flutter.plugins.firebase.analytics.g(y0Var, kVar, z2));
                return "enableTorch: " + z2;
        }
    }
}
