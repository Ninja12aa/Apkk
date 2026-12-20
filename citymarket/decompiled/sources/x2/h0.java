package x2;

import java.util.List;

/* loaded from: classes.dex */
public class h0 extends b {

    /* renamed from: h, reason: collision with root package name */
    private final String f35936h;

    /* renamed from: i, reason: collision with root package name */
    private final String f35937i;

    protected h0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35936h = aVar.k("@executeControl");
        this.f35937i = aVar.k("@executeMethod");
    }

    public static boolean L(e3.a aVar) {
        return aVar.a("@executeControl") != null;
    }

    public boolean M(String str, String str2) {
        return str.equalsIgnoreCase(this.f35936h) && str2.equalsIgnoreCase(this.f35937i);
    }

    @Override // x2.b
    public boolean d() {
        com.genexus.android.core.controls.b1 i10;
        s4.n nVar;
        if (!u3.g0.f34473r.i(this.f35936h) || !u3.g0.f34473r.i(this.f35937i) || (i10 = i(this.f35936h)) == null) {
            return true;
        }
        List w10 = w();
        if (this.f35937i.equalsIgnoreCase("SetBackgroundImage") && (nVar = (s4.n) n5.d.a(s4.n.class, getContext().i())) != null) {
            nVar.h0().g(this.f35936h, this.f35937i, w10);
        }
        com.genexus.android.layout.c.d(y3.a0.d(this), i10, this.f35937i, w10);
        return true;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
