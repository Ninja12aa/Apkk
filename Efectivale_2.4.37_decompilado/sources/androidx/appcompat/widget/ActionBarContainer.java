package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: b, reason: collision with root package name */
    private boolean f1134b;

    /* renamed from: e, reason: collision with root package name */
    private View f1135e;

    /* renamed from: f, reason: collision with root package name */
    private View f1136f;

    /* renamed from: g, reason: collision with root package name */
    private View f1137g;

    /* renamed from: h, reason: collision with root package name */
    Drawable f1138h;

    /* renamed from: i, reason: collision with root package name */
    Drawable f1139i;

    /* renamed from: j, reason: collision with root package name */
    Drawable f1140j;

    /* renamed from: k, reason: collision with root package name */
    boolean f1141k;

    /* renamed from: l, reason: collision with root package name */
    boolean f1142l;

    /* renamed from: m, reason: collision with root package name */
    private int f1143m;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewCompat.t0(this, new b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.j.f5560a);
        this.f1138h = obtainStyledAttributes.getDrawable(c.j.f5565b);
        this.f1139i = obtainStyledAttributes.getDrawable(c.j.f5575d);
        this.f1143m = obtainStyledAttributes.getDimensionPixelSize(c.j.f5605j, -1);
        boolean z6 = true;
        if (getId() == c.f.H) {
            this.f1141k = true;
            this.f1140j = obtainStyledAttributes.getDrawable(c.j.f5570c);
        }
        obtainStyledAttributes.recycle();
        if (!this.f1141k ? this.f1138h != null || this.f1139i != null : this.f1140j != null) {
            z6 = false;
        }
        setWillNotDraw(z6);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        if (view != null && view.getVisibility() != 8 && view.getMeasuredHeight() != 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1138h;
        if (drawable != null && drawable.isStateful()) {
            this.f1138h.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1139i;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1139i.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1140j;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f1140j.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.f1135e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1138h;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1139i;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1140j;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1136f = findViewById(c.f.f5498a);
        this.f1137g = findViewById(c.f.f5503f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f1134b && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        boolean z7;
        Drawable drawable;
        super.onLayout(z6, i6, i7, i8, i9);
        View view = this.f1135e;
        boolean z8 = true;
        boolean z9 = false;
        if (view != null && view.getVisibility() != 8) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i10 = layoutParams.bottomMargin;
            view.layout(i6, measuredHeight2 - i10, i8, measuredHeight - i10);
        }
        if (this.f1141k) {
            Drawable drawable2 = this.f1140j;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            z8 = z9;
        } else {
            if (this.f1138h != null) {
                if (this.f1136f.getVisibility() == 0) {
                    this.f1138h.setBounds(this.f1136f.getLeft(), this.f1136f.getTop(), this.f1136f.getRight(), this.f1136f.getBottom());
                } else {
                    View view2 = this.f1137g;
                    if (view2 != null && view2.getVisibility() == 0) {
                        this.f1138h.setBounds(this.f1137g.getLeft(), this.f1137g.getTop(), this.f1137g.getRight(), this.f1137g.getBottom());
                    } else {
                        this.f1138h.setBounds(0, 0, 0, 0);
                    }
                }
                z9 = true;
            }
            this.f1142l = z7;
            if (z7 && (drawable = this.f1139i) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            z8 = z9;
        }
        if (z8) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        if (this.f1136f == null && View.MeasureSpec.getMode(i7) == Integer.MIN_VALUE && (i10 = this.f1143m) >= 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i10, View.MeasureSpec.getSize(i7)), Integer.MIN_VALUE);
        }
        super.onMeasure(i6, i7);
        if (this.f1136f != null) {
            int mode = View.MeasureSpec.getMode(i7);
            View view = this.f1135e;
            if (view != null && view.getVisibility() != 8 && mode != 1073741824) {
                if (!b(this.f1136f)) {
                    i8 = a(this.f1136f);
                } else if (!b(this.f1137g)) {
                    i8 = a(this.f1137g);
                } else {
                    i8 = 0;
                }
                if (mode == Integer.MIN_VALUE) {
                    i9 = View.MeasureSpec.getSize(i7);
                } else {
                    i9 = Integer.MAX_VALUE;
                }
                setMeasuredDimension(getMeasuredWidth(), Math.min(i8 + a(this.f1135e), i9));
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1138h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1138h);
        }
        this.f1138h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1136f;
            if (view != null) {
                this.f1138h.setBounds(view.getLeft(), this.f1136f.getTop(), this.f1136f.getRight(), this.f1136f.getBottom());
            }
        }
        boolean z6 = false;
        if (!this.f1141k ? !(this.f1138h != null || this.f1139i != null) : this.f1140j == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1140j;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1140j);
        }
        this.f1140j = drawable;
        boolean z6 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1141k && (drawable2 = this.f1140j) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1141k ? !(this.f1138h != null || this.f1139i != null) : this.f1140j == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1139i;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1139i);
        }
        this.f1139i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1142l && (drawable2 = this.f1139i) != null) {
                drawable2.setBounds(this.f1135e.getLeft(), this.f1135e.getTop(), this.f1135e.getRight(), this.f1135e.getBottom());
            }
        }
        boolean z6 = false;
        if (!this.f1141k ? !(this.f1138h != null || this.f1139i != null) : this.f1140j == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(j0 j0Var) {
        View view = this.f1135e;
        if (view != null) {
            removeView(view);
        }
        this.f1135e = j0Var;
    }

    public void setTransitioning(boolean z6) {
        int i6;
        this.f1134b = z6;
        if (z6) {
            i6 = 393216;
        } else {
            i6 = 262144;
        }
        setDescendantFocusability(i6);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        boolean z6;
        super.setVisibility(i6);
        if (i6 == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        Drawable drawable = this.f1138h;
        if (drawable != null) {
            drawable.setVisible(z6, false);
        }
        Drawable drawable2 = this.f1139i;
        if (drawable2 != null) {
            drawable2.setVisible(z6, false);
        }
        Drawable drawable3 = this.f1140j;
        if (drawable3 != null) {
            drawable3.setVisible(z6, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f1138h || this.f1141k) {
            if (drawable != this.f1139i || !this.f1142l) {
                if ((drawable == this.f1140j && this.f1141k) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }
}
