package androidx.core.widget;

import B.l;
import E.z;
import E0.C0580a;
import E0.C0586g;
import E0.C0599u;
import E0.E;
import E0.F;
import E0.InterfaceC0587h;
import E0.InterfaceC0596q;
import E0.InterfaceC0598t;
import E0.L;
import E0.P;
import E0.V;
import E0.r;
import F0.h;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC0598t, InterfaceC0596q {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final float f14571C = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final a f14572D = new a();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f14573E = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public d f14574A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0586g f14575B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f14578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OverScroller f14579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final EdgeEffect f14580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final EdgeEffect f14581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f14585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f14587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14588m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f14589n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f14590o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f14591p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f14592q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f14593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f14594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f14595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f14596u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f14597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e f14598w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0599u f14599x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final r f14600y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f14601z;

    public static class a extends C0580a {
        @Override // E0.C0580a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            super.c(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
        }

        @Override // E0.C0580a
        public final void d(View view, h hVar) {
            int scrollRange;
            View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
            AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityNodeInfo.setClassName(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            accessibilityNodeInfo.setScrollable(true);
            if (nestedScrollView.getScrollY() > 0) {
                hVar.b(h.a.f1947g);
                hVar.b(h.a.f1951k);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                hVar.b(h.a.f1946f);
                hVar.b(h.a.f1952l);
            }
        }

        @Override // E0.C0580a
        public final boolean g(View view, int i10, Bundle bundle) {
            if (super.g(view, i10, bundle)) {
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
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.v(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                    return true;
                }
                if (i10 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.v(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
            return true;
        }
    }

    public static class b {
        private b() {
        }

        public static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    public class c implements InterfaceC0587h {
        public c() {
        }
    }

    public interface d {
    }

    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14603a;

        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e(Parcel parcel) {
            super(parcel);
            this.f14603a = parcel.readInt();
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return p183l7.h.g(sb2, this.f14603a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f14603a);
        }
    }

    public NestedScrollView(@NonNull Context context) {
        this(context, null);
    }

    public NestedScrollView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.nestedScrollViewStyle);
    }

    public NestedScrollView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14578c = new Rect();
        this.f14583h = true;
        this.f14584i = false;
        this.f14585j = null;
        this.f14586k = false;
        this.f14589n = true;
        this.f14593r = -1;
        this.f14594s = new int[2];
        this.f14595t = new int[2];
        this.f14575B = new C0586g(getContext(), new c());
        int i11 = Build.VERSION.SDK_INT;
        this.f14580e = i11 >= 31 ? K0.d.b.a(context, attributeSet) : new EdgeEffect(context);
        this.f14581f = i11 >= 31 ? K0.d.b.a(context, attributeSet) : new EdgeEffect(context);
        this.f14576a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f14579d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f14590o = viewConfiguration.getScaledTouchSlop();
        this.f14591p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f14592q = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f14573E, i10, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f14599x = new C0599u(this);
        this.f14600y = new r(this);
        setNestedScrollingEnabled(true);
        L.n(this, f14572D);
    }

    public static boolean g(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && g((View) parent, nestedScrollView);
    }

    public final boolean a(int i10) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !h(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            t(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f14578c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            t(b(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i10);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && !h(viewFindFocus, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final void addView(@NonNull View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i10, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }

    public final int b(Rect rect) {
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

    public final boolean c(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        return this.f14600y.c(i10, i11, i12, iArr, null);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i10;
        int scrollRange;
        int overScrollMode;
        if (this.f14579d.isFinished()) {
            return;
        }
        this.f14579d.computeScrollOffset();
        int currY = this.f14579d.getCurrY();
        int i11 = currY - this.f14597v;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f14581f;
        EdgeEffect edgeEffect2 = this.f14580e;
        if (i11 <= 0 || K0.d.a(edgeEffect2) == 0.0f) {
            if (i11 < 0 && K0.d.a(edgeEffect) != 0.0f) {
                float f10 = height;
                iRound = Math.round(K0.d.b(edgeEffect, (i11 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
                if (iRound != i11) {
                    edgeEffect.finish();
                }
            }
            this.f14597v = currY;
            iArr = this.f14595t;
            iArr[1] = 0;
            c(0, i11, 1, iArr, null);
            i10 = i11 - iArr[1];
            scrollRange = getScrollRange();
            if (i10 != 0) {
                int scrollY = getScrollY();
                q(i10, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i12 = i10 - scrollY2;
                iArr[1] = 0;
                this.f14600y.d(0, scrollY2, 0, i12, this.f14594s, 1, iArr);
                i10 = i12 - iArr[1];
            }
            if (i10 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i10 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.f14579d.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f14579d.getCurrVelocity());
                    }
                }
                this.f14579d.abortAnimation();
                y(1);
            }
            if (this.f14579d.isFinished()) {
                y(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(K0.d.b(edgeEffect2, ((-i11) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i11) {
            edgeEffect2.finish();
        }
        i11 -= iRound;
        this.f14597v = currY;
        iArr = this.f14595t;
        iArr[1] = 0;
        c(0, i11, 1, iArr, null);
        i10 = i11 - iArr[1];
        scrollRange = getScrollRange();
        if (i10 != 0) {
            int scrollY3 = getScrollY();
            q(i10, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i13 = i10 - scrollY4;
            iArr[1] = 0;
            this.f14600y.d(0, scrollY4, 0, i13, this.f14594s, 1, iArr);
            i10 = i13 - iArr[1];
        }
        if (i10 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i10 < 0) {
                    if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.f14579d.getCurrVelocity());
                    }
                } else if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.f14579d.getCurrVelocity());
                }
            } else if (i10 < 0) {
                if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.f14579d.getCurrVelocity());
                }
            } else if (edgeEffect.isFinished()) {
                edgeEffect.onAbsorb((int) this.f14579d.getCurrVelocity());
            }
            this.f14579d.abortAnimation();
            y(1);
        }
        if (this.f14579d.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            y(1);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public final boolean d(@NonNull KeyEvent keyEvent) {
        this.f14578c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return keyEvent.isAltPressed() ? f(33) : a(33);
                }
                if (keyCode == 20) {
                    return keyEvent.isAltPressed() ? f(130) : a(130);
                }
                if (keyCode == 62) {
                    r(keyEvent.isShiftPressed() ? 33 : 130);
                    return false;
                }
                if (keyCode == 92) {
                    return f(33);
                }
                if (keyCode == 93) {
                    return f(130);
                }
                if (keyCode == 122) {
                    r(33);
                    return false;
                }
                if (keyCode != 123) {
                    return false;
                }
                r(130);
                return false;
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4) {
            return false;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
        return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || d(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f14600y.a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f14600y.b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f14600y.c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f14600y.d(i10, i11, i12, i13, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f14580e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (b.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f14581f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (b.a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (b.a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    public final void e(int i10) {
        if (getChildCount() > 0) {
            this.f14579d.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            w(2, 1);
            this.f14597v = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    public final boolean f(int i10) {
        int childCount;
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f14578c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return s(i10, rect.top, rect.bottom);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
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
        C0599u c0599u = this.f14599x;
        return c0599u.f1612b | c0599u.f1611a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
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

    public float getVerticalScrollFactorCompat() {
        if (this.f14601z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f14601z = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f14601z;
    }

    public final boolean h(View view, int i10, int i11) {
        Rect rect = this.f14578c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i10 >= getScrollY() && rect.top - i10 <= getScrollY() + i11;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f14600y.f(0);
    }

    public final void i(int i10, int i11, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f14600y.d(0, scrollY2, 0, i10 - scrollY2, null, i11, iArr);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f14600y.f1609d;
    }

    @Override // E0.InterfaceC0597s
    public final void j(int i10, @NonNull View view) {
        C0599u c0599u = this.f14599x;
        if (i10 == 1) {
            c0599u.f1612b = 0;
        } else {
            c0599u.f1611a = 0;
        }
        y(i10);
    }

    @Override // E0.InterfaceC0598t
    public final void k(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        i(i13, i14, iArr);
    }

    @Override // E0.InterfaceC0597s
    public final void l(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
        i(i13, i14, null);
    }

    @Override // E0.InterfaceC0597s
    public final boolean m(@NonNull View view, @NonNull View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(@NonNull View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // E0.InterfaceC0597s
    public final void n(@NonNull View view, @NonNull View view2, int i10, int i11) {
        C0599u c0599u = this.f14599x;
        if (i11 == 1) {
            c0599u.f1612b = i10;
        } else {
            c0599u.f1611a = i10;
        }
        w(2, i11);
    }

    @Override // E0.InterfaceC0597s
    public final void o(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        c(i10, i11, i12, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f14584i = false;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01de  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(@NonNull MotionEvent motionEvent) {
        float axisValue;
        int i10;
        int width;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        int dimensionPixelSize;
        char c10;
        boolean z10;
        VelocityTracker velocityTracker;
        float yVelocity;
        float f10;
        long j10;
        float fSqrt;
        int i11;
        int i12;
        if (motionEvent.getAction() != 8 || this.f14586k) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            i10 = 9;
            axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            axisValue = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            i10 = 26;
        } else {
            axisValue = 0.0f;
            i10 = 0;
            width = 0;
        }
        if (axisValue == 0.0f) {
            return false;
        }
        t(-((int) (getVerticalScrollFactorCompat() * axisValue)), width, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i10 == 0) {
            return true;
        }
        C0586g c0586g = this.f14575B;
        c0586g.getClass();
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i13 = c0586g.f1588h;
        int[] iArr = c0586g.f1590j;
        if (i13 == source && c0586g.f1589i == deviceId && c0586g.f1587g == i10) {
            c10 = 0;
            z10 = false;
        } else {
            ((l) c0586g.f1583c).getClass();
            Context context = c0586g.f1581a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            int source2 = motionEvent.getSource();
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 34) {
                scaledMinimumFlingVelocity = P.b(viewConfiguration, deviceId2, i10, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device == null || device.getMotionRange(i10, source2) == null) {
                    scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                } else {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i10 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier == -1) {
                        scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    }
                }
            }
            iArr[0] = scaledMinimumFlingVelocity;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i14 >= 34) {
                scaledMaximumFlingVelocity = P.a(viewConfiguration, deviceId3, i10, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                int i15 = Integer.MIN_VALUE;
                if ((device2 == null || device2.getMotionRange(i10, source3) == null) ? false : true) {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i10 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 != -1) {
                        if (identifier2 != 0 && (dimensionPixelSize = resources2.getDimensionPixelSize(identifier2)) >= 0) {
                            i15 = dimensionPixelSize;
                        }
                        scaledMaximumFlingVelocity = i15;
                    } else {
                        scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                    }
                } else {
                    scaledMaximumFlingVelocity = i15;
                }
            }
            iArr[1] = scaledMaximumFlingVelocity;
            c0586g.f1588h = source;
            c0586g.f1589i = deviceId;
            c0586g.f1587g = i10;
            c10 = 0;
            z10 = true;
        }
        if (iArr[c10] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker2 = c0586g.f1585e;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                c0586g.f1585e = null;
            }
        } else {
            if (c0586g.f1585e == null) {
                c0586g.f1585e = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker3 = c0586g.f1585e;
            ((z) c0586g.f1584d).getClass();
            Map<VelocityTracker, F> map = E.f1463a;
            velocityTracker3.addMovement(motionEvent);
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map<VelocityTracker, F> map2 = E.f1463a;
                if (!map2.containsKey(velocityTracker3)) {
                    map2.put(velocityTracker3, new F());
                }
                F f11 = map2.get(velocityTracker3);
                f11.getClass();
                long eventTime = motionEvent.getEventTime();
                int i16 = f11.f1467d;
                long[] jArr = f11.f1465b;
                if (i16 != 0 && eventTime - jArr[f11.f1468e] > 40) {
                    f11.f1467d = 0;
                    f11.f1466c = 0.0f;
                }
                int i17 = (f11.f1468e + 1) % 20;
                f11.f1468e = i17;
                int i18 = f11.f1467d;
                if (i18 != 20) {
                    f11.f1467d = i18 + 1;
                }
                f11.f1464a[i17] = motionEvent.getAxisValue(26);
                jArr[f11.f1468e] = eventTime;
            }
            velocityTracker3.computeCurrentVelocity(1000, Float.MAX_VALUE);
            F f12 = E.f1463a.get(velocityTracker3);
            if (f12 != null) {
                int i19 = f12.f1467d;
                if (i19 < 2) {
                    velocityTracker = velocityTracker3;
                    i11 = 1000;
                    fSqrt = 0.0f;
                } else {
                    int i20 = f12.f1468e;
                    int i21 = ((i20 + 20) - (i19 - 1)) % 20;
                    long[] jArr2 = f12.f1465b;
                    long j11 = jArr2[i20];
                    while (true) {
                        j10 = jArr2[i21];
                        if (j11 - j10 <= 100) {
                            break;
                        }
                        f12.f1467d--;
                        i21 = (i21 + 1) % 20;
                    }
                    int i22 = f12.f1467d;
                    if (i22 < 2) {
                        velocityTracker = velocityTracker3;
                        i11 = 1000;
                        fSqrt = 0.0f;
                    } else {
                        float[] fArr = f12.f1464a;
                        if (i22 == 2) {
                            int i23 = (i21 + 1) % 20;
                            long j12 = jArr2[i23];
                            if (j10 == j12) {
                                velocityTracker = velocityTracker3;
                                i11 = 1000;
                                fSqrt = 0.0f;
                            } else {
                                velocityTracker = velocityTracker3;
                                i11 = 1000;
                                fSqrt = fArr[i23] / (j12 - j10);
                            }
                        } else {
                            float f13 = 0.0f;
                            int i24 = 0;
                            int i25 = 0;
                            while (true) {
                                if (i24 >= f12.f1467d - 1) {
                                    break;
                                }
                                int i26 = i24 + i21;
                                long j13 = jArr2[i26 % 20];
                                int i27 = (i26 + 1) % 20;
                                if (jArr2[i27] == j13) {
                                    i12 = 1;
                                } else {
                                    i25++;
                                    float fSqrt2 = (f13 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f13) * 2.0f));
                                    float f14 = fArr[i27] / (jArr2[i27] - j13);
                                    float fAbs = (Math.abs(f14) * (f14 - fSqrt2)) + f13;
                                    i12 = 1;
                                    if (i25 == 1) {
                                        fAbs *= 0.5f;
                                    }
                                    f13 = fAbs;
                                }
                                i24 += i12;
                                velocityTracker3 = velocityTracker3;
                            }
                            velocityTracker = velocityTracker3;
                            fSqrt = ((float) Math.sqrt(Math.abs(f13) * 2.0f)) * (f13 < 0.0f ? -1.0f : 1.0f);
                            i11 = 1000;
                        }
                    }
                }
                float f15 = fSqrt * i11;
                f12.f1466c = f15;
                if (f15 < (-Math.abs(Float.MAX_VALUE))) {
                    f12.f1466c = -Math.abs(Float.MAX_VALUE);
                } else if (f12.f1466c > Math.abs(Float.MAX_VALUE)) {
                    f12.f1466c = Math.abs(Float.MAX_VALUE);
                }
            } else {
                velocityTracker = velocityTracker3;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                yVelocity = E.a.a(velocityTracker, i10);
            } else {
                VelocityTracker velocityTracker4 = velocityTracker;
                if (i10 == 0) {
                    yVelocity = velocityTracker4.getXVelocity();
                } else if (i10 == 1) {
                    yVelocity = velocityTracker4.getYVelocity();
                } else {
                    F f16 = E.f1463a.get(velocityTracker4);
                    yVelocity = (f16 == null || i10 != 26) ? 0.0f : f16.f1466c;
                }
            }
            c cVar = (c) c0586g.f1582b;
            float f17 = yVelocity * (-NestedScrollView.this.getVerticalScrollFactorCompat());
            float fSignum = Math.signum(f17);
            NestedScrollView nestedScrollView = NestedScrollView.this;
            if (z10 || (fSignum != Math.signum(c0586g.f1586f) && fSignum != 0.0f)) {
                nestedScrollView.f14579d.abortAnimation();
            }
            if (Math.abs(f17) >= iArr[0]) {
                int i28 = iArr[1];
                float fMax = Math.max(-i28, Math.min(f17, i28));
                if (fMax == 0.0f) {
                    f10 = 0.0f;
                } else {
                    nestedScrollView.f14579d.abortAnimation();
                    nestedScrollView.e((int) fMax);
                    f10 = fMax;
                }
                c0586g.f1586f = f10;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f14586k) {
            return true;
        }
        int i10 = action & C2606t1.f25309c;
        if (i10 == 0) {
            int y10 = (int) motionEvent.getY();
            int x10 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y10 < childAt.getTop() - scrollY || y10 >= childAt.getBottom() - scrollY || x10 < childAt.getLeft() || x10 >= childAt.getRight()) {
                    if (!x(motionEvent) && this.f14579d.isFinished()) {
                        z10 = false;
                    }
                    this.f14586k = z10;
                    velocityTracker = this.f14587l;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f14587l = null;
                    }
                } else {
                    this.f14582g = y10;
                    this.f14593r = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f14587l;
                    if (velocityTracker3 == null) {
                        this.f14587l = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f14587l.addMovement(motionEvent);
                    this.f14579d.computeScrollOffset();
                    if (!x(motionEvent) && this.f14579d.isFinished()) {
                        z10 = false;
                    }
                    this.f14586k = z10;
                    w(2, 0);
                }
            } else {
                if (!x(motionEvent)) {
                    z10 = false;
                }
                this.f14586k = z10;
                velocityTracker = this.f14587l;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f14587l = null;
                }
            }
        } else if (i10 == 1) {
            this.f14586k = false;
            this.f14593r = -1;
            velocityTracker2 = this.f14587l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f14587l = null;
            }
            if (this.f14579d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            y(0);
        } else if (i10 == 2) {
            int i11 = this.f14593r;
            if (i11 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i11);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i11 + " in onInterceptTouchEvent");
                } else {
                    int y11 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y11 - this.f14582g) > this.f14590o && (2 & getNestedScrollAxes()) == 0) {
                        this.f14586k = true;
                        this.f14582g = y11;
                        if (this.f14587l == null) {
                            this.f14587l = VelocityTracker.obtain();
                        }
                        this.f14587l.addMovement(motionEvent);
                        this.f14596u = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i10 == 3) {
            this.f14586k = false;
            this.f14593r = -1;
            velocityTracker2 = this.f14587l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f14587l = null;
            }
            if (this.f14579d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            y(0);
        } else if (i10 == 6) {
            p(motionEvent);
        }
        return this.f14586k;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredHeight;
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = 0;
        this.f14583h = false;
        View view = this.f14585j;
        if (view != null && g(view, this)) {
            View view2 = this.f14585j;
            Rect rect = this.f14578c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        this.f14585j = null;
        if (!this.f14584i) {
            if (this.f14598w != null) {
                scrollTo(getScrollX(), this.f14598w.f14603a);
                this.f14598w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i14 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i14 != scrollY) {
                scrollTo(getScrollX(), i14);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f14584i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f14588m && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        e((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return this.f14600y.b(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        c(i10, i11, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13) {
        i(i13, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10) {
        n(view, view2, i10, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i10) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i10);
        if (viewFindNextFocus != null && h(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i10, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        this.f14598w = eVar;
        requestLayout();
    }

    @Override // android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        eVar.f14603a = getScrollY();
        return eVar;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        d dVar = this.f14574A;
        if (dVar != null) {
            p158k.c cVar = (p158k.c) dVar;
            View view = cVar.f30814a;
            View view2 = cVar.f30815b;
            if (view != null) {
                view.setVisibility(canScrollVertically(-1) ? 0 : 4);
            }
            if (view2 != null) {
                view2.setVisibility(canScrollVertically(1) ? 0 : 4);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !h(viewFindFocus, 0, i13)) {
            return;
        }
        Rect rect = this.f14578c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iB = b(rect);
        if (iB != 0) {
            if (this.f14589n) {
                v(0, iB, false);
            } else {
                scrollBy(0, iB);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10) {
        return m(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(@NonNull View view) {
        j(0, view);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f14587l == null) {
            this.f14587l = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f14596u = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f10 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f14596u);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f14581f;
            EdgeEffect edgeEffect2 = this.f14580e;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f14587l;
                velocityTracker.computeCurrentVelocity(1000, this.f14592q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f14593r);
                if (Math.abs(yVelocity) >= this.f14591p) {
                    if (K0.d.a(edgeEffect2) != 0.0f) {
                        if (u(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            e(-yVelocity);
                        }
                    } else if (K0.d.a(edgeEffect) != 0.0f) {
                        int i10 = -yVelocity;
                        if (u(edgeEffect, i10)) {
                            edgeEffect.onAbsorb(i10);
                        } else {
                            e(i10);
                        }
                    } else {
                        int i11 = -yVelocity;
                        float f11 = i11;
                        if (!this.f14600y.b(0.0f, f11)) {
                            dispatchNestedFling(0.0f, f11, true);
                            e(i11);
                        }
                    }
                } else if (this.f14579d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f14593r = -1;
                this.f14586k = false;
                VelocityTracker velocityTracker2 = this.f14587l;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f14587l = null;
                }
                y(0);
                this.f14580e.onRelease();
                this.f14581f.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f14593r);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f14593r + " in onTouchEvent");
                } else {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int i12 = this.f14582g - y10;
                    float x10 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i12 / getHeight();
                    if (K0.d.a(edgeEffect2) != 0.0f) {
                        float f12 = -K0.d.b(edgeEffect2, -height, x10);
                        if (K0.d.a(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f10 = f12;
                    } else if (K0.d.a(edgeEffect) != 0.0f) {
                        float fB = K0.d.b(edgeEffect, height, 1.0f - x10);
                        if (K0.d.a(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f10 = fB;
                    }
                    int iRound = Math.round(f10 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    int i13 = i12 - iRound;
                    if (!this.f14586k && Math.abs(i13) > this.f14590o) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f14586k = true;
                        i13 = i13 > 0 ? i13 - this.f14590o : i13 + this.f14590o;
                    }
                    if (this.f14586k) {
                        int iT = t(i13, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f14582g = y10 - iT;
                        this.f14596u += iT;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f14586k && getChildCount() > 0 && this.f14579d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f14593r = -1;
                this.f14586k = false;
                VelocityTracker velocityTracker3 = this.f14587l;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f14587l = null;
                }
                y(0);
                this.f14580e.onRelease();
                this.f14581f.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f14582g = (int) motionEvent.getY(actionIndex);
                this.f14593r = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                p(motionEvent);
                this.f14582g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f14593r));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f14586k && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f14579d.isFinished()) {
                this.f14579d.abortAnimation();
                y(1);
            }
            int y11 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f14582g = y11;
            this.f14593r = pointerId;
            w(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f14587l;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f14593r) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f14582g = (int) motionEvent.getY(i10);
            this.f14593r = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f14587l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean q(int i10, int i11, int i12, int i13) {
        boolean z10;
        boolean z11;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i14 = i12 + i10;
        if (i11 <= 0 && i11 >= 0) {
            z10 = false;
        } else {
            i11 = 0;
            z10 = true;
        }
        if (i14 > i13) {
            z11 = true;
        } else if (i14 < 0) {
            i13 = 0;
            z11 = true;
        } else {
            i13 = i14;
            z11 = false;
        }
        if (z11 && !this.f14600y.f(1)) {
            this.f14579d.springBack(i11, i13, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i11, i13);
        return z10 || z11;
    }

    public final void r(int i10) {
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f14578c;
        if (z10) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i11 = rect.top;
        int i12 = height + i11;
        rect.bottom = i12;
        s(i10, i11, i12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f14583h) {
            this.f14585j = view2;
        } else {
            Rect rect = this.f14578c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(@NonNull View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iB = b(rect);
        boolean z11 = iB != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, iB);
            } else {
                v(0, iB, false);
            }
        }
        return z11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f14587l) != null) {
            velocityTracker.recycle();
            this.f14587l = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f14583h = true;
        super.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean s(int i10, int i11, int i12) {
        boolean z10;
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z11 = i10 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z12 = false;
        for (int i14 = 0; i14 < size; i14++) {
            View view2 = focusables.get(i14);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i11 < bottom && top < i12) {
                boolean z13 = i11 < top && bottom < i12;
                if (view == null) {
                    view = view2;
                    z12 = z13;
                } else {
                    boolean z14 = (z11 && top < view.getTop()) || (!z11 && bottom > view.getBottom());
                    if (z12) {
                        if (z13 && z14) {
                            view = view2;
                        }
                    } else if (z13) {
                        view = view2;
                        z12 = true;
                    } else if (z14) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i11 < scrollY || i12 > i13) {
            t(z11 ? i11 - scrollY : i12 - i13, 0, 1, true);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i10);
        }
        return z10;
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i10 < 0) {
                i10 = 0;
            } else if (width + i10 > width2) {
                i10 = width2 - width;
            }
            if (height >= height2 || i11 < 0) {
                i11 = 0;
            } else if (height + i11 > height2) {
                i11 = height2 - height;
            }
            if (i10 == getScrollX() && i11 == getScrollY()) {
                return;
            }
            super.scrollTo(i10, i11);
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f14588m) {
            this.f14588m = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        r rVar = this.f14600y;
        if (rVar.f1609d) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            L.d.z(rVar.f1608c);
        }
        rVar.f1609d = z10;
    }

    public void setOnScrollChangeListener(d dVar) {
        this.f14574A = dVar;
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f14589n = z10;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return this.f14600y.g(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        y(0);
    }

    public final int t(int i10, int i11, int i12, boolean z10) {
        int i13;
        int i14;
        boolean z11;
        VelocityTracker velocityTracker;
        if (i12 == 1) {
            w(2, i12);
        }
        boolean zC = this.f14600y.c(0, i10, i12, this.f14595t, this.f14594s);
        int[] iArr = this.f14595t;
        int[] iArr2 = this.f14594s;
        if (zC) {
            i13 = i10 - iArr[1];
            i14 = iArr2[1];
        } else {
            i13 = i10;
            i14 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z12 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z10;
        boolean z13 = q(i13, 0, scrollY, scrollRange) && !this.f14600y.f(i12);
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        this.f14600y.d(0, scrollY2, 0, i13 - scrollY2, this.f14594s, i12, iArr);
        int i15 = i14 + iArr2[1];
        int i16 = i13 - iArr[1];
        int i17 = scrollY + i16;
        EdgeEffect edgeEffect = this.f14581f;
        EdgeEffect edgeEffect2 = this.f14580e;
        if (i17 < 0) {
            if (z12) {
                K0.d.b(edgeEffect2, (-i16) / getHeight(), i11 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i17 > scrollRange && z12) {
            K0.d.b(edgeEffect, i16 / getHeight(), 1.0f - (i11 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z11 = z13;
        } else {
            postInvalidateOnAnimation();
            z11 = false;
        }
        if (z11 && i12 == 0 && (velocityTracker = this.f14587l) != null) {
            velocityTracker.clear();
        }
        if (i12 == 1) {
            y(i12);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i15;
    }

    public final boolean u(@NonNull EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        float fA = K0.d.a(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i10) * 0.35f;
        float f10 = this.f14576a * 0.015f;
        double dLog = Math.log(fAbs / f10);
        double d10 = f14571C;
        return ((float) (Math.exp((d10 / (d10 - 1.0d)) * dLog) * ((double) f10))) < fA;
    }

    public final void v(int i10, int i11, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f14577b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f14579d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z10) {
                w(2, 1);
            } else {
                y(1);
            }
            this.f14597v = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f14579d.isFinished()) {
                this.f14579d.abortAnimation();
                y(1);
            }
            scrollBy(i10, i11);
        }
        this.f14577b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final void w(int i10, int i11) {
        this.f14600y.g(2, i11);
    }

    public final boolean x(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f14580e;
        if (K0.d.a(edgeEffect) != 0.0f) {
            K0.d.b(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.f14581f;
        if (K0.d.a(edgeEffect2) == 0.0f) {
            return z10;
        }
        K0.d.b(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void y(int i10) {
        this.f14600y.h(i10);
    }
}
