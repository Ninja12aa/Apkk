package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.github.dart_lang.jni.R;
import i.AbstractC1040a;
import n.C1409a;
import n.n0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: H, reason: collision with root package name */
    public boolean f5584H;

    /* renamed from: L, reason: collision with root package name */
    public View f5585L;

    /* renamed from: M, reason: collision with root package name */
    public View f5586M;

    /* renamed from: Q, reason: collision with root package name */
    public Drawable f5587Q;

    /* renamed from: a0, reason: collision with root package name */
    public Drawable f5588a0;

    /* renamed from: b0, reason: collision with root package name */
    public Drawable f5589b0;

    /* renamed from: c0, reason: collision with root package name */
    public final boolean f5590c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f5591d0;

    /* renamed from: e0, reason: collision with root package name */
    public final int f5592e0;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C1409a(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1040a.f7682a);
        boolean z3 = false;
        this.f5587Q = obtainStyledAttributes.getDrawable(0);
        this.f5588a0 = obtainStyledAttributes.getDrawable(2);
        this.f5592e0 = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f5590c0 = true;
            this.f5589b0 = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f5590c0 ? !(this.f5587Q != null || this.f5588a0 != null) : this.f5589b0 == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f5587Q;
        if (drawable != null && drawable.isStateful()) {
            this.f5587Q.setState(getDrawableState());
        }
        Drawable drawable2 = this.f5588a0;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f5588a0.setState(getDrawableState());
        }
        Drawable drawable3 = this.f5589b0;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f5589b0.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5587Q;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5588a0;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f5589b0;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f5585L = findViewById(R.id.action_bar);
        this.f5586M = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f5584H && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        super.onLayout(z3, i6, i7, i8, i9);
        boolean z4 = true;
        if (this.f5590c0) {
            Drawable drawable = this.f5589b0;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z4 = false;
            }
        } else {
            if (this.f5587Q != null) {
                if (this.f5585L.getVisibility() == 0) {
                    this.f5587Q.setBounds(this.f5585L.getLeft(), this.f5585L.getTop(), this.f5585L.getRight(), this.f5585L.getBottom());
                } else {
                    View view = this.f5586M;
                    if (view != null && view.getVisibility() == 0) {
                        this.f5587Q.setBounds(this.f5586M.getLeft(), this.f5586M.getTop(), this.f5586M.getRight(), this.f5586M.getBottom());
                    } else {
                        this.f5587Q.setBounds(0, 0, 0, 0);
                    }
                }
            } else {
                z4 = false;
            }
            this.f5591d0 = false;
        }
        if (z4) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        if (this.f5585L == null && View.MeasureSpec.getMode(i7) == Integer.MIN_VALUE && (i8 = this.f5592e0) >= 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i8, View.MeasureSpec.getSize(i7)), Integer.MIN_VALUE);
        }
        super.onMeasure(i6, i7);
        if (this.f5585L == null) {
            return;
        }
        View.MeasureSpec.getMode(i7);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f5587Q;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f5587Q);
        }
        this.f5587Q = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f5585L;
            if (view != null) {
                this.f5587Q.setBounds(view.getLeft(), this.f5585L.getTop(), this.f5585L.getRight(), this.f5585L.getBottom());
            }
        }
        boolean z3 = false;
        if (!this.f5590c0 ? !(this.f5587Q != null || this.f5588a0 != null) : this.f5589b0 == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f5589b0;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f5589b0);
        }
        this.f5589b0 = drawable;
        boolean z3 = this.f5590c0;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z3 && (drawable2 = this.f5589b0) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z3 ? !(this.f5587Q != null || this.f5588a0 != null) : this.f5589b0 == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f5588a0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f5588a0);
        }
        this.f5588a0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f5591d0 && this.f5588a0 != null) {
                throw null;
            }
        }
        boolean z3 = false;
        if (!this.f5590c0 ? !(this.f5587Q != null || this.f5588a0 != null) : this.f5589b0 == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z3) {
        int i6;
        this.f5584H = z3;
        if (z3) {
            i6 = 393216;
        } else {
            i6 = 262144;
        }
        setDescendantFocusability(i6);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        boolean z3;
        super.setVisibility(i6);
        if (i6 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Drawable drawable = this.f5587Q;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
        Drawable drawable2 = this.f5588a0;
        if (drawable2 != null) {
            drawable2.setVisible(z3, false);
        }
        Drawable drawable3 = this.f5589b0;
        if (drawable3 != null) {
            drawable3.setVisible(z3, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5587Q;
        boolean z3 = this.f5590c0;
        if (drawable != drawable2 || z3) {
            if (drawable != this.f5588a0 || !this.f5591d0) {
                if ((drawable == this.f5589b0 && z3) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }

    public void setTabContainer(n0 n0Var) {
    }
}
