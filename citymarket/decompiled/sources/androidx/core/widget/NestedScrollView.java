package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.accessibility.g0;
import androidx.core.view.accessibility.i0;
import androidx.core.view.b0;
import androidx.core.view.c0;
import androidx.core.view.k0;
import androidx.core.view.x;
import androidx.core.view.y;
import androidx.core.view.z;
import com.google.android.gms.common.api.Api;
import com.google.common.primitives.Ints;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements b0, y {
    private static final float B = (float) (Math.log(0.78d) / Math.log(0.9d));
    private static final a C = new a();
    private static final int[] D = {R.attr.fillViewport};
    private c A;

    /* renamed from: a, reason: collision with root package name */
    private final float f3148a;

    /* renamed from: b, reason: collision with root package name */
    private long f3149b;

    /* renamed from: c, reason: collision with root package name */
    private final Rect f3150c;

    /* renamed from: d, reason: collision with root package name */
    private OverScroller f3151d;

    /* renamed from: e, reason: collision with root package name */
    public EdgeEffect f3152e;

    /* renamed from: f, reason: collision with root package name */
    public EdgeEffect f3153f;

    /* renamed from: g, reason: collision with root package name */
    private int f3154g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3155h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3156i;

    /* renamed from: j, reason: collision with root package name */
    private View f3157j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3158k;

    /* renamed from: l, reason: collision with root package name */
    private VelocityTracker f3159l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f3160m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f3161n;

    /* renamed from: o, reason: collision with root package name */
    private int f3162o;

    /* renamed from: p, reason: collision with root package name */
    private int f3163p;

    /* renamed from: q, reason: collision with root package name */
    private int f3164q;

    /* renamed from: r, reason: collision with root package name */
    private int f3165r;

    /* renamed from: s, reason: collision with root package name */
    private final int[] f3166s;

    /* renamed from: t, reason: collision with root package name */
    private final int[] f3167t;

    /* renamed from: u, reason: collision with root package name */
    private int f3168u;

    /* renamed from: v, reason: collision with root package name */
    private int f3169v;

    /* renamed from: w, reason: collision with root package name */
    private d f3170w;

    /* renamed from: x, reason: collision with root package name */
    private final c0 f3171x;

    /* renamed from: y, reason: collision with root package name */
    private final z f3172y;

    /* renamed from: z, reason: collision with root package name */
    private float f3173z;

    static class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            i0.a(accessibilityEvent, nestedScrollView.getScrollX());
            i0.b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, g0 g0Var) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, g0Var);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            g0Var.c0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            g0Var.x0(true);
            if (nestedScrollView.getScrollY() > 0) {
                g0Var.b(g0.a.f3025r);
                g0Var.b(g0.a.C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                g0Var.b(g0.a.f3024q);
                g0Var.b(g0.a.E);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i10 != 4096) {
                if (i10 == 8192 || i10 == 16908344) {
                    int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (max == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.X(0, max, true);
                    return true;
                }
                if (i10 != 16908346) {
                    return false;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.X(0, min, true);
            return true;
        }
    }

    static class b {
        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    public interface c {
        void a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13);
    }

    static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f3174a;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        d(Parcel parcel) {
            super(parcel);
            this.f3174a = parcel.readInt();
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f3174a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f3174a);
        }

        d(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    private void B() {
        VelocityTracker velocityTracker = this.f3159l;
        if (velocityTracker == null) {
            this.f3159l = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void C() {
        this.f3151d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3162o = viewConfiguration.getScaledTouchSlop();
        this.f3163p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3164q = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void D() {
        if (this.f3159l == null) {
            this.f3159l = VelocityTracker.obtain();
        }
    }

    private boolean F(View view) {
        return !H(view, 0, getHeight());
    }

    private static boolean G(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && G((View) parent, view2);
    }

    private boolean H(View view, int i10, int i11) {
        view.getDrawingRect(this.f3150c);
        offsetDescendantRectToMyCoords(view, this.f3150c);
        return this.f3150c.bottom + i10 >= getScrollY() && this.f3150c.top - i10 <= getScrollY() + i11;
    }

    private void I(int i10, int i11, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f3172y.e(0, scrollY2, 0, i10 - scrollY2, null, i11, iArr);
    }

    private void J(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3165r) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f3154g = (int) motionEvent.getY(i10);
            this.f3165r = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f3159l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void M() {
        VelocityTracker velocityTracker = this.f3159l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3159l = null;
        }
    }

    private int N(int i10, float f10) {
        float d10;
        EdgeEffect edgeEffect;
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        float f11 = 0.0f;
        if (androidx.core.widget.d.b(this.f3152e) != 0.0f) {
            d10 = -androidx.core.widget.d.d(this.f3152e, -height, width);
            if (androidx.core.widget.d.b(this.f3152e) == 0.0f) {
                edgeEffect = this.f3152e;
                edgeEffect.onRelease();
            }
            f11 = d10;
        } else if (androidx.core.widget.d.b(this.f3153f) != 0.0f) {
            d10 = androidx.core.widget.d.d(this.f3153f, height, 1.0f - width);
            if (androidx.core.widget.d.b(this.f3153f) == 0.0f) {
                edgeEffect = this.f3153f;
                edgeEffect.onRelease();
            }
            f11 = d10;
        }
        int round = Math.round(f11 * getHeight());
        if (round != 0) {
            invalidate();
        }
        return round;
    }

    private void O(boolean z10) {
        if (z10) {
            Y(2, 1);
        } else {
            a0(1);
        }
        this.f3169v = getScrollY();
        k0.j0(this);
    }

    private boolean P(int i10, int i11, int i12) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z10 = false;
        boolean z11 = i10 == 33;
        View r10 = r(z11, i11, i12);
        if (r10 == null) {
            r10 = this;
        }
        if (i11 < scrollY || i12 > i13) {
            l(z11 ? i11 - scrollY : i12 - i13);
            z10 = true;
        }
        if (r10 != findFocus()) {
            r10.requestFocus(i10);
        }
        return z10;
    }

    private void Q(View view) {
        view.getDrawingRect(this.f3150c);
        offsetDescendantRectToMyCoords(view, this.f3150c);
        int g10 = g(this.f3150c);
        if (g10 != 0) {
            scrollBy(0, g10);
        }
    }

    private boolean R(Rect rect, boolean z10) {
        int g10 = g(rect);
        boolean z11 = g10 != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, g10);
            } else {
                T(0, g10);
            }
        }
        return z11;
    }

    private boolean S(EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        return x(-i10) < androidx.core.widget.d.b(edgeEffect) * ((float) getHeight());
    }

    private void U(int i10, int i11, int i12, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3149b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f3151d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, height - height2))) - scrollY, i12);
            O(z10);
        } else {
            if (!this.f3151d.isFinished()) {
                a();
            }
            scrollBy(i10, i11);
        }
        this.f3149b = AnimationUtils.currentAnimationTimeMillis();
    }

    private boolean Z(MotionEvent motionEvent) {
        boolean z10;
        if (androidx.core.widget.d.b(this.f3152e) != 0.0f) {
            androidx.core.widget.d.d(this.f3152e, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        if (androidx.core.widget.d.b(this.f3153f) == 0.0f) {
            return z10;
        }
        androidx.core.widget.d.d(this.f3153f, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void a() {
        this.f3151d.abortAnimation();
        a0(1);
    }

    private boolean c() {
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0) {
            return overScrollMode == 1 && getScrollRange() > 0;
        }
        return true;
    }

    private boolean d() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private static int e(int i10, int i11, int i12) {
        if (i11 >= i12 || i10 < 0) {
            return 0;
        }
        return i11 + i10 > i12 ? i12 - i11 : i10;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f3173z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f3173z = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f3173z;
    }

    private void l(int i10) {
        if (i10 != 0) {
            if (this.f3161n) {
                T(0, i10);
            } else {
                scrollBy(0, i10);
            }
        }
    }

    private boolean m(int i10) {
        EdgeEffect edgeEffect;
        if (androidx.core.widget.d.b(this.f3152e) != 0.0f) {
            if (S(this.f3152e, i10)) {
                edgeEffect = this.f3152e;
                edgeEffect.onAbsorb(i10);
            } else {
                i10 = -i10;
                s(i10);
            }
        } else {
            if (androidx.core.widget.d.b(this.f3153f) == 0.0f) {
                return false;
            }
            i10 = -i10;
            if (S(this.f3153f, i10)) {
                edgeEffect = this.f3153f;
                edgeEffect.onAbsorb(i10);
            }
            s(i10);
        }
        return true;
    }

    private void o() {
        this.f3158k = false;
        M();
        a0(0);
        this.f3152e.onRelease();
        this.f3153f.onRelease();
    }

    private View r(boolean z10, int i10, int i11) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view2 = focusables.get(i12);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z12 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z11 = z12;
                } else {
                    boolean z13 = (z10 && top < view.getTop()) || (!z10 && bottom > view.getBottom());
                    if (z11) {
                        if (z12) {
                            if (!z13) {
                            }
                            view = view2;
                        }
                    } else if (z12) {
                        view = view2;
                        z11 = true;
                    } else {
                        if (!z13) {
                        }
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    private float x(int i10) {
        double log = Math.log((Math.abs(i10) * 0.35f) / (this.f3148a * 0.015f));
        float f10 = B;
        return (float) (this.f3148a * 0.015f * Math.exp((f10 / (f10 - 1.0d)) * log));
    }

    private boolean z(int i10, int i11) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i11 >= childAt.getTop() - scrollY && i11 < childAt.getBottom() - scrollY && i10 >= childAt.getLeft() && i10 < childAt.getRight();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean K(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
        boolean z11;
        boolean z12;
        int overScrollMode = getOverScrollMode();
        boolean z13 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z14 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z15 = overScrollMode == 0 || (overScrollMode == 1 && z13);
        boolean z16 = overScrollMode == 0 || (overScrollMode == 1 && z14);
        int i18 = i12 + i10;
        int i19 = !z15 ? 0 : i16;
        int i20 = i13 + i11;
        int i21 = !z16 ? 0 : i17;
        int i22 = -i19;
        int i23 = i19 + i14;
        int i24 = -i21;
        int i25 = i21 + i15;
        if (i18 > i23) {
            i18 = i23;
        } else {
            if (i18 >= i22) {
                z11 = false;
                if (i20 <= i25) {
                    i20 = i25;
                } else {
                    if (i20 >= i24) {
                        z12 = false;
                        if (z12 && !y(1)) {
                            this.f3151d.springBack(i18, i20, 0, 0, 0, getScrollRange());
                        }
                        onOverScrolled(i18, i20, z11, z12);
                        return !z11 || z12;
                    }
                    i20 = i24;
                }
                z12 = true;
                if (z12) {
                    this.f3151d.springBack(i18, i20, 0, 0, 0, getScrollRange());
                }
                onOverScrolled(i18, i20, z11, z12);
                if (z11) {
                }
            }
            i18 = i22;
        }
        z11 = true;
        if (i20 <= i25) {
        }
        z12 = true;
        if (z12) {
        }
        onOverScrolled(i18, i20, z11, z12);
        if (z11) {
        }
    }

    public boolean L(int i10) {
        boolean z10 = i10 == 130;
        int height = getHeight();
        if (z10) {
            this.f3150c.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f3150c;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f3150c.top = getScrollY() - height;
            Rect rect2 = this.f3150c;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f3150c;
        int i11 = rect3.top;
        int i12 = height + i11;
        rect3.bottom = i12;
        return P(i10, i11, i12);
    }

    public final void T(int i10, int i11) {
        U(i10, i11, 250, false);
    }

    public final void V(int i10, int i11) {
        W(i10, i11, 250, false);
    }

    void W(int i10, int i11, int i12, boolean z10) {
        U(i10 - getScrollX(), i11 - getScrollY(), i12, z10);
    }

    void X(int i10, int i11, boolean z10) {
        W(i10, i11, 250, z10);
    }

    public boolean Y(int i10, int i11) {
        return this.f3172y.q(i10, i11);
    }

    public void a0(int i10) {
        this.f3172y.s(i10);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public boolean b(int i10) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !H(findNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            l(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f3150c);
            offsetDescendantRectToMyCoords(findNextFocus, this.f3150c);
            l(g(this.f3150c));
            findNextFocus.requestFocus(i10);
        }
        if (findFocus == null || !findFocus.isFocused() || !F(findFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        EdgeEffect edgeEffect;
        if (this.f3151d.isFinished()) {
            return;
        }
        this.f3151d.computeScrollOffset();
        int currY = this.f3151d.getCurrY();
        int i10 = i(currY - this.f3169v);
        this.f3169v = currY;
        int[] iArr = this.f3167t;
        iArr[1] = 0;
        j(0, i10, iArr, null, 1);
        int i11 = i10 - this.f3167t[1];
        int scrollRange = getScrollRange();
        if (i11 != 0) {
            int scrollY = getScrollY();
            K(0, i11, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i12 = i11 - scrollY2;
            int[] iArr2 = this.f3167t;
            iArr2[1] = 0;
            k(0, scrollY2, 0, i12, this.f3166s, 1, iArr2);
            i11 = i12 - this.f3167t[1];
        }
        if (i11 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i11 < 0) {
                    if (this.f3152e.isFinished()) {
                        edgeEffect = this.f3152e;
                        edgeEffect.onAbsorb((int) this.f3151d.getCurrVelocity());
                    }
                } else if (this.f3153f.isFinished()) {
                    edgeEffect = this.f3153f;
                    edgeEffect.onAbsorb((int) this.f3151d.getCurrVelocity());
                }
            }
            a();
        }
        if (this.f3151d.isFinished()) {
            a0(1);
        } else {
            k0.j0(this);
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || p(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f3172y.a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f3172y.b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return j(i10, i11, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f3172y.f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        super.draw(canvas);
        int scrollY = getScrollY();
        int i11 = 0;
        if (!this.f3152e.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                i10 = getPaddingLeft();
            } else {
                i10 = 0;
            }
            if (b.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                min += getPaddingTop();
            }
            canvas.translate(i10, min);
            this.f3152e.setSize(width, height);
            if (this.f3152e.draw(canvas)) {
                k0.j0(this);
            }
            canvas.restoreToCount(save);
        }
        if (this.f3153f.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (b.a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            i11 = getPaddingLeft();
        }
        if (b.a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            max -= getPaddingBottom();
        }
        canvas.translate(i11 - width2, max);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f3153f.setSize(width2, height2);
        if (this.f3153f.draw(canvas)) {
            k0.j0(this);
        }
        canvas.restoreToCount(save2);
    }

    protected int g(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i11 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i10 - verticalFadingEdgeLength : i10;
        int i12 = rect.bottom;
        if (i12 > i11 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i11, (childAt.getBottom() + layoutParams.bottomMargin) - i10);
        }
        if (rect.top >= scrollY || i12 >= i11) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i11 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3171x.a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return y(0);
    }

    int i(int i10) {
        int height = getHeight();
        if (i10 > 0 && androidx.core.widget.d.b(this.f3152e) != 0.0f) {
            int round = Math.round(((-height) / 4.0f) * androidx.core.widget.d.d(this.f3152e, ((-i10) * 4.0f) / height, 0.5f));
            if (round != i10) {
                this.f3152e.finish();
            }
            return i10 - round;
        }
        if (i10 >= 0 || androidx.core.widget.d.b(this.f3153f) == 0.0f) {
            return i10;
        }
        float f10 = height;
        int round2 = Math.round((f10 / 4.0f) * androidx.core.widget.d.d(this.f3153f, (i10 * 4.0f) / f10, 0.5f));
        if (round2 != i10) {
            this.f3153f.finish();
        }
        return i10 - round2;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f3172y.m();
    }

    public boolean j(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return this.f3172y.d(i10, i11, iArr, iArr2, i12);
    }

    public void k(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        this.f3172y.e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i10, int i11) {
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3156i = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        int i10;
        boolean z10;
        int i11 = 0;
        if (motionEvent.getAction() == 8 && !this.f3158k) {
            if (x.e(motionEvent, 2)) {
                i10 = 9;
            } else if (x.e(motionEvent, 4194304)) {
                i10 = 26;
            } else {
                f10 = 0.0f;
                if (f10 != 0.0f) {
                    int verticalScrollFactorCompat = (int) (f10 * getVerticalScrollFactorCompat());
                    int scrollRange = getScrollRange();
                    int scrollY = getScrollY();
                    int i12 = scrollY - verticalScrollFactorCompat;
                    if (i12 < 0) {
                        if (c() && !x.e(motionEvent, 8194)) {
                            androidx.core.widget.d.d(this.f3152e, (-i12) / getHeight(), 0.5f);
                            this.f3152e.onRelease();
                            invalidate();
                            z10 = 1;
                        }
                        z10 = 0;
                    } else if (i12 > scrollRange) {
                        if (c() && !x.e(motionEvent, 8194)) {
                            androidx.core.widget.d.d(this.f3153f, (i12 - scrollRange) / getHeight(), 0.5f);
                            this.f3153f.onRelease();
                            invalidate();
                            i11 = 1;
                        }
                        z10 = i11;
                        i11 = scrollRange;
                    } else {
                        i11 = i12;
                        z10 = 0;
                    }
                    if (i11 == scrollY) {
                        return z10;
                    }
                    super.scrollTo(getScrollX(), i11);
                    return true;
                }
            }
            f10 = motionEvent.getAxisValue(i10);
            if (f10 != 0.0f) {
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f3158k) {
            return true;
        }
        int i10 = action & j3.f23711c;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    int i11 = this.f3165r;
                    if (i11 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i11);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i11 + " in onInterceptTouchEvent");
                        } else {
                            int y10 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y10 - this.f3154g) > this.f3162o && (2 & getNestedScrollAxes()) == 0) {
                                this.f3158k = true;
                                this.f3154g = y10;
                                D();
                                this.f3159l.addMovement(motionEvent);
                                this.f3168u = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i10 != 3) {
                    if (i10 == 6) {
                        J(motionEvent);
                    }
                }
            }
            this.f3158k = false;
            this.f3165r = -1;
            M();
            if (this.f3151d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                k0.j0(this);
            }
            a0(0);
        } else {
            int y11 = (int) motionEvent.getY();
            if (z((int) motionEvent.getX(), y11)) {
                this.f3154g = y11;
                this.f3165r = motionEvent.getPointerId(0);
                B();
                this.f3159l.addMovement(motionEvent);
                this.f3151d.computeScrollOffset();
                if (!Z(motionEvent) && this.f3151d.isFinished()) {
                    z10 = false;
                }
                this.f3158k = z10;
                Y(2, 0);
            } else {
                if (!Z(motionEvent) && this.f3151d.isFinished()) {
                    z10 = false;
                }
                this.f3158k = z10;
                M();
            }
        }
        return this.f3158k;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = 0;
        this.f3155h = false;
        View view = this.f3157j;
        if (view != null && G(view, this)) {
            Q(this.f3157j);
        }
        this.f3157j = null;
        if (!this.f3156i) {
            if (this.f3170w != null) {
                scrollTo(getScrollX(), this.f3170w.f3174a);
                this.f3170w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i14 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int e10 = e(scrollY, paddingTop, i14);
            if (e10 != scrollY) {
                scrollTo(getScrollX(), e10);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3156i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f3160m && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, Ints.MAX_POWER_OF_TWO));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        s((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        I(i13, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View findNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i10) : focusFinder.findNextFocusFromRect(this, rect, i10);
        if (findNextFocus == null || F(findNextFocus)) {
            return false;
        }
        return findNextFocus.requestFocus(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        this.f3170w = dVar;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f3174a = getScrollY();
        return dVar;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        c cVar = this.A;
        if (cVar != null) {
            cVar.a(this, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !H(findFocus, 0, i13)) {
            return;
        }
        findFocus.getDrawingRect(this.f3150c);
        offsetDescendantRectToMyCoords(findFocus, this.f3150c);
        l(g(this.f3150c));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        if (r23.f3151d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        androidx.core.view.k0.j0(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0221, code lost:
    
        if (r23.f3151d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L25;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        EdgeEffect edgeEffect;
        D();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3168u = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(0.0f, this.f3168u);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f3159l;
                velocityTracker.computeCurrentVelocity(1000, this.f3164q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f3165r);
                if (Math.abs(yVelocity) >= this.f3163p) {
                    if (!m(yVelocity)) {
                        int i10 = -yVelocity;
                        float f10 = i10;
                        if (!dispatchNestedPreFling(0.0f, f10)) {
                            dispatchNestedFling(0.0f, f10, true);
                            s(i10);
                        }
                    }
                }
                this.f3165r = -1;
                o();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f3165r);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f3165r + " in onTouchEvent");
                } else {
                    int y10 = (int) motionEvent.getY(findPointerIndex);
                    int i11 = this.f3154g - y10;
                    int N = i11 - N(i11, motionEvent.getX(findPointerIndex));
                    if (!this.f3158k && Math.abs(N) > this.f3162o) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f3158k = true;
                        int i12 = this.f3162o;
                        N = N > 0 ? N - i12 : N + i12;
                    }
                    int i13 = N;
                    if (this.f3158k) {
                        if (j(0, i13, this.f3167t, this.f3166s, 0)) {
                            i13 -= this.f3167t[1];
                            this.f3168u += this.f3166s[1];
                        }
                        int i14 = i13;
                        this.f3154g = y10 - this.f3166s[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z10 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        boolean z11 = K(0, i14, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !y(0);
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.f3167t;
                        iArr[1] = 0;
                        k(0, scrollY2, 0, i14 - scrollY2, this.f3166s, 0, iArr);
                        int i15 = this.f3154g;
                        int i16 = this.f3166s[1];
                        this.f3154g = i15 - i16;
                        this.f3168u += i16;
                        if (z10) {
                            int i17 = i14 - this.f3167t[1];
                            int i18 = scrollY + i17;
                            if (i18 < 0) {
                                androidx.core.widget.d.d(this.f3152e, (-i17) / getHeight(), motionEvent.getX(findPointerIndex) / getWidth());
                                if (!this.f3153f.isFinished()) {
                                    edgeEffect = this.f3153f;
                                    edgeEffect.onRelease();
                                }
                                if (this.f3152e.isFinished() || !this.f3153f.isFinished()) {
                                    k0.j0(this);
                                }
                            } else {
                                if (i18 > scrollRange) {
                                    androidx.core.widget.d.d(this.f3153f, i17 / getHeight(), 1.0f - (motionEvent.getX(findPointerIndex) / getWidth()));
                                    if (!this.f3152e.isFinished()) {
                                        edgeEffect = this.f3152e;
                                        edgeEffect.onRelease();
                                    }
                                }
                                if (this.f3152e.isFinished()) {
                                }
                                k0.j0(this);
                            }
                        }
                        if (z11) {
                            this.f3159l.clear();
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f3158k) {
                    if (getChildCount() > 0) {
                    }
                }
                this.f3165r = -1;
                o();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f3154g = (int) motionEvent.getY(actionIndex);
                this.f3165r = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                J(motionEvent);
                this.f3154g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f3165r));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f3158k && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f3151d.isFinished()) {
                a();
            }
            this.f3154g = (int) motionEvent.getY();
            this.f3165r = motionEvent.getPointerId(0);
            Y(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f3159l;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public boolean p(KeyEvent keyEvent) {
        this.f3150c.setEmpty();
        if (!d()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return !keyEvent.isAltPressed() ? b(33) : v(33);
        }
        if (keyCode == 20) {
            return !keyEvent.isAltPressed() ? b(130) : v(130);
        }
        if (keyCode != 62) {
            return false;
        }
        L(keyEvent.isShiftPressed() ? 33 : 130);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f3155h) {
            this.f3157j = view2;
        } else {
            Q(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return R(rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (z10) {
            M();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f3155h = true;
        super.requestLayout();
    }

    public void s(int i10) {
        if (getChildCount() > 0) {
            this.f3151d.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER, 0, 0);
            O(true);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int e10 = e(i10, width, width2);
            int e11 = e(i11, height, height2);
            if (e10 == getScrollX() && e11 == getScrollY()) {
                return;
            }
            super.scrollTo(e10, e11);
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f3160m) {
            this.f3160m = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f3172y.n(z10);
    }

    public void setOnScrollChangeListener(c cVar) {
        this.A = cVar;
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f3161n = z10;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return Y(i10, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        a0(0);
    }

    public boolean v(int i10) {
        int childCount;
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f3150c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f3150c.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f3150c;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f3150c;
        return P(i10, rect3.top, rect3.bottom);
    }

    public boolean y(int i10) {
        return this.f3172y.l(i10);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w.a.f35309c);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i10);
    }

    @Override // androidx.core.view.a0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        j(i10, i11, iArr, null, i12);
    }

    @Override // androidx.core.view.a0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        I(i13, i14, null);
    }

    @Override // androidx.core.view.a0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        this.f3171x.c(view, view2, i10, i11);
        Y(2, i11);
    }

    @Override // androidx.core.view.a0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    @Override // androidx.core.view.a0
    public void onStopNestedScroll(View view, int i10) {
        this.f3171x.e(view, i10);
        a0(i10);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3150c = new Rect();
        this.f3155h = true;
        this.f3156i = false;
        this.f3157j = null;
        this.f3158k = false;
        this.f3161n = true;
        this.f3165r = -1;
        this.f3166s = new int[2];
        this.f3167t = new int[2];
        this.f3152e = androidx.core.widget.d.a(context, attributeSet);
        this.f3153f = androidx.core.widget.d.a(context, attributeSet);
        this.f3148a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        C();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D, i10, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f3171x = new c0(this);
        this.f3172y = new z(this);
        setNestedScrollingEnabled(true);
        k0.s0(this, C);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i10, layoutParams);
    }

    @Override // androidx.core.view.b0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        I(i13, i14, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }
}
