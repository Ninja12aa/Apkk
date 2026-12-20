package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* loaded from: classes.dex */
class k {

    /* renamed from: a, reason: collision with root package name */
    private final CompoundButton f1865a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f1866b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1867c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1868d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1869e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1870f;

    k(CompoundButton compoundButton) {
        this.f1865a = compoundButton;
    }

    void a() {
        Drawable a10 = androidx.core.widget.c.a(this.f1865a);
        if (a10 != null) {
            if (this.f1868d || this.f1869e) {
                Drawable mutate = androidx.core.graphics.drawable.a.r(a10).mutate();
                if (this.f1868d) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f1866b);
                }
                if (this.f1869e) {
                    androidx.core.graphics.drawable.a.p(mutate, this.f1867c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.f1865a.getDrawableState());
                }
                this.f1865a.setButtonDrawable(mutate);
            }
        }
    }

    int b(int i10) {
        return i10;
    }

    ColorStateList c() {
        return this.f1866b;
    }

    PorterDuff.Mode d() {
        return this.f1867c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0064 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:3:0x001f, B:5:0x0027, B:8:0x002f, B:9:0x005c, B:11:0x0064, B:12:0x006f, B:14:0x0077, B:21:0x003f, B:23:0x0047, B:25:0x004f), top: B:2:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:3:0x001f, B:5:0x0027, B:8:0x002f, B:9:0x005c, B:11:0x0064, B:12:0x006f, B:14:0x0077, B:21:0x003f, B:23:0x0047, B:25:0x004f), top: B:2:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void e(AttributeSet attributeSet, int i10) {
        int n10;
        int n11;
        k1 v10 = k1.v(this.f1865a.getContext(), attributeSet, f.j.W0, i10, 0);
        CompoundButton compoundButton = this.f1865a;
        androidx.core.view.k0.q0(compoundButton, compoundButton.getContext(), f.j.W0, attributeSet, v10.r(), i10, 0);
        try {
            if (v10.s(f.j.Y0) && (n11 = v10.n(f.j.Y0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1865a;
                    compoundButton2.setButtonDrawable(g.a.b(compoundButton2.getContext(), n11));
                } catch (Resources.NotFoundException unused) {
                }
                if (v10.s(f.j.Z0)) {
                    androidx.core.widget.c.c(this.f1865a, v10.c(f.j.Z0));
                }
                if (v10.s(f.j.f27600a1)) {
                    androidx.core.widget.c.d(this.f1865a, r0.e(v10.k(f.j.f27600a1, -1), null));
                }
            }
            if (v10.s(f.j.X0) && (n10 = v10.n(f.j.X0, 0)) != 0) {
                CompoundButton compoundButton3 = this.f1865a;
                compoundButton3.setButtonDrawable(g.a.b(compoundButton3.getContext(), n10));
            }
            if (v10.s(f.j.Z0)) {
            }
            if (v10.s(f.j.f27600a1)) {
            }
        } finally {
            v10.w();
        }
    }

    void f() {
        if (this.f1870f) {
            this.f1870f = false;
        } else {
            this.f1870f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f1866b = colorStateList;
        this.f1868d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f1867c = mode;
        this.f1869e = true;
        a();
    }
}
