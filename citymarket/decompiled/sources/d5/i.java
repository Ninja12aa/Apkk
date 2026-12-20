package d5;

import e3.h0;
import x2.h1;

/* loaded from: classes.dex */
public class i extends e {

    /* renamed from: i, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.e f26181i;

    public i(h1 h1Var, com.genexus.android.core.controls.grids.e eVar, r3.b bVar) {
        super(h1Var);
        this.f26181i = eVar;
        n(bVar);
    }

    public void D(h1 h1Var) {
        o(h1Var);
    }

    @Override // d5.c
    public boolean a(e3.a aVar, b bVar) {
        return this.f26181i.I(aVar, g(), bVar);
    }

    @Override // d5.e
    protected h0 f() {
        return this.f26181i.t().p1().o();
    }
}
