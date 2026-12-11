package n;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import g3.J1;
import i.AbstractC1449a;

/* loaded from: classes.dex */
public abstract class V extends ViewGroup {

    /* renamed from: S, reason: collision with root package name */
    public boolean f11087S;

    /* renamed from: T, reason: collision with root package name */
    public int f11088T;

    /* renamed from: U, reason: collision with root package name */
    public int f11089U;

    /* renamed from: V, reason: collision with root package name */
    public int f11090V;

    /* renamed from: W, reason: collision with root package name */
    public int f11091W;

    /* renamed from: a0, reason: collision with root package name */
    public int f11092a0;

    /* renamed from: b0, reason: collision with root package name */
    public float f11093b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f11094c0;

    /* renamed from: d0, reason: collision with root package name */
    public int[] f11095d0;

    /* renamed from: e0, reason: collision with root package name */
    public int[] f11096e0;

    /* renamed from: f0, reason: collision with root package name */
    public Drawable f11097f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f11098g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f11099h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f11100i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f11101j0;

    public V(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f11087S = true;
        this.f11088T = -1;
        this.f11089U = 0;
        this.f11091W = 8388659;
        int[] iArr = AbstractC1449a.j;
        J1 h6 = J1.h(context, attributeSet, iArr, 0);
        w0.I.d(this, context, iArr, attributeSet, (TypedArray) h6.f9191V, 0);
        TypedArray typedArray = (TypedArray) h6.f9191V;
        int i5 = typedArray.getInt(1, -1);
        if (i5 >= 0) {
            setOrientation(i5);
        }
        int i6 = typedArray.getInt(0, -1);
        if (i6 >= 0) {
            setGravity(i6);
        }
        boolean z2 = typedArray.getBoolean(2, true);
        if (!z2) {
            setBaselineAligned(z2);
        }
        this.f11093b0 = typedArray.getFloat(4, -1.0f);
        this.f11088T = typedArray.getInt(3, -1);
        this.f11094c0 = typedArray.getBoolean(7, false);
        setDividerDrawable(h6.e(5));
        this.f11100i0 = typedArray.getInt(8, 0);
        this.f11101j0 = typedArray.getDimensionPixelSize(6, 0);
        h6.j();
    }

    public final void b(Canvas canvas, int i5) {
        this.f11097f0.setBounds(getPaddingLeft() + this.f11101j0, i5, (getWidth() - getPaddingRight()) - this.f11101j0, this.f11099h0 + i5);
        this.f11097f0.draw(canvas);
    }

    public final void c(Canvas canvas, int i5) {
        this.f11097f0.setBounds(i5, getPaddingTop() + this.f11101j0, this.f11098g0 + i5, (getHeight() - getPaddingBottom()) - this.f11101j0);
        this.f11097f0.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof U;
    }

    @Override // android.view.ViewGroup
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public U generateDefaultLayoutParams() {
        int i5 = this.f11090V;
        if (i5 == 0) {
            return new U(-2, -2);
        }
        if (i5 == 1) {
            return new U(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public U generateLayoutParams(AttributeSet attributeSet) {
        return new U(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public U generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof U ? new U((U) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new U((ViewGroup.MarginLayoutParams) layoutParams) : new U(layoutParams);
    }

    public final boolean g(int i5) {
        if (i5 == 0) {
            return (this.f11100i0 & 1) != 0;
        }
        if (i5 == getChildCount()) {
            return (this.f11100i0 & 4) != 0;
        }
        if ((this.f11100i0 & 2) != 0) {
            for (int i6 = i5 - 1; i6 >= 0; i6--) {
                if (getChildAt(i6).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i5;
        if (this.f11088T < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i6 = this.f11088T;
        if (childCount <= i6) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i6);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f11088T == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i7 = this.f11089U;
        if (this.f11090V == 1 && (i5 = this.f11091W & 112) != 48) {
            if (i5 == 16) {
                i7 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f11092a0) / 2;
            } else if (i5 == 80) {
                i7 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f11092a0;
            }
        }
        return i7 + ((LinearLayout.LayoutParams) ((U) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f11088T;
    }

    public Drawable getDividerDrawable() {
        return this.f11097f0;
    }

    public int getDividerPadding() {
        return this.f11101j0;
    }

    public int getDividerWidth() {
        return this.f11098g0;
    }

    public int getGravity() {
        return this.f11091W;
    }

    public int getOrientation() {
        return this.f11090V;
    }

    public int getShowDividers() {
        return this.f11100i0;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f11093b0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i5;
        if (this.f11097f0 == null) {
            return;
        }
        int i6 = 0;
        if (this.f11090V == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i6 < virtualChildCount) {
                View childAt = getChildAt(i6);
                if (childAt != null && childAt.getVisibility() != 8 && g(i6)) {
                    b(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((U) childAt.getLayoutParams())).topMargin) - this.f11099h0);
                }
                i6++;
            }
            if (g(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                b(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f11099h0 : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((U) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean z2 = H0.f11056a;
        boolean z6 = getLayoutDirection() == 1;
        while (i6 < virtualChildCount2) {
            View childAt3 = getChildAt(i6);
            if (childAt3 != null && childAt3.getVisibility() != 8 && g(i6)) {
                U u3 = (U) childAt3.getLayoutParams();
                c(canvas, z6 ? childAt3.getRight() + ((LinearLayout.LayoutParams) u3).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) u3).leftMargin) - this.f11098g0);
            }
            i6++;
        }
        if (g(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                U u5 = (U) childAt4.getLayoutParams();
                if (z6) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) u5).leftMargin;
                    i5 = this.f11098g0;
                    right = left - i5;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) u5).rightMargin;
                }
            } else if (z6) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i5 = this.f11098g0;
                right = left - i5;
            }
            c(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0190  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n.V.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0148  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 2151
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n.V.onMeasure(int, int):void");
    }

    public void setBaselineAligned(boolean z2) {
        this.f11087S = z2;
    }

    public void setBaselineAlignedChildIndex(int i5) {
        if (i5 >= 0 && i5 < getChildCount()) {
            this.f11088T = i5;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f11097f0) {
            return;
        }
        this.f11097f0 = drawable;
        if (drawable != null) {
            this.f11098g0 = drawable.getIntrinsicWidth();
            this.f11099h0 = drawable.getIntrinsicHeight();
        } else {
            this.f11098g0 = 0;
            this.f11099h0 = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i5) {
        this.f11101j0 = i5;
    }

    public void setGravity(int i5) {
        if (this.f11091W != i5) {
            if ((8388615 & i5) == 0) {
                i5 |= 8388611;
            }
            if ((i5 & 112) == 0) {
                i5 |= 48;
            }
            this.f11091W = i5;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i5) {
        int i6 = i5 & 8388615;
        int i7 = this.f11091W;
        if ((8388615 & i7) != i6) {
            this.f11091W = i6 | ((-8388616) & i7);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z2) {
        this.f11094c0 = z2;
    }

    public void setOrientation(int i5) {
        if (this.f11090V != i5) {
            this.f11090V = i5;
            requestLayout();
        }
    }

    public void setShowDividers(int i5) {
        if (i5 != this.f11100i0) {
            requestLayout();
        }
        this.f11100i0 = i5;
    }

    public void setVerticalGravity(int i5) {
        int i6 = i5 & 112;
        int i7 = this.f11091W;
        if ((i7 & 112) != i6) {
            this.f11091W = i6 | (i7 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f6) {
        this.f11093b0 = Math.max(0.0f, f6);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
