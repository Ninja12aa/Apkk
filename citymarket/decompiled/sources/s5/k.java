package s5;

import android.app.Activity;
import android.location.Location;
import com.google.firebase.analytics.FirebaseAnalytics;
import g3.q;
import i4.e0;
import u3.g0;

/* loaded from: classes.dex */
public final class k implements l {

    /* renamed from: a, reason: collision with root package name */
    private final int f33861a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f33862b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f33863c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f33864d;

    /* renamed from: e, reason: collision with root package name */
    private final h4.d f33865e;

    /* renamed from: f, reason: collision with root package name */
    private final int f33866f;

    /* renamed from: g, reason: collision with root package name */
    private final o f33867g;

    /* renamed from: h, reason: collision with root package name */
    private final a f33868h;

    /* renamed from: i, reason: collision with root package name */
    private x2.m f33869i;

    /* renamed from: j, reason: collision with root package name */
    private c5.a f33870j;

    public k(int i10, int i11, boolean z10, boolean z11, boolean z12, h4.d dVar) {
        aa.k.f(dVar, "apiType");
        this.f33861a = i11;
        this.f33862b = z10;
        this.f33863c = z11;
        this.f33864d = z12;
        this.f33865e = dVar;
        int c10 = n.f33874a.c(i10);
        this.f33866f = c10;
        this.f33867g = new o();
        this.f33868h = new a(c10, i11, this);
    }

    private final void c(e0 e0Var, boolean z10) {
        r3.b c10 = e0Var.c(this.f33865e);
        x2.m mVar = this.f33869i;
        if (mVar != null) {
            mVar.Y(q.b.F(c10));
            x2.d.q(mVar.b(), z10, mVar, true);
        }
    }

    private final void d(e0 e0Var, boolean z10) {
        this.f33868h.d();
        g0.f34464i.D(false);
        g0.f34464i.h(this.f33868h);
        x2.m mVar = this.f33869i;
        Activity b10 = mVar != null ? mVar.b() : null;
        if (this.f33864d && b10 != null) {
            this.f33867g.a(b10);
        }
        if (this.f33869i != null) {
            c(e0Var, z10);
        } else if (this.f33870j != null) {
            e(e0Var);
        }
    }

    private final void e(e0 e0Var) {
        com.genexus.xml.c f10 = this.f33865e == h4.d.MAPS ? c.f33837a.f() : c.f33837a.b();
        f10.fromJSonString(String.valueOf(e0.f29265a.b(e0Var).e(this.f33865e)));
        c5.a aVar = this.f33870j;
        if (aVar != null) {
            aVar.c(f10);
        }
    }

    @Override // s5.l
    public void a() {
        d(new e0(), false);
    }

    @Override // s5.l
    public void b(Location location) {
        aa.k.f(location, FirebaseAnalytics.Param.LOCATION);
        d(e0.f29265a.b(location), false);
    }

    public final void f(x2.m mVar) {
        this.f33869i = mVar;
    }

    public final void g(c5.a aVar) {
        this.f33870j = aVar;
    }

    public final void h() {
        g0.f34464i.s(this.f33868h);
        x2.m mVar = this.f33869i;
        Activity b10 = mVar != null ? mVar.b() : null;
        if (this.f33864d && b10 != null) {
            this.f33867g.b(b10);
        }
        g0.f34464i.z(this.f33866f, this.f33861a, this.f33862b);
    }
}
