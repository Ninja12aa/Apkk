package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import p253q.C3157b;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f11204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f11205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f11206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f11207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f11208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f11209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f11210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f11212j;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C3157b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p142j.a.f30487a);
        boolean z10 = false;
        this.f11207e = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f11208f = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f11212j = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f11210h = true;
            this.f11209g = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f11210h ? !(this.f11207e != null || this.f11208f != null) : this.f11209g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
    }

    public static int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f11207e;
        if (drawable != null && drawable.isStateful()) {
            this.f11207e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f11208f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f11208f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f11209g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f11209g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f11204b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f11207e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f11208f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f11209g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f11205c = findViewById(R.id.action_bar);
        this.f11206d = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f11203a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
      0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        c cVar = this.f11204b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (cVar == null || cVar.getVisibility() == 8) ? false : true;
        if (cVar != null && cVar.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cVar.getLayoutParams();
            int measuredHeight2 = measuredHeight - cVar.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            cVar.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f11210h) {
            Drawable drawable2 = this.f11209g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f11207e != null) {
                if (this.f11205c.getVisibility() == 0) {
                    this.f11207e.setBounds(this.f11205c.getLeft(), this.f11205c.getTop(), this.f11205c.getRight(), this.f11205c.getBottom());
                } else {
                    View view = this.f11206d;
                    if (view == null || view.getVisibility() != 0) {
                        this.f11207e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f11207e.setBounds(this.f11206d.getLeft(), this.f11206d.getTop(), this.f11206d.getRight(), this.f11206d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f11211i = z13;
            if (!z13 || (drawable = this.f11208f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(cVar.getLeft(), cVar.getTop(), cVar.getRight(), cVar.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iA;
        int i12;
        if (this.f11205c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f11212j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f11205c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        c cVar = this.f11204b;
        if (cVar == null || cVar.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        View view = this.f11205c;
        if (view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0) {
            View view2 = this.f11206d;
            iA = (view2 == null || view2.getVisibility() == 8 || view2.getMeasuredHeight() == 0) ? 0 : a(this.f11206d);
        } else {
            iA = a(this.f11205c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f11204b) + iA, mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f11207e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f11207e);
        }
        this.f11207e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f11205c;
            if (view != null) {
                this.f11207e.setBounds(view.getLeft(), this.f11205c.getTop(), this.f11205c.getRight(), this.f11205c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f11210h ? !(this.f11207e != null || this.f11208f != null) : this.f11209g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f11209g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f11209g);
        }
        this.f11209g = drawable;
        boolean z10 = this.f11210h;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z10 && (drawable2 = this.f11209g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z10 ? !(this.f11207e != null || this.f11208f != null) : this.f11209g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f11208f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f11208f);
        }
        this.f11208f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f11211i && (drawable2 = this.f11208f) != null) {
                drawable2.setBounds(this.f11204b.getLeft(), this.f11204b.getTop(), this.f11204b.getRight(), this.f11204b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f11210h ? !(this.f11207e != null || this.f11208f != null) : this.f11209g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(c cVar) {
        c cVar2 = this.f11204b;
        if (cVar2 != null) {
            removeView(cVar2);
        }
        this.f11204b = cVar;
        if (cVar != null) {
            addView(cVar);
            ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            cVar.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.f11203a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f11207e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f11208f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f11209g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = this.f11207e;
        boolean z10 = this.f11210h;
        return (drawable == drawable2 && !z10) || (drawable == this.f11208f && this.f11211i) || ((drawable == this.f11209g && z10) || super.verifyDrawable(drawable));
    }
}
