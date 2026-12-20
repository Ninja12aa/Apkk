package com.genexus.android.core.usercontrols.matrixgrid;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.Scroller;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class e extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private d f7591a;

    /* renamed from: b, reason: collision with root package name */
    private long f7592b;

    /* renamed from: c, reason: collision with root package name */
    private final Rect f7593c;

    /* renamed from: d, reason: collision with root package name */
    private Scroller f7594d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7595e;

    /* renamed from: f, reason: collision with root package name */
    private float f7596f;

    /* renamed from: g, reason: collision with root package name */
    private float f7597g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7598h;

    /* renamed from: i, reason: collision with root package name */
    private View f7599i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7600j;

    /* renamed from: k, reason: collision with root package name */
    private VelocityTracker f7601k;

    /* renamed from: l, reason: collision with root package name */
    private int f7602l;

    /* renamed from: m, reason: collision with root package name */
    private int f7603m;

    /* renamed from: n, reason: collision with root package name */
    private int f7604n;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7591a = null;
        this.f7593c = new Rect();
        this.f7598h = true;
        this.f7599i = null;
        this.f7600j = false;
        k();
    }

    private boolean b() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            return getHeight() < (childAt.getHeight() + getPaddingTop()) + getPaddingBottom() || getWidth() < (childAt.getWidth() + getPaddingLeft()) + getPaddingRight();
        }
        return false;
    }

    private int c(int i10, int i11, int i12) {
        if (i11 >= i12 || i10 < 0) {
            return 0;
        }
        return i11 + i10 > i12 ? i12 - i11 : i10;
    }

    private void e(int i10, int i11) {
        if (i10 == 0 && i11 == 0) {
            return;
        }
        p(i10, i11);
    }

    private View g(boolean z10, int i10, int i11, boolean z11, int i12, int i13) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z12 = false;
        for (int i14 = 0; i14 < size; i14++) {
            View view2 = focusables.get(i14);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            int left = view2.getLeft();
            int right = view2.getRight();
            if (i10 < bottom && top < i11 && i12 < right && left < i13) {
                boolean z13 = i10 < top && bottom < i11 && i12 < left && right < i13;
                if (view == null) {
                    view = view2;
                    z12 = z13;
                } else {
                    boolean z14 = (z10 && top < view.getTop()) || (!z10 && bottom > view.getBottom());
                    boolean z15 = (z11 && left < view.getLeft()) || (!z11 && right > view.getRight());
                    if (z12) {
                        if (z13) {
                            if (z14) {
                                if (!z15) {
                                }
                                view = view2;
                            }
                        }
                    } else if (z13) {
                        view = view2;
                        z12 = true;
                    } else if (z14) {
                        if (!z15) {
                        }
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    private View h(boolean z10, int i10, boolean z11, int i11, View view) {
        return null;
    }

    private void k() {
        this.f7594d = new Scroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f7602l = viewConfiguration.getScaledTouchSlop();
        this.f7603m = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7604n = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private boolean l(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && l((View) parent, view2);
    }

    private boolean m(int i10, int i11, int i12, int i13, int i14, int i15) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i16 = scrollY + height;
        boolean z10 = true;
        boolean z11 = i10 == 33;
        int width = getWidth();
        int scrollX = getScrollX();
        int i17 = scrollX + width;
        boolean z12 = i13 == 33;
        View g10 = g(z11, i11, i12, z12, i14, i15);
        if (g10 == null) {
            g10 = this;
        }
        if ((i11 < scrollY || i12 > i16) && (i14 < scrollX || i15 > i17)) {
            e(z12 ? i14 - scrollX : i15 - i17, z11 ? i11 - scrollY : i12 - i16);
        } else {
            z10 = false;
        }
        if (g10 != findFocus() && g10.requestFocus(i10)) {
            this.f7595e = false;
        }
        return z10;
    }

    private void n(View view) {
        view.getDrawingRect(this.f7593c);
        offsetDescendantRectToMyCoords(view, this.f7593c);
        int d10 = d(this.f7593c);
        if (d10 != 0) {
            scrollBy(0, d10);
        }
    }

    private boolean o(Rect rect, boolean z10) {
        int d10 = d(rect);
        boolean z11 = d10 != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, d10);
            } else {
                p(0, d10);
            }
        }
        return z11;
    }

    public boolean a(int i10, boolean z10) {
        int bottom;
        int bottom2;
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
        int maxScrollAmountHorizontal = z10 ? getMaxScrollAmountHorizontal() : getMaxScrollAmountVertical();
        if (z10) {
            if (findNextFocus == null) {
                if (i10 == 33 && getScrollY() < maxScrollAmountHorizontal) {
                    maxScrollAmountHorizontal = getScrollY();
                } else if (i10 == 130 && getChildCount() > 0 && (bottom = getChildAt(0).getBottom() - (getScrollY() + getHeight())) < maxScrollAmountHorizontal) {
                    maxScrollAmountHorizontal = bottom;
                }
                if (maxScrollAmountHorizontal == 0) {
                    return false;
                }
                if (i10 != 130) {
                    maxScrollAmountHorizontal = -maxScrollAmountHorizontal;
                }
                e(maxScrollAmountHorizontal, 0);
                return true;
            }
            findNextFocus.getDrawingRect(this.f7593c);
            offsetDescendantRectToMyCoords(findNextFocus, this.f7593c);
            e(d(this.f7593c), 0);
        } else {
            if (findNextFocus == null) {
                if (i10 == 33 && getScrollY() < maxScrollAmountHorizontal) {
                    maxScrollAmountHorizontal = getScrollY();
                } else if (i10 == 130 && getChildCount() > 0 && (bottom2 = getChildAt(0).getBottom() - (getScrollY() + getHeight())) < maxScrollAmountHorizontal) {
                    maxScrollAmountHorizontal = bottom2;
                }
                if (maxScrollAmountHorizontal == 0) {
                    return false;
                }
                if (i10 != 130) {
                    maxScrollAmountHorizontal = -maxScrollAmountHorizontal;
                }
                e(0, maxScrollAmountHorizontal);
                return true;
            }
            findNextFocus.getDrawingRect(this.f7593c);
            offsetDescendantRectToMyCoords(findNextFocus, this.f7593c);
            e(0, d(this.f7593c));
        }
        findNextFocus.requestFocus(i10);
        return true;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("TwoDScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.View
    protected int computeHorizontalScrollRange() {
        return getChildCount() == 0 ? getWidth() : getChildAt(0).getRight();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f7594d.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f7594d.getCurrX();
            int currY = this.f7594d.getCurrY();
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                currX = c(currX, (getWidth() - getPaddingRight()) - getPaddingLeft(), childAt.getWidth());
                currY = c(currY, (getHeight() - getPaddingBottom()) - getPaddingTop(), childAt.getHeight());
            }
            scrollTo(currX, currY);
            if (scrollX != getScrollX() || scrollY != getScrollY()) {
                onScrollChanged(getScrollX(), getScrollY(), scrollX, scrollY);
            }
            postInvalidate();
        }
    }

    @Override // android.view.View
    protected int computeVerticalScrollRange() {
        return getChildCount() == 0 ? getHeight() : getChildAt(0).getBottom();
    }

    protected int d(Rect rect) {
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
        if (rect.bottom < getChildAt(0).getHeight()) {
            i10 -= verticalFadingEdgeLength;
        }
        int i11 = rect.bottom;
        if (i11 > i10 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i10, getChildAt(0).getBottom() - i10);
        }
        if (rect.top >= scrollY || i11 >= i10) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i10 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return f(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (r5.isAltPressed() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return a(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return j(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r5.isAltPressed() == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean f(KeyEvent keyEvent) {
        int i10;
        this.f7593c.setEmpty();
        if (!b()) {
            if (!isFocused()) {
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
        switch (keyEvent.getKeyCode()) {
            case 19:
                return !keyEvent.isAltPressed() ? a(33, false) : j(33, false);
            case 20:
                return !keyEvent.isAltPressed() ? a(130, false) : j(130, false);
            case 21:
                i10 = 17;
                break;
            case 22:
                i10 = 66;
                break;
            default:
                return false;
        }
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = (getChildAt(0).getBottom() - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    protected float getLeftFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        if (getScrollX() < horizontalFadingEdgeLength) {
            return getScrollX() / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmountHorizontal() {
        return (int) (getWidth() * 0.5f);
    }

    public int getMaxScrollAmountVertical() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.View
    protected float getRightFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int right = (getChildAt(0).getRight() - getScrollX()) - (getWidth() - getPaddingRight());
        if (right < horizontalFadingEdgeLength) {
            return right / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (getScrollY() < verticalFadingEdgeLength) {
            return getScrollY() / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public void i(int i10, int i11) {
        if (getChildCount() > 0) {
            int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            int height2 = getChildAt(0).getHeight();
            this.f7594d.fling(getScrollX(), getScrollY(), i10, i11, 0, getChildAt(0).getWidth() - ((getWidth() - getPaddingRight()) - getPaddingLeft()), 0, height2 - height);
            boolean z10 = i11 > 0;
            View h10 = h(i10 > 0, this.f7594d.getFinalX(), z10, this.f7594d.getFinalY(), findFocus());
            if (h10 == null) {
                h10 = this;
            }
            if (h10 != findFocus()) {
                if (h10.requestFocus(z10 ? 130 : 33)) {
                    this.f7595e = false;
                }
            }
            awakenScrollBars(this.f7594d.getDuration());
            invalidate();
        }
    }

    public boolean j(int i10, boolean z10) {
        int childCount;
        int childCount2;
        if (z10) {
            boolean z11 = i10 == 130;
            int width = getWidth();
            Rect rect = this.f7593c;
            rect.left = 0;
            rect.right = width;
            if (z11 && (childCount = getChildCount()) > 0) {
                this.f7593c.right = getChildAt(childCount - 1).getBottom();
                Rect rect2 = this.f7593c;
                rect2.left = rect2.right - width;
            }
            Rect rect3 = this.f7593c;
            return m(0, 0, 0, i10, rect3.top, rect3.bottom);
        }
        boolean z12 = i10 == 130;
        int height = getHeight();
        Rect rect4 = this.f7593c;
        rect4.top = 0;
        rect4.bottom = height;
        if (z12 && (childCount2 = getChildCount()) > 0) {
            this.f7593c.bottom = getChildAt(childCount2 - 1).getBottom();
            Rect rect5 = this.f7593c;
            rect5.top = rect5.bottom - height;
        }
        Rect rect6 = this.f7593c;
        return m(i10, rect6.top, rect6.bottom, 0, 0, 0);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i10, int i11) {
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(View.MeasureSpec.makeMeasureSpec(marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, 0), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        if (r0 != 3) goto L24;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.f7600j) {
            return true;
        }
        if (!b()) {
            this.f7600j = false;
            return false;
        }
        float y10 = motionEvent.getY();
        float x10 = motionEvent.getX();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int abs = (int) Math.abs(y10 - this.f7596f);
                    int abs2 = (int) Math.abs(x10 - this.f7597g);
                    int i10 = this.f7602l;
                    if (abs > i10 || abs2 > i10) {
                        this.f7600j = true;
                    }
                }
            }
            this.f7600j = false;
        } else {
            this.f7596f = y10;
            this.f7597g = x10;
            this.f7600j = !this.f7594d.isFinished();
        }
        return this.f7600j;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f7598h = false;
        View view = this.f7599i;
        if (view != null && l(view, this)) {
            n(this.f7599i);
        }
        this.f7599i = null;
        scrollTo(getScrollX(), getScrollY());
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
        if (findNextFocus == null) {
            return false;
        }
        return findNextFocus.requestFocus(i10, rect);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        d dVar = this.f7591a;
        if (dVar != null) {
            dVar.j(this, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus) {
            return;
        }
        findFocus.getDrawingRect(this.f7593c);
        offsetDescendantRectToMyCoords(findFocus, this.f7593c);
        e(d(this.f7593c), d(this.f7593c));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (getScrollX() < 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (getScrollY() < 0) goto L31;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i10 = 0;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || !b()) {
            return false;
        }
        if (this.f7601k == null) {
            this.f7601k = VelocityTracker.obtain();
        }
        this.f7601k.addMovement(motionEvent);
        int action = motionEvent.getAction();
        float y10 = motionEvent.getY();
        float x10 = motionEvent.getX();
        if (action == 0) {
            if (!this.f7594d.isFinished()) {
                this.f7594d.abortAnimation();
            }
            this.f7596f = y10;
            this.f7597g = x10;
        } else if (action == 1) {
            VelocityTracker velocityTracker = this.f7601k;
            velocityTracker.computeCurrentVelocity(1000, this.f7604n);
            int xVelocity = (int) velocityTracker.getXVelocity();
            int yVelocity = (int) velocityTracker.getYVelocity();
            if (Math.abs(xVelocity) + Math.abs(yVelocity) > this.f7603m && getChildCount() > 0) {
                i(-xVelocity, -yVelocity);
            }
            VelocityTracker velocityTracker2 = this.f7601k;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f7601k = null;
            }
        } else if (action == 2) {
            int i11 = (int) (this.f7597g - x10);
            int i12 = (int) (this.f7596f - y10);
            this.f7597g = x10;
            this.f7596f = y10;
            if (i11 >= 0) {
                if (i11 > 0) {
                    int right = (getChildAt(0).getRight() - getScrollX()) - (getWidth() - getPaddingRight());
                    if (right > 0) {
                        i11 = Math.min(right, i11);
                    }
                    i11 = 0;
                }
                if (i12 >= 0) {
                    if (i12 > 0) {
                        int bottom = (getChildAt(0).getBottom() - getScrollY()) - (getHeight() - getPaddingBottom());
                        if (bottom > 0) {
                            i12 = Math.min(bottom, i12);
                        }
                        i12 = 0;
                    }
                    if (Math.abs(i12) >= Math.abs(i11)) {
                        i10 = i12;
                        i11 = 0;
                    }
                    if (i10 != 0 || i11 != 0) {
                        scrollBy(i11, i10);
                    }
                }
            }
        }
        return true;
    }

    public final void p(int i10, int i11) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.f7592b;
        Scroller scroller = this.f7594d;
        if (currentAnimationTimeMillis > 250) {
            scroller.startScroll(getScrollX(), getScrollY(), i10, i11);
            awakenScrollBars(this.f7594d.getDuration());
            invalidate();
        } else {
            if (!scroller.isFinished()) {
                this.f7594d.abortAnimation();
            }
            scrollBy(i10, i11);
        }
        this.f7592b = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f7595e) {
            if (this.f7598h) {
                this.f7599i = view2;
            } else {
                n(view2);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return o(rect, z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f7598h = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            int c10 = c(i10, (getWidth() - getPaddingRight()) - getPaddingLeft(), childAt.getWidth());
            int c11 = c(i11, (getHeight() - getPaddingBottom()) - getPaddingTop(), childAt.getHeight());
            if (c10 == getScrollX() && c11 == getScrollY()) {
                return;
            }
            super.scrollTo(c10, c11);
        }
    }

    public void setScrollViewListener(d dVar) {
        this.f7591a = dVar;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("TwoDScrollView can host only one direct child");
        }
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("TwoDScrollView can host only one direct child");
        }
        super.addView(view, i10, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("TwoDScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }
}
