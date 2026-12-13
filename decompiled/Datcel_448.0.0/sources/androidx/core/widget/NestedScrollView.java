package androidx.core.widget;

import B2.x;
import D0.j;
import L5.c;
import U.AbstractC0295u;
import U.AbstractC0296v;
import U.C0282g;
import U.C0286k;
import U.C0293s;
import U.C0297w;
import U.D;
import U.InterfaceC0285j;
import U.InterfaceC0288m;
import U.L;
import U.M;
import X.e;
import X.f;
import X.g;
import X.h;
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
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC0288m, InterfaceC0285j {
    public static final float P = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: Q, reason: collision with root package name */
    public static final e f8830Q = new e(0);

    /* renamed from: R, reason: collision with root package name */
    public static final int[] f8831R = {R.attr.fillViewport};

    /* renamed from: A, reason: collision with root package name */
    public boolean f8832A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f8833B;

    /* renamed from: C, reason: collision with root package name */
    public final int f8834C;

    /* renamed from: D, reason: collision with root package name */
    public final int f8835D;

    /* renamed from: E, reason: collision with root package name */
    public final int f8836E;

    /* renamed from: F, reason: collision with root package name */
    public int f8837F;

    /* renamed from: G, reason: collision with root package name */
    public final int[] f8838G;

    /* renamed from: H, reason: collision with root package name */
    public final int[] f8839H;

    /* renamed from: I, reason: collision with root package name */
    public int f8840I;

    /* renamed from: J, reason: collision with root package name */
    public int f8841J;

    /* renamed from: K, reason: collision with root package name */
    public h f8842K;

    /* renamed from: L, reason: collision with root package name */
    public final j f8843L;

    /* renamed from: M, reason: collision with root package name */
    public final C0286k f8844M;

    /* renamed from: N, reason: collision with root package name */
    public float f8845N;

    /* renamed from: O, reason: collision with root package name */
    public final C0282g f8846O;

    /* renamed from: a, reason: collision with root package name */
    public final float f8847a;

    /* renamed from: b, reason: collision with root package name */
    public long f8848b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f8849c;

    /* renamed from: d, reason: collision with root package name */
    public final OverScroller f8850d;

    /* renamed from: e, reason: collision with root package name */
    public final EdgeEffect f8851e;

    /* renamed from: f, reason: collision with root package name */
    public final EdgeEffect f8852f;

    /* renamed from: t, reason: collision with root package name */
    public C0293s f8853t;

    /* renamed from: u, reason: collision with root package name */
    public int f8854u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f8855v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f8856w;

    /* renamed from: x, reason: collision with root package name */
    public View f8857x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f8858y;

    /* renamed from: z, reason: collision with root package name */
    public VelocityTracker f8859z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.linn.datcel.R.attr.nestedScrollViewStyle);
        this.f8849c = new Rect();
        this.f8855v = true;
        this.f8856w = false;
        this.f8857x = null;
        this.f8858y = false;
        this.f8833B = true;
        this.f8837F = -1;
        this.f8838G = new int[2];
        this.f8839H = new int[2];
        this.f8846O = new C0282g(getContext(), new c(this));
        int i9 = Build.VERSION.SDK_INT;
        this.f8851e = i9 >= 31 ? X.c.a(context, attributeSet) : new EdgeEffect(context);
        this.f8852f = i9 >= 31 ? X.c.a(context, attributeSet) : new EdgeEffect(context);
        this.f8847a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f8850d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f8834C = viewConfiguration.getScaledTouchSlop();
        this.f8835D = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8836E = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8831R, com.linn.datcel.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f8843L = new j(3);
        this.f8844M = new C0286k(this);
        setNestedScrollingEnabled(true);
        L.m(this, f8830Q);
    }

    private C0293s getScrollFeedbackProvider() {
        if (this.f8853t == null) {
            this.f8853t = new C0293s(this);
        }
        return this.f8853t;
    }

    public static boolean l(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && l((View) parent, nestedScrollView);
    }

    @Override // U.InterfaceC0287l
    public final void a(View view, View view2, int i9, int i10) {
        j jVar = this.f8843L;
        if (i10 == 1) {
            jVar.f1283c = i9;
        } else {
            jVar.f1282b = i9;
        }
        this.f8844M.g(2, i10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // U.InterfaceC0287l
    public final void b(View view, int i9) {
        j jVar = this.f8843L;
        if (i9 == 1) {
            jVar.f1283c = 0;
        } else {
            jVar.f1282b = 0;
        }
        w(i9);
    }

    @Override // U.InterfaceC0287l
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
        this.f8844M.c(i9, i10, i11, iArr, null);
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
        int i9;
        if (this.f8850d.isFinished()) {
            return;
        }
        this.f8850d.computeScrollOffset();
        int currY = this.f8850d.getCurrY();
        int i10 = currY - this.f8841J;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f8852f;
        EdgeEffect edgeEffect2 = this.f8851e;
        if (i10 <= 0 || x.m(edgeEffect2) == 0.0f) {
            if (i10 < 0 && x.m(edgeEffect) != 0.0f) {
                float f9 = height;
                round = Math.round(x.s(edgeEffect, (i10 * 4.0f) / f9, 0.5f) * (f9 / 4.0f));
                if (round != i10) {
                    edgeEffect.finish();
                }
            }
            int i11 = i10;
            this.f8841J = currY;
            int[] iArr = this.f8839H;
            iArr[1] = 0;
            this.f8844M.c(0, i11, 1, iArr, null);
            i9 = i11 - iArr[1];
            int scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                f.a(this, Math.abs(this.f8850d.getCurrVelocity()));
            }
            if (i9 != 0) {
                int scrollY = getScrollY();
                p(i9, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i12 = i9 - scrollY2;
                iArr[1] = 0;
                this.f8844M.d(0, scrollY2, 0, i12, this.f8838G, 1, iArr);
                i9 = i12 - iArr[1];
            }
            if (i9 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i9 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.f8850d.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f8850d.getCurrVelocity());
                    }
                }
                this.f8850d.abortAnimation();
                w(1);
            }
            if (this.f8850d.isFinished()) {
                postInvalidateOnAnimation();
                return;
            } else {
                w(1);
                return;
            }
        }
        round = Math.round(x.s(edgeEffect2, ((-i10) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (round != i10) {
            edgeEffect2.finish();
        }
        i10 -= round;
        int i112 = i10;
        this.f8841J = currY;
        int[] iArr2 = this.f8839H;
        iArr2[1] = 0;
        this.f8844M.c(0, i112, 1, iArr2, null);
        i9 = i112 - iArr2[1];
        int scrollRange2 = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
        }
        if (i9 != 0) {
        }
        if (i9 != 0) {
        }
        if (this.f8850d.isFinished()) {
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
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? (scrollY - max) + bottom : bottom;
    }

    @Override // U.InterfaceC0288m
    public final void d(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        n(i12, i13, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || i(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f9, float f10, boolean z8) {
        return this.f8844M.a(f9, f10, z8);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f9, float f10) {
        return this.f8844M.b(f9, f10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2) {
        return this.f8844M.c(i9, i10, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr) {
        return this.f8844M.d(i9, i10, i11, i12, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i9;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f8851e;
        int i10 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                i9 = getPaddingLeft();
            } else {
                i9 = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate(i9, min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f8852f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            i10 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            max -= getPaddingBottom();
        }
        canvas.translate(i10 - width2, max);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(save2);
    }

    @Override // U.InterfaceC0287l
    public final void e(View view, int i9, int i10, int i11, int i12, int i13) {
        n(i12, i13, null);
    }

    @Override // U.InterfaceC0287l
    public final boolean f(View view, View view2, int i9, int i10) {
        return (i9 & 2) != 0;
    }

    public final boolean g(int i9) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View view = findFocus;
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i9);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m(findNextFocus, maxScrollAmount, getHeight())) {
            if (i9 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i9 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i9 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            s(maxScrollAmount, -1, null, 0, 1, true);
        } else {
            Rect rect = this.f8849c;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            s(h(rect), -1, null, 0, 1, true);
            findNextFocus.requestFocus(i9);
        }
        if (view != null && view.isFocused() && !m(view, 0, getHeight())) {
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
        j jVar = this.f8843L;
        return jVar.f1283c | jVar.f1282b;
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
        if (this.f8845N == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f8845N = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f8845N;
    }

    public final int h(Rect rect) {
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
        int i10 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i9 - verticalFadingEdgeLength : i9;
        int i11 = rect.bottom;
        if (i11 > i10 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i10, (childAt.getBottom() + layoutParams.bottomMargin) - i9);
        }
        if (rect.top >= scrollY || i11 >= i10) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i10 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f8844M.f(0);
    }

    public final boolean i(KeyEvent keyEvent) {
        this.f8849c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return keyEvent.isAltPressed() ? k(33) : g(33);
                    }
                    if (keyCode == 20) {
                        return keyEvent.isAltPressed() ? k(130) : g(130);
                    }
                    if (keyCode == 62) {
                        q(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                    if (keyCode == 92) {
                        return k(33);
                    }
                    if (keyCode == 93) {
                        return k(130);
                    }
                    if (keyCode == 122) {
                        q(33);
                        return false;
                    }
                    if (keyCode == 123) {
                        q(130);
                        return false;
                    }
                }
                return false;
            }
        }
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

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f8844M.f6702d;
    }

    public final void j(int i9) {
        if (getChildCount() > 0) {
            this.f8850d.fling(getScrollX(), getScrollY(), 0, i9, 0, 0, Integer.MIN_VALUE, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, 0, 0);
            this.f8844M.g(2, 1);
            this.f8841J = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                f.a(this, Math.abs(this.f8850d.getCurrVelocity()));
            }
        }
    }

    public final boolean k(int i9) {
        int childCount;
        boolean z8 = i9 == 130;
        int height = getHeight();
        Rect rect = this.f8849c;
        rect.top = 0;
        rect.bottom = height;
        if (z8 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return r(i9, rect.top, rect.bottom);
    }

    public final boolean m(View view, int i9, int i10) {
        Rect rect = this.f8849c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i9 >= getScrollY() && rect.top - i9 <= getScrollY() + i10;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i9, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(int i9, int i10, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i9);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f8844M.d(0, scrollY2, 0, i9 - scrollY2, null, i10, iArr);
    }

    public final void o(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f8837F) {
            int i9 = actionIndex == 0 ? 1 : 0;
            this.f8854u = (int) motionEvent.getY(i9);
            this.f8837F = motionEvent.getPointerId(i9);
            VelocityTracker velocityTracker = this.f8859z;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8856w = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x0131, code lost:
    
        if (r6 >= 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x00dd, code lost:
    
        if (r7 >= 0) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02cb  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f9;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int scaledMaximumFlingVelocity;
        boolean z8;
        VelocityTracker velocityTracker;
        float f10;
        float f11;
        long j9;
        float f12;
        float sqrt;
        int i14;
        float f13;
        VelocityTracker velocityTracker2;
        int i15;
        float f14;
        if (motionEvent.getAction() != 8 || this.f8858y) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            float axisValue = motionEvent.getAxisValue(9);
            i10 = (int) motionEvent.getX();
            i9 = 9;
            f9 = axisValue;
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            float axisValue2 = motionEvent.getAxisValue(26);
            i10 = getWidth() / 2;
            f9 = axisValue2;
            i9 = 26;
        } else {
            f9 = 0.0f;
            i9 = 0;
            i10 = 0;
        }
        if (f9 == 0.0f) {
            return false;
        }
        s(-((int) (getVerticalScrollFactorCompat() * f9)), i9, motionEvent, i10, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i9 != 0) {
            C0282g c0282g = this.f8846O;
            c0282g.getClass();
            int source = motionEvent.getSource();
            int deviceId = motionEvent.getDeviceId();
            int i16 = c0282g.f6690f;
            int[] iArr = c0282g.f6692h;
            int i17 = 1;
            if (i16 == source && c0282g.f6691g == deviceId && c0282g.f6689e == i9) {
                z8 = false;
                i11 = 20;
                i12 = 0;
            } else {
                Context context = c0282g.f6685a;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                i11 = 20;
                int deviceId2 = motionEvent.getDeviceId();
                int source2 = motionEvent.getSource();
                i12 = 0;
                int i18 = Build.VERSION.SDK_INT;
                if (i18 >= 34) {
                    Method method = M.f6630a;
                    i13 = AbstractC0295u.f(viewConfiguration, deviceId2, i9, source2);
                } else {
                    Method method2 = M.f6630a;
                    InputDevice device = InputDevice.getDevice(deviceId2);
                    if (device != null && device.getMotionRange(i9, source2) != null) {
                        Resources resources = context.getResources();
                        int identifier = (source2 == 4194304 && i9 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier == -1) {
                            i13 = viewConfiguration.getScaledMinimumFlingVelocity();
                        } else if (identifier != 0) {
                            i13 = resources.getDimensionPixelSize(identifier);
                        }
                    }
                    i13 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                }
                iArr[0] = i13;
                int deviceId3 = motionEvent.getDeviceId();
                int source3 = motionEvent.getSource();
                if (i18 >= 34) {
                    scaledMaximumFlingVelocity = AbstractC0295u.e(viewConfiguration, deviceId3, i9, source3);
                } else {
                    InputDevice device2 = InputDevice.getDevice(deviceId3);
                    if ((device2 == null || device2.getMotionRange(i9, source3) == null) ? false : true) {
                        Resources resources2 = context.getResources();
                        int identifier2 = (source3 == 4194304 && i9 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier2 == -1) {
                            scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                        } else if (identifier2 != 0) {
                            scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2);
                        }
                    }
                    scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                }
                iArr[1] = scaledMaximumFlingVelocity;
                c0282g.f6690f = source;
                c0282g.f6691g = deviceId;
                c0282g.f6689e = i9;
                z8 = true;
            }
            if (iArr[i12] == Integer.MAX_VALUE) {
                VelocityTracker velocityTracker3 = c0282g.f6687c;
                if (velocityTracker3 == null) {
                    return true;
                }
                velocityTracker3.recycle();
                c0282g.f6687c = null;
                return true;
            }
            if (c0282g.f6687c == null) {
                c0282g.f6687c = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker4 = c0282g.f6687c;
            Map map = AbstractC0296v.f6717a;
            velocityTracker4.addMovement(motionEvent);
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map map2 = AbstractC0296v.f6717a;
                if (!map2.containsKey(velocityTracker4)) {
                    map2.put(velocityTracker4, new C0297w());
                }
                C0297w c0297w = (C0297w) map2.get(velocityTracker4);
                c0297w.getClass();
                long eventTime = motionEvent.getEventTime();
                int i19 = c0297w.f6721d;
                long[] jArr = c0297w.f6719b;
                if (i19 != 0 && eventTime - jArr[c0297w.f6722e] > 40) {
                    c0297w.f6721d = i12;
                    c0297w.f6720c = 0.0f;
                }
                int i20 = (c0297w.f6722e + 1) % 20;
                c0297w.f6722e = i20;
                int i21 = c0297w.f6721d;
                if (i21 != i11) {
                    c0297w.f6721d = i21 + 1;
                }
                c0297w.f6718a[i20] = motionEvent.getAxisValue(26);
                jArr[c0297w.f6722e] = eventTime;
            }
            float f15 = Float.MAX_VALUE;
            velocityTracker4.computeCurrentVelocity(PipesIterator.DEFAULT_QUEUE_SIZE, Float.MAX_VALUE);
            C0297w c0297w2 = (C0297w) AbstractC0296v.f6717a.get(velocityTracker4);
            if (c0297w2 != null) {
                int i22 = c0297w2.f6721d;
                if (i22 >= 2) {
                    int i23 = c0297w2.f6722e;
                    int i24 = ((i23 + 20) - (i22 - 1)) % 20;
                    long[] jArr2 = c0297w2.f6719b;
                    long j10 = jArr2[i23];
                    while (true) {
                        j9 = jArr2[i24];
                        if (j10 - j9 <= 100) {
                            break;
                        }
                        c0297w2.f6721d--;
                        i24 = (i24 + 1) % 20;
                    }
                    int i25 = c0297w2.f6721d;
                    if (i25 >= 2) {
                        float[] fArr = c0297w2.f6718a;
                        if (i25 == 2) {
                            int i26 = (i24 + 1) % 20;
                            if (j9 != jArr2[i26]) {
                                velocityTracker = velocityTracker4;
                                f12 = Float.MAX_VALUE;
                                i14 = 1000;
                                sqrt = fArr[i26] / (r17 - j9);
                            }
                        } else {
                            float f16 = 0.0f;
                            int i27 = 0;
                            int i28 = 0;
                            while (true) {
                                if (i27 >= c0297w2.f6721d - 1) {
                                    break;
                                }
                                int i29 = i27 + i24;
                                long j11 = jArr2[i29 % 20];
                                int i30 = (i29 + 1) % 20;
                                if (jArr2[i30] == j11) {
                                    velocityTracker2 = velocityTracker4;
                                    f13 = f15;
                                    i15 = i17;
                                } else {
                                    i28++;
                                    f13 = f15;
                                    velocityTracker2 = velocityTracker4;
                                    float sqrt2 = (f16 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f16) * 2.0f));
                                    float f17 = fArr[i30] / (jArr2[i30] - j11);
                                    float abs = (Math.abs(f17) * (f17 - sqrt2)) + f16;
                                    i15 = i17;
                                    if (i28 == i15) {
                                        abs *= 0.5f;
                                    }
                                    f16 = abs;
                                }
                                i27 += i15;
                                f15 = f13;
                                i17 = i15;
                                velocityTracker4 = velocityTracker2;
                            }
                            velocityTracker = velocityTracker4;
                            f12 = f15;
                            sqrt = ((float) Math.sqrt(Math.abs(f16) * 2.0f)) * (f16 < 0.0f ? -1.0f : 1.0f);
                            i14 = PipesIterator.DEFAULT_QUEUE_SIZE;
                        }
                        f14 = sqrt * i14;
                        c0297w2.f6720c = f14;
                        if (f14 >= (-Math.abs(f12))) {
                            c0297w2.f6720c = -Math.abs(f12);
                        } else if (c0297w2.f6720c > Math.abs(f12)) {
                            c0297w2.f6720c = Math.abs(f12);
                        }
                    }
                }
                velocityTracker = velocityTracker4;
                f12 = Float.MAX_VALUE;
                i14 = 1000;
                sqrt = 0.0f;
                f14 = sqrt * i14;
                c0297w2.f6720c = f14;
                if (f14 >= (-Math.abs(f12))) {
                }
            } else {
                velocityTracker = velocityTracker4;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                f10 = AbstractC0295u.b(velocityTracker, i9);
            } else {
                VelocityTracker velocityTracker5 = velocityTracker;
                if (i9 == 0) {
                    f10 = velocityTracker5.getXVelocity();
                } else if (i9 == 1) {
                    f10 = velocityTracker5.getYVelocity();
                } else {
                    C0297w c0297w3 = (C0297w) AbstractC0296v.f6717a.get(velocityTracker5);
                    f10 = (c0297w3 == null || i9 != 26) ? 0.0f : c0297w3.f6720c;
                }
            }
            NestedScrollView nestedScrollView = (NestedScrollView) c0282g.f6686b.f4340a;
            float f18 = f10 * (-nestedScrollView.getVerticalScrollFactorCompat());
            float signum = Math.signum(f18);
            if (z8 || (signum != Math.signum(c0282g.f6688d) && signum != 0.0f)) {
                nestedScrollView.f8850d.abortAnimation();
            }
            if (Math.abs(f18) >= iArr[0]) {
                float max = Math.max(-r4, Math.min(f18, iArr[1]));
                if (max == 0.0f) {
                    f11 = 0.0f;
                } else {
                    nestedScrollView.f8850d.abortAnimation();
                    nestedScrollView.j((int) max);
                    f11 = max;
                }
                c0282g.f6688d = f11;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z8 = true;
        if (action == 2 && this.f8858y) {
            return true;
        }
        int i9 = action & 255;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 == 2) {
                    int i10 = this.f8837F;
                    if (i10 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i10);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                        } else {
                            int y8 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y8 - this.f8854u) > this.f8834C && (2 & getNestedScrollAxes()) == 0) {
                                this.f8858y = true;
                                this.f8854u = y8;
                                if (this.f8859z == null) {
                                    this.f8859z = VelocityTracker.obtain();
                                }
                                this.f8859z.addMovement(motionEvent);
                                this.f8840I = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i9 != 3) {
                    if (i9 == 6) {
                        o(motionEvent);
                    }
                }
            }
            this.f8858y = false;
            this.f8837F = -1;
            VelocityTracker velocityTracker = this.f8859z;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f8859z = null;
            }
            if (this.f8850d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            w(0);
        } else {
            int y9 = (int) motionEvent.getY();
            int x8 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y9 >= childAt.getTop() - scrollY && y9 < childAt.getBottom() - scrollY && x8 >= childAt.getLeft() && x8 < childAt.getRight()) {
                    this.f8854u = y9;
                    this.f8837F = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f8859z;
                    if (velocityTracker2 == null) {
                        this.f8859z = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f8859z.addMovement(motionEvent);
                    this.f8850d.computeScrollOffset();
                    if (!v(motionEvent) && this.f8850d.isFinished()) {
                        z8 = false;
                    }
                    this.f8858y = z8;
                    this.f8844M.g(2, 0);
                }
            }
            if (!v(motionEvent) && this.f8850d.isFinished()) {
                z8 = false;
            }
            this.f8858y = z8;
            VelocityTracker velocityTracker3 = this.f8859z;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f8859z = null;
            }
        }
        return this.f8858y;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        int i13;
        super.onLayout(z8, i9, i10, i11, i12);
        int i14 = 0;
        this.f8855v = false;
        View view = this.f8857x;
        if (view != null && l(view, this)) {
            View view2 = this.f8857x;
            Rect rect = this.f8849c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int h9 = h(rect);
            if (h9 != 0) {
                scrollBy(0, h9);
            }
        }
        this.f8857x = null;
        if (!this.f8856w) {
            if (this.f8842K != null) {
                scrollTo(getScrollX(), this.f8842K.f7324a);
                this.f8842K = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i13 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i13 = 0;
            }
            int paddingTop = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i13 && scrollY >= 0) {
                i14 = paddingTop + scrollY > i13 ? i13 - paddingTop : scrollY;
            }
            if (i14 != scrollY) {
                scrollTo(getScrollX(), i14);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f8856w = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f8832A && View.MeasureSpec.getMode(i10) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f9, float f10, boolean z8) {
        if (z8) {
            return false;
        }
        dispatchNestedFling(0.0f, f10, true);
        j((int) f10);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f9, float f10) {
        return this.f8844M.b(f9, f10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
        this.f8844M.c(i9, i10, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        n(i12, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        a(view, view2, i9, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i9, int i10, boolean z8, boolean z9) {
        super.scrollTo(i9, i10);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i9, Rect rect) {
        if (i9 == 2) {
            i9 = 130;
        } else if (i9 == 1) {
            i9 = 33;
        }
        View findNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i9) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i9);
        if (findNextFocus != null && m(findNextFocus, 0, getHeight())) {
            return findNextFocus.requestFocus(i9, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.getSuperState());
        this.f8842K = hVar;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        hVar.f7324a = getScrollY();
        return hVar;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i9, int i10, int i11, int i12) {
        super.onScrollChanged(i9, i10, i11, i12);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !m(findFocus, 0, i12)) {
            return;
        }
        Rect rect = this.f8849c;
        findFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(findFocus, rect);
        int h9 = h(rect);
        if (h9 != 0) {
            if (this.f8833B) {
                u(0, h9, false);
            } else {
                scrollBy(0, h9);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        return f(view, view2, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float s5;
        int round;
        int i9;
        ViewParent parent2;
        if (this.f8859z == null) {
            this.f8859z = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f8840I = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f9 = 0.0f;
        obtain.offsetLocation(0.0f, this.f8840I);
        C0286k c0286k = this.f8844M;
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f8852f;
            EdgeEffect edgeEffect2 = this.f8851e;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f8859z;
                velocityTracker.computeCurrentVelocity(PipesIterator.DEFAULT_QUEUE_SIZE, this.f8836E);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f8837F);
                if (Math.abs(yVelocity) >= this.f8835D) {
                    if (x.m(edgeEffect2) != 0.0f) {
                        if (t(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            j(-yVelocity);
                        }
                    } else if (x.m(edgeEffect) != 0.0f) {
                        int i10 = -yVelocity;
                        if (t(edgeEffect, i10)) {
                            edgeEffect.onAbsorb(i10);
                        } else {
                            j(i10);
                        }
                    } else {
                        int i11 = -yVelocity;
                        float f10 = i11;
                        if (!c0286k.b(0.0f, f10)) {
                            dispatchNestedFling(0.0f, f10, true);
                            j(i11);
                        }
                    }
                } else if (this.f8850d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f8837F = -1;
                this.f8858y = false;
                VelocityTracker velocityTracker2 = this.f8859z;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f8859z = null;
                }
                w(0);
                this.f8851e.onRelease();
                this.f8852f.onRelease();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f8837F);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f8837F + " in onTouchEvent");
                } else {
                    int y8 = (int) motionEvent.getY(findPointerIndex);
                    int i12 = this.f8854u - y8;
                    float x8 = motionEvent.getX(findPointerIndex) / getWidth();
                    float height = i12 / getHeight();
                    if (x.m(edgeEffect2) != 0.0f) {
                        s5 = -x.s(edgeEffect2, -height, x8);
                        if (x.m(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        if (x.m(edgeEffect) != 0.0f) {
                            s5 = x.s(edgeEffect, height, 1.0f - x8);
                            if (x.m(edgeEffect) == 0.0f) {
                                edgeEffect.onRelease();
                            }
                        }
                        round = Math.round(f9 * getHeight());
                        if (round != 0) {
                            invalidate();
                        }
                        i9 = i12 - round;
                        if (!this.f8858y && Math.abs(i9) > this.f8834C) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f8858y = true;
                            i9 = i9 <= 0 ? i9 - this.f8834C : i9 + this.f8834C;
                        }
                        if (this.f8858y) {
                            int s9 = s(i9, 1, motionEvent, (int) motionEvent.getX(findPointerIndex), 0, false);
                            this.f8854u = y8 - s9;
                            this.f8840I += s9;
                        }
                    }
                    f9 = s5;
                    round = Math.round(f9 * getHeight());
                    if (round != 0) {
                    }
                    i9 = i12 - round;
                    if (!this.f8858y) {
                        parent2 = getParent();
                        if (parent2 != null) {
                        }
                        this.f8858y = true;
                        if (i9 <= 0) {
                        }
                    }
                    if (this.f8858y) {
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f8858y && getChildCount() > 0 && this.f8850d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f8837F = -1;
                this.f8858y = false;
                VelocityTracker velocityTracker3 = this.f8859z;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f8859z = null;
                }
                w(0);
                this.f8851e.onRelease();
                this.f8852f.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f8854u = (int) motionEvent.getY(actionIndex);
                this.f8837F = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                o(motionEvent);
                this.f8854u = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f8837F));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f8858y && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f8850d.isFinished()) {
                this.f8850d.abortAnimation();
                w(1);
            }
            int y9 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f8854u = y9;
            this.f8837F = pointerId;
            c0286k.g(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f8859z;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final boolean p(int i9, int i10, int i11, int i12) {
        int i13;
        boolean z8;
        int i14;
        boolean z9;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i15 = i11 + i9;
        if (i10 <= 0 && i10 >= 0) {
            i13 = i10;
            z8 = false;
        } else {
            i13 = 0;
            z8 = true;
        }
        if (i15 > i12) {
            i14 = i12;
        } else {
            if (i15 >= 0) {
                i14 = i15;
                z9 = false;
                if (z9 && !this.f8844M.f(1)) {
                    this.f8850d.springBack(i13, i14, 0, 0, 0, getScrollRange());
                }
                super.scrollTo(i13, i14);
                return !z8 || z9;
            }
            i14 = 0;
        }
        z9 = true;
        if (z9) {
            this.f8850d.springBack(i13, i14, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i13, i14);
        if (z8) {
        }
    }

    public final void q(int i9) {
        boolean z8 = i9 == 130;
        int height = getHeight();
        Rect rect = this.f8849c;
        if (z8) {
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
        int i10 = rect.top;
        int i11 = height + i10;
        rect.bottom = i11;
        r(i9, i10, i11);
    }

    public final boolean r(int i9, int i10, int i11) {
        boolean z8;
        int height = getHeight();
        int scrollY = getScrollY();
        int i12 = height + scrollY;
        boolean z9 = i9 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z10 = false;
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = focusables.get(i13);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z11 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z10 = z11;
                } else {
                    boolean z12 = (z9 && top < view.getTop()) || (!z9 && bottom > view.getBottom());
                    if (z10) {
                        if (z11) {
                            if (!z12) {
                            }
                            view = view2;
                        }
                    } else if (z11) {
                        view = view2;
                        z10 = true;
                    } else {
                        if (!z12) {
                        }
                        view = view2;
                    }
                }
            }
        }
        View view3 = view == null ? this : view;
        if (i10 < scrollY || i11 > i12) {
            s(z9 ? i10 - scrollY : i11 - i12, -1, null, 0, 1, true);
            z8 = true;
        } else {
            z8 = false;
        }
        if (view3 != findFocus()) {
            view3.requestFocus(i9);
        }
        return z8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f8855v) {
            this.f8857x = view2;
        } else {
            Rect rect = this.f8849c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int h9 = h(rect);
            if (h9 != 0) {
                scrollBy(0, h9);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z8) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int h9 = h(rect);
        boolean z9 = h9 != 0;
        if (z9) {
            if (z8) {
                scrollBy(0, h9);
                return z9;
            }
            u(0, h9, false);
        }
        return z9;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z8) {
        VelocityTracker velocityTracker;
        if (z8 && (velocityTracker = this.f8859z) != null) {
            velocityTracker.recycle();
            this.f8859z = null;
        }
        super.requestDisallowInterceptTouchEvent(z8);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f8855v = true;
        super.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int s(int i9, int i10, MotionEvent motionEvent, int i11, int i12, boolean z8) {
        int i13;
        int i14;
        boolean z9;
        boolean z10;
        VelocityTracker velocityTracker;
        C0286k c0286k = this.f8844M;
        if (i12 == 1) {
            c0286k.g(2, i12);
        }
        boolean c3 = this.f8844M.c(0, i9, i12, this.f8839H, this.f8838G);
        int[] iArr = this.f8839H;
        int[] iArr2 = this.f8838G;
        if (c3) {
            i13 = i9 - iArr[1];
            i14 = iArr2[1];
        } else {
            i13 = i9;
            i14 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z11 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z8;
        boolean z12 = p(i13, 0, scrollY, scrollRange) && !c0286k.f(i12);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f6714a.j(motionEvent.getDeviceId(), motionEvent.getSource(), i10, scrollY2);
        }
        iArr[1] = 0;
        this.f8844M.d(0, scrollY2, 0, i13 - scrollY2, this.f8838G, i12, iArr);
        int i15 = i14 + iArr2[1];
        int i16 = i13 - iArr[1];
        int i17 = scrollY + i16;
        EdgeEffect edgeEffect = this.f8852f;
        EdgeEffect edgeEffect2 = this.f8851e;
        if (i17 < 0) {
            if (z11) {
                x.s(edgeEffect2, (-i16) / getHeight(), i11 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().f6714a.b(motionEvent.getDeviceId(), motionEvent.getSource(), i10, true);
                }
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i17 > scrollRange && z11) {
            x.s(edgeEffect, i16 / getHeight(), 1.0f - (i11 / getWidth()));
            if (motionEvent != null) {
                z9 = false;
                getScrollFeedbackProvider().f6714a.b(motionEvent.getDeviceId(), motionEvent.getSource(), i10, false);
            } else {
                z9 = false;
            }
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
            if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                postInvalidateOnAnimation();
                z10 = z9;
            } else {
                z10 = z12;
            }
            if (z10 && i12 == 0 && (velocityTracker = this.f8859z) != null) {
                velocityTracker.clear();
            }
            if (i12 == 1) {
                w(i12);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i15;
        }
        z9 = false;
        if (edgeEffect2.isFinished()) {
        }
        postInvalidateOnAnimation();
        z10 = z9;
        if (z10) {
            velocityTracker.clear();
        }
        if (i12 == 1) {
        }
        return i15;
    }

    @Override // android.view.View
    public final void scrollTo(int i9, int i10) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i9 < 0) {
                i9 = 0;
            } else if (width + i9 > width2) {
                i9 = width2 - width;
            }
            if (height >= height2 || i10 < 0) {
                i10 = 0;
            } else if (height + i10 > height2) {
                i10 = height2 - height;
            }
            if (i9 == getScrollX() && i10 == getScrollY()) {
                return;
            }
            super.scrollTo(i9, i10);
        }
    }

    public void setFillViewport(boolean z8) {
        if (z8 != this.f8832A) {
            this.f8832A = z8;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z8) {
        C0286k c0286k = this.f8844M;
        if (c0286k.f6702d) {
            WeakHashMap weakHashMap = L.f6624a;
            D.m(c0286k.f6701c);
        }
        c0286k.f6702d = z8;
    }

    public void setSmoothScrollingEnabled(boolean z8) {
        this.f8833B = z8;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i9) {
        return this.f8844M.g(i9, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        w(0);
    }

    public final boolean t(EdgeEffect edgeEffect, int i9) {
        if (i9 > 0) {
            return true;
        }
        float m = x.m(edgeEffect) * getHeight();
        float abs = Math.abs(-i9) * 0.35f;
        float f9 = this.f8847a * 0.015f;
        double log = Math.log(abs / f9);
        double d4 = P;
        return ((float) (Math.exp((d4 / (d4 - 1.0d)) * log) * ((double) f9))) < m;
    }

    public final void u(int i9, int i10, boolean z8) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f8848b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f8850d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i10 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z8) {
                this.f8844M.g(2, 1);
            } else {
                w(1);
            }
            this.f8841J = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f8850d.isFinished()) {
                this.f8850d.abortAnimation();
                w(1);
            }
            scrollBy(i9, i10);
        }
        this.f8848b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z8;
        EdgeEffect edgeEffect = this.f8851e;
        if (x.m(edgeEffect) != 0.0f) {
            x.s(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z8 = true;
        } else {
            z8 = false;
        }
        EdgeEffect edgeEffect2 = this.f8852f;
        if (x.m(edgeEffect2) == 0.0f) {
            return z8;
        }
        x.s(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void w(int i9) {
        this.f8844M.h(i9);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9) {
        if (getChildCount() <= 0) {
            super.addView(view, i9);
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
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i9, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(g gVar) {
    }
}
