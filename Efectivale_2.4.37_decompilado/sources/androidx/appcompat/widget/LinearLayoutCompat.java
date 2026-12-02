package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.GravityInt;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class LinearLayoutCompat extends ViewGroup {

    /* renamed from: b, reason: collision with root package name */
    private boolean f1272b;

    /* renamed from: e, reason: collision with root package name */
    private int f1273e;

    /* renamed from: f, reason: collision with root package name */
    private int f1274f;

    /* renamed from: g, reason: collision with root package name */
    private int f1275g;

    /* renamed from: h, reason: collision with root package name */
    private int f1276h;

    /* renamed from: i, reason: collision with root package name */
    private int f1277i;

    /* renamed from: j, reason: collision with root package name */
    private float f1278j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1279k;

    /* renamed from: l, reason: collision with root package name */
    private int[] f1280l;

    /* renamed from: m, reason: collision with root package name */
    private int[] f1281m;

    /* renamed from: n, reason: collision with root package name */
    private Drawable f1282n;

    /* renamed from: o, reason: collision with root package name */
    private int f1283o;

    /* renamed from: p, reason: collision with root package name */
    private int f1284p;

    /* renamed from: q, reason: collision with root package name */
    private int f1285q;

    /* renamed from: r, reason: collision with root package name */
    private int f1286r;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface DividerMode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface OrientationMode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i6, int i7) {
            super(i6, i7);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void i(int i6, int i7) {
        int i8;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i9 = 0;
        while (i9 < i6) {
            View q6 = q(i9);
            if (q6.getVisibility() != 8) {
                a aVar = (a) q6.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i10 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = q6.getMeasuredWidth();
                    i8 = i7;
                    measureChildWithMargins(q6, i8, 0, makeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i10;
                    i9++;
                    i7 = i8;
                }
            }
            i8 = i7;
            i9++;
            i7 = i8;
        }
    }

    private void j(int i6, int i7) {
        int i8;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i9 = 0;
        while (i9 < i6) {
            View q6 = q(i9);
            if (q6.getVisibility() != 8) {
                a aVar = (a) q6.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i10 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = q6.getMeasuredHeight();
                    i8 = i7;
                    measureChildWithMargins(q6, makeMeasureSpec, 0, i8, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i10;
                    i9++;
                    i7 = i8;
                }
            }
            i8 = i7;
            i9++;
            i7 = i8;
        }
    }

    private void y(View view, int i6, int i7, int i8, int i9) {
        view.layout(i6, i7, i8 + i6, i9 + i7);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void e(Canvas canvas) {
        int right;
        int left;
        int i6;
        int left2;
        int virtualChildCount = getVirtualChildCount();
        boolean b7 = a1.b(this);
        for (int i7 = 0; i7 < virtualChildCount; i7++) {
            View q6 = q(i7);
            if (q6 != null && q6.getVisibility() != 8 && r(i7)) {
                a aVar = (a) q6.getLayoutParams();
                if (b7) {
                    left2 = q6.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin;
                } else {
                    left2 = (q6.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f1283o;
                }
                h(canvas, left2);
            }
        }
        if (r(virtualChildCount)) {
            View q7 = q(virtualChildCount - 1);
            if (q7 == null) {
                if (b7) {
                    right = getPaddingLeft();
                } else {
                    left = getWidth() - getPaddingRight();
                    i6 = this.f1283o;
                    right = left - i6;
                }
            } else {
                a aVar2 = (a) q7.getLayoutParams();
                if (b7) {
                    left = q7.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i6 = this.f1283o;
                    right = left - i6;
                } else {
                    right = q7.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            }
            h(canvas, right);
        }
    }

    void f(Canvas canvas) {
        int bottom;
        int virtualChildCount = getVirtualChildCount();
        for (int i6 = 0; i6 < virtualChildCount; i6++) {
            View q6 = q(i6);
            if (q6 != null && q6.getVisibility() != 8 && r(i6)) {
                g(canvas, (q6.getTop() - ((LinearLayout.LayoutParams) ((a) q6.getLayoutParams())).topMargin) - this.f1284p);
            }
        }
        if (r(virtualChildCount)) {
            View q7 = q(virtualChildCount - 1);
            if (q7 == null) {
                bottom = (getHeight() - getPaddingBottom()) - this.f1284p;
            } else {
                bottom = q7.getBottom() + ((LinearLayout.LayoutParams) ((a) q7.getLayoutParams())).bottomMargin;
            }
            g(canvas, bottom);
        }
    }

    void g(Canvas canvas, int i6) {
        this.f1282n.setBounds(getPaddingLeft() + this.f1286r, i6, (getWidth() - getPaddingRight()) - this.f1286r, this.f1284p + i6);
        this.f1282n.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i6;
        if (this.f1273e < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i7 = this.f1273e;
        if (childCount > i7) {
            View childAt = getChildAt(i7);
            int baseline = childAt.getBaseline();
            if (baseline == -1) {
                if (this.f1273e == 0) {
                    return -1;
                }
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
            int i8 = this.f1274f;
            if (this.f1275g == 1 && (i6 = this.f1276h & 112) != 48) {
                if (i6 != 16) {
                    if (i6 == 80) {
                        i8 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f1277i;
                    }
                } else {
                    i8 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f1277i) / 2;
                }
            }
            return i8 + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
        }
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1273e;
    }

    public Drawable getDividerDrawable() {
        return this.f1282n;
    }

    public int getDividerPadding() {
        return this.f1286r;
    }

    @RestrictTo
    public int getDividerWidth() {
        return this.f1283o;
    }

    @GravityInt
    public int getGravity() {
        return this.f1276h;
    }

    public int getOrientation() {
        return this.f1275g;
    }

    public int getShowDividers() {
        return this.f1285q;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f1278j;
    }

    void h(Canvas canvas, int i6) {
        this.f1282n.setBounds(i6, getPaddingTop() + this.f1286r, this.f1283o + i6, (getHeight() - getPaddingBottom()) - this.f1286r);
        this.f1282n.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i6 = this.f1275g;
        if (i6 == 0) {
            return new a(-2, -2);
        }
        if (i6 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    int n(View view, int i6) {
        return 0;
    }

    int o(View view) {
        return 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f1282n == null) {
            return;
        }
        if (this.f1275g == 1) {
            f(canvas);
        } else {
            e(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        if (this.f1275g == 1) {
            t(i6, i7, i8, i9);
        } else {
            s(i6, i7, i8, i9);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i6, int i7) {
        if (this.f1275g == 1) {
            x(i6, i7);
        } else {
            v(i6, i7);
        }
    }

    int p(View view) {
        return 0;
    }

    View q(int i6) {
        return getChildAt(i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean r(int i6) {
        if (i6 == 0) {
            if ((this.f1285q & 1) == 0) {
                return false;
            }
            return true;
        }
        if (i6 == getChildCount()) {
            if ((this.f1285q & 4) == 0) {
                return false;
            }
            return true;
        }
        if ((this.f1285q & 2) != 0) {
            for (int i7 = i6 - 1; i7 >= 0; i7--) {
                if (getChildAt(i7).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void s(int i6, int i7, int i8, int i9) {
        int paddingLeft;
        int i10;
        int i11;
        char c7;
        boolean z6;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean b7 = a1.b(this);
        int paddingTop = getPaddingTop();
        int i21 = i9 - i7;
        int paddingBottom = i21 - getPaddingBottom();
        int paddingBottom2 = (i21 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i22 = this.f1276h;
        int i23 = i22 & 112;
        boolean z7 = this.f1272b;
        int[] iArr = this.f1280l;
        int[] iArr2 = this.f1281m;
        int b8 = androidx.core.view.e.b(8388615 & i22, ViewCompat.B(this));
        char c8 = 2;
        boolean z8 = true;
        if (b8 != 1) {
            if (b8 != 5) {
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = ((getPaddingLeft() + i8) - i6) - this.f1277i;
            }
        } else {
            paddingLeft = getPaddingLeft() + (((i8 - i6) - this.f1277i) / 2);
        }
        if (b7) {
            i10 = virtualChildCount - 1;
            i11 = -1;
        } else {
            i10 = 0;
            i11 = 1;
        }
        int i24 = 0;
        while (i24 < virtualChildCount) {
            int i25 = i10 + (i11 * i24);
            int i26 = i24;
            View q6 = q(i25);
            if (q6 == null) {
                paddingLeft += w(i25);
                i13 = i26;
                i12 = paddingTop;
                c7 = c8;
                z6 = z8;
            } else {
                c7 = c8;
                z6 = z8;
                if (q6.getVisibility() != 8) {
                    int measuredWidth = q6.getMeasuredWidth();
                    int measuredHeight = q6.getMeasuredHeight();
                    a aVar = (a) q6.getLayoutParams();
                    int i27 = paddingLeft;
                    if (z7) {
                        i14 = measuredHeight;
                        if (((LinearLayout.LayoutParams) aVar).height != -1) {
                            i15 = q6.getBaseline();
                            i16 = ((LinearLayout.LayoutParams) aVar).gravity;
                            if (i16 < 0) {
                                i16 = i23;
                            }
                            i17 = i16 & 112;
                            i12 = paddingTop;
                            if (i17 == 16) {
                                if (i17 != 48) {
                                    if (i17 != 80) {
                                        i18 = i12;
                                    } else {
                                        i18 = (paddingBottom - i14) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                                        if (i15 != -1) {
                                            i19 = iArr2[c7] - (q6.getMeasuredHeight() - i15);
                                        }
                                    }
                                } else {
                                    i18 = i12 + ((LinearLayout.LayoutParams) aVar).topMargin;
                                    if (i15 != -1) {
                                        i18 += iArr[z6 ? 1 : 0] - i15;
                                    }
                                }
                                if (r(i25)) {
                                    i20 = i27 + this.f1283o;
                                } else {
                                    i20 = i27;
                                }
                                int i28 = ((LinearLayout.LayoutParams) aVar).leftMargin + i20;
                                y(q6, o(q6) + i28, i18, measuredWidth, i14);
                                int p6 = i28 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + p(q6);
                                i13 = n(q6, i25) + i26;
                                paddingLeft = p6;
                            } else {
                                i18 = i12 + ((paddingBottom2 - i14) / 2) + ((LinearLayout.LayoutParams) aVar).topMargin;
                                i19 = ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            }
                            i18 -= i19;
                            if (r(i25)) {
                            }
                            int i282 = ((LinearLayout.LayoutParams) aVar).leftMargin + i20;
                            y(q6, o(q6) + i282, i18, measuredWidth, i14);
                            int p62 = i282 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + p(q6);
                            i13 = n(q6, i25) + i26;
                            paddingLeft = p62;
                        }
                    } else {
                        i14 = measuredHeight;
                    }
                    i15 = -1;
                    i16 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i16 < 0) {
                    }
                    i17 = i16 & 112;
                    i12 = paddingTop;
                    if (i17 == 16) {
                    }
                    i18 -= i19;
                    if (r(i25)) {
                    }
                    int i2822 = ((LinearLayout.LayoutParams) aVar).leftMargin + i20;
                    y(q6, o(q6) + i2822, i18, measuredWidth, i14);
                    int p622 = i2822 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + p(q6);
                    i13 = n(q6, i25) + i26;
                    paddingLeft = p622;
                } else {
                    i12 = paddingTop;
                    i13 = i26;
                }
            }
            i24 = i13 + 1;
            c8 = c7;
            z8 = z6;
            paddingTop = i12;
        }
    }

    public void setBaselineAligned(boolean z6) {
        this.f1272b = z6;
    }

    public void setBaselineAlignedChildIndex(int i6) {
        if (i6 >= 0 && i6 < getChildCount()) {
            this.f1273e = i6;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f1282n) {
            return;
        }
        this.f1282n = drawable;
        boolean z6 = false;
        if (drawable != null) {
            this.f1283o = drawable.getIntrinsicWidth();
            this.f1284p = drawable.getIntrinsicHeight();
        } else {
            this.f1283o = 0;
            this.f1284p = 0;
        }
        if (drawable == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        requestLayout();
    }

    public void setDividerPadding(int i6) {
        this.f1286r = i6;
    }

    public void setGravity(@GravityInt int i6) {
        if (this.f1276h != i6) {
            if ((8388615 & i6) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & 112) == 0) {
                i6 |= 48;
            }
            this.f1276h = i6;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i6) {
        int i7 = i6 & 8388615;
        int i8 = this.f1276h;
        if ((8388615 & i8) != i7) {
            this.f1276h = i7 | ((-8388616) & i8);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z6) {
        this.f1279k = z6;
    }

    public void setOrientation(int i6) {
        if (this.f1275g != i6) {
            this.f1275g = i6;
            requestLayout();
        }
    }

    public void setShowDividers(int i6) {
        if (i6 != this.f1285q) {
            requestLayout();
        }
        this.f1285q = i6;
    }

    public void setVerticalGravity(int i6) {
        int i7 = i6 & 112;
        int i8 = this.f1276h;
        if ((i8 & 112) != i7) {
            this.f1276h = i7 | (i8 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f6) {
        this.f1278j = Math.max(0.0f, f6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void t(int i6, int i7, int i8, int i9) {
        int paddingTop;
        int i10;
        int i11;
        int i12;
        int paddingLeft = getPaddingLeft();
        int i13 = i8 - i6;
        int paddingRight = i13 - getPaddingRight();
        int paddingRight2 = (i13 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i14 = this.f1276h;
        int i15 = i14 & 112;
        int i16 = i14 & 8388615;
        if (i15 != 16) {
            if (i15 != 80) {
                paddingTop = getPaddingTop();
            } else {
                paddingTop = ((getPaddingTop() + i9) - i7) - this.f1277i;
            }
        } else {
            paddingTop = getPaddingTop() + (((i9 - i7) - this.f1277i) / 2);
        }
        int i17 = 0;
        while (i17 < virtualChildCount) {
            View q6 = q(i17);
            if (q6 == null) {
                paddingTop += w(i17);
            } else if (q6.getVisibility() != 8) {
                int measuredWidth = q6.getMeasuredWidth();
                int measuredHeight = q6.getMeasuredHeight();
                a aVar = (a) q6.getLayoutParams();
                int i18 = ((LinearLayout.LayoutParams) aVar).gravity;
                if (i18 < 0) {
                    i18 = i16;
                }
                int b7 = androidx.core.view.e.b(i18, ViewCompat.B(this)) & 7;
                if (b7 != 1) {
                    if (b7 != 5) {
                        i12 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        int i19 = i12;
                        if (r(i17)) {
                            paddingTop += this.f1284p;
                        }
                        int i20 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        y(q6, i19, i20 + o(q6), measuredWidth, measuredHeight);
                        paddingTop = i20 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + p(q6);
                        i17 += n(q6, i17);
                        i17++;
                    } else {
                        i10 = paddingRight - measuredWidth;
                        i11 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                    }
                } else {
                    i10 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                    i11 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                }
                i12 = i10 - i11;
                int i192 = i12;
                if (r(i17)) {
                }
                int i202 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                y(q6, i192, i202 + o(q6), measuredWidth, measuredHeight);
                paddingTop = i202 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + p(q6);
                i17 += n(q6, i17);
                i17++;
            }
            i17++;
        }
    }

    void u(View view, int i6, int i7, int i8, int i9, int i10) {
        measureChildWithMargins(view, i7, i8, i9, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x0461  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void v(int i6, int i7) {
        boolean z6;
        int i8;
        int i9;
        int max;
        float f6;
        int i10;
        int i11;
        int i12;
        int max2;
        int i13;
        int i14;
        int i15;
        boolean z7;
        int i16;
        boolean z8;
        int baseline;
        int i17;
        int i18;
        float f7;
        int i19;
        char c7;
        int i20;
        boolean z9;
        int i21;
        int i22;
        int i23;
        int[] iArr;
        int i24;
        int i25;
        boolean z10;
        int[] iArr2;
        View view;
        boolean z11;
        boolean z12;
        int baseline2;
        this.f1277i = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        if (this.f1280l == null || this.f1281m == null) {
            this.f1280l = new int[4];
            this.f1281m = new int[4];
        }
        int[] iArr3 = this.f1280l;
        int[] iArr4 = this.f1281m;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z13 = this.f1272b;
        boolean z14 = this.f1279k;
        int i26 = 1073741824;
        if (mode == 1073741824) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z15 = z14;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        boolean z16 = false;
        int i30 = 0;
        boolean z17 = false;
        boolean z18 = true;
        float f8 = 0.0f;
        int i31 = 0;
        int i32 = 0;
        while (true) {
            i8 = i28;
            if (i27 >= virtualChildCount) {
                break;
            }
            boolean z19 = z13;
            View q6 = q(i27);
            if (q6 == null) {
                this.f1277i += w(i27);
            } else if (q6.getVisibility() == 8) {
                i27 += n(q6, i27);
            } else {
                if (r(i27)) {
                    this.f1277i += this.f1283o;
                }
                a aVar = (a) q6.getLayoutParams();
                float f9 = ((LinearLayout.LayoutParams) aVar).weight;
                float f10 = f8 + f9;
                if (mode == i26 && ((LinearLayout.LayoutParams) aVar).width == 0 && f9 > 0.0f) {
                    if (z6) {
                        this.f1277i += ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin;
                    } else {
                        int i33 = this.f1277i;
                        this.f1277i = Math.max(i33, ((LinearLayout.LayoutParams) aVar).leftMargin + i33 + ((LinearLayout.LayoutParams) aVar).rightMargin);
                    }
                    if (z19) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        q6.measure(makeMeasureSpec, makeMeasureSpec);
                        i22 = virtualChildCount;
                        i23 = mode;
                        iArr = iArr3;
                        iArr2 = iArr4;
                    } else {
                        i22 = virtualChildCount;
                        i23 = mode;
                        iArr = iArr3;
                        iArr2 = iArr4;
                        z16 = true;
                    }
                    i24 = i8;
                    i25 = 1073741824;
                    z10 = z15;
                    view = q6;
                } else {
                    if (((LinearLayout.LayoutParams) aVar).width == 0 && f9 > 0.0f) {
                        c7 = 65534;
                        ((LinearLayout.LayoutParams) aVar).width = -2;
                        i20 = 0;
                    } else {
                        c7 = 65534;
                        i20 = Integer.MIN_VALUE;
                    }
                    if (f10 == 0.0f) {
                        z9 = z15;
                        i21 = this.f1277i;
                    } else {
                        z9 = z15;
                        i21 = 0;
                    }
                    i22 = virtualChildCount;
                    i23 = mode;
                    iArr = iArr3;
                    i24 = i8;
                    i25 = 1073741824;
                    z10 = z9;
                    iArr2 = iArr4;
                    int i34 = i20;
                    u(q6, i27, i6, i21, i7, 0);
                    view = q6;
                    if (i34 != Integer.MIN_VALUE) {
                        ((LinearLayout.LayoutParams) aVar).width = i34;
                    }
                    int measuredWidth = view.getMeasuredWidth();
                    if (z6) {
                        this.f1277i += ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + p(view);
                    } else {
                        int i35 = this.f1277i;
                        this.f1277i = Math.max(i35, i35 + measuredWidth + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + p(view));
                    }
                    if (z10) {
                        i29 = Math.max(measuredWidth, i29);
                    }
                }
                if (mode2 != i25 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                    z11 = true;
                    z17 = true;
                } else {
                    z11 = false;
                }
                int i36 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                int measuredHeight = view.getMeasuredHeight() + i36;
                i30 = View.combineMeasuredStates(i30, view.getMeasuredState());
                if (z19 && (baseline2 = view.getBaseline()) != -1) {
                    int i37 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i37 < 0) {
                        i37 = this.f1276h;
                    }
                    int i38 = (((i37 & 112) >> 4) & (-2)) >> 1;
                    z12 = z11;
                    iArr[i38] = Math.max(iArr[i38], baseline2);
                    iArr2[i38] = Math.max(iArr2[i38], measuredHeight - baseline2);
                } else {
                    z12 = z11;
                }
                int max3 = Math.max(i24, measuredHeight);
                if (z18 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                    if (!z12) {
                        i36 = measuredHeight;
                    }
                    i32 = Math.max(i32, i36);
                } else {
                    if (!z12) {
                        i36 = measuredHeight;
                    }
                    i31 = Math.max(i31, i36);
                }
                i27 += n(view, i27);
                i28 = max3;
                f8 = f10;
                i27++;
                z15 = z10;
                iArr4 = iArr2;
                z13 = z19;
                mode = i23;
                iArr3 = iArr;
                virtualChildCount = i22;
                i26 = 1073741824;
            }
            i22 = virtualChildCount;
            i23 = mode;
            iArr = iArr3;
            iArr2 = iArr4;
            i28 = i8;
            z10 = z15;
            i27++;
            z15 = z10;
            iArr4 = iArr2;
            z13 = z19;
            mode = i23;
            iArr3 = iArr;
            virtualChildCount = i22;
            i26 = 1073741824;
        }
        boolean z20 = z13;
        int i39 = virtualChildCount;
        int i40 = mode;
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        int i41 = i30;
        boolean z21 = z15;
        if (this.f1277i > 0) {
            i9 = i39;
            if (r(i9)) {
                this.f1277i += this.f1283o;
            }
        } else {
            i9 = i39;
        }
        int i42 = iArr5[1];
        if (i42 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) {
            max = i8;
        } else {
            max = Math.max(i8, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i42, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
        }
        if (z21) {
            i10 = i40;
            if (i10 == Integer.MIN_VALUE || i10 == 0) {
                this.f1277i = 0;
                int i43 = 0;
                while (i43 < i9) {
                    View q7 = q(i43);
                    if (q7 == null) {
                        this.f1277i += w(i43);
                    } else if (q7.getVisibility() == 8) {
                        i43 += n(q7, i43);
                    } else {
                        a aVar2 = (a) q7.getLayoutParams();
                        if (z6) {
                            f7 = f8;
                            this.f1277i += ((LinearLayout.LayoutParams) aVar2).leftMargin + i29 + ((LinearLayout.LayoutParams) aVar2).rightMargin + p(q7);
                            i19 = max;
                            i43++;
                            f8 = f7;
                            max = i19;
                        } else {
                            f7 = f8;
                            int i44 = this.f1277i;
                            i19 = max;
                            this.f1277i = Math.max(i44, i44 + i29 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + p(q7));
                            i43++;
                            f8 = f7;
                            max = i19;
                        }
                    }
                    f7 = f8;
                    i19 = max;
                    i43++;
                    f8 = f7;
                    max = i19;
                }
            }
            f6 = f8;
        } else {
            f6 = f8;
            i10 = i40;
        }
        int i45 = max;
        int paddingLeft = this.f1277i + getPaddingLeft() + getPaddingRight();
        this.f1277i = paddingLeft;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i6, 0);
        int i46 = (16777215 & resolveSizeAndState) - this.f1277i;
        if (!z16 && (i46 == 0 || f6 <= 0.0f)) {
            i14 = Math.max(i31, i32);
            if (z21 && i10 != 1073741824) {
                for (int i47 = 0; i47 < i9; i47++) {
                    View q8 = q(i47);
                    if (q8 != null && q8.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) q8.getLayoutParams())).weight > 0.0f) {
                        q8.measure(View.MeasureSpec.makeMeasureSpec(i29, 1073741824), View.MeasureSpec.makeMeasureSpec(q8.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i11 = resolveSizeAndState;
            i13 = i41;
            i12 = -16777216;
        } else {
            float f11 = this.f1278j;
            if (f11 > 0.0f) {
                f6 = f11;
            }
            iArr5[3] = -1;
            iArr5[2] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[2] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            this.f1277i = 0;
            int i48 = i41;
            int i49 = -1;
            int i50 = 0;
            while (i50 < i9) {
                View q9 = q(i50);
                if (q9 == null || q9.getVisibility() == 8) {
                    i15 = resolveSizeAndState;
                } else {
                    a aVar3 = (a) q9.getLayoutParams();
                    float f12 = ((LinearLayout.LayoutParams) aVar3).weight;
                    if (f12 > 0.0f) {
                        int i51 = (int) ((i46 * f12) / f6);
                        f6 -= f12;
                        i46 -= i51;
                        i15 = resolveSizeAndState;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin, ((LinearLayout.LayoutParams) aVar3).height);
                        if (((LinearLayout.LayoutParams) aVar3).width == 0) {
                            i18 = 1073741824;
                            if (i10 == 1073741824) {
                                if (i51 <= 0) {
                                    i51 = 0;
                                }
                                q9.measure(View.MeasureSpec.makeMeasureSpec(i51, 1073741824), childMeasureSpec);
                                i48 = View.combineMeasuredStates(i48, q9.getMeasuredState() & (-16777216));
                            }
                        } else {
                            i18 = 1073741824;
                        }
                        int measuredWidth2 = q9.getMeasuredWidth() + i51;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        q9.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i18), childMeasureSpec);
                        i48 = View.combineMeasuredStates(i48, q9.getMeasuredState() & (-16777216));
                    } else {
                        i15 = resolveSizeAndState;
                    }
                    if (z6) {
                        this.f1277i += q9.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + p(q9);
                    } else {
                        int i52 = this.f1277i;
                        this.f1277i = Math.max(i52, q9.getMeasuredWidth() + i52 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + p(q9));
                    }
                    if (mode2 != 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == -1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    int i53 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = q9.getMeasuredHeight() + i53;
                    i49 = Math.max(i49, measuredHeight2);
                    if (!z7) {
                        i53 = measuredHeight2;
                    }
                    int max4 = Math.max(i31, i53);
                    if (z18) {
                        i16 = -1;
                        if (((LinearLayout.LayoutParams) aVar3).height == -1) {
                            z8 = true;
                            if (z20 && (baseline = q9.getBaseline()) != i16) {
                                i17 = ((LinearLayout.LayoutParams) aVar3).gravity;
                                if (i17 < 0) {
                                    i17 = this.f1276h;
                                }
                                int i54 = (((i17 & 112) >> 4) & (-2)) >> 1;
                                iArr5[i54] = Math.max(iArr5[i54], baseline);
                                iArr6[i54] = Math.max(iArr6[i54], measuredHeight2 - baseline);
                            }
                            i31 = max4;
                            z18 = z8;
                        }
                    } else {
                        i16 = -1;
                    }
                    z8 = false;
                    if (z20) {
                        i17 = ((LinearLayout.LayoutParams) aVar3).gravity;
                        if (i17 < 0) {
                        }
                        int i542 = (((i17 & 112) >> 4) & (-2)) >> 1;
                        iArr5[i542] = Math.max(iArr5[i542], baseline);
                        iArr6[i542] = Math.max(iArr6[i542], measuredHeight2 - baseline);
                    }
                    i31 = max4;
                    z18 = z8;
                }
                i50++;
                resolveSizeAndState = i15;
            }
            i11 = resolveSizeAndState;
            i12 = -16777216;
            this.f1277i += getPaddingLeft() + getPaddingRight();
            int i55 = iArr5[1];
            if (i55 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) {
                max2 = i49;
            } else {
                max2 = Math.max(i49, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i55, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
            }
            i45 = max2;
            i13 = i48;
            i14 = i31;
        }
        if (z18 || mode2 == 1073741824) {
            i14 = i45;
        }
        setMeasuredDimension(i11 | (i13 & i12), View.resolveSizeAndState(Math.max(i14 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, i13 << 16));
        if (z17) {
            i(i9, i6);
        }
    }

    int w(int i6) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void x(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z6;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        View view;
        boolean z7;
        int i22;
        boolean z8;
        int max;
        int i23;
        this.f1277i = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int i24 = this.f1273e;
        boolean z9 = this.f1279k;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        boolean z10 = false;
        boolean z11 = false;
        float f6 = 0.0f;
        boolean z12 = true;
        while (true) {
            int i31 = 8;
            if (i25 < virtualChildCount) {
                float f7 = f6;
                View q6 = q(i25);
                if (q6 == null) {
                    this.f1277i += w(i25);
                } else if (q6.getVisibility() == 8) {
                    i25 += n(q6, i25);
                } else {
                    if (r(i25)) {
                        this.f1277i += this.f1284p;
                    }
                    a aVar = (a) q6.getLayoutParams();
                    float f8 = ((LinearLayout.LayoutParams) aVar).weight;
                    float f9 = f7 + f8;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) aVar).height == 0 && f8 > 0.0f) {
                        int i32 = this.f1277i;
                        this.f1277i = Math.max(i32, ((LinearLayout.LayoutParams) aVar).topMargin + i32 + ((LinearLayout.LayoutParams) aVar).bottomMargin);
                        i22 = i26;
                        i18 = virtualChildCount;
                        i19 = mode2;
                        z10 = true;
                        view = q6;
                        i21 = i28;
                        i20 = i29;
                        z7 = z9;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar).height == 0 && f8 > 0.0f) {
                            ((LinearLayout.LayoutParams) aVar).height = -2;
                            i15 = 0;
                        } else {
                            i15 = Integer.MIN_VALUE;
                        }
                        if (f9 == 0.0f) {
                            int i33 = i29;
                            i17 = this.f1277i;
                            i16 = i33;
                        } else {
                            i16 = i29;
                            i17 = 0;
                        }
                        int i34 = i27;
                        i18 = virtualChildCount;
                        i19 = mode2;
                        i20 = i16;
                        i21 = i28;
                        view = q6;
                        z7 = z9;
                        i22 = i26;
                        u(view, i25, i6, 0, i7, i17);
                        if (i15 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar).height = i15;
                        }
                        int measuredHeight = view.getMeasuredHeight();
                        int i35 = this.f1277i;
                        this.f1277i = Math.max(i35, i35 + measuredHeight + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + p(view));
                        if (z7) {
                            i27 = Math.max(measuredHeight, i34);
                        } else {
                            i27 = i34;
                        }
                    }
                    if (i24 >= 0 && i24 == i25 + 1) {
                        this.f1274f = this.f1277i;
                    }
                    if (i25 < i24 && ((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode != 1073741824 && ((LinearLayout.LayoutParams) aVar).width == -1) {
                        z8 = true;
                        z11 = true;
                    } else {
                        z8 = false;
                    }
                    int i36 = ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin;
                    int measuredWidth = view.getMeasuredWidth() + i36;
                    max = Math.max(i21, measuredWidth);
                    int i37 = i27;
                    int combineMeasuredStates = View.combineMeasuredStates(i20, view.getMeasuredState());
                    if (z12) {
                        i23 = combineMeasuredStates;
                        if (((LinearLayout.LayoutParams) aVar).width == -1) {
                            z12 = true;
                            if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                                if (!z8) {
                                    i36 = measuredWidth;
                                }
                                i22 = Math.max(i22, i36);
                            } else {
                                if (!z8) {
                                    i36 = measuredWidth;
                                }
                                i30 = Math.max(i30, i36);
                            }
                            i25 += n(view, i25);
                            f6 = f9;
                            i27 = i37;
                            i29 = i23;
                            i25++;
                            i28 = max;
                            i26 = i22;
                            z9 = z7;
                            mode2 = i19;
                            virtualChildCount = i18;
                        }
                    } else {
                        i23 = combineMeasuredStates;
                    }
                    z12 = false;
                    if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                    }
                    i25 += n(view, i25);
                    f6 = f9;
                    i27 = i37;
                    i29 = i23;
                    i25++;
                    i28 = max;
                    i26 = i22;
                    z9 = z7;
                    mode2 = i19;
                    virtualChildCount = i18;
                }
                i22 = i26;
                i18 = virtualChildCount;
                i19 = mode2;
                z7 = z9;
                f6 = f7;
                max = i28;
                i25++;
                i28 = max;
                i26 = i22;
                z9 = z7;
                mode2 = i19;
                virtualChildCount = i18;
            } else {
                float f10 = f6;
                int i38 = i26;
                int i39 = virtualChildCount;
                int i40 = mode2;
                boolean z13 = z9;
                int i41 = i27;
                int i42 = i28;
                int i43 = i29;
                if (this.f1277i > 0) {
                    i8 = i39;
                    if (r(i8)) {
                        this.f1277i += this.f1284p;
                    }
                } else {
                    i8 = i39;
                }
                int i44 = i40;
                if (z13 && (i44 == Integer.MIN_VALUE || i44 == 0)) {
                    this.f1277i = 0;
                    int i45 = 0;
                    while (i45 < i8) {
                        View q7 = q(i45);
                        if (q7 == null) {
                            this.f1277i += w(i45);
                        } else if (q7.getVisibility() == i31) {
                            i45 += n(q7, i45);
                        } else {
                            a aVar2 = (a) q7.getLayoutParams();
                            int i46 = this.f1277i;
                            this.f1277i = Math.max(i46, i46 + i41 + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + p(q7));
                        }
                        i45++;
                        i31 = 8;
                    }
                }
                int paddingTop = this.f1277i + getPaddingTop() + getPaddingBottom();
                this.f1277i = paddingTop;
                int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i7, 0);
                int i47 = (16777215 & resolveSizeAndState) - this.f1277i;
                if (!z10 && (i47 == 0 || f10 <= 0.0f)) {
                    i9 = Math.max(i30, i38);
                    if (z13 && i44 != 1073741824) {
                        for (int i48 = 0; i48 < i8; i48++) {
                            View q8 = q(i48);
                            if (q8 != null && q8.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) q8.getLayoutParams())).weight > 0.0f) {
                                q8.measure(View.MeasureSpec.makeMeasureSpec(q8.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i41, 1073741824));
                            }
                        }
                    }
                } else {
                    float f11 = this.f1278j;
                    if (f11 <= 0.0f) {
                        f11 = f10;
                    }
                    this.f1277i = 0;
                    float f12 = f11;
                    int i49 = i47;
                    int i50 = 0;
                    while (i50 < i8) {
                        View q9 = q(i50);
                        if (q9.getVisibility() == 8) {
                            i10 = i44;
                            i11 = i50;
                        } else {
                            a aVar3 = (a) q9.getLayoutParams();
                            float f13 = ((LinearLayout.LayoutParams) aVar3).weight;
                            if (f13 > 0.0f) {
                                i11 = i50;
                                int i51 = (int) ((i49 * f13) / f12);
                                f12 -= f13;
                                i49 -= i51;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin, ((LinearLayout.LayoutParams) aVar3).width);
                                if (((LinearLayout.LayoutParams) aVar3).height == 0) {
                                    i13 = 1073741824;
                                    if (i44 == 1073741824) {
                                        i10 = i44;
                                        if (i51 > 0) {
                                            i14 = i51;
                                        } else {
                                            i14 = 0;
                                        }
                                        q9.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i14, 1073741824));
                                        i43 = View.combineMeasuredStates(i43, q9.getMeasuredState() & (-256));
                                    }
                                } else {
                                    i13 = 1073741824;
                                }
                                i10 = i44;
                                int measuredHeight2 = q9.getMeasuredHeight() + i51;
                                if (measuredHeight2 < 0) {
                                    measuredHeight2 = 0;
                                }
                                q9.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i13));
                                i43 = View.combineMeasuredStates(i43, q9.getMeasuredState() & (-256));
                            } else {
                                i10 = i44;
                                i11 = i50;
                            }
                            int i52 = ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin;
                            int measuredWidth2 = q9.getMeasuredWidth() + i52;
                            i42 = Math.max(i42, measuredWidth2);
                            if (mode != 1073741824) {
                                i12 = -1;
                                if (((LinearLayout.LayoutParams) aVar3).width == -1) {
                                    measuredWidth2 = i52;
                                }
                            } else {
                                i12 = -1;
                            }
                            int max2 = Math.max(i30, measuredWidth2);
                            if (z12 && ((LinearLayout.LayoutParams) aVar3).width == i12) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            int i53 = this.f1277i;
                            this.f1277i = Math.max(i53, i53 + q9.getMeasuredHeight() + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin + p(q9));
                            i30 = max2;
                            z12 = z6;
                        }
                        i50 = i11 + 1;
                        i44 = i10;
                    }
                    this.f1277i += getPaddingTop() + getPaddingBottom();
                    i9 = i30;
                }
                if (!z12 && mode != 1073741824) {
                    i42 = i9;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(i42 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, i43), resolveSizeAndState);
                if (z11) {
                    j(i8, i7);
                    return;
                }
                return;
            }
        }
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1272b = true;
        this.f1273e = -1;
        this.f1274f = 0;
        this.f1276h = 8388659;
        int[] iArr = c.j.f5562a1;
        p0 v6 = p0.v(context, attributeSet, iArr, i6, 0);
        ViewCompat.n0(this, context, iArr, attributeSet, v6.r(), i6, 0);
        int k6 = v6.k(c.j.f5572c1, -1);
        if (k6 >= 0) {
            setOrientation(k6);
        }
        int k7 = v6.k(c.j.f5567b1, -1);
        if (k7 >= 0) {
            setGravity(k7);
        }
        boolean a7 = v6.a(c.j.f5577d1, true);
        if (!a7) {
            setBaselineAligned(a7);
        }
        this.f1278j = v6.i(c.j.f5587f1, -1.0f);
        this.f1273e = v6.k(c.j.f5582e1, -1);
        this.f1279k = v6.a(c.j.f5602i1, false);
        setDividerDrawable(v6.g(c.j.f5592g1));
        this.f1285q = v6.k(c.j.f5607j1, 0);
        this.f1286r = v6.f(c.j.f5597h1, 0);
        v6.w();
    }
}
