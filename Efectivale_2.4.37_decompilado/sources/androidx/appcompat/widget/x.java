package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class x extends s {

    /* renamed from: d, reason: collision with root package name */
    private final SeekBar f1638d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f1639e;

    /* renamed from: f, reason: collision with root package name */
    private ColorStateList f1640f;

    /* renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1641g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1642h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f1643i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(SeekBar seekBar) {
        super(seekBar);
        this.f1640f = null;
        this.f1641g = null;
        this.f1642h = false;
        this.f1643i = false;
        this.f1638d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1639e;
        if (drawable != null) {
            if (this.f1642h || this.f1643i) {
                Drawable r6 = androidx.core.graphics.drawable.a.r(drawable.mutate());
                this.f1639e = r6;
                if (this.f1642h) {
                    androidx.core.graphics.drawable.a.o(r6, this.f1640f);
                }
                if (this.f1643i) {
                    androidx.core.graphics.drawable.a.p(this.f1639e, this.f1641g);
                }
                if (this.f1639e.isStateful()) {
                    this.f1639e.setState(this.f1638d.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.widget.s
    public void c(AttributeSet attributeSet, int i6) {
        super.c(attributeSet, i6);
        Context context = this.f1638d.getContext();
        int[] iArr = c.j.T;
        p0 v6 = p0.v(context, attributeSet, iArr, i6, 0);
        SeekBar seekBar = this.f1638d;
        ViewCompat.n0(seekBar, seekBar.getContext(), iArr, attributeSet, v6.r(), i6, 0);
        Drawable h6 = v6.h(c.j.U);
        if (h6 != null) {
            this.f1638d.setThumb(h6);
        }
        j(v6.g(c.j.V));
        int i7 = c.j.X;
        if (v6.s(i7)) {
            this.f1641g = c0.d(v6.k(i7, -1), this.f1641g);
            this.f1643i = true;
        }
        int i8 = c.j.W;
        if (v6.s(i8)) {
            this.f1640f = v6.c(i8);
            this.f1642h = true;
        }
        v6.w();
        f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Canvas canvas) {
        int i6;
        if (this.f1639e != null) {
            int max = this.f1638d.getMax();
            int i7 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f1639e.getIntrinsicWidth();
                int intrinsicHeight = this.f1639e.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i6 = intrinsicWidth / 2;
                } else {
                    i6 = 1;
                }
                if (intrinsicHeight >= 0) {
                    i7 = intrinsicHeight / 2;
                }
                this.f1639e.setBounds(-i6, -i7, i6, i7);
                float width = ((this.f1638d.getWidth() - this.f1638d.getPaddingLeft()) - this.f1638d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f1638d.getPaddingLeft(), this.f1638d.getHeight() / 2);
                for (int i8 = 0; i8 <= max; i8++) {
                    this.f1639e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        Drawable drawable = this.f1639e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1638d.getDrawableState())) {
            this.f1638d.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        Drawable drawable = this.f1639e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1639e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1639e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1638d);
            androidx.core.graphics.drawable.a.m(drawable, ViewCompat.B(this.f1638d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1638d.getDrawableState());
            }
            f();
        }
        this.f1638d.invalidate();
    }
}
