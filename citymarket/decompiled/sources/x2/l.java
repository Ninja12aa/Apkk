package x2;

import android.app.Activity;

/* loaded from: classes.dex */
public abstract class l extends b implements u0 {

    /* renamed from: h, reason: collision with root package name */
    private c3.g f35966h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        aa.k.f(h1Var, "context");
        aa.k.f(aVar, "definition");
        aa.k.f(gVar, "parameters");
    }

    protected final void L(c3.g gVar) {
        this.f35966h = gVar;
    }

    @Override // x2.u0
    public c3.g a() {
        return this.f35966h;
    }

    @Override // x2.b, x2.u0
    public Activity b() {
        return super.b();
    }

    @Override // x2.b
    public int q() {
        String b10;
        c3.g gVar = this.f35966h;
        if (gVar instanceof c3.h) {
            aa.k.d(gVar, "null cannot be cast to non-null type com.genexus.android.core.base.application.RemoteOutputResult");
            c3.h hVar = (c3.h) gVar;
            if ((this instanceof r) && (b10 = hVar.b()) != null && b10.length() != 0) {
                return hVar.h();
            }
        }
        return super.q();
    }

    @Override // x2.b
    public String r() {
        c3.g gVar = this.f35966h;
        String b10 = gVar != null ? gVar.b() : null;
        return b10 == null ? "" : b10;
    }
}
