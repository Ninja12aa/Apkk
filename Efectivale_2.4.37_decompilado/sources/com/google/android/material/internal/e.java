package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e extends LinearLayoutCompat {

    /* renamed from: s, reason: collision with root package name */
    private Drawable f9720s;

    /* renamed from: t, reason: collision with root package name */
    private final Rect f9721t;

    /* renamed from: u, reason: collision with root package name */
    private final Rect f9722u;

    /* renamed from: v, reason: collision with root package name */
    private int f9723v;

    /* renamed from: w, reason: collision with root package name */
    protected boolean f9724w;

    /* renamed from: x, reason: collision with root package name */
    boolean f9725x;

    public e(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f9721t = new Rect();
        this.f9722u = new Rect();
        this.f9723v = 119;
        this.f9724w = true;
        this.f9725x = false;
        TypedArray i7 = m.i(context, attributeSet, t2.k.V1, i6, 0, new int[0]);
        this.f9723v = i7.getInt(t2.k.X1, this.f9723v);
        Drawable drawable = i7.getDrawable(t2.k.W1);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f9724w = i7.getBoolean(t2.k.Y1, true);
        i7.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f9720s;
        if (drawable != null) {
            if (this.f9725x) {
                this.f9725x = false;
                Rect rect = this.f9721t;
                Rect rect2 = this.f9722u;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f9724w) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f9723v, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f6, float f7) {
        super.drawableHotspotChanged(f6, f7);
        Drawable drawable = this.f9720s;
        if (drawable != null) {
            drawable.setHotspot(f6, f7);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f9720s;
        if (drawable != null && drawable.isStateful()) {
            this.f9720s.setState(getDrawableState());
        }
    }

    @Override // android.view.View
    @Nullable
    public Drawable getForeground() {
        return this.f9720s;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f9723v;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f9720s;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        this.f9725x = z6 | this.f9725x;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f9725x = true;
    }

    @Override // android.view.View
    public void setForeground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f9720s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f9720s);
            }
            this.f9720s = drawable;
            this.f9725x = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f9723v == 119) {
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
    public void setForegroundGravity(int i6) {
        if (this.f9723v != i6) {
            if ((8388615 & i6) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & 112) == 0) {
                i6 |= 48;
            }
            this.f9723v = i6;
            if (i6 == 119 && this.f9720s != null) {
                this.f9720s.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f9720s) {
            return false;
        }
        return true;
    }
}
