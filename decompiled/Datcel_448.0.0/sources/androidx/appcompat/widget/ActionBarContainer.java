package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.linn.datcel.R;
import j.AbstractC0847a;
import q.C1102b;
import q.P0;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8582a;

    /* renamed from: b, reason: collision with root package name */
    public View f8583b;

    /* renamed from: c, reason: collision with root package name */
    public View f8584c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f8585d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f8586e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f8587f;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f8588t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8589u;

    /* renamed from: v, reason: collision with root package name */
    public final int f8590v;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C1102b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0847a.f13276a);
        boolean z8 = false;
        this.f8585d = obtainStyledAttributes.getDrawable(0);
        this.f8586e = obtainStyledAttributes.getDrawable(2);
        this.f8590v = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f8588t = true;
            this.f8587f = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f8588t ? !(this.f8585d != null || this.f8586e != null) : this.f8587f == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f8585d;
        if (drawable != null && drawable.isStateful()) {
            this.f8585d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f8586e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f8586e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f8587f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f8587f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f8585d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f8586e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f8587f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f8583b = findViewById(R.id.action_bar);
        this.f8584c = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f8582a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        super.onLayout(z8, i9, i10, i11, i12);
        boolean z9 = true;
        if (this.f8588t) {
            Drawable drawable = this.f8587f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z9 = false;
            }
        } else {
            if (this.f8585d == null) {
                z9 = false;
            } else if (this.f8583b.getVisibility() == 0) {
                this.f8585d.setBounds(this.f8583b.getLeft(), this.f8583b.getTop(), this.f8583b.getRight(), this.f8583b.getBottom());
            } else {
                View view = this.f8584c;
                if (view == null || view.getVisibility() != 0) {
                    this.f8585d.setBounds(0, 0, 0, 0);
                } else {
                    this.f8585d.setBounds(this.f8584c.getLeft(), this.f8584c.getTop(), this.f8584c.getRight(), this.f8584c.getBottom());
                }
            }
            this.f8589u = false;
        }
        if (z9) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11;
        if (this.f8583b == null && View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE && (i11 = this.f8590v) >= 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(i11, View.MeasureSpec.getSize(i10)), Integer.MIN_VALUE);
        }
        super.onMeasure(i9, i10);
        if (this.f8583b == null) {
            return;
        }
        View.MeasureSpec.getMode(i10);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f8585d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f8585d);
        }
        this.f8585d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f8583b;
            if (view != null) {
                this.f8585d.setBounds(view.getLeft(), this.f8583b.getTop(), this.f8583b.getRight(), this.f8583b.getBottom());
            }
        }
        boolean z8 = false;
        if (!this.f8588t ? !(this.f8585d != null || this.f8586e != null) : this.f8587f == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f8587f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f8587f);
        }
        this.f8587f = drawable;
        boolean z8 = this.f8588t;
        boolean z9 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z8 && (drawable2 = this.f8587f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z8 ? !(this.f8585d != null || this.f8586e != null) : this.f8587f == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f8586e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f8586e);
        }
        this.f8586e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f8589u && this.f8586e != null) {
                throw null;
            }
        }
        boolean z8 = false;
        if (!this.f8588t ? !(this.f8585d != null || this.f8586e != null) : this.f8587f == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z8) {
        this.f8582a = z8;
        setDescendantFocusability(z8 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        boolean z8 = i9 == 0;
        Drawable drawable = this.f8585d;
        if (drawable != null) {
            drawable.setVisible(z8, false);
        }
        Drawable drawable2 = this.f8586e;
        if (drawable2 != null) {
            drawable2.setVisible(z8, false);
        }
        Drawable drawable3 = this.f8587f;
        if (drawable3 != null) {
            drawable3.setVisible(z8, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f8585d;
        boolean z8 = this.f8588t;
        if (drawable == drawable2 && !z8) {
            return true;
        }
        if (drawable == this.f8586e && this.f8589u) {
            return true;
        }
        return (drawable == this.f8587f && z8) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i9) {
        if (i9 != 0) {
            return super.startActionModeForChild(view, callback, i9);
        }
        return null;
    }

    public void setTabContainer(P0 p02) {
    }
}
