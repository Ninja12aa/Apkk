package M;

import B.C0023k;
import D.W;
import X2.AbstractC0329u;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements H.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ n f2420S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ m f2421T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ int f2422U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C0023k f2423V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ C0023k f2424W;

    public /* synthetic */ l(n nVar, m mVar, int i5, C0023k c0023k, C0023k c0023k2) {
        this.f2420S = nVar;
        this.f2421T = mVar;
        this.f2422U = i5;
        this.f2423V = c0023k;
        this.f2424W = c0023k2;
    }

    @Override // H.a, t2.InterfaceC1746f
    public final ListenableFuture apply(Object obj) {
        m mVar = this.f2421T;
        Surface surface = (Surface) obj;
        n nVar = this.f2420S;
        nVar.getClass();
        surface.getClass();
        try {
            mVar.d();
            o oVar = new o(surface, this.f2422U, nVar.f2435g.f1131a, this.f2423V, this.f2424W);
            oVar.f2452b0.addListener(new j(mVar, 1), AbstractC0329u.a());
            v0.e.g(mVar.f2428r == null, "Consumer can only be linked once.");
            mVar.f2428r = oVar;
            return H.l.e(oVar);
        } catch (W e6) {
            return new H.n(1, e6);
        }
    }
}
