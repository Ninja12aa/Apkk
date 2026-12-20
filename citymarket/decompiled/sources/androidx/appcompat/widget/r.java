package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private final ImageView f1917a;

    /* renamed from: b, reason: collision with root package name */
    private i1 f1918b;

    /* renamed from: c, reason: collision with root package name */
    private i1 f1919c;

    /* renamed from: d, reason: collision with root package name */
    private i1 f1920d;

    /* renamed from: e, reason: collision with root package name */
    private int f1921e = 0;

    public r(ImageView imageView) {
        this.f1917a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1920d == null) {
            this.f1920d = new i1();
        }
        i1 i1Var = this.f1920d;
        i1Var.a();
        ColorStateList a10 = androidx.core.widget.e.a(this.f1917a);
        if (a10 != null) {
            i1Var.f1857d = true;
            i1Var.f1854a = a10;
        }
        PorterDuff.Mode b10 = androidx.core.widget.e.b(this.f1917a);
        if (b10 != null) {
            i1Var.f1856c = true;
            i1Var.f1855b = b10;
        }
        if (!i1Var.f1857d && !i1Var.f1856c) {
            return false;
        }
        l.i(drawable, i1Var, this.f1917a.getDrawableState());
        return true;
    }

    private boolean l() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 > 21 ? this.f1918b != null : i10 == 21;
    }

    void b() {
        if (this.f1917a.getDrawable() != null) {
            this.f1917a.getDrawable().setLevel(this.f1921e);
        }
    }

    void c() {
        Drawable drawable = this.f1917a.getDrawable();
        if (drawable != null) {
            r0.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            i1 i1Var = this.f1919c;
            if (i1Var != null) {
                l.i(drawable, i1Var, this.f1917a.getDrawableState());
                return;
            }
            i1 i1Var2 = this.f1918b;
            if (i1Var2 != null) {
                l.i(drawable, i1Var2, this.f1917a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        i1 i1Var = this.f1919c;
        if (i1Var != null) {
            return i1Var.f1854a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        i1 i1Var = this.f1919c;
        if (i1Var != null) {
            return i1Var.f1855b;
        }
        return null;
    }

    boolean f() {
        return !(this.f1917a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int n10;
        k1 v10 = k1.v(this.f1917a.getContext(), attributeSet, f.j.R, i10, 0);
        ImageView imageView = this.f1917a;
        androidx.core.view.k0.q0(imageView, imageView.getContext(), f.j.R, attributeSet, v10.r(), i10, 0);
        try {
            Drawable drawable = this.f1917a.getDrawable();
            if (drawable == null && (n10 = v10.n(f.j.S, -1)) != -1 && (drawable = g.a.b(this.f1917a.getContext(), n10)) != null) {
                this.f1917a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                r0.b(drawable);
            }
            if (v10.s(f.j.T)) {
                androidx.core.widget.e.c(this.f1917a, v10.c(f.j.T));
            }
            if (v10.s(f.j.U)) {
                androidx.core.widget.e.d(this.f1917a, r0.e(v10.k(f.j.U, -1), null));
            }
            v10.w();
        } catch (Throwable th) {
            v10.w();
            throw th;
        }
    }

    void h(Drawable drawable) {
        this.f1921e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable b10 = g.a.b(this.f1917a.getContext(), i10);
            if (b10 != null) {
                r0.b(b10);
            }
            this.f1917a.setImageDrawable(b10);
        } else {
            this.f1917a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f1919c == null) {
            this.f1919c = new i1();
        }
        i1 i1Var = this.f1919c;
        i1Var.f1854a = colorStateList;
        i1Var.f1857d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f1919c == null) {
            this.f1919c = new i1();
        }
        i1 i1Var = this.f1919c;
        i1Var.f1855b = mode;
        i1Var.f1856c = true;
        c();
    }
}
