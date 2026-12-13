package c4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import q.AbstractC1146x0;

/* renamed from: c4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0523d extends AbstractC1146x0 {

    /* renamed from: C, reason: collision with root package name */
    public Drawable f9805C;

    /* renamed from: D, reason: collision with root package name */
    public final Rect f9806D;

    /* renamed from: E, reason: collision with root package name */
    public final Rect f9807E;

    /* renamed from: F, reason: collision with root package name */
    public int f9808F;

    /* renamed from: G, reason: collision with root package name */
    public final boolean f9809G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f9810H;

    public AbstractC0523d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9806D = new Rect();
        this.f9807E = new Rect();
        this.f9808F = 119;
        this.f9809G = true;
        this.f9810H = false;
        int[] iArr = O3.a.f4994h;
        AbstractC0530k.a(context, attributeSet, 0, 0);
        AbstractC0530k.b(context, attributeSet, iArr, 0, 0, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        this.f9808F = obtainStyledAttributes.getInt(1, this.f9808F);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f9809G = obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f9805C;
        if (drawable != null) {
            if (this.f9810H) {
                this.f9810H = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z8 = this.f9809G;
                Rect rect = this.f9806D;
                if (z8) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i9 = this.f9808F;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f9807E;
                Gravity.apply(i9, intrinsicWidth, intrinsicHeight, rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void drawableHotspotChanged(float f9, float f10) {
        super.drawableHotspotChanged(f9, f10);
        Drawable drawable = this.f9805C;
        if (drawable != null) {
            drawable.setHotspot(f9, f10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f9805C;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f9805C.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f9805C;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f9808F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f9805C;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // q.AbstractC1146x0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        super.onLayout(z8, i9, i10, i11, i12);
        this.f9810H = z8 | this.f9810H;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        this.f9810H = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f9805C;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f9805C);
            }
            this.f9805C = drawable;
            this.f9810H = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f9808F == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i9) {
        if (this.f9808F != i9) {
            if ((8388615 & i9) == 0) {
                i9 |= 8388611;
            }
            if ((i9 & 112) == 0) {
                i9 |= 48;
            }
            this.f9808F = i9;
            if (i9 == 119 && this.f9805C != null) {
                this.f9805C.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f9805C;
    }
}
