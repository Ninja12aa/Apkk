package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1480a;

    /* renamed from: b, reason: collision with root package name */
    private View f1481b;

    /* renamed from: c, reason: collision with root package name */
    private View f1482c;

    /* renamed from: d, reason: collision with root package name */
    private View f1483d;

    /* renamed from: e, reason: collision with root package name */
    Drawable f1484e;

    /* renamed from: f, reason: collision with root package name */
    Drawable f1485f;

    /* renamed from: g, reason: collision with root package name */
    Drawable f1486g;

    /* renamed from: h, reason: collision with root package name */
    boolean f1487h;

    /* renamed from: i, reason: collision with root package name */
    boolean f1488i;

    /* renamed from: j, reason: collision with root package name */
    private int f1489j;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        androidx.core.view.k0.w0(this, new b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.j.f27598a);
        this.f1484e = obtainStyledAttributes.getDrawable(f.j.f27604b);
        this.f1485f = obtainStyledAttributes.getDrawable(f.j.f27616d);
        this.f1489j = obtainStyledAttributes.getDimensionPixelSize(f.j.f27647j, -1);
        boolean z10 = true;
        if (getId() == f.f.N) {
            this.f1487h = true;
            this.f1486g = obtainStyledAttributes.getDrawable(f.j.f27610c);
        }
        obtainStyledAttributes.recycle();
        if (!this.f1487h ? this.f1484e != null || this.f1485f != null : this.f1486g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1484e;
        if (drawable != null && drawable.isStateful()) {
            this.f1484e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1485f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1485f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1486g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1486g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f1481b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1484e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1485f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1486g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1482c = findViewById(f.f.f27526a);
        this.f1483d = findViewById(f.f.f27531f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1480a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z10, i10, i11, i12, i13);
        View view2 = this.f1481b;
        boolean z11 = true;
        boolean z12 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (view2 != null && view2.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
            int measuredHeight2 = measuredHeight - view2.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view2.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f1487h) {
            Drawable drawable3 = this.f1486g;
            if (drawable3 == null) {
                return;
            } else {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        } else {
            if (this.f1484e != null) {
                if (this.f1482c.getVisibility() == 0) {
                    drawable2 = this.f1484e;
                    left = this.f1482c.getLeft();
                    top = this.f1482c.getTop();
                    right = this.f1482c.getRight();
                    view = this.f1482c;
                } else {
                    View view3 = this.f1483d;
                    if (view3 == null || view3.getVisibility() != 0) {
                        this.f1484e.setBounds(0, 0, 0, 0);
                    } else {
                        drawable2 = this.f1484e;
                        left = this.f1483d.getLeft();
                        top = this.f1483d.getTop();
                        right = this.f1483d.getRight();
                        view = this.f1483d;
                    }
                }
                drawable2.setBounds(left, top, right, view.getBottom());
            } else {
                z11 = false;
            }
            this.f1488i = z12;
            if (z12 && (drawable = this.f1485f) != null) {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            } else if (!z11) {
                return;
            }
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i10, int i11) {
        int i12;
        View view;
        int i13;
        if (this.f1482c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i13 = this.f1489j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i13, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f1482c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view2 = this.f1481b;
        if (view2 == null || view2.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (!b(this.f1482c)) {
            view = this.f1482c;
        } else {
            if (b(this.f1483d)) {
                i12 = 0;
                setMeasuredDimension(getMeasuredWidth(), Math.min(i12 + a(this.f1481b), mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Api.BaseClientBuilder.API_PRIORITY_OTHER));
            }
            view = this.f1483d;
        }
        i12 = a(view);
        setMeasuredDimension(getMeasuredWidth(), Math.min(i12 + a(this.f1481b), mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Api.BaseClientBuilder.API_PRIORITY_OTHER));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1484e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1484e);
        }
        this.f1484e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1482c;
            if (view != null) {
                this.f1484e.setBounds(view.getLeft(), this.f1482c.getTop(), this.f1482c.getRight(), this.f1482c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f1487h ? !(this.f1484e != null || this.f1485f != null) : this.f1486g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1486g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1486g);
        }
        this.f1486g = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1487h && (drawable2 = this.f1486g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1487h ? !(this.f1484e != null || this.f1485f != null) : this.f1486g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1485f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1485f);
        }
        this.f1485f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1488i && (drawable2 = this.f1485f) != null) {
                drawable2.setBounds(this.f1481b.getLeft(), this.f1481b.getTop(), this.f1481b.getRight(), this.f1481b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f1487h ? !(this.f1484e != null || this.f1485f != null) : this.f1486g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(d1 d1Var) {
        View view = this.f1481b;
        if (view != null) {
            removeView(view);
        }
        this.f1481b = d1Var;
    }

    public void setTransitioning(boolean z10) {
        this.f1480a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f1484e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f1485f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f1486g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f1484e && !this.f1487h) || (drawable == this.f1485f && this.f1488i) || ((drawable == this.f1486g && this.f1487h) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
