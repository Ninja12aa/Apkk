package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final ImageView f1588a;

    /* renamed from: b, reason: collision with root package name */
    private n0 f1589b;

    /* renamed from: c, reason: collision with root package name */
    private n0 f1590c;

    /* renamed from: d, reason: collision with root package name */
    private n0 f1591d;

    /* renamed from: e, reason: collision with root package name */
    private int f1592e = 0;

    public p(ImageView imageView) {
        this.f1588a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1591d == null) {
            this.f1591d = new n0();
        }
        n0 n0Var = this.f1591d;
        n0Var.a();
        ColorStateList a7 = androidx.core.widget.e.a(this.f1588a);
        if (a7 != null) {
            n0Var.f1583d = true;
            n0Var.f1580a = a7;
        }
        PorterDuff.Mode b7 = androidx.core.widget.e.b(this.f1588a);
        if (b7 != null) {
            n0Var.f1582c = true;
            n0Var.f1581b = b7;
        }
        if (!n0Var.f1583d && !n0Var.f1582c) {
            return false;
        }
        j.i(drawable, n0Var, this.f1588a.getDrawableState());
        return true;
    }

    private boolean l() {
        if (this.f1589b != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f1588a.getDrawable() != null) {
            this.f1588a.getDrawable().setLevel(this.f1592e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        Drawable drawable = this.f1588a.getDrawable();
        if (drawable != null) {
            c0.b(drawable);
        }
        if (drawable != null) {
            if (!l() || !a(drawable)) {
                n0 n0Var = this.f1590c;
                if (n0Var != null) {
                    j.i(drawable, n0Var, this.f1588a.getDrawableState());
                    return;
                }
                n0 n0Var2 = this.f1589b;
                if (n0Var2 != null) {
                    j.i(drawable, n0Var2, this.f1588a.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList d() {
        n0 n0Var = this.f1590c;
        if (n0Var != null) {
            return n0Var.f1580a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode e() {
        n0 n0Var = this.f1590c;
        if (n0Var != null) {
            return n0Var.f1581b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        if (this.f1588a.getBackground() instanceof RippleDrawable) {
            return false;
        }
        return true;
    }

    public void g(AttributeSet attributeSet, int i6) {
        int n6;
        Context context = this.f1588a.getContext();
        int[] iArr = c.j.P;
        p0 v6 = p0.v(context, attributeSet, iArr, i6, 0);
        ImageView imageView = this.f1588a;
        ViewCompat.n0(imageView, imageView.getContext(), iArr, attributeSet, v6.r(), i6, 0);
        try {
            Drawable drawable = this.f1588a.getDrawable();
            if (drawable == null && (n6 = v6.n(c.j.Q, -1)) != -1 && (drawable = d.a.b(this.f1588a.getContext(), n6)) != null) {
                this.f1588a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                c0.b(drawable);
            }
            int i7 = c.j.R;
            if (v6.s(i7)) {
                androidx.core.widget.e.c(this.f1588a, v6.c(i7));
            }
            int i8 = c.j.S;
            if (v6.s(i8)) {
                androidx.core.widget.e.d(this.f1588a, c0.d(v6.k(i8, -1), null));
            }
            v6.w();
        } catch (Throwable th) {
            v6.w();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Drawable drawable) {
        this.f1592e = drawable.getLevel();
    }

    public void i(int i6) {
        if (i6 != 0) {
            Drawable b7 = d.a.b(this.f1588a.getContext(), i6);
            if (b7 != null) {
                c0.b(b7);
            }
            this.f1588a.setImageDrawable(b7);
        } else {
            this.f1588a.setImageDrawable(null);
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(ColorStateList colorStateList) {
        if (this.f1590c == null) {
            this.f1590c = new n0();
        }
        n0 n0Var = this.f1590c;
        n0Var.f1580a = colorStateList;
        n0Var.f1583d = true;
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(PorterDuff.Mode mode) {
        if (this.f1590c == null) {
            this.f1590c = new n0();
        }
        n0 n0Var = this.f1590c;
        n0Var.f1581b = mode;
        n0Var.f1582c = true;
        c();
    }
}
