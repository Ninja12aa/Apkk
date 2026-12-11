package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import i.AbstractC1449a;
import mx.kelder.R;
import n.C1589a;
import n.n0;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: S, reason: collision with root package name */
    public boolean f5354S;

    /* renamed from: T, reason: collision with root package name */
    public View f5355T;

    /* renamed from: U, reason: collision with root package name */
    public View f5356U;

    /* renamed from: V, reason: collision with root package name */
    public Drawable f5357V;

    /* renamed from: W, reason: collision with root package name */
    public Drawable f5358W;

    /* renamed from: a0, reason: collision with root package name */
    public Drawable f5359a0;

    /* renamed from: b0, reason: collision with root package name */
    public final boolean f5360b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f5361c0;

    /* renamed from: d0, reason: collision with root package name */
    public final int f5362d0;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C1589a(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1449a.f9958a);
        boolean z2 = false;
        this.f5357V = obtainStyledAttributes.getDrawable(0);
        this.f5358W = obtainStyledAttributes.getDrawable(2);
        this.f5362d0 = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f5360b0 = true;
            this.f5359a0 = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f5360b0 ? !(this.f5357V != null || this.f5358W != null) : this.f5359a0 == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f5357V;
        if (drawable != null && drawable.isStateful()) {
            this.f5357V.setState(getDrawableState());
        }
        Drawable drawable2 = this.f5358W;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f5358W.setState(getDrawableState());
        }
        Drawable drawable3 = this.f5359a0;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f5359a0.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5357V;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5358W;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f5359a0;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f5355T = findViewById(R.id.action_bar);
        this.f5356U = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f5354S || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i5, int i6, int i7, int i8) {
        super.onLayout(z2, i5, i6, i7, i8);
        boolean z6 = true;
        if (this.f5360b0) {
            Drawable drawable = this.f5359a0;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = false;
            }
        } else {
            if (this.f5357V == null) {
                z6 = false;
            } else if (this.f5355T.getVisibility() == 0) {
                this.f5357V.setBounds(this.f5355T.getLeft(), this.f5355T.getTop(), this.f5355T.getRight(), this.f5355T.getBottom());
            } else {
                View view = this.f5356U;
                if (view == null || view.getVisibility() != 0) {
                    this.f5357V.setBounds(0, 0, 0, 0);
                } else {
                    this.f5357V.setBounds(this.f5356U.getLeft(), this.f5356U.getTop(), this.f5356U.getRight(), this.f5356U.getBottom());
                }
            }
            this.f5361c0 = false;
        }
        if (z6) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7;
        if (this.f5355T == null && View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE && (i7 = this.f5362d0) >= 0) {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i7, View.MeasureSpec.getSize(i6)), Integer.MIN_VALUE);
        }
        super.onMeasure(i5, i6);
        if (this.f5355T == null) {
            return;
        }
        View.MeasureSpec.getMode(i6);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f5357V;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f5357V);
        }
        this.f5357V = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f5355T;
            if (view != null) {
                this.f5357V.setBounds(view.getLeft(), this.f5355T.getTop(), this.f5355T.getRight(), this.f5355T.getBottom());
            }
        }
        boolean z2 = false;
        if (!this.f5360b0 ? !(this.f5357V != null || this.f5358W != null) : this.f5359a0 == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f5359a0;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f5359a0);
        }
        this.f5359a0 = drawable;
        boolean z2 = this.f5360b0;
        boolean z6 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z2 && (drawable2 = this.f5359a0) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z2 ? !(this.f5357V != null || this.f5358W != null) : this.f5359a0 == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f5358W;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f5358W);
        }
        this.f5358W = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f5361c0 && this.f5358W != null) {
                throw null;
            }
        }
        boolean z2 = false;
        if (!this.f5360b0 ? !(this.f5357V != null || this.f5358W != null) : this.f5359a0 == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z2) {
        this.f5354S = z2;
        setDescendantFocusability(z2 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        boolean z2 = i5 == 0;
        Drawable drawable = this.f5357V;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
        Drawable drawable2 = this.f5358W;
        if (drawable2 != null) {
            drawable2.setVisible(z2, false);
        }
        Drawable drawable3 = this.f5359a0;
        if (drawable3 != null) {
            drawable3.setVisible(z2, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5357V;
        boolean z2 = this.f5360b0;
        if (drawable == drawable2 && !z2) {
            return true;
        }
        if (drawable == this.f5358W && this.f5361c0) {
            return true;
        }
        return (drawable == this.f5359a0 && z2) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i5) {
        if (i5 != 0) {
            return super.startActionModeForChild(view, callback, i5);
        }
        return null;
    }

    public void setTabContainer(n0 n0Var) {
    }
}
