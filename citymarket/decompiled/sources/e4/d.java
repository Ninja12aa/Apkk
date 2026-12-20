package e4;

import android.app.Activity;
import com.genexus.android.core.controls.b1;
import g3.q;
import java.util.List;
import x2.h1;
import y3.a0;

/* loaded from: classes.dex */
abstract class d extends com.genexus.android.core.controls.l {

    /* renamed from: e, reason: collision with root package name */
    private final s4.j f27284e;

    /* renamed from: f, reason: collision with root package name */
    private final k3.d f27285f;

    /* renamed from: g, reason: collision with root package name */
    private a0 f27286g;

    protected d(s4.j jVar, k3.d dVar) {
        this.f27284e = jVar;
        this.f27285f = dVar;
        setCaption(dVar.c());
        setThemeClass(dVar.g());
    }

    protected Activity a() {
        return b().e();
    }

    protected h1 b() {
        a0 a0Var = this.f27286g;
        return a0Var != null ? a0Var.c() : this.f27284e.p();
    }

    public abstract b1 c(String str);

    protected abstract void e();

    public void f() {
        e();
        this.f27286g = null;
    }

    protected void g(e3.a aVar) {
        if (aVar != null) {
            a0 a0Var = this.f27286g;
            if (a0Var == null || a0Var.b() == null) {
                this.f27284e.a(aVar, null);
            } else {
                this.f27284e.n().getParent().c(this.f27286g.c(), aVar, this.f27286g.b(), false);
            }
        }
    }

    @Override // com.genexus.android.core.controls.b1
    public String getName() {
        return this.f27285f.getName();
    }

    protected abstract void h();

    @Override // com.genexus.android.core.controls.l, d3.e
    public void setExecutionContext(a0 a0Var) {
        this.f27286g = a0Var;
    }

    @Override // com.genexus.android.core.controls.l, d3.d
    public q.b z(String str, List list) {
        if ("Show".equalsIgnoreCase(str)) {
            h();
            return null;
        }
        if (!"Hide".equalsIgnoreCase(str)) {
            return null;
        }
        e();
        return null;
    }
}
