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
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.p;
import androidx.core.view.accessibility.r;
import androidx.core.view.k;
import androidx.core.view.l;
import androidx.core.view.m;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, ScrollingView {
    private static final float E = (float) (Math.log(0.78d) / Math.log(0.9d));
    private static final a F = new a();
    private static final int[] G = {R.attr.fillViewport};
    private final m A;
    private final l B;
    private float C;
    private OnScrollChangeListener D;

    /* renamed from: b, reason: collision with root package name */
    private final float f3061b;

    /* renamed from: e, reason: collision with root package name */
    private long f3062e;

    /* renamed from: f, reason: collision with root package name */
    private final Rect f3063f;

    /* renamed from: g, reason: collision with root package name */
    private OverScroller f3064g;

    /* renamed from: h, reason: collision with root package name */
    public EdgeEffect f3065h;

    /* renamed from: i, reason: collision with root package name */
    public EdgeEffect f3066i;

    /* renamed from: j, reason: collision with root package name */
    private int f3067j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3068k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f3069l;

    /* renamed from: m, reason: collision with root package name */
    private View f3070m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f3071n;

    /* renamed from: o, reason: collision with root package name */
    private VelocityTracker f3072o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f3073p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3074q;

    /* renamed from: r, reason: collision with root package name */
    private int f3075r;

    /* renamed from: s, reason: collision with root package name */
    private int f3076s;

    /* renamed from: t, reason: collision with root package name */
    private int f3077t;

    /* renamed from: u, reason: collision with root package name */
    private int f3078u;

    /* renamed from: v, reason: collision with root package name */
    private final int[] f3079v;

    /* renamed from: w, reason: collision with root package name */
    private final int[] f3080w;

    /* renamed from: x, reason: collision with root package name */
    private int f3081x;

    /* renamed from: y, reason: collision with root package name */
    private int f3082y;

    /* renamed from: z, reason: collision with root package name */
    private SavedState f3083z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnScrollChangeListener {
        void a(NestedScrollView nestedScrollView, int i6, int i7, int i8, int i9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        public int f3084b;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f3084b + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f3084b);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f3084b = parcel.readInt();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            boolean z6;
            super.f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            if (nestedScrollView.getScrollRange() > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            accessibilityEvent.setScrollable(z6);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            r.a(accessibilityEvent, nestedScrollView.getScrollX());
            r.b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.a
        public void g(View view, p pVar) {
            int scrollRange;
            super.g(view, pVar);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            pVar.b0(ScrollView.class.getName());
            if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                pVar.t0(true);
                if (nestedScrollView.getScrollY() > 0) {
                    pVar.b(p.a.f3003r);
                    pVar.b(p.a.C);
                }
                if (nestedScrollView.getScrollY() < scrollRange) {
                    pVar.b(p.a.f3002q);
                    pVar.b(p.a.E);
                }
            }
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i6, Bundle bundle) {
            if (super.j(view, i6, bundle)) {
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
            if (i6 != 4096) {
                if (i6 != 8192 && i6 != 16908344) {
                    if (i6 != 16908346) {
                        return false;
                    }
                } else {
                    int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (max == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.T(0, max, true);
                    return true;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.T(0, min, true);
            return true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b {
        @DoNotInline
        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, p.a.f14270c);
    }

    private void A() {
        this.f3064g = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3075r = viewConfiguration.getScaledTouchSlop();
        this.f3076s = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3077t = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void B() {
        if (this.f3072o == null) {
            this.f3072o = VelocityTracker.obtain();
        }
    }

    private boolean C(View view) {
        return !E(view, 0, getHeight());
    }

    private static boolean D(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        if ((parent instanceof ViewGroup) && D((View) parent, view2)) {
            return true;
        }
        return false;
    }

    private boolean E(View view, int i6, int i7) {
        view.getDrawingRect(this.f3063f);
        offsetDescendantRectToMyCoords(view, this.f3063f);
        if (this.f3063f.bottom + i6 >= getScrollY() && this.f3063f.top - i6 <= getScrollY() + i7) {
            return true;
        }
        return false;
    }

    private void F(int i6, int i7, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i6);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.B.e(0, scrollY2, 0, i6 - scrollY2, null, i7, iArr);
    }

    private void G(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3078u) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f3067j = (int) motionEvent.getY(i6);
            this.f3078u = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f3072o;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void J() {
        VelocityTracker velocityTracker = this.f3072o;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3072o = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int K(int i6, float f6) {
        float d6;
        int round;
        float width = f6 / getWidth();
        float height = i6 / getHeight();
        float f7 = 0.0f;
        if (d.b(this.f3065h) != 0.0f) {
            d6 = -d.d(this.f3065h, -height, width);
            if (d.b(this.f3065h) == 0.0f) {
                this.f3065h.onRelease();
            }
        } else {
            if (d.b(this.f3066i) != 0.0f) {
                d6 = d.d(this.f3066i, height, 1.0f - width);
                if (d.b(this.f3066i) == 0.0f) {
                    this.f3066i.onRelease();
                }
            }
            round = Math.round(f7 * getHeight());
            if (round != 0) {
                invalidate();
            }
            return round;
        }
        f7 = d6;
        round = Math.round(f7 * getHeight());
        if (round != 0) {
        }
        return round;
    }

    private void L(boolean z6) {
        if (z6) {
            U(2, 1);
        } else {
            W(1);
        }
        this.f3082y = getScrollY();
        ViewCompat.g0(this);
    }

    private boolean M(int i6, int i7, int i8) {
        boolean z6;
        int i9;
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = height + scrollY;
        boolean z7 = false;
        if (i6 == 33) {
            z6 = true;
        } else {
            z6 = false;
        }
        View t6 = t(z6, i7, i8);
        if (t6 == null) {
            t6 = this;
        }
        if (i7 < scrollY || i8 > i10) {
            if (z6) {
                i9 = i7 - scrollY;
            } else {
                i9 = i8 - i10;
            }
            p(i9);
            z7 = true;
        }
        if (t6 != findFocus()) {
            t6.requestFocus(i6);
        }
        return z7;
    }

    private void N(View view) {
        view.getDrawingRect(this.f3063f);
        offsetDescendantRectToMyCoords(view, this.f3063f);
        int f6 = f(this.f3063f);
        if (f6 != 0) {
            scrollBy(0, f6);
        }
    }

    private boolean O(Rect rect, boolean z6) {
        boolean z7;
        int f6 = f(rect);
        if (f6 != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            if (z6) {
                scrollBy(0, f6);
                return z7;
            }
            Q(0, f6);
        }
        return z7;
    }

    private boolean P(EdgeEffect edgeEffect, int i6) {
        if (i6 > 0) {
            return true;
        }
        if (w(-i6) < d.b(edgeEffect) * getHeight()) {
            return true;
        }
        return false;
    }

    private void R(int i6, int i7, int i8, boolean z6) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3062e > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f3064g.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i7 + scrollY, Math.max(0, height - height2))) - scrollY, i8);
            L(z6);
        } else {
            if (!this.f3064g.isFinished()) {
                a();
            }
            scrollBy(i6, i7);
        }
        this.f3062e = AnimationUtils.currentAnimationTimeMillis();
    }

    private boolean V(MotionEvent motionEvent) {
        boolean z6;
        if (d.b(this.f3065h) != 0.0f) {
            d.d(this.f3065h, 0.0f, motionEvent.getX() / getWidth());
            z6 = true;
        } else {
            z6 = false;
        }
        if (d.b(this.f3066i) != 0.0f) {
            d.d(this.f3066i, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            return true;
        }
        return z6;
    }

    private void a() {
        this.f3064g.abortAnimation();
        W(1);
    }

    private boolean c() {
        int overScrollMode = getOverScrollMode();
        if (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) {
            return true;
        }
        return false;
    }

    private boolean d() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    private static int e(int i6, int i7, int i8) {
        if (i7 < i8 && i6 >= 0) {
            if (i7 + i6 > i8) {
                return i8 - i7;
            }
            return i6;
        }
        return 0;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.C == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                this.C = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.C;
    }

    private void p(int i6) {
        if (i6 != 0) {
            if (this.f3074q) {
                Q(0, i6);
            } else {
                scrollBy(0, i6);
            }
        }
    }

    private boolean q(int i6) {
        if (d.b(this.f3065h) != 0.0f) {
            if (P(this.f3065h, i6)) {
                this.f3065h.onAbsorb(i6);
                return true;
            }
            u(-i6);
            return true;
        }
        if (d.b(this.f3066i) != 0.0f) {
            int i7 = -i6;
            if (P(this.f3066i, i7)) {
                this.f3066i.onAbsorb(i7);
                return true;
            }
            u(i7);
            return true;
        }
        return false;
    }

    private void r() {
        this.f3071n = false;
        J();
        W(0);
        this.f3065h.onRelease();
        this.f3066i.onRelease();
    }

    private View t(boolean z6, int i6, int i7) {
        boolean z7;
        boolean z8;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z9 = false;
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = focusables.get(i8);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i6 < bottom && top < i7) {
                if (i6 < top && bottom < i7) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (view == null) {
                    view = view2;
                    z9 = z7;
                } else {
                    if ((z6 && top < view.getTop()) || (!z6 && bottom > view.getBottom())) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (z9) {
                        if (z7) {
                            if (!z8) {
                            }
                            view = view2;
                        }
                    } else if (z7) {
                        view = view2;
                        z9 = true;
                    } else {
                        if (!z8) {
                        }
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    private float w(int i6) {
        double log = Math.log((Math.abs(i6) * 0.35f) / (this.f3061b * 0.015f));
        float f6 = E;
        return (float) (this.f3061b * 0.015f * Math.exp((f6 / (f6 - 1.0d)) * log));
    }

    private boolean y(int i6, int i7) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i7 >= childAt.getTop() - scrollY && i7 < childAt.getBottom() - scrollY && i6 >= childAt.getLeft() && i6 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    private void z() {
        VelocityTracker velocityTracker = this.f3072o;
        if (velocityTracker == null) {
            this.f3072o = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    boolean H(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z6) {
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i14;
        int i15;
        boolean z11;
        boolean z12;
        int i16;
        int overScrollMode = getOverScrollMode();
        if (computeHorizontalScrollRange() > computeHorizontalScrollExtent()) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (computeVerticalScrollRange() > computeVerticalScrollExtent()) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (overScrollMode != 0 && (overScrollMode != 1 || !z7)) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (overScrollMode != 0 && (overScrollMode != 1 || !z8)) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i17 = i8 + i6;
        if (!z9) {
            i14 = 0;
        } else {
            i14 = i12;
        }
        int i18 = i9 + i7;
        if (!z10) {
            i15 = 0;
        } else {
            i15 = i13;
        }
        int i19 = -i14;
        int i20 = i14 + i10;
        int i21 = -i15;
        int i22 = i15 + i11;
        if (i17 > i20) {
            i17 = i20;
            z11 = true;
        } else if (i17 < i19) {
            z11 = true;
            i17 = i19;
        } else {
            z11 = false;
        }
        if (i18 > i22) {
            i18 = i22;
            z12 = true;
        } else if (i18 < i21) {
            z12 = true;
            i18 = i21;
        } else {
            z12 = false;
        }
        if (z12 && !x(1)) {
            int i23 = i17;
            this.f3064g.springBack(i23, i18, 0, 0, 0, getScrollRange());
            i16 = i23;
        } else {
            i16 = i17;
        }
        onOverScrolled(i16, i18, z11, z12);
        if (!z11 && !z12) {
            return false;
        }
        return true;
    }

    public boolean I(int i6) {
        boolean z6;
        if (i6 == 130) {
            z6 = true;
        } else {
            z6 = false;
        }
        int height = getHeight();
        if (z6) {
            this.f3063f.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f3063f;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f3063f.top = getScrollY() - height;
            Rect rect2 = this.f3063f;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f3063f;
        int i7 = rect3.top;
        int i8 = height + i7;
        rect3.bottom = i8;
        return M(i6, i7, i8);
    }

    public final void Q(int i6, int i7) {
        R(i6, i7, 250, false);
    }

    void S(int i6, int i7, int i8, boolean z6) {
        R(i6 - getScrollX(), i7 - getScrollY(), i8, z6);
    }

    void T(int i6, int i7, boolean z6) {
        S(i6, i7, 250, z6);
    }

    public boolean U(int i6, int i7) {
        return this.B.p(i6, i7);
    }

    public void W(int i6) {
        this.B.r(i6);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public boolean b(int i6) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i6);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus != null && E(findNextFocus, maxScrollAmount, getHeight())) {
            findNextFocus.getDrawingRect(this.f3063f);
            offsetDescendantRectToMyCoords(findNextFocus, this.f3063f);
            p(f(this.f3063f));
            findNextFocus.requestFocus(i6);
        } else {
            if (i6 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i6 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i6 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            p(maxScrollAmount);
        }
        if (findFocus != null && findFocus.isFocused() && C(findFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
            return true;
        }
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
        int i6;
        if (this.f3064g.isFinished()) {
            return;
        }
        this.f3064g.computeScrollOffset();
        int currY = this.f3064g.getCurrY();
        int g6 = g(currY - this.f3082y);
        this.f3082y = currY;
        int[] iArr = this.f3080w;
        iArr[1] = 0;
        h(0, g6, iArr, null, 1);
        int i7 = g6 - this.f3080w[1];
        int scrollRange = getScrollRange();
        if (i7 != 0) {
            int scrollY = getScrollY();
            H(0, i7, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            i6 = scrollRange;
            int scrollY2 = getScrollY() - scrollY;
            int i8 = i7 - scrollY2;
            int[] iArr2 = this.f3080w;
            iArr2[1] = 0;
            i(0, scrollY2, 0, i8, this.f3079v, 1, iArr2);
            i7 = i8 - this.f3080w[1];
        } else {
            i6 = scrollRange;
        }
        if (i7 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && i6 > 0)) {
                if (i7 < 0) {
                    if (this.f3065h.isFinished()) {
                        this.f3065h.onAbsorb((int) this.f3064g.getCurrVelocity());
                    }
                } else if (this.f3066i.isFinished()) {
                    this.f3066i.onAbsorb((int) this.f3064g.getCurrVelocity());
                }
            }
            a();
        }
        if (!this.f3064g.isFinished()) {
            ViewCompat.g0(this);
        } else {
            W(1);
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
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        if (scrollY > max) {
            return bottom + (scrollY - max);
        }
        return bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !s(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f6, float f7, boolean z6) {
        return this.B.a(f6, f7, z6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f6, float f7) {
        return this.B.b(f6, f7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return h(i6, i7, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return this.B.f(i6, i7, i8, i9, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        int scrollY = getScrollY();
        int i7 = 0;
        if (!this.f3065h.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                i6 = getPaddingLeft();
            } else {
                i6 = 0;
            }
            if (b.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                min += getPaddingTop();
            }
            canvas.translate(i6, min);
            this.f3065h.setSize(width, height);
            if (this.f3065h.draw(canvas)) {
                ViewCompat.g0(this);
            }
            canvas.restoreToCount(save);
        }
        if (!this.f3066i.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (b.a(this)) {
                width2 -= getPaddingLeft() + getPaddingRight();
                i7 = getPaddingLeft();
            }
            if (b.a(this)) {
                height2 -= getPaddingTop() + getPaddingBottom();
                max -= getPaddingBottom();
            }
            canvas.translate(i7 - width2, max);
            canvas.rotate(180.0f, width2, 0.0f);
            this.f3066i.setSize(width2, height2);
            if (this.f3066i.draw(canvas)) {
                ViewCompat.g0(this);
            }
            canvas.restoreToCount(save2);
        }
    }

    protected int f(Rect rect) {
        int i6;
        int i7;
        int i8;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i9 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        if (rect.bottom < childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin) {
            i6 = i9 - verticalFadingEdgeLength;
        } else {
            i6 = i9;
        }
        int i10 = rect.bottom;
        if (i10 > i6 && rect.top > scrollY) {
            if (rect.height() > height) {
                i8 = rect.top - scrollY;
            } else {
                i8 = rect.bottom - i6;
            }
            return Math.min(i8, (childAt.getBottom() + layoutParams.bottomMargin) - i9);
        }
        if (rect.top >= scrollY || i10 >= i6) {
            return 0;
        }
        if (rect.height() > height) {
            i7 = 0 - (i6 - rect.bottom);
        } else {
            i7 = 0 - (scrollY - rect.top);
        }
        return Math.max(i7, -getScrollY());
    }

    int g(int i6) {
        int height = getHeight();
        if (i6 > 0 && d.b(this.f3065h) != 0.0f) {
            int round = Math.round(((-height) / 4.0f) * d.d(this.f3065h, ((-i6) * 4.0f) / height, 0.5f));
            if (round != i6) {
                this.f3065h.finish();
            }
            return i6 - round;
        }
        if (i6 < 0 && d.b(this.f3066i) != 0.0f) {
            float f6 = height;
            int round2 = Math.round((f6 / 4.0f) * d.d(this.f3066i, (i6 * 4.0f) / f6, 0.5f));
            if (round2 != i6) {
                this.f3066i.finish();
            }
            return i6 - round2;
        }
        return i6;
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
        return this.A.a();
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

    public boolean h(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        return this.B.d(i6, i7, iArr, iArr2, i8);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return x(0);
    }

    public void i(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        this.B.e(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.B.l();
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void j(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        F(i9, i10, iArr);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void k(View view, int i6, int i7, int i8, int i9, int i10) {
        F(i9, i10, null);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean l(View view, View view2, int i6, int i7) {
        if ((i6 & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void m(View view, View view2, int i6, int i7) {
        this.A.c(view, view2, i6, i7);
        U(2, i7);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i6, int i7) {
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void n(View view, int i6) {
        this.A.e(view, i6);
        W(i6);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void o(View view, int i6, int i7, int[] iArr, int i8) {
        h(i6, i7, iArr, null, i8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3069l = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f6;
        boolean z6;
        int i6 = 0;
        if (motionEvent.getAction() == 8 && !this.f3071n) {
            if (k.a(motionEvent, 2)) {
                f6 = motionEvent.getAxisValue(9);
            } else if (k.a(motionEvent, 4194304)) {
                f6 = motionEvent.getAxisValue(26);
            } else {
                f6 = 0.0f;
            }
            if (f6 != 0.0f) {
                int verticalScrollFactorCompat = (int) (f6 * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i7 = scrollY - verticalScrollFactorCompat;
                if (i7 < 0) {
                    if (c() && !k.a(motionEvent, 8194)) {
                        d.d(this.f3065h, (-i7) / getHeight(), 0.5f);
                        this.f3065h.onRelease();
                        invalidate();
                        z6 = 1;
                    } else {
                        z6 = 0;
                    }
                } else if (i7 > scrollRange) {
                    if (c() && !k.a(motionEvent, 8194)) {
                        d.d(this.f3066i, (i7 - scrollRange) / getHeight(), 0.5f);
                        this.f3066i.onRelease();
                        invalidate();
                        i6 = 1;
                    }
                    z6 = i6;
                    i6 = scrollRange;
                } else {
                    z6 = 0;
                    i6 = i7;
                }
                if (i6 != scrollY) {
                    super.scrollTo(getScrollX(), i6);
                    return true;
                }
                return z6;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z6 = true;
        if (action == 2 && this.f3071n) {
            return true;
        }
        int i6 = action & 255;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 6) {
                            G(motionEvent);
                        }
                    }
                } else {
                    int i7 = this.f3078u;
                    if (i7 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i7);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i7 + " in onInterceptTouchEvent");
                        } else {
                            int y6 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y6 - this.f3067j) > this.f3075r && (2 & getNestedScrollAxes()) == 0) {
                                this.f3071n = true;
                                this.f3067j = y6;
                                B();
                                this.f3072o.addMovement(motionEvent);
                                this.f3081x = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                }
            }
            this.f3071n = false;
            this.f3078u = -1;
            J();
            if (this.f3064g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                ViewCompat.g0(this);
            }
            W(0);
        } else {
            int y7 = (int) motionEvent.getY();
            if (!y((int) motionEvent.getX(), y7)) {
                if (!V(motionEvent) && this.f3064g.isFinished()) {
                    z6 = false;
                }
                this.f3071n = z6;
                J();
            } else {
                this.f3067j = y7;
                this.f3078u = motionEvent.getPointerId(0);
                z();
                this.f3072o.addMovement(motionEvent);
                this.f3064g.computeScrollOffset();
                if (!V(motionEvent) && this.f3064g.isFinished()) {
                    z6 = false;
                }
                this.f3071n = z6;
                U(2, 0);
            }
        }
        return this.f3071n;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        int i10 = 0;
        this.f3068k = false;
        View view = this.f3070m;
        if (view != null && D(view, this)) {
            N(this.f3070m);
        }
        this.f3070m = null;
        if (!this.f3069l) {
            if (this.f3083z != null) {
                scrollTo(getScrollX(), this.f3083z.f3084b);
                this.f3083z = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i10 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int e6 = e(scrollY, paddingTop, i10);
            if (e6 != scrollY) {
                scrollTo(getScrollX(), e6);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3069l = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f3073p && View.MeasureSpec.getMode(i7) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z6) {
        if (!z6) {
            dispatchNestedFling(0.0f, f7, true);
            u((int) f7);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return dispatchNestedPreFling(f6, f7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        o(view, i6, i7, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        F(i9, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        m(view, view2, i6, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i6, int i7, boolean z6, boolean z7) {
        super.scrollTo(i6, i7);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i6, Rect rect) {
        View findNextFocusFromRect;
        if (i6 == 2) {
            i6 = 130;
        } else if (i6 == 1) {
            i6 = 33;
        }
        if (rect == null) {
            findNextFocusFromRect = FocusFinder.getInstance().findNextFocus(this, null, i6);
        } else {
            findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i6);
        }
        if (findNextFocusFromRect == null || C(findNextFocusFromRect)) {
            return false;
        }
        return findNextFocusFromRect.requestFocus(i6, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f3083z = savedState;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3084b = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i6, int i7, int i8, int i9) {
        super.onScrollChanged(i6, i7, i8, i9);
        OnScrollChangeListener onScrollChangeListener = this.D;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.a(this, i6, i7, i8, i9);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && E(findFocus, 0, i9)) {
            findFocus.getDrawingRect(this.f3063f);
            offsetDescendantRectToMyCoords(findFocus, this.f3063f);
            p(f(this.f3063f));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        return l(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        n(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01c5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean z6;
        boolean z7;
        B();
        int actionMasked = motionEvent.getActionMasked();
        boolean z8 = false;
        if (actionMasked == 0) {
            this.f3081x = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(0.0f, this.f3081x);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                G(motionEvent);
                                this.f3067j = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f3078u));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.f3067j = (int) motionEvent.getY(actionIndex);
                            this.f3078u = motionEvent.getPointerId(actionIndex);
                        }
                    } else {
                        if (this.f3071n && getChildCount() > 0 && this.f3064g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            ViewCompat.g0(this);
                        }
                        this.f3078u = -1;
                        r();
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f3078u);
                    if (findPointerIndex == -1) {
                        Log.e("NestedScrollView", "Invalid pointerId=" + this.f3078u + " in onTouchEvent");
                    } else {
                        int y6 = (int) motionEvent.getY(findPointerIndex);
                        int i6 = this.f3067j - y6;
                        int K = i6 - K(i6, motionEvent.getX(findPointerIndex));
                        if (!this.f3071n && Math.abs(K) > this.f3075r) {
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f3071n = true;
                            K = K > 0 ? K - this.f3075r : K + this.f3075r;
                        }
                        int i7 = K;
                        if (this.f3071n) {
                            if (h(0, i7, this.f3080w, this.f3079v, 0)) {
                                i7 -= this.f3080w[1];
                                this.f3081x += this.f3079v[1];
                            }
                            this.f3067j = y6 - this.f3079v[1];
                            int scrollY = getScrollY();
                            int scrollRange = getScrollRange();
                            int overScrollMode = getOverScrollMode();
                            if (overScrollMode != 0 && (overScrollMode != 1 || scrollRange <= 0)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            int i8 = i7;
                            if (H(0, i7, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !x(0)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            int scrollY2 = getScrollY() - scrollY;
                            int[] iArr = this.f3080w;
                            iArr[1] = 0;
                            i(0, scrollY2, 0, i8 - scrollY2, this.f3079v, 0, iArr);
                            int i9 = this.f3067j;
                            int i10 = this.f3079v[1];
                            this.f3067j = i9 - i10;
                            this.f3081x += i10;
                            if (z6) {
                                int i11 = i8 - this.f3080w[1];
                                int i12 = scrollY + i11;
                                if (i12 < 0) {
                                    d.d(this.f3065h, (-i11) / getHeight(), motionEvent.getX(findPointerIndex) / getWidth());
                                    if (!this.f3066i.isFinished()) {
                                        this.f3066i.onRelease();
                                    }
                                } else if (i12 > scrollRange) {
                                    d.d(this.f3066i, i11 / getHeight(), 1.0f - (motionEvent.getX(findPointerIndex) / getWidth()));
                                    if (!this.f3065h.isFinished()) {
                                        this.f3065h.onRelease();
                                    }
                                }
                                if (!this.f3065h.isFinished() || !this.f3066i.isFinished()) {
                                    ViewCompat.g0(this);
                                    if (z8) {
                                        this.f3072o.clear();
                                    }
                                }
                            }
                            z8 = z7;
                            if (z8) {
                            }
                        }
                    }
                }
            } else {
                VelocityTracker velocityTracker = this.f3072o;
                velocityTracker.computeCurrentVelocity(1000, this.f3077t);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f3078u);
                if (Math.abs(yVelocity) >= this.f3076s) {
                    if (!q(yVelocity)) {
                        int i13 = -yVelocity;
                        float f6 = i13;
                        if (!dispatchNestedPreFling(0.0f, f6)) {
                            dispatchNestedFling(0.0f, f6, true);
                            u(i13);
                        }
                    }
                } else if (this.f3064g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    ViewCompat.g0(this);
                }
                this.f3078u = -1;
                r();
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f3071n && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f3064g.isFinished()) {
                a();
            }
            this.f3067j = (int) motionEvent.getY();
            this.f3078u = motionEvent.getPointerId(0);
            U(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f3072o;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f3068k) {
            N(view2);
        } else {
            this.f3070m = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z6) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return O(rect, z6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z6) {
        if (z6) {
            J();
        }
        super.requestDisallowInterceptTouchEvent(z6);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f3068k = true;
        super.requestLayout();
    }

    public boolean s(KeyEvent keyEvent) {
        this.f3063f.setEmpty();
        int i6 = 130;
        if (!d()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View findFocus = findFocus();
                if (findFocus == this) {
                    findFocus = null;
                }
                View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
                if (findNextFocus != null && findNextFocus != this && findNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 19) {
                if (keyCode != 20) {
                    if (keyCode == 62) {
                        if (keyEvent.isShiftPressed()) {
                            i6 = 33;
                        }
                        I(i6);
                        return false;
                    }
                } else {
                    if (!keyEvent.isAltPressed()) {
                        return b(130);
                    }
                    return v(130);
                }
            } else {
                if (!keyEvent.isAltPressed()) {
                    return b(33);
                }
                return v(33);
            }
        }
        return false;
    }

    @Override // android.view.View
    public void scrollTo(int i6, int i7) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int e6 = e(i6, width, width2);
            int e7 = e(i7, height, height2);
            if (e6 != getScrollX() || e7 != getScrollY()) {
                super.scrollTo(e6, e7);
            }
        }
    }

    public void setFillViewport(boolean z6) {
        if (z6 != this.f3073p) {
            this.f3073p = z6;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z6) {
        this.B.m(z6);
    }

    public void setOnScrollChangeListener(@Nullable OnScrollChangeListener onScrollChangeListener) {
        this.D = onScrollChangeListener;
    }

    public void setSmoothScrollingEnabled(boolean z6) {
        this.f3074q = z6;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i6) {
        return U(i6, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        W(0);
    }

    public void u(int i6) {
        if (getChildCount() > 0) {
            this.f3064g.fling(getScrollX(), getScrollY(), 0, i6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            L(true);
        }
    }

    public boolean v(int i6) {
        boolean z6;
        int childCount;
        if (i6 == 130) {
            z6 = true;
        } else {
            z6 = false;
        }
        int height = getHeight();
        Rect rect = this.f3063f;
        rect.top = 0;
        rect.bottom = height;
        if (z6 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f3063f.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f3063f;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f3063f;
        return M(i6, rect3.top, rect3.bottom);
    }

    public boolean x(int i6) {
        return this.B.k(i6);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f3063f = new Rect();
        this.f3068k = true;
        this.f3069l = false;
        this.f3070m = null;
        this.f3071n = false;
        this.f3074q = true;
        this.f3078u = -1;
        this.f3079v = new int[2];
        this.f3080w = new int[2];
        this.f3065h = d.a(context, attributeSet);
        this.f3066i = d.a(context, attributeSet);
        this.f3061b = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        A();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, G, i6, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.A = new m(this);
        this.B = new l(this);
        setNestedScrollingEnabled(true);
        ViewCompat.p0(this, F);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6) {
        if (getChildCount() <= 0) {
            super.addView(view, i6);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i6, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
