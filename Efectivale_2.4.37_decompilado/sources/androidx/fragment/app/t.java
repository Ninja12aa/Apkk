package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    private final v f3705a;

    private t(v vVar) {
        this.f3705a = vVar;
    }

    public static t b(v vVar) {
        return new t((v) androidx.core.util.f.g(vVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        v vVar = this.f3705a;
        vVar.f3711h.n(vVar, vVar, fragment);
    }

    public void c() {
        this.f3705a.f3711h.z();
    }

    public boolean d(MenuItem menuItem) {
        return this.f3705a.f3711h.C(menuItem);
    }

    public void e() {
        this.f3705a.f3711h.D();
    }

    public void f() {
        this.f3705a.f3711h.F();
    }

    public void g() {
        this.f3705a.f3711h.O();
    }

    public void h() {
        this.f3705a.f3711h.S();
    }

    public void i() {
        this.f3705a.f3711h.T();
    }

    public void j() {
        this.f3705a.f3711h.V();
    }

    public boolean k() {
        return this.f3705a.f3711h.c0(true);
    }

    public FragmentManager l() {
        return this.f3705a.f3711h;
    }

    public void m() {
        this.f3705a.f3711h.W0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3705a.f3711h.y0().onCreateView(view, str, context, attributeSet);
    }
}
