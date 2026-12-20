package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    private final View f1795a;

    /* renamed from: d, reason: collision with root package name */
    private i1 f1798d;

    /* renamed from: e, reason: collision with root package name */
    private i1 f1799e;

    /* renamed from: f, reason: collision with root package name */
    private i1 f1800f;

    /* renamed from: c, reason: collision with root package name */
    private int f1797c = -1;

    /* renamed from: b, reason: collision with root package name */
    private final l f1796b = l.b();

    f(View view) {
        this.f1795a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1800f == null) {
            this.f1800f = new i1();
        }
        i1 i1Var = this.f1800f;
        i1Var.a();
        ColorStateList u10 = androidx.core.view.k0.u(this.f1795a);
        if (u10 != null) {
            i1Var.f1857d = true;
            i1Var.f1854a = u10;
        }
        PorterDuff.Mode v10 = androidx.core.view.k0.v(this.f1795a);
        if (v10 != null) {
            i1Var.f1856c = true;
            i1Var.f1855b = v10;
        }
        if (!i1Var.f1857d && !i1Var.f1856c) {
            return false;
        }
        l.i(drawable, i1Var, this.f1795a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 > 21 ? this.f1798d != null : i10 == 21;
    }

    void b() {
        Drawable background = this.f1795a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            i1 i1Var = this.f1799e;
            if (i1Var != null) {
                l.i(background, i1Var, this.f1795a.getDrawableState());
                return;
            }
            i1 i1Var2 = this.f1798d;
            if (i1Var2 != null) {
                l.i(background, i1Var2, this.f1795a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        i1 i1Var = this.f1799e;
        if (i1Var != null) {
            return i1Var.f1854a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        i1 i1Var = this.f1799e;
        if (i1Var != null) {
            return i1Var.f1855b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i10) {
        k1 v10 = k1.v(this.f1795a.getContext(), attributeSet, f.j.W3, i10, 0);
        View view = this.f1795a;
        androidx.core.view.k0.q0(view, view.getContext(), f.j.W3, attributeSet, v10.r(), i10, 0);
        try {
            if (v10.s(f.j.X3)) {
                this.f1797c = v10.n(f.j.X3, -1);
                ColorStateList f10 = this.f1796b.f(this.f1795a.getContext(), this.f1797c);
                if (f10 != null) {
                    h(f10);
                }
            }
            if (v10.s(f.j.Y3)) {
                androidx.core.view.k0.x0(this.f1795a, v10.c(f.j.Y3));
            }
            if (v10.s(f.j.Z3)) {
                androidx.core.view.k0.y0(this.f1795a, r0.e(v10.k(f.j.Z3, -1), null));
            }
            v10.w();
        } catch (Throwable th) {
            v10.w();
            throw th;
        }
    }

    void f(Drawable drawable) {
        this.f1797c = -1;
        h(null);
        b();
    }

    void g(int i10) {
        this.f1797c = i10;
        l lVar = this.f1796b;
        h(lVar != null ? lVar.f(this.f1795a.getContext(), i10) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1798d == null) {
                this.f1798d = new i1();
            }
            i1 i1Var = this.f1798d;
            i1Var.f1854a = colorStateList;
            i1Var.f1857d = true;
        } else {
            this.f1798d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f1799e == null) {
            this.f1799e = new i1();
        }
        i1 i1Var = this.f1799e;
        i1Var.f1854a = colorStateList;
        i1Var.f1857d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f1799e == null) {
            this.f1799e = new i1();
        }
        i1 i1Var = this.f1799e;
        i1Var.f1855b = mode;
        i1Var.f1856c = true;
        b();
    }
}
