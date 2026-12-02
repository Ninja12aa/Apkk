package androidx.core.widget;

import H.O;
import J4.c;
import O2.AbstractC0361u7;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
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
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import io.flutter.plugins.googlemaps.r;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import n0.AbstractC1445A;
import n0.AbstractC1466m;
import n0.AbstractC1471s;
import n0.C1455b;
import n0.C1456c;
import n0.C1459f;
import n0.C1465l;
import n0.C1467n;
import n0.InterfaceC1458e;
import n0.InterfaceC1461h;
import n0.z;
import p0.AbstractC1535a;
import q0.e;
import q0.f;
import q0.g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC1461h, InterfaceC1458e, ScrollingView {

    /* renamed from: H, reason: collision with root package name */
    public final float f5810H;

    /* renamed from: L, reason: collision with root package name */
    public long f5811L;

    /* renamed from: M, reason: collision with root package name */
    public final Rect f5812M;

    /* renamed from: Q, reason: collision with root package name */
    public final OverScroller f5813Q;

    /* renamed from: a0, reason: collision with root package name */
    public final EdgeEffect f5814a0;

    /* renamed from: b0, reason: collision with root package name */
    public final EdgeEffect f5815b0;

    /* renamed from: c0, reason: collision with root package name */
    public C1465l f5816c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f5817d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f5818e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f5819f0;

    /* renamed from: g0, reason: collision with root package name */
    public View f5820g0;
    public boolean h0;

    /* renamed from: i0, reason: collision with root package name */
    public VelocityTracker f5821i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f5822j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f5823k0;

    /* renamed from: l0, reason: collision with root package name */
    public final int f5824l0;

    /* renamed from: m0, reason: collision with root package name */
    public final int f5825m0;

    /* renamed from: n0, reason: collision with root package name */
    public final int f5826n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f5827o0;

    /* renamed from: p0, reason: collision with root package name */
    public final int[] f5828p0;

    /* renamed from: q0, reason: collision with root package name */
    public final int[] f5829q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f5830r0;

    /* renamed from: s0, reason: collision with root package name */
    public int f5831s0;
    public g t0;

    /* renamed from: u0, reason: collision with root package name */
    public final c f5832u0;

    /* renamed from: v0, reason: collision with root package name */
    public final C1459f f5833v0;

    /* renamed from: w0, reason: collision with root package name */
    public float f5834w0;

    /* renamed from: x0, reason: collision with root package name */
    public final C1456c f5835x0;

    /* renamed from: y0, reason: collision with root package name */
    public static final float f5808y0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: z0, reason: collision with root package name */
    public static final e f5809z0 = new C1455b();

    /* renamed from: A0, reason: collision with root package name */
    public static final int[] f5807A0 = {R.attr.fillViewport};

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.github.dart_lang.jni.R.attr.nestedScrollViewStyle);
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        this.f5812M = new Rect();
        this.f5818e0 = true;
        this.f5819f0 = false;
        this.f5820g0 = null;
        this.h0 = false;
        this.f5823k0 = true;
        this.f5827o0 = -1;
        this.f5828p0 = new int[2];
        this.f5829q0 = new int[2];
        this.f5835x0 = new C1456c(getContext(), new r(this));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            edgeEffect = q0.c.a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.f5814a0 = edgeEffect;
        if (i6 >= 31) {
            edgeEffect2 = q0.c.a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.f5815b0 = edgeEffect2;
        this.f5810H = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f5813Q = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f5824l0 = viewConfiguration.getScaledTouchSlop();
        this.f5825m0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5826n0 = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5807A0, com.github.dart_lang.jni.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f5832u0 = new c();
        this.f5833v0 = new C1459f(this);
        setNestedScrollingEnabled(true);
        z.e(this, f5809z0);
    }

    private C1465l getScrollFeedbackProvider() {
        if (this.f5816c0 == null) {
            this.f5816c0 = new C1465l(this);
        }
        return this.f5816c0;
    }

    public static boolean k(View view, NestedScrollView nestedScrollView) {
        if (view != nestedScrollView) {
            Object parent = view.getParent();
            if ((parent instanceof ViewGroup) && k((View) parent, nestedScrollView)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // n0.InterfaceC1460g
    public final void a(View view, View view2, int i6, int i7) {
        c cVar = this.f5832u0;
        if (i7 == 1) {
            cVar.f1585c = i6;
        } else {
            cVar.f1584b = i6;
        }
        u(2, i7);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // n0.InterfaceC1460g
    public final void b(ViewGroup viewGroup, int i6, int i7, int i8, int i9, int i10) {
        m(i9, i10, null);
    }

    @Override // n0.InterfaceC1460g
    public final void c(View view, int i6) {
        c cVar = this.f5832u0;
        if (i6 == 1) {
            cVar.f1585c = 0;
        } else {
            cVar.f1584b = 0;
        }
        w(i6);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        int round;
        int i6;
        if (this.f5813Q.isFinished()) {
            return;
        }
        this.f5813Q.computeScrollOffset();
        int currY = this.f5813Q.getCurrY();
        int i7 = currY - this.f5831s0;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f5814a0;
        EdgeEffect edgeEffect2 = this.f5815b0;
        if (i7 > 0 && AbstractC0361u7.a(edgeEffect) != 0.0f) {
            round = Math.round(AbstractC0361u7.b(edgeEffect, ((-i7) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
            if (round != i7) {
                edgeEffect.finish();
            }
        } else {
            if (i7 < 0 && AbstractC0361u7.a(edgeEffect2) != 0.0f) {
                float f2 = height;
                round = Math.round(AbstractC0361u7.b(edgeEffect2, (i7 * 4.0f) / f2, 0.5f) * (f2 / 4.0f));
                if (round != i7) {
                    edgeEffect2.finish();
                }
            }
            int i8 = i7;
            this.f5831s0 = currY;
            int[] iArr = this.f5829q0;
            iArr[1] = 0;
            this.f5833v0.c(0, i8, 1, iArr, null);
            i6 = i8 - iArr[1];
            int scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                AbstractC1535a.a(this, Math.abs(this.f5813Q.getCurrVelocity()));
            }
            if (i6 != 0) {
                int scrollY = getScrollY();
                o(i6, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i9 = i6 - scrollY2;
                iArr[1] = 0;
                this.f5833v0.d(0, scrollY2, 0, i9, this.f5828p0, 1, iArr);
                i6 = i9 - iArr[1];
            }
            if (i6 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i6 < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) this.f5813Q.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.f5813Q.getCurrVelocity());
                    }
                }
                this.f5813Q.abortAnimation();
                w(1);
            }
            if (this.f5813Q.isFinished()) {
                postInvalidateOnAnimation();
                return;
            } else {
                w(1);
                return;
            }
        }
        i7 -= round;
        int i82 = i7;
        this.f5831s0 = currY;
        int[] iArr2 = this.f5829q0;
        iArr2[1] = 0;
        this.f5833v0.c(0, i82, 1, iArr2, null);
        i6 = i82 - iArr2[1];
        int scrollRange2 = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
        }
        if (i6 != 0) {
        }
        if (i6 != 0) {
        }
        if (this.f5813Q.isFinished()) {
        }
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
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
            return (scrollY - max) + bottom;
        }
        return bottom;
    }

    @Override // n0.InterfaceC1461h
    public final void d(ViewGroup viewGroup, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        m(i9, i10, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z3;
        if (!super.dispatchKeyEvent(keyEvent)) {
            this.f5812M.setEmpty();
            int i6 = 130;
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                    if (keyEvent.getAction() == 0) {
                        int keyCode = keyEvent.getKeyCode();
                        if (keyCode != 19) {
                            if (keyCode != 20) {
                                if (keyCode != 62) {
                                    if (keyCode != 92) {
                                        if (keyCode != 93) {
                                            if (keyCode != 122) {
                                                if (keyCode == 123) {
                                                    p(130);
                                                }
                                            } else {
                                                p(33);
                                            }
                                        } else {
                                            z3 = j(130);
                                        }
                                    } else {
                                        z3 = j(33);
                                    }
                                } else {
                                    if (keyEvent.isShiftPressed()) {
                                        i6 = 33;
                                    }
                                    p(i6);
                                }
                            } else if (keyEvent.isAltPressed()) {
                                z3 = j(130);
                            } else {
                                z3 = g(130);
                            }
                        } else if (keyEvent.isAltPressed()) {
                            z3 = j(33);
                        } else {
                            z3 = g(33);
                        }
                        if (z3) {
                            return false;
                        }
                    }
                    z3 = false;
                    if (z3) {
                    }
                }
            }
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View findFocus = findFocus();
                if (findFocus == this) {
                    findFocus = null;
                }
                View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
                if (findNextFocus != null && findNextFocus != this && findNextFocus.requestFocus(130)) {
                    z3 = true;
                    if (z3) {
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f6, boolean z3) {
        return this.f5833v0.a(f2, f6, z3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f6) {
        return this.f5833v0.b(f2, f6);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return this.f5833v0.c(i6, i7, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return this.f5833v0.d(i6, i7, i8, i9, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f5814a0;
        int i7 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                i6 = getPaddingLeft();
            } else {
                i6 = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate(i6, min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f5815b0;
        if (!edgeEffect2.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingRight() + getPaddingLeft();
                i7 = getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingBottom() + getPaddingTop();
                max -= getPaddingBottom();
            }
            canvas.translate(i7 - width2, max);
            canvas.rotate(180.0f, width2, 0.0f);
            edgeEffect2.setSize(width2, height2);
            if (edgeEffect2.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save2);
        }
    }

    @Override // n0.InterfaceC1460g
    public final void e(int i6, int i7, int i8, int[] iArr) {
        this.f5833v0.c(i6, i7, i8, iArr, null);
    }

    @Override // n0.InterfaceC1460g
    public final boolean f(View view, View view2, int i6, int i7) {
        if ((i6 & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean g(int i6) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View view = findFocus;
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i6);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus != null && l(findNextFocus, maxScrollAmount, getHeight())) {
            Rect rect = this.f5812M;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            r(h(rect), -1, null, 0, 1, true);
            findNextFocus.requestFocus(i6);
        } else {
            if (i6 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i6 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i6 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            r(maxScrollAmount, -1, null, 0, 1, true);
        }
        if (view != null && view.isFocused() && !l(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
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
        c cVar = this.f5832u0;
        return cVar.f1585c | cVar.f1584b;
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
        if (this.f5834w0 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                this.f5834w0 = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f5834w0;
    }

    public final int h(Rect rect) {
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

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f5833v0.f(0);
    }

    public final void i(int i6) {
        if (getChildCount() > 0) {
            this.f5813Q.fling(getScrollX(), getScrollY(), 0, i6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            u(2, 1);
            this.f5831s0 = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                AbstractC1535a.a(this, Math.abs(this.f5813Q.getCurrVelocity()));
            }
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f5833v0.f12082d;
    }

    public final boolean j(int i6) {
        boolean z3;
        int childCount;
        if (i6 == 130) {
            z3 = true;
        } else {
            z3 = false;
        }
        int height = getHeight();
        Rect rect = this.f5812M;
        rect.top = 0;
        rect.bottom = height;
        if (z3 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return q(i6, rect.top, rect.bottom);
    }

    public final boolean l(View view, int i6, int i7) {
        Rect rect = this.f5812M;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        if (rect.bottom + i6 >= getScrollY() && rect.top - i6 <= getScrollY() + i7) {
            return true;
        }
        return false;
    }

    public final void m(int i6, int i7, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i6);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f5833v0.d(0, scrollY2, 0, i6 - scrollY2, null, i7, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i6, int i7) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5827o0) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f5817d0 = (int) motionEvent.getY(i6);
            this.f5827o0 = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f5821i0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean o(int i6, int i7, int i8, int i9) {
        int i10;
        boolean z3;
        int i11;
        boolean z4;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i12 = i8 + i6;
        if (i7 > 0 || i7 < 0) {
            i10 = 0;
            z3 = true;
        } else {
            i10 = i7;
            z3 = false;
        }
        if (i12 > i9) {
            i11 = i9;
        } else if (i12 < 0) {
            i11 = 0;
        } else {
            i11 = i12;
            z4 = false;
            if (z4 && !this.f5833v0.f(1)) {
                this.f5813Q.springBack(i10, i11, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i10, i11);
            if (!z3 || z4) {
                return true;
            }
            return false;
        }
        z4 = true;
        if (z4) {
            this.f5813Q.springBack(i10, i11, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i10, i11);
        if (!z3) {
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5819f0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x0122, code lost:
    
        if (r0 >= 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x00d7, code lost:
    
        if (r7 >= 0) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ab  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        NestedScrollView nestedScrollView;
        float f6;
        NestedScrollView nestedScrollView2;
        float f7;
        long j;
        float f8;
        float f9;
        float sqrt;
        int i13;
        NestedScrollView nestedScrollView3;
        float f10;
        if (motionEvent.getAction() == 8 && !this.h0) {
            if ((motionEvent.getSource() & 2) == 2) {
                float axisValue = motionEvent.getAxisValue(9);
                i7 = (int) motionEvent.getX();
                i6 = 9;
                f2 = axisValue;
            } else if ((motionEvent.getSource() & 4194304) == 4194304) {
                float axisValue2 = motionEvent.getAxisValue(26);
                i7 = getWidth() / 2;
                f2 = axisValue2;
                i6 = 26;
            } else {
                f2 = 0.0f;
                i6 = 0;
                i7 = 0;
            }
            if (f2 != 0.0f) {
                int verticalScrollFactorCompat = (int) (getVerticalScrollFactorCompat() * f2);
                if ((motionEvent.getSource() & 8194) == 8194) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                r(-verticalScrollFactorCompat, i6, motionEvent, i7, 1, z3);
                if (i6 != 0) {
                    C1456c c1456c = this.f5835x0;
                    NestedScrollView nestedScrollView4 = (NestedScrollView) c1456c.f12071b.f8262H;
                    int[] iArr = c1456c.f12077h;
                    int source = motionEvent.getSource();
                    int deviceId = motionEvent.getDeviceId();
                    int i14 = 1;
                    if (c1456c.f12075f == source && c1456c.f12076g == deviceId && c1456c.f12074e == i6) {
                        z4 = false;
                        i8 = 0;
                    } else {
                        Context context = c1456c.f12070a;
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                        int deviceId2 = motionEvent.getDeviceId();
                        i8 = 0;
                        int source2 = motionEvent.getSource();
                        int i15 = Build.VERSION.SDK_INT;
                        if (i15 >= 34) {
                            Method method = AbstractC1445A.f12034a;
                            i9 = O.i(viewConfiguration, deviceId2, i6, source2);
                        } else {
                            Method method2 = AbstractC1445A.f12034a;
                            InputDevice device = InputDevice.getDevice(deviceId2);
                            if (device != null && device.getMotionRange(i6, source2) != null) {
                                Resources resources = context.getResources();
                                if (source2 == 4194304 && i6 == 26) {
                                    i10 = resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android");
                                } else {
                                    i10 = -1;
                                }
                                Objects.requireNonNull(viewConfiguration);
                                if (i10 != -1) {
                                    if (i10 != 0) {
                                        i9 = resources.getDimensionPixelSize(i10);
                                    }
                                } else {
                                    i9 = viewConfiguration.getScaledMinimumFlingVelocity();
                                }
                            }
                            i9 = Integer.MAX_VALUE;
                        }
                        iArr[0] = i9;
                        int deviceId3 = motionEvent.getDeviceId();
                        int source3 = motionEvent.getSource();
                        if (i15 >= 34) {
                            i11 = O.h(viewConfiguration, deviceId3, i6, source3);
                        } else {
                            InputDevice device2 = InputDevice.getDevice(deviceId3);
                            if (device2 != null && device2.getMotionRange(i6, source3) != null) {
                                Resources resources2 = context.getResources();
                                if (source3 == 4194304 && i6 == 26) {
                                    i12 = resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android");
                                } else {
                                    i12 = -1;
                                }
                                Objects.requireNonNull(viewConfiguration);
                                if (i12 != -1) {
                                    if (i12 != 0) {
                                        i11 = resources2.getDimensionPixelSize(i12);
                                    }
                                } else {
                                    i11 = viewConfiguration.getScaledMaximumFlingVelocity();
                                }
                            }
                            i11 = Integer.MIN_VALUE;
                        }
                        iArr[1] = i11;
                        c1456c.f12075f = source;
                        c1456c.f12076g = deviceId;
                        c1456c.f12074e = i6;
                        z4 = true;
                    }
                    if (iArr[i8] == Integer.MAX_VALUE) {
                        VelocityTracker velocityTracker = c1456c.f12072c;
                        if (velocityTracker == null) {
                            return true;
                        }
                        velocityTracker.recycle();
                        c1456c.f12072c = null;
                        return true;
                    }
                    if (c1456c.f12072c == null) {
                        c1456c.f12072c = VelocityTracker.obtain();
                    }
                    VelocityTracker velocityTracker2 = c1456c.f12072c;
                    Map map = AbstractC1466m.f12089a;
                    velocityTracker2.addMovement(motionEvent);
                    int i16 = 20;
                    if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                        Map map2 = AbstractC1466m.f12089a;
                        if (!map2.containsKey(velocityTracker2)) {
                            map2.put(velocityTracker2, new C1467n());
                        }
                        C1467n c1467n = (C1467n) map2.get(velocityTracker2);
                        long[] jArr = c1467n.f12091b;
                        long eventTime = motionEvent.getEventTime();
                        if (c1467n.f12093d != 0 && eventTime - jArr[c1467n.f12094e] > 40) {
                            c1467n.f12093d = i8;
                            c1467n.f12092c = 0.0f;
                        }
                        int i17 = (c1467n.f12094e + 1) % 20;
                        c1467n.f12094e = i17;
                        int i18 = c1467n.f12093d;
                        if (i18 != 20) {
                            c1467n.f12093d = i18 + 1;
                        }
                        c1467n.f12090a[i17] = motionEvent.getAxisValue(26);
                        jArr[c1467n.f12094e] = eventTime;
                    }
                    velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
                    C1467n c1467n2 = (C1467n) AbstractC1466m.f12089a.get(velocityTracker2);
                    if (c1467n2 != null) {
                        float[] fArr = c1467n2.f12090a;
                        long[] jArr2 = c1467n2.f12091b;
                        int i19 = c1467n2.f12093d;
                        if (i19 >= 2) {
                            int i20 = c1467n2.f12094e;
                            int i21 = ((i20 + 20) - (i19 - 1)) % 20;
                            long j6 = jArr2[i20];
                            while (true) {
                                j = jArr2[i21];
                                if (j6 - j <= 100) {
                                    break;
                                }
                                c1467n2.f12093d--;
                                i21 = (i21 + 1) % 20;
                            }
                            int i22 = c1467n2.f12093d;
                            if (i22 >= 2) {
                                if (i22 == 2) {
                                    int i23 = (i21 + 1) % 20;
                                    long j7 = jArr2[i23];
                                    if (j != j7) {
                                        nestedScrollView = nestedScrollView4;
                                        f8 = Float.MAX_VALUE;
                                        i13 = 1000;
                                        sqrt = fArr[i23] / ((float) (j7 - j));
                                    }
                                } else {
                                    f8 = Float.MAX_VALUE;
                                    float f11 = 0.0f;
                                    int i24 = 0;
                                    int i25 = 0;
                                    while (true) {
                                        f9 = 1.0f;
                                        if (i24 >= c1467n2.f12093d - 1) {
                                            break;
                                        }
                                        int i26 = i24 + i21;
                                        long j8 = jArr2[i26 % 20];
                                        int i27 = (i26 + 1) % i16;
                                        if (jArr2[i27] == j8) {
                                            nestedScrollView3 = nestedScrollView4;
                                        } else {
                                            i25++;
                                            if (f11 < 0.0f) {
                                                f9 = -1.0f;
                                            }
                                            nestedScrollView3 = nestedScrollView4;
                                            float sqrt2 = f9 * ((float) Math.sqrt(Math.abs(f11) * 2.0f));
                                            float f12 = fArr[i27] / ((float) (jArr2[i27] - j8));
                                            float abs = (Math.abs(f12) * (f12 - sqrt2)) + f11;
                                            if (i25 == i14) {
                                                abs *= 0.5f;
                                            }
                                            f11 = abs;
                                        }
                                        i24++;
                                        nestedScrollView4 = nestedScrollView3;
                                        i16 = 20;
                                        i14 = 1;
                                    }
                                    nestedScrollView = nestedScrollView4;
                                    if (f11 < 0.0f) {
                                        f9 = -1.0f;
                                    }
                                    sqrt = ((float) Math.sqrt(Math.abs(f11) * 2.0f)) * f9;
                                    i13 = 1000;
                                }
                                f10 = sqrt * i13;
                                c1467n2.f12092c = f10;
                                if (f10 >= (-Math.abs(f8))) {
                                    c1467n2.f12092c = -Math.abs(f8);
                                } else if (c1467n2.f12092c > Math.abs(f8)) {
                                    c1467n2.f12092c = Math.abs(f8);
                                }
                            }
                        }
                        nestedScrollView = nestedScrollView4;
                        f8 = Float.MAX_VALUE;
                        i13 = 1000;
                        sqrt = 0.0f;
                        f10 = sqrt * i13;
                        c1467n2.f12092c = f10;
                        if (f10 >= (-Math.abs(f8))) {
                        }
                    } else {
                        nestedScrollView = nestedScrollView4;
                    }
                    if (Build.VERSION.SDK_INT >= 34) {
                        f6 = O.c(velocityTracker2, i6);
                    } else if (i6 == 0) {
                        f6 = velocityTracker2.getXVelocity();
                    } else if (i6 == 1) {
                        f6 = velocityTracker2.getYVelocity();
                    } else {
                        C1467n c1467n3 = (C1467n) AbstractC1466m.f12089a.get(velocityTracker2);
                        if (c1467n3 != null && i6 == 26) {
                            f6 = c1467n3.f12092c;
                        } else {
                            f6 = 0.0f;
                        }
                    }
                    float f13 = f6 * (-nestedScrollView.getVerticalScrollFactorCompat());
                    float signum = Math.signum(f13);
                    if (z4 || (signum != Math.signum(c1456c.f12073d) && signum != 0.0f)) {
                        nestedScrollView2 = nestedScrollView;
                        nestedScrollView2.f5813Q.abortAnimation();
                    } else {
                        nestedScrollView2 = nestedScrollView;
                    }
                    if (Math.abs(f13) >= iArr[0]) {
                        float max = Math.max(-r2, Math.min(f13, iArr[1]));
                        if (max == 0.0f) {
                            f7 = 0.0f;
                        } else {
                            nestedScrollView2.f5813Q.abortAnimation();
                            nestedScrollView2.i((int) max);
                            f7 = max;
                        }
                        c1456c.f12073d = f7;
                        return true;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z3 = true;
        if (action == 2 && this.h0) {
            return true;
        }
        int i6 = action & 255;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 6) {
                            n(motionEvent);
                        }
                    }
                } else {
                    int i7 = this.f5827o0;
                    if (i7 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i7);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i7 + " in onInterceptTouchEvent");
                        } else {
                            int y2 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y2 - this.f5817d0) > this.f5824l0 && (2 & getNestedScrollAxes()) == 0) {
                                this.h0 = true;
                                this.f5817d0 = y2;
                                if (this.f5821i0 == null) {
                                    this.f5821i0 = VelocityTracker.obtain();
                                }
                                this.f5821i0.addMovement(motionEvent);
                                this.f5830r0 = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                }
            }
            this.h0 = false;
            this.f5827o0 = -1;
            VelocityTracker velocityTracker = this.f5821i0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f5821i0 = null;
            }
            if (this.f5813Q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            w(0);
        } else {
            int y6 = (int) motionEvent.getY();
            int x6 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y6 >= childAt.getTop() - scrollY && y6 < childAt.getBottom() - scrollY && x6 >= childAt.getLeft() && x6 < childAt.getRight()) {
                    this.f5817d0 = y6;
                    this.f5827o0 = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f5821i0;
                    if (velocityTracker2 == null) {
                        this.f5821i0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f5821i0.addMovement(motionEvent);
                    this.f5813Q.computeScrollOffset();
                    if (!v(motionEvent) && this.f5813Q.isFinished()) {
                        z3 = false;
                    }
                    this.h0 = z3;
                    u(2, 0);
                }
            }
            if (!v(motionEvent) && this.f5813Q.isFinished()) {
                z3 = false;
            }
            this.h0 = z3;
            VelocityTracker velocityTracker3 = this.f5821i0;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f5821i0 = null;
            }
        }
        return this.h0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int i10;
        super.onLayout(z3, i6, i7, i8, i9);
        int i11 = 0;
        this.f5818e0 = false;
        View view = this.f5820g0;
        if (view != null && k(view, this)) {
            View view2 = this.f5820g0;
            Rect rect = this.f5812M;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int h6 = h(rect);
            if (h6 != 0) {
                scrollBy(0, h6);
            }
        }
        this.f5820g0 = null;
        if (!this.f5819f0) {
            if (this.t0 != null) {
                scrollTo(getScrollX(), this.t0.f12402H);
                this.t0 = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i10 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i10 = 0;
            }
            int paddingTop = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i10 && scrollY >= 0) {
                i11 = paddingTop + scrollY > i10 ? i10 - paddingTop : scrollY;
            }
            if (i11 != scrollY) {
                scrollTo(getScrollX(), i11);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f5819f0 = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f5822j0 && View.MeasureSpec.getMode(i7) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f6, boolean z3) {
        if (!z3) {
            dispatchNestedFling(0.0f, f6, true);
            i((int) f6);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f6) {
        return this.f5833v0.b(f2, f6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        this.f5833v0.c(i6, i7, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        m(i9, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i6) {
        a(view, view2, i6, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i6, int i7, boolean z3, boolean z4) {
        super.scrollTo(i6, i7);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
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
        if (findNextFocusFromRect == null || !l(findNextFocusFromRect, 0, getHeight())) {
            return false;
        }
        return findNextFocusFromRect.requestFocus(i6, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        this.t0 = gVar;
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, q0.g] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f12402H = getScrollY();
        return baseSavedState;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i6, int i7, int i8, int i9) {
        super.onScrollChanged(i6, i7, i8, i9);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && l(findFocus, 0, i9)) {
            Rect rect = this.f5812M;
            findFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findFocus, rect);
            int h6 = h(rect);
            if (h6 != 0) {
                if (this.f5823k0) {
                    t(0, h6, false);
                } else {
                    scrollBy(0, h6);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        return f(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        c(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0145  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float b6;
        int round;
        int i6;
        ViewParent parent2;
        if (this.f5821i0 == null) {
            this.f5821i0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5830r0 = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f2 = 0.0f;
        obtain.offsetLocation(0.0f, this.f5830r0);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f5814a0;
            EdgeEffect edgeEffect2 = this.f5815b0;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                n(motionEvent);
                                this.f5817d0 = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f5827o0));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.f5817d0 = (int) motionEvent.getY(actionIndex);
                            this.f5827o0 = motionEvent.getPointerId(actionIndex);
                        }
                    } else {
                        if (this.h0 && getChildCount() > 0) {
                            if (this.f5813Q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                                postInvalidateOnAnimation();
                            }
                        }
                        this.f5827o0 = -1;
                        this.h0 = false;
                        VelocityTracker velocityTracker = this.f5821i0;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.f5821i0 = null;
                        }
                        w(0);
                        edgeEffect.onRelease();
                        edgeEffect2.onRelease();
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f5827o0);
                    if (findPointerIndex == -1) {
                        Log.e("NestedScrollView", "Invalid pointerId=" + this.f5827o0 + " in onTouchEvent");
                    } else {
                        int y2 = (int) motionEvent.getY(findPointerIndex);
                        int i7 = this.f5817d0 - y2;
                        float x6 = motionEvent.getX(findPointerIndex) / getWidth();
                        float height = i7 / getHeight();
                        if (AbstractC0361u7.a(edgeEffect) != 0.0f) {
                            b6 = -AbstractC0361u7.b(edgeEffect, -height, x6);
                            if (AbstractC0361u7.a(edgeEffect) == 0.0f) {
                                edgeEffect.onRelease();
                            }
                        } else {
                            if (AbstractC0361u7.a(edgeEffect2) != 0.0f) {
                                b6 = AbstractC0361u7.b(edgeEffect2, height, 1.0f - x6);
                                if (AbstractC0361u7.a(edgeEffect2) == 0.0f) {
                                    edgeEffect2.onRelease();
                                }
                            }
                            round = Math.round(f2 * getHeight());
                            if (round != 0) {
                                invalidate();
                            }
                            i6 = i7 - round;
                            if (!this.h0 && Math.abs(i6) > this.f5824l0) {
                                parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.h0 = true;
                                i6 = i6 <= 0 ? i6 - this.f5824l0 : i6 + this.f5824l0;
                            }
                            if (this.h0) {
                                int r6 = r(i6, 1, motionEvent, (int) motionEvent.getX(findPointerIndex), 0, false);
                                this.f5817d0 = y2 - r6;
                                this.f5830r0 += r6;
                            }
                        }
                        f2 = b6;
                        round = Math.round(f2 * getHeight());
                        if (round != 0) {
                        }
                        i6 = i7 - round;
                        if (!this.h0) {
                            parent2 = getParent();
                            if (parent2 != null) {
                            }
                            this.h0 = true;
                            if (i6 <= 0) {
                            }
                        }
                        if (this.h0) {
                        }
                    }
                }
            } else {
                VelocityTracker velocityTracker2 = this.f5821i0;
                velocityTracker2.computeCurrentVelocity(1000, this.f5826n0);
                int yVelocity = (int) velocityTracker2.getYVelocity(this.f5827o0);
                if (Math.abs(yVelocity) >= this.f5825m0) {
                    if (AbstractC0361u7.a(edgeEffect) != 0.0f) {
                        if (s(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        } else {
                            i(-yVelocity);
                        }
                    } else if (AbstractC0361u7.a(edgeEffect2) != 0.0f) {
                        int i8 = -yVelocity;
                        if (s(edgeEffect2, i8)) {
                            edgeEffect2.onAbsorb(i8);
                        } else {
                            i(i8);
                        }
                    } else {
                        int i9 = -yVelocity;
                        float f6 = i9;
                        if (!this.f5833v0.b(0.0f, f6)) {
                            dispatchNestedFling(0.0f, f6, true);
                            i(i9);
                        }
                    }
                } else if (this.f5813Q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f5827o0 = -1;
                this.h0 = false;
                VelocityTracker velocityTracker3 = this.f5821i0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f5821i0 = null;
                }
                w(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.h0 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f5813Q.isFinished()) {
                this.f5813Q.abortAnimation();
                w(1);
            }
            int y6 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f5817d0 = y6;
            this.f5827o0 = pointerId;
            u(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f5821i0;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final void p(int i6) {
        boolean z3;
        if (i6 == 130) {
            z3 = true;
        } else {
            z3 = false;
        }
        int height = getHeight();
        Rect rect = this.f5812M;
        if (z3) {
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
        int i7 = rect.top;
        int i8 = height + i7;
        rect.bottom = i8;
        q(i6, i7, i8);
    }

    public final boolean q(int i6, int i7, int i8) {
        boolean z3;
        View view;
        int i9;
        boolean z4;
        boolean z6;
        boolean z7;
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = height + scrollY;
        if (i6 == 33) {
            z3 = true;
        } else {
            z3 = false;
        }
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view2 = null;
        boolean z8 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view3 = focusables.get(i11);
            int top = view3.getTop();
            int bottom = view3.getBottom();
            if (i7 < bottom && top < i8) {
                if (i7 < top && bottom < i8) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (view2 == null) {
                    view2 = view3;
                    z8 = z6;
                } else {
                    if ((z3 && top < view2.getTop()) || (!z3 && bottom > view2.getBottom())) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z8) {
                        if (z6) {
                            if (!z7) {
                            }
                            view2 = view3;
                        }
                    } else if (z6) {
                        view2 = view3;
                        z8 = true;
                    } else {
                        if (!z7) {
                        }
                        view2 = view3;
                    }
                }
            }
        }
        if (view2 == null) {
            view = this;
        } else {
            view = view2;
        }
        if (i7 >= scrollY && i8 <= i10) {
            z4 = false;
        } else {
            if (z3) {
                i9 = i7 - scrollY;
            } else {
                i9 = i8 - i10;
            }
            r(i9, -1, null, 0, 1, true);
            z4 = true;
        }
        if (view != findFocus()) {
            view.requestFocus(i6);
        }
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int r(int i6, int i7, MotionEvent motionEvent, int i8, int i9, boolean z3) {
        int i10;
        int i11;
        boolean z4;
        boolean z6;
        boolean z7;
        boolean z8;
        VelocityTracker velocityTracker;
        if (i9 == 1) {
            u(2, i9);
        }
        boolean c6 = this.f5833v0.c(0, i6, i9, this.f5829q0, this.f5828p0);
        int[] iArr = this.f5828p0;
        int[] iArr2 = this.f5829q0;
        if (c6) {
            i10 = i6 - iArr2[1];
            i11 = iArr[1];
        } else {
            i10 = i6;
            i11 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        if ((overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (o(i10, 0, scrollY, scrollRange) && !this.f5833v0.f(i9)) {
            z6 = true;
        } else {
            z6 = false;
        }
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f12088a.onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i7, scrollY2);
        }
        iArr2[1] = 0;
        this.f5833v0.d(0, scrollY2, 0, i10 - scrollY2, this.f5828p0, i9, iArr2);
        int i12 = i11 + iArr[1];
        int i13 = i10 - iArr2[1];
        int i14 = scrollY + i13;
        EdgeEffect edgeEffect = this.f5815b0;
        EdgeEffect edgeEffect2 = this.f5814a0;
        if (i14 < 0) {
            if (z4) {
                AbstractC0361u7.b(edgeEffect2, (-i13) / getHeight(), i8 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().f12088a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i7, true);
                }
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i14 > scrollRange && z4) {
            AbstractC0361u7.b(edgeEffect, i13 / getHeight(), 1.0f - (i8 / getWidth()));
            if (motionEvent != null) {
                z7 = false;
                getScrollFeedbackProvider().f12088a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i7, false);
            } else {
                z7 = false;
            }
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
            if (!edgeEffect2.isFinished() && edgeEffect.isFinished()) {
                z8 = z6;
            } else {
                postInvalidateOnAnimation();
                z8 = z7;
            }
            if (z8 && i9 == 0 && (velocityTracker = this.f5821i0) != null) {
                velocityTracker.clear();
            }
            if (i9 == 1) {
                w(i9);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i12;
        }
        z7 = false;
        if (!edgeEffect2.isFinished()) {
        }
        postInvalidateOnAnimation();
        z8 = z7;
        if (z8) {
            velocityTracker.clear();
        }
        if (i9 == 1) {
        }
        return i12;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!this.f5818e0) {
            Rect rect = this.f5812M;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int h6 = h(rect);
            if (h6 != 0) {
                scrollBy(0, h6);
            }
        } else {
            this.f5820g0 = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        boolean z4;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int h6 = h(rect);
        if (h6 != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            if (z3) {
                scrollBy(0, h6);
                return z4;
            }
            t(0, h6, false);
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        VelocityTracker velocityTracker;
        if (z3 && (velocityTracker = this.f5821i0) != null) {
            velocityTracker.recycle();
            this.f5821i0 = null;
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f5818e0 = true;
        super.requestLayout();
    }

    public final boolean s(EdgeEffect edgeEffect, int i6) {
        if (i6 > 0) {
            return true;
        }
        float a6 = AbstractC0361u7.a(edgeEffect) * getHeight();
        float abs = Math.abs(-i6) * 0.35f;
        float f2 = this.f5810H * 0.015f;
        double log = Math.log(abs / f2);
        double d6 = f5808y0;
        if (((float) (Math.exp((d6 / (d6 - 1.0d)) * log) * f2)) < a6) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void scrollTo(int i6, int i7) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width < width2 && i6 >= 0) {
                if (width + i6 > width2) {
                    i6 = width2 - width;
                }
            } else {
                i6 = 0;
            }
            if (height < height2 && i7 >= 0) {
                if (height + i7 > height2) {
                    i7 = height2 - height;
                }
            } else {
                i7 = 0;
            }
            if (i6 != getScrollX() || i7 != getScrollY()) {
                super.scrollTo(i6, i7);
            }
        }
    }

    public void setFillViewport(boolean z3) {
        if (z3 != this.f5822j0) {
            this.f5822j0 = z3;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        C1459f c1459f = this.f5833v0;
        if (c1459f.f12082d) {
            ViewGroup viewGroup = c1459f.f12081c;
            Field field = z.f12105a;
            AbstractC1471s.f(viewGroup);
        }
        c1459f.f12082d = z3;
    }

    public void setSmoothScrollingEnabled(boolean z3) {
        this.f5823k0 = z3;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i6) {
        return this.f5833v0.g(i6, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        w(0);
    }

    public final void t(int i6, int i7, boolean z3) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f5811L > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int max = Math.max(0, Math.min(i7 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.f5813Q.startScroll(getScrollX(), scrollY, 0, max, 250);
            if (z3) {
                u(2, 1);
            } else {
                w(1);
            }
            this.f5831s0 = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f5813Q.isFinished()) {
                this.f5813Q.abortAnimation();
                w(1);
            }
            scrollBy(i6, i7);
        }
        this.f5811L = AnimationUtils.currentAnimationTimeMillis();
    }

    public final void u(int i6, int i7) {
        this.f5833v0.g(2, i7);
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z3;
        EdgeEffect edgeEffect = this.f5814a0;
        if (AbstractC0361u7.a(edgeEffect) != 0.0f) {
            AbstractC0361u7.b(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z3 = true;
        } else {
            z3 = false;
        }
        EdgeEffect edgeEffect2 = this.f5815b0;
        if (AbstractC0361u7.a(edgeEffect2) != 0.0f) {
            AbstractC0361u7.b(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            return true;
        }
        return z3;
    }

    public final void w(int i6) {
        this.f5833v0.h(i6);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6) {
        if (getChildCount() <= 0) {
            super.addView(view, i6);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i6, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(f fVar) {
    }
}
