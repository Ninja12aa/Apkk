package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final View f1426a;

    /* renamed from: d, reason: collision with root package name */
    private n0 f1429d;

    /* renamed from: e, reason: collision with root package name */
    private n0 f1430e;

    /* renamed from: f, reason: collision with root package name */
    private n0 f1431f;

    /* renamed from: c, reason: collision with root package name */
    private int f1428c = -1;

    /* renamed from: b, reason: collision with root package name */
    private final j f1427b = j.b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(View view) {
        this.f1426a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1431f == null) {
            this.f1431f = new n0();
        }
        n0 n0Var = this.f1431f;
        n0Var.a();
        ColorStateList s6 = ViewCompat.s(this.f1426a);
        if (s6 != null) {
            n0Var.f1583d = true;
            n0Var.f1580a = s6;
        }
        PorterDuff.Mode t6 = ViewCompat.t(this.f1426a);
        if (t6 != null) {
            n0Var.f1582c = true;
            n0Var.f1581b = t6;
        }
        if (!n0Var.f1583d && !n0Var.f1582c) {
            return false;
        }
        j.i(drawable, n0Var, this.f1426a.getDrawableState());
        return true;
    }

    private boolean k() {
        if (this.f1429d != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        Drawable background = this.f1426a.getBackground();
        if (background != null) {
            if (!k() || !a(background)) {
                n0 n0Var = this.f1430e;
                if (n0Var != null) {
                    j.i(background, n0Var, this.f1426a.getDrawableState());
                    return;
                }
                n0 n0Var2 = this.f1429d;
                if (n0Var2 != null) {
                    j.i(background, n0Var2, this.f1426a.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList c() {
        n0 n0Var = this.f1430e;
        if (n0Var != null) {
            return n0Var.f1580a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        n0 n0Var = this.f1430e;
        if (n0Var != null) {
            return n0Var.f1581b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(AttributeSet attributeSet, int i6) {
        Context context = this.f1426a.getContext();
        int[] iArr = c.j.f5669v3;
        p0 v6 = p0.v(context, attributeSet, iArr, i6, 0);
        View view = this.f1426a;
        ViewCompat.n0(view, view.getContext(), iArr, attributeSet, v6.r(), i6, 0);
        try {
            int i7 = c.j.f5674w3;
            if (v6.s(i7)) {
                this.f1428c = v6.n(i7, -1);
                ColorStateList f6 = this.f1427b.f(this.f1426a.getContext(), this.f1428c);
                if (f6 != null) {
                    h(f6);
                }
            }
            int i8 = c.j.f5679x3;
            if (v6.s(i8)) {
                ViewCompat.u0(this.f1426a, v6.c(i8));
            }
            int i9 = c.j.f5684y3;
            if (v6.s(i9)) {
                ViewCompat.v0(this.f1426a, c0.d(v6.k(i9, -1), null));
            }
            v6.w();
        } catch (Throwable th) {
            v6.w();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Drawable drawable) {
        this.f1428c = -1;
        h(null);
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(int i6) {
        ColorStateList colorStateList;
        this.f1428c = i6;
        j jVar = this.f1427b;
        if (jVar != null) {
            colorStateList = jVar.f(this.f1426a.getContext(), i6);
        } else {
            colorStateList = null;
        }
        h(colorStateList);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1429d == null) {
                this.f1429d = new n0();
            }
            n0 n0Var = this.f1429d;
            n0Var.f1580a = colorStateList;
            n0Var.f1583d = true;
        } else {
            this.f1429d = null;
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(ColorStateList colorStateList) {
        if (this.f1430e == null) {
            this.f1430e = new n0();
        }
        n0 n0Var = this.f1430e;
        n0Var.f1580a = colorStateList;
        n0Var.f1583d = true;
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(PorterDuff.Mode mode) {
        if (this.f1430e == null) {
            this.f1430e = new n0();
        }
        n0 n0Var = this.f1430e;
        n0Var.f1581b = mode;
        n0Var.f1582c = true;
        b();
    }
}
