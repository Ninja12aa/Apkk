package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;

/* loaded from: classes.dex */
class j {

    /* renamed from: a, reason: collision with root package name */
    private final CheckedTextView f1858a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f1859b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1860c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1861d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1862e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1863f;

    j(CheckedTextView checkedTextView) {
        this.f1858a = checkedTextView;
    }

    void a() {
        Drawable a10 = androidx.core.widget.b.a(this.f1858a);
        if (a10 != null) {
            if (this.f1861d || this.f1862e) {
                Drawable mutate = androidx.core.graphics.drawable.a.r(a10).mutate();
                if (this.f1861d) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f1859b);
                }
                if (this.f1862e) {
                    androidx.core.graphics.drawable.a.p(mutate, this.f1860c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.f1858a.getDrawableState());
                }
                this.f1858a.setCheckMarkDrawable(mutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1859b;
    }

    PorterDuff.Mode c() {
        return this.f1860c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0064 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:3:0x001f, B:5:0x0027, B:8:0x002f, B:9:0x005c, B:11:0x0064, B:12:0x006f, B:14:0x0077, B:21:0x003f, B:23:0x0047, B:25:0x004f), top: B:2:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:3:0x001f, B:5:0x0027, B:8:0x002f, B:9:0x005c, B:11:0x0064, B:12:0x006f, B:14:0x0077, B:21:0x003f, B:23:0x0047, B:25:0x004f), top: B:2:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void d(AttributeSet attributeSet, int i10) {
        int n10;
        int n11;
        k1 v10 = k1.v(this.f1858a.getContext(), attributeSet, f.j.R0, i10, 0);
        CheckedTextView checkedTextView = this.f1858a;
        androidx.core.view.k0.q0(checkedTextView, checkedTextView.getContext(), f.j.R0, attributeSet, v10.r(), i10, 0);
        try {
            if (v10.s(f.j.T0) && (n11 = v10.n(f.j.T0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f1858a;
                    checkedTextView2.setCheckMarkDrawable(g.a.b(checkedTextView2.getContext(), n11));
                } catch (Resources.NotFoundException unused) {
                }
                if (v10.s(f.j.U0)) {
                    androidx.core.widget.b.b(this.f1858a, v10.c(f.j.U0));
                }
                if (v10.s(f.j.V0)) {
                    androidx.core.widget.b.c(this.f1858a, r0.e(v10.k(f.j.V0, -1), null));
                }
            }
            if (v10.s(f.j.S0) && (n10 = v10.n(f.j.S0, 0)) != 0) {
                CheckedTextView checkedTextView3 = this.f1858a;
                checkedTextView3.setCheckMarkDrawable(g.a.b(checkedTextView3.getContext(), n10));
            }
            if (v10.s(f.j.U0)) {
            }
            if (v10.s(f.j.V0)) {
            }
        } finally {
            v10.w();
        }
    }

    void e() {
        if (this.f1863f) {
            this.f1863f = false;
        } else {
            this.f1863f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1859b = colorStateList;
        this.f1861d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1860c = mode;
        this.f1862e = true;
        a();
    }
}
