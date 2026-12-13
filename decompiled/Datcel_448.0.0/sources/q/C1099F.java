package q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.linn.datcel.R;
import j.AbstractC0847a;
import o4.C1035e;

/* renamed from: q.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1099F extends C1094A {

    /* renamed from: e, reason: collision with root package name */
    public final C1098E f15119e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f15120f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f15121g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f15122h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15123i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f15124j;

    public C1099F(C1098E c1098e) {
        super(c1098e);
        this.f15121g = null;
        this.f15122h = null;
        this.f15123i = false;
        this.f15124j = false;
        this.f15119e = c1098e;
    }

    @Override // q.C1094A
    public final void b(AttributeSet attributeSet, int i9) {
        super.b(attributeSet, R.attr.seekBarStyle);
        C1098E c1098e = this.f15119e;
        Context context = c1098e.getContext();
        int[] iArr = AbstractC0847a.f13282g;
        C1035e z8 = C1035e.z(context, attributeSet, iArr, R.attr.seekBarStyle);
        U.L.l(c1098e, c1098e.getContext(), iArr, attributeSet, (TypedArray) z8.f14638b, R.attr.seekBarStyle);
        Drawable v9 = z8.v(0);
        if (v9 != null) {
            c1098e.setThumb(v9);
        }
        Drawable u6 = z8.u(1);
        Drawable drawable = this.f15120f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f15120f = u6;
        if (u6 != null) {
            u6.setCallback(c1098e);
            u6.setLayoutDirection(c1098e.getLayoutDirection());
            if (u6.isStateful()) {
                u6.setState(c1098e.getDrawableState());
            }
            f();
        }
        c1098e.invalidate();
        TypedArray typedArray = (TypedArray) z8.f14638b;
        if (typedArray.hasValue(3)) {
            this.f15122h = AbstractC1125m0.c(typedArray.getInt(3, -1), this.f15122h);
            this.f15124j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f15121g = z8.t(2);
            this.f15123i = true;
        }
        z8.A();
        f();
    }

    public final void f() {
        Drawable drawable = this.f15120f;
        if (drawable != null) {
            if (this.f15123i || this.f15124j) {
                Drawable mutate = drawable.mutate();
                this.f15120f = mutate;
                if (this.f15123i) {
                    mutate.setTintList(this.f15121g);
                }
                if (this.f15124j) {
                    this.f15120f.setTintMode(this.f15122h);
                }
                if (this.f15120f.isStateful()) {
                    this.f15120f.setState(this.f15119e.getDrawableState());
                }
            }
        }
    }

    public final void g(Canvas canvas) {
        if (this.f15120f != null) {
            int max = this.f15119e.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f15120f.getIntrinsicWidth();
                int intrinsicHeight = this.f15120f.getIntrinsicHeight();
                int i9 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i10 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f15120f.setBounds(-i9, -i10, i9, i10);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i11 = 0; i11 <= max; i11++) {
                    this.f15120f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
