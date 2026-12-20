package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* loaded from: classes.dex */
class z extends v {

    /* renamed from: d, reason: collision with root package name */
    private final SeekBar f2032d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f2033e;

    /* renamed from: f, reason: collision with root package name */
    private ColorStateList f2034f;

    /* renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f2035g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2036h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2037i;

    z(SeekBar seekBar) {
        super(seekBar);
        this.f2034f = null;
        this.f2035g = null;
        this.f2036h = false;
        this.f2037i = false;
        this.f2032d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f2033e;
        if (drawable != null) {
            if (this.f2036h || this.f2037i) {
                Drawable r10 = androidx.core.graphics.drawable.a.r(drawable.mutate());
                this.f2033e = r10;
                if (this.f2036h) {
                    androidx.core.graphics.drawable.a.o(r10, this.f2034f);
                }
                if (this.f2037i) {
                    androidx.core.graphics.drawable.a.p(this.f2033e, this.f2035g);
                }
                if (this.f2033e.isStateful()) {
                    this.f2033e.setState(this.f2032d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.v
    void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        k1 v10 = k1.v(this.f2032d.getContext(), attributeSet, f.j.V, i10, 0);
        SeekBar seekBar = this.f2032d;
        androidx.core.view.k0.q0(seekBar, seekBar.getContext(), f.j.V, attributeSet, v10.r(), i10, 0);
        Drawable h10 = v10.h(f.j.W);
        if (h10 != null) {
            this.f2032d.setThumb(h10);
        }
        j(v10.g(f.j.X));
        if (v10.s(f.j.Z)) {
            this.f2035g = r0.e(v10.k(f.j.Z, -1), this.f2035g);
            this.f2037i = true;
        }
        if (v10.s(f.j.Y)) {
            this.f2034f = v10.c(f.j.Y);
            this.f2036h = true;
        }
        v10.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f2033e != null) {
            int max = this.f2032d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2033e.getIntrinsicWidth();
                int intrinsicHeight = this.f2033e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2033e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f2032d.getWidth() - this.f2032d.getPaddingLeft()) - this.f2032d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f2032d.getPaddingLeft(), this.f2032d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f2033e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    void h() {
        Drawable drawable = this.f2033e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f2032d.getDrawableState())) {
            this.f2032d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f2033e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f2033e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2033e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f2032d);
            androidx.core.graphics.drawable.a.m(drawable, androidx.core.view.k0.E(this.f2032d));
            if (drawable.isStateful()) {
                drawable.setState(this.f2032d.getDrawableState());
            }
            f();
        }
        this.f2032d.invalidate();
    }
}
