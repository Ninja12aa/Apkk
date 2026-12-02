package n;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import i.AbstractC1040a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class V extends ViewGroup {

    /* renamed from: H, reason: collision with root package name */
    public boolean f11885H;

    /* renamed from: L, reason: collision with root package name */
    public int f11886L;

    /* renamed from: M, reason: collision with root package name */
    public int f11887M;

    /* renamed from: Q, reason: collision with root package name */
    public int f11888Q;

    /* renamed from: a0, reason: collision with root package name */
    public int f11889a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f11890b0;

    /* renamed from: c0, reason: collision with root package name */
    public float f11891c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f11892d0;

    /* renamed from: e0, reason: collision with root package name */
    public int[] f11893e0;

    /* renamed from: f0, reason: collision with root package name */
    public int[] f11894f0;

    /* renamed from: g0, reason: collision with root package name */
    public Drawable f11895g0;
    public int h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f11896i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f11897j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f11898k0;

    public V(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f11885H = true;
        this.f11886L = -1;
        this.f11887M = 0;
        this.f11889a0 = 8388659;
        int[] iArr = AbstractC1040a.j;
        e3.m O6 = e3.m.O(context, attributeSet, iArr, 0);
        n0.z.d(this, context, iArr, attributeSet, (TypedArray) O6.f7338Q, 0);
        TypedArray typedArray = (TypedArray) O6.f7338Q;
        int i6 = typedArray.getInt(1, -1);
        if (i6 >= 0) {
            setOrientation(i6);
        }
        int i7 = typedArray.getInt(0, -1);
        if (i7 >= 0) {
            setGravity(i7);
        }
        boolean z3 = typedArray.getBoolean(2, true);
        if (!z3) {
            setBaselineAligned(z3);
        }
        this.f11891c0 = typedArray.getFloat(4, -1.0f);
        this.f11886L = typedArray.getInt(3, -1);
        this.f11892d0 = typedArray.getBoolean(7, false);
        setDividerDrawable(O6.J(5));
        this.f11897j0 = typedArray.getInt(8, 0);
        this.f11898k0 = typedArray.getDimensionPixelSize(6, 0);
        O6.R();
    }

    public final void b(Canvas canvas, int i6) {
        this.f11895g0.setBounds(getPaddingLeft() + this.f11898k0, i6, (getWidth() - getPaddingRight()) - this.f11898k0, this.f11896i0 + i6);
        this.f11895g0.draw(canvas);
    }

    public final void c(Canvas canvas, int i6) {
        this.f11895g0.setBounds(i6, getPaddingTop() + this.f11898k0, this.h0 + i6, (getHeight() - getPaddingBottom()) - this.f11898k0);
        this.f11895g0.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof U;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [n.U, android.widget.LinearLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r0v3, types: [n.U, android.widget.LinearLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public U generateDefaultLayoutParams() {
        int i6 = this.f11888Q;
        if (i6 == 0) {
            return new LinearLayout.LayoutParams(-2, -2);
        }
        if (i6 == 1) {
            return new LinearLayout.LayoutParams(-1, -2);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [n.U, android.widget.LinearLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public U generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [n.U, android.widget.LinearLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r0v3, types: [n.U, android.widget.LinearLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r0v4, types: [n.U, android.widget.LinearLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public U generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof U) {
            return new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LinearLayout.LayoutParams(layoutParams);
    }

    public final boolean g(int i6) {
        if (i6 == 0) {
            if ((this.f11897j0 & 1) == 0) {
                return false;
            }
            return true;
        }
        if (i6 == getChildCount()) {
            if ((this.f11897j0 & 4) == 0) {
                return false;
            }
            return true;
        }
        if ((this.f11897j0 & 2) != 0) {
            for (int i7 = i6 - 1; i7 >= 0; i7--) {
                if (getChildAt(i7).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i6;
        if (this.f11886L < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i7 = this.f11886L;
        if (childCount > i7) {
            View childAt = getChildAt(i7);
            int baseline = childAt.getBaseline();
            if (baseline == -1) {
                if (this.f11886L == 0) {
                    return -1;
                }
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
            int i8 = this.f11887M;
            if (this.f11888Q == 1 && (i6 = this.f11889a0 & 112) != 48) {
                if (i6 != 16) {
                    if (i6 == 80) {
                        i8 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f11890b0;
                    }
                } else {
                    i8 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f11890b0) / 2;
                }
            }
            return i8 + ((LinearLayout.LayoutParams) ((U) childAt.getLayoutParams())).topMargin + baseline;
        }
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
    }

    public int getBaselineAlignedChildIndex() {
        return this.f11886L;
    }

    public Drawable getDividerDrawable() {
        return this.f11895g0;
    }

    public int getDividerPadding() {
        return this.f11898k0;
    }

    public int getDividerWidth() {
        return this.h0;
    }

    public int getGravity() {
        return this.f11889a0;
    }

    public int getOrientation() {
        return this.f11888Q;
    }

    public int getShowDividers() {
        return this.f11897j0;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f11891c0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z3;
        int right;
        int left;
        int i6;
        int left2;
        int bottom;
        if (this.f11895g0 != null) {
            int i7 = 0;
            if (this.f11888Q == 1) {
                int virtualChildCount = getVirtualChildCount();
                while (i7 < virtualChildCount) {
                    View childAt = getChildAt(i7);
                    if (childAt != null && childAt.getVisibility() != 8 && g(i7)) {
                        b(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((U) childAt.getLayoutParams())).topMargin) - this.f11896i0);
                    }
                    i7++;
                }
                if (g(virtualChildCount)) {
                    View childAt2 = getChildAt(virtualChildCount - 1);
                    if (childAt2 == null) {
                        bottom = (getHeight() - getPaddingBottom()) - this.f11896i0;
                    } else {
                        bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((U) childAt2.getLayoutParams())).bottomMargin;
                    }
                    b(canvas, bottom);
                    return;
                }
                return;
            }
            int virtualChildCount2 = getVirtualChildCount();
            boolean z4 = K0.f11864a;
            if (getLayoutDirection() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            while (i7 < virtualChildCount2) {
                View childAt3 = getChildAt(i7);
                if (childAt3 != null && childAt3.getVisibility() != 8 && g(i7)) {
                    U u6 = (U) childAt3.getLayoutParams();
                    if (z3) {
                        left2 = childAt3.getRight() + ((LinearLayout.LayoutParams) u6).rightMargin;
                    } else {
                        left2 = (childAt3.getLeft() - ((LinearLayout.LayoutParams) u6).leftMargin) - this.h0;
                    }
                    c(canvas, left2);
                }
                i7++;
            }
            if (g(virtualChildCount2)) {
                View childAt4 = getChildAt(virtualChildCount2 - 1);
                if (childAt4 == null) {
                    if (z3) {
                        right = getPaddingLeft();
                    } else {
                        left = getWidth() - getPaddingRight();
                        i6 = this.h0;
                        right = left - i6;
                    }
                } else {
                    U u7 = (U) childAt4.getLayoutParams();
                    if (z3) {
                        left = childAt4.getLeft() - ((LinearLayout.LayoutParams) u7).leftMargin;
                        i6 = this.h0;
                        right = left - i6;
                    } else {
                        right = childAt4.getRight() + ((LinearLayout.LayoutParams) u7).rightMargin;
                    }
                }
                c(canvas, right);
            }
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
    /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0191  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        boolean z4;
        int paddingLeft;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int paddingTop;
        char c6;
        int i20;
        int i21;
        int i22;
        int i23 = 8;
        char c7 = 2;
        if (this.f11888Q == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i24 = i8 - i6;
            int paddingRight = i24 - getPaddingRight();
            int paddingRight2 = (i24 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i25 = this.f11889a0;
            int i26 = i25 & 112;
            int i27 = 8388615 & i25;
            if (i26 != 16) {
                if (i26 != 80) {
                    paddingTop = getPaddingTop();
                } else {
                    paddingTop = ((getPaddingTop() + i9) - i7) - this.f11890b0;
                }
            } else {
                paddingTop = getPaddingTop() + (((i9 - i7) - this.f11890b0) / 2);
            }
            int i28 = 0;
            while (i28 < virtualChildCount) {
                View childAt = getChildAt(i28);
                if (childAt == null || childAt.getVisibility() == i23) {
                    c6 = c7;
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    U u6 = (U) childAt.getLayoutParams();
                    c6 = c7;
                    int i29 = ((LinearLayout.LayoutParams) u6).gravity;
                    if (i29 < 0) {
                        i29 = i27;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i29, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i22 = ((LinearLayout.LayoutParams) u6).leftMargin + paddingLeft2;
                            if (g(i28)) {
                                paddingTop += this.f11896i0;
                            }
                            int i30 = paddingTop + ((LinearLayout.LayoutParams) u6).topMargin;
                            childAt.layout(i22, i30, measuredWidth + i22, i30 + measuredHeight);
                            paddingTop = measuredHeight + ((LinearLayout.LayoutParams) u6).bottomMargin + i30;
                        } else {
                            i20 = paddingRight - measuredWidth;
                            i21 = ((LinearLayout.LayoutParams) u6).rightMargin;
                        }
                    } else {
                        i20 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) u6).leftMargin;
                        i21 = ((LinearLayout.LayoutParams) u6).rightMargin;
                    }
                    i22 = i20 - i21;
                    if (g(i28)) {
                    }
                    int i302 = paddingTop + ((LinearLayout.LayoutParams) u6).topMargin;
                    childAt.layout(i22, i302, measuredWidth + i22, i302 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) u6).bottomMargin + i302;
                }
                i28++;
                c7 = c6;
                i23 = 8;
            }
            return;
        }
        boolean z6 = K0.f11864a;
        if (getLayoutDirection() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        int paddingTop2 = getPaddingTop();
        int i31 = i9 - i7;
        int paddingBottom = i31 - getPaddingBottom();
        int paddingBottom2 = (i31 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i32 = this.f11889a0;
        int i33 = 8388615 & i32;
        int i34 = i32 & 112;
        boolean z7 = this.f11885H;
        int[] iArr = this.f11893e0;
        int[] iArr2 = this.f11894f0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i33, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            if (absoluteGravity2 != 5) {
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = ((getPaddingLeft() + i8) - i6) - this.f11890b0;
            }
        } else {
            paddingLeft = getPaddingLeft() + (((i8 - i6) - this.f11890b0) / 2);
        }
        if (z4) {
            i11 = virtualChildCount2 - 1;
            i10 = -1;
        } else {
            i10 = 1;
            i11 = 0;
        }
        int i35 = 0;
        while (i35 < virtualChildCount2) {
            int i36 = (i10 * i35) + i11;
            View childAt2 = getChildAt(i36);
            if (childAt2 == null) {
                i12 = i11;
            } else {
                i12 = i11;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    U u7 = (U) childAt2.getLayoutParams();
                    int i37 = paddingLeft;
                    if (z7) {
                        i13 = paddingTop2;
                        if (((LinearLayout.LayoutParams) u7).height != -1) {
                            i14 = childAt2.getBaseline();
                            i15 = ((LinearLayout.LayoutParams) u7).gravity;
                            if (i15 < 0) {
                                i15 = i34;
                            }
                            i16 = i15 & 112;
                            if (i16 == 16) {
                                if (i16 != 48) {
                                    if (i16 != 80) {
                                        i17 = i13;
                                    } else {
                                        i17 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) u7).bottomMargin;
                                        if (i14 != -1) {
                                            i18 = iArr2[2] - (childAt2.getMeasuredHeight() - i14);
                                        }
                                    }
                                } else {
                                    i17 = i13 + ((LinearLayout.LayoutParams) u7).topMargin;
                                    if (i14 != -1) {
                                        i17 = (iArr[1] - i14) + i17;
                                    }
                                }
                                if (g(i36)) {
                                    i19 = i37 + this.h0;
                                } else {
                                    i19 = i37;
                                }
                                int i38 = i19 + ((LinearLayout.LayoutParams) u7).leftMargin;
                                childAt2.layout(i38, i17, i38 + measuredWidth2, i17 + measuredHeight2);
                                paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) u7).rightMargin + i38;
                                i35++;
                                i11 = i12;
                                paddingTop2 = i13;
                            } else {
                                i17 = ((paddingBottom2 - measuredHeight2) / 2) + i13 + ((LinearLayout.LayoutParams) u7).topMargin;
                                i18 = ((LinearLayout.LayoutParams) u7).bottomMargin;
                            }
                            i17 -= i18;
                            if (g(i36)) {
                            }
                            int i382 = i19 + ((LinearLayout.LayoutParams) u7).leftMargin;
                            childAt2.layout(i382, i17, i382 + measuredWidth2, i17 + measuredHeight2);
                            paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) u7).rightMargin + i382;
                            i35++;
                            i11 = i12;
                            paddingTop2 = i13;
                        }
                    } else {
                        i13 = paddingTop2;
                    }
                    i14 = -1;
                    i15 = ((LinearLayout.LayoutParams) u7).gravity;
                    if (i15 < 0) {
                    }
                    i16 = i15 & 112;
                    if (i16 == 16) {
                    }
                    i17 -= i18;
                    if (g(i36)) {
                    }
                    int i3822 = i19 + ((LinearLayout.LayoutParams) u7).leftMargin;
                    childAt2.layout(i3822, i17, i3822 + measuredWidth2, i17 + measuredHeight2);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) u7).rightMargin + i3822;
                    i35++;
                    i11 = i12;
                    paddingTop2 = i13;
                }
            }
            i13 = paddingTop2;
            i35++;
            i11 = i12;
            paddingTop2 = i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0148  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i6, int i7) {
        boolean z3;
        int max;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        int i13;
        boolean z6;
        int baseline;
        int i14;
        int i15;
        int i16;
        int[] iArr;
        int i17;
        int i18;
        boolean z7;
        boolean z8;
        U u6;
        int i19;
        int[] iArr2;
        int i20;
        View view;
        int i21;
        boolean z9;
        boolean z10;
        boolean z11;
        int max2;
        int i22;
        int i23;
        int i24;
        boolean z12;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        boolean z13;
        int i30;
        int i31;
        int i32;
        View view2;
        boolean z14;
        boolean z15;
        V v6 = this;
        int i33 = -2;
        int i34 = 0;
        int i35 = 1073741824;
        int i36 = 8;
        if (v6.f11888Q == 1) {
            v6.f11890b0 = 0;
            int virtualChildCount = v6.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int i37 = v6.f11886L;
            boolean z16 = v6.f11892d0;
            int i38 = 0;
            int i39 = 0;
            int i40 = 0;
            boolean z17 = false;
            int i41 = 0;
            boolean z18 = false;
            boolean z19 = true;
            float f2 = 0.0f;
            int i42 = 0;
            while (i38 < virtualChildCount) {
                int i43 = mode;
                View childAt = v6.getChildAt(i38);
                if (childAt == null) {
                    v6.f11890b0 = v6.f11890b0;
                } else if (childAt.getVisibility() != i36) {
                    if (v6.g(i38)) {
                        v6.f11890b0 += v6.f11896i0;
                    }
                    U u7 = (U) childAt.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) u7).weight;
                    f2 += f6;
                    if (mode2 == i35 && ((LinearLayout.LayoutParams) u7).height == 0 && f6 > 0.0f) {
                        int i44 = v6.f11890b0;
                        v6.f11890b0 = Math.max(i44, ((LinearLayout.LayoutParams) u7).topMargin + i44 + ((LinearLayout.LayoutParams) u7).bottomMargin);
                        view2 = childAt;
                        i29 = mode2;
                        i30 = i37;
                        z13 = z16;
                        i31 = i38;
                        z17 = true;
                        i32 = i43;
                    } else {
                        if (((LinearLayout.LayoutParams) u7).height == 0 && f6 > 0.0f) {
                            ((LinearLayout.LayoutParams) u7).height = i33;
                            i26 = 0;
                        } else {
                            i26 = Integer.MIN_VALUE;
                        }
                        if (f2 == 0.0f) {
                            i27 = i38;
                            i28 = v6.f11890b0;
                        } else {
                            i27 = i38;
                            i28 = 0;
                        }
                        i29 = mode2;
                        z13 = z16;
                        i30 = i37;
                        i31 = i27;
                        i32 = i43;
                        v6.measureChildWithMargins(childAt, i6, 0, i7, i28);
                        if (i26 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) u7).height = i26;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i45 = v6.f11890b0;
                        view2 = childAt;
                        v6.f11890b0 = Math.max(i45, i45 + measuredHeight + ((LinearLayout.LayoutParams) u7).topMargin + ((LinearLayout.LayoutParams) u7).bottomMargin);
                        if (z13) {
                            i42 = Math.max(measuredHeight, i42);
                        }
                    }
                    if (i30 >= 0 && i30 == i31 + 1) {
                        v6.f11887M = v6.f11890b0;
                    }
                    if (i31 < i30 && ((LinearLayout.LayoutParams) u7).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (i32 != 1073741824 && ((LinearLayout.LayoutParams) u7).width == -1) {
                        z14 = true;
                        z18 = true;
                    } else {
                        z14 = false;
                    }
                    int i46 = ((LinearLayout.LayoutParams) u7).leftMargin + ((LinearLayout.LayoutParams) u7).rightMargin;
                    int measuredWidth = view2.getMeasuredWidth() + i46;
                    i34 = Math.max(i34, measuredWidth);
                    int measuredState = view2.getMeasuredState();
                    boolean z20 = z14;
                    int combineMeasuredStates = View.combineMeasuredStates(i41, measuredState);
                    if (z19) {
                        i41 = combineMeasuredStates;
                        if (((LinearLayout.LayoutParams) u7).width == -1) {
                            z15 = true;
                            if (((LinearLayout.LayoutParams) u7).weight <= 0.0f) {
                                if (!z20) {
                                    i46 = measuredWidth;
                                }
                                i40 = Math.max(i40, i46);
                            } else {
                                if (!z20) {
                                    i46 = measuredWidth;
                                }
                                i39 = Math.max(i39, i46);
                            }
                            z19 = z15;
                            i38 = i31 + 1;
                            i37 = i30;
                            mode = i32;
                            z16 = z13;
                            mode2 = i29;
                            i33 = -2;
                            i35 = 1073741824;
                            i36 = 8;
                        }
                    } else {
                        i41 = combineMeasuredStates;
                    }
                    z15 = false;
                    if (((LinearLayout.LayoutParams) u7).weight <= 0.0f) {
                    }
                    z19 = z15;
                    i38 = i31 + 1;
                    i37 = i30;
                    mode = i32;
                    z16 = z13;
                    mode2 = i29;
                    i33 = -2;
                    i35 = 1073741824;
                    i36 = 8;
                }
                i29 = mode2;
                i30 = i37;
                z13 = z16;
                i31 = i38;
                i32 = i43;
                i38 = i31 + 1;
                i37 = i30;
                mode = i32;
                z16 = z13;
                mode2 = i29;
                i33 = -2;
                i35 = 1073741824;
                i36 = 8;
            }
            int i47 = mode;
            int i48 = mode2;
            boolean z21 = z16;
            int i49 = i41;
            int i50 = i7;
            if (v6.f11890b0 > 0 && v6.g(virtualChildCount)) {
                v6.f11890b0 += v6.f11896i0;
            }
            if (z21 && (i48 == Integer.MIN_VALUE || i48 == 0)) {
                v6.f11890b0 = 0;
                for (int i51 = 0; i51 < virtualChildCount; i51++) {
                    View childAt2 = v6.getChildAt(i51);
                    if (childAt2 == null) {
                        v6.f11890b0 = v6.f11890b0;
                    } else if (childAt2.getVisibility() != 8) {
                        U u8 = (U) childAt2.getLayoutParams();
                        int i52 = v6.f11890b0;
                        v6.f11890b0 = Math.max(i52, i52 + i42 + ((LinearLayout.LayoutParams) u8).topMargin + ((LinearLayout.LayoutParams) u8).bottomMargin);
                    }
                }
            }
            int paddingBottom = v6.getPaddingBottom() + v6.getPaddingTop() + v6.f11890b0;
            v6.f11890b0 = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, v6.getSuggestedMinimumHeight()), i50, 0);
            int i53 = (resolveSizeAndState & 16777215) - v6.f11890b0;
            if (!z17 && (i53 == 0 || f2 <= 0.0f)) {
                i39 = Math.max(i39, i40);
                if (z21 && i48 != 1073741824) {
                    for (int i54 = 0; i54 < virtualChildCount; i54++) {
                        View childAt3 = v6.getChildAt(i54);
                        if (childAt3 != null && childAt3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((U) childAt3.getLayoutParams())).weight > 0.0f) {
                            childAt3.measure(View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i42, 1073741824));
                        }
                    }
                }
            } else {
                float f7 = v6.f11891c0;
                if (f7 > 0.0f) {
                    f2 = f7;
                }
                v6.f11890b0 = 0;
                int i55 = i49;
                int i56 = 0;
                while (i56 < virtualChildCount) {
                    View childAt4 = v6.getChildAt(i56);
                    if (childAt4.getVisibility() == 8) {
                        i23 = i56;
                    } else {
                        U u9 = (U) childAt4.getLayoutParams();
                        float f8 = ((LinearLayout.LayoutParams) u9).weight;
                        if (f8 > 0.0f) {
                            int i57 = (int) ((i53 * f8) / f2);
                            f2 -= f8;
                            i53 -= i57;
                            i23 = i56;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, v6.getPaddingRight() + v6.getPaddingLeft() + ((LinearLayout.LayoutParams) u9).leftMargin + ((LinearLayout.LayoutParams) u9).rightMargin, ((LinearLayout.LayoutParams) u9).width);
                            if (((LinearLayout.LayoutParams) u9).height == 0) {
                                i25 = 1073741824;
                                if (i48 == 1073741824) {
                                    if (i57 <= 0) {
                                        i57 = 0;
                                    }
                                    childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i57, 1073741824));
                                    i55 = View.combineMeasuredStates(i55, childAt4.getMeasuredState() & (-256));
                                }
                            } else {
                                i25 = 1073741824;
                            }
                            int measuredHeight2 = childAt4.getMeasuredHeight() + i57;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i25));
                            i55 = View.combineMeasuredStates(i55, childAt4.getMeasuredState() & (-256));
                        } else {
                            i23 = i56;
                        }
                        int i58 = ((LinearLayout.LayoutParams) u9).leftMargin + ((LinearLayout.LayoutParams) u9).rightMargin;
                        int measuredWidth2 = childAt4.getMeasuredWidth() + i58;
                        i34 = Math.max(i34, measuredWidth2);
                        if (i47 != 1073741824) {
                            i24 = -1;
                            if (((LinearLayout.LayoutParams) u9).width == -1) {
                                measuredWidth2 = i58;
                            }
                        } else {
                            i24 = -1;
                        }
                        i39 = Math.max(i39, measuredWidth2);
                        if (z19 && ((LinearLayout.LayoutParams) u9).width == i24) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        int i59 = v6.f11890b0;
                        v6.f11890b0 = Math.max(i59, childAt4.getMeasuredHeight() + i59 + ((LinearLayout.LayoutParams) u9).topMargin + ((LinearLayout.LayoutParams) u9).bottomMargin);
                        z19 = z12;
                    }
                    i56 = i23 + 1;
                }
                v6.f11890b0 = v6.getPaddingBottom() + v6.getPaddingTop() + v6.f11890b0;
                i49 = i55;
            }
            if (z19 || i47 == 1073741824) {
                i39 = i34;
            }
            v6.setMeasuredDimension(View.resolveSizeAndState(Math.max(v6.getPaddingRight() + v6.getPaddingLeft() + i39, v6.getSuggestedMinimumWidth()), i6, i49), resolveSizeAndState);
            if (z18) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(v6.getMeasuredWidth(), 1073741824);
                int i60 = 0;
                while (i60 < virtualChildCount) {
                    View childAt5 = v6.getChildAt(i60);
                    if (childAt5.getVisibility() != 8) {
                        U u10 = (U) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) u10).width == -1) {
                            int i61 = ((LinearLayout.LayoutParams) u10).height;
                            ((LinearLayout.LayoutParams) u10).height = childAt5.getMeasuredHeight();
                            v6.measureChildWithMargins(childAt5, makeMeasureSpec, 0, i50, 0);
                            ((LinearLayout.LayoutParams) u10).height = i61;
                        }
                    }
                    i60++;
                    i50 = i7;
                }
                return;
            }
            return;
        }
        int i62 = i6;
        v6.f11890b0 = 0;
        int virtualChildCount2 = v6.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i62);
        int mode4 = View.MeasureSpec.getMode(i7);
        if (v6.f11893e0 == null || v6.f11894f0 == null) {
            v6.f11893e0 = new int[4];
            v6.f11894f0 = new int[4];
        }
        int[] iArr3 = v6.f11893e0;
        int[] iArr4 = v6.f11894f0;
        iArr3[3] = -1;
        char c6 = 2;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z22 = v6.f11885H;
        boolean z23 = v6.f11892d0;
        if (mode3 == 1073741824) {
            z3 = true;
        } else {
            z3 = false;
        }
        float f9 = 0.0f;
        boolean z24 = true;
        int i63 = 0;
        int i64 = 0;
        int i65 = 0;
        int i66 = 0;
        int i67 = 0;
        int i68 = 0;
        boolean z25 = false;
        boolean z26 = false;
        while (i63 < virtualChildCount2) {
            char c7 = c6;
            View childAt6 = v6.getChildAt(i63);
            if (childAt6 == null) {
                v6.f11890b0 = v6.f11890b0;
                i18 = i63;
                i22 = i65;
                iArr2 = iArr3;
                iArr = iArr4;
                z7 = z22;
                z8 = z23;
            } else {
                int i69 = i64;
                if (childAt6.getVisibility() == 8) {
                    i62 = i6;
                    i18 = i63;
                    i22 = i65;
                    iArr = iArr4;
                    z7 = z22;
                    z8 = z23;
                    i64 = i69;
                    iArr2 = iArr3;
                } else {
                    if (v6.g(i63)) {
                        v6.f11890b0 += v6.h0;
                    }
                    U u11 = (U) childAt6.getLayoutParams();
                    float f10 = ((LinearLayout.LayoutParams) u11).weight;
                    f9 += f10;
                    int i70 = i63;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) u11).width == 0 && f10 > 0.0f) {
                        if (z3) {
                            v6.f11890b0 = ((LinearLayout.LayoutParams) u11).leftMargin + ((LinearLayout.LayoutParams) u11).rightMargin + v6.f11890b0;
                        } else {
                            int i71 = v6.f11890b0;
                            v6.f11890b0 = Math.max(i71, ((LinearLayout.LayoutParams) u11).leftMargin + i71 + ((LinearLayout.LayoutParams) u11).rightMargin);
                        }
                        if (z22) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            view = childAt6;
                            z7 = z22;
                            z8 = z23;
                            i19 = i69;
                            i18 = i70;
                            u6 = u11;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i62 = i6;
                            i20 = i65;
                            i17 = i66;
                        } else {
                            view = childAt6;
                            z7 = z22;
                            z8 = z23;
                            z26 = true;
                            i19 = i69;
                            i18 = i70;
                            i21 = 1073741824;
                            u6 = u11;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i62 = i6;
                            i20 = i65;
                            i17 = i66;
                            if (mode4 == i21 && ((LinearLayout.LayoutParams) u6).height == -1) {
                                z9 = true;
                                z25 = true;
                            } else {
                                z9 = false;
                            }
                            int i72 = ((LinearLayout.LayoutParams) u6).topMargin + ((LinearLayout.LayoutParams) u6).bottomMargin;
                            int measuredHeight3 = view.getMeasuredHeight() + i72;
                            i68 = View.combineMeasuredStates(i68, view.getMeasuredState());
                            if (!z7) {
                                int baseline2 = view.getBaseline();
                                z10 = z9;
                                if (baseline2 != -1) {
                                    int i73 = ((LinearLayout.LayoutParams) u6).gravity;
                                    if (i73 < 0) {
                                        i73 = v6.f11889a0;
                                    }
                                    int i74 = (((i73 & 112) >> 4) & (-2)) >> 1;
                                    iArr2[i74] = Math.max(iArr2[i74], baseline2);
                                    iArr[i74] = Math.max(iArr[i74], measuredHeight3 - baseline2);
                                }
                            } else {
                                z10 = z9;
                            }
                            int max3 = Math.max(i19, measuredHeight3);
                            if (!z24 && ((LinearLayout.LayoutParams) u6).height == -1) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (((LinearLayout.LayoutParams) u6).weight <= 0.0f) {
                                if (!z10) {
                                    i72 = measuredHeight3;
                                }
                                i66 = Math.max(i17, i72);
                                max2 = i20;
                            } else {
                                if (!z10) {
                                    i72 = measuredHeight3;
                                }
                                max2 = Math.max(i20, i72);
                                i66 = i17;
                            }
                            int i75 = max2;
                            i64 = max3;
                            i22 = i75;
                            z24 = z11;
                        }
                    } else {
                        if (((LinearLayout.LayoutParams) u11).width == 0 && f10 > 0.0f) {
                            ((LinearLayout.LayoutParams) u11).width = -2;
                            i15 = 0;
                        } else {
                            i15 = Integer.MIN_VALUE;
                        }
                        if (f9 == 0.0f) {
                            i16 = v6.f11890b0;
                        } else {
                            i16 = 0;
                        }
                        iArr = iArr4;
                        i17 = i66;
                        i18 = i70;
                        z7 = z22;
                        z8 = z23;
                        int i76 = i15;
                        u6 = u11;
                        i19 = i69;
                        i62 = i6;
                        iArr2 = iArr3;
                        i20 = i65;
                        v6.measureChildWithMargins(childAt6, i62, i16, i7, 0);
                        if (i76 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) u6).width = i76;
                        }
                        int measuredWidth3 = childAt6.getMeasuredWidth();
                        if (z3) {
                            view = childAt6;
                            v6.f11890b0 = ((LinearLayout.LayoutParams) u6).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) u6).rightMargin + v6.f11890b0;
                        } else {
                            view = childAt6;
                            int i77 = v6.f11890b0;
                            v6.f11890b0 = Math.max(i77, i77 + measuredWidth3 + ((LinearLayout.LayoutParams) u6).leftMargin + ((LinearLayout.LayoutParams) u6).rightMargin);
                        }
                        if (z8) {
                            i67 = Math.max(measuredWidth3, i67);
                        }
                    }
                    i21 = 1073741824;
                    if (mode4 == i21) {
                    }
                    z9 = false;
                    int i722 = ((LinearLayout.LayoutParams) u6).topMargin + ((LinearLayout.LayoutParams) u6).bottomMargin;
                    int measuredHeight32 = view.getMeasuredHeight() + i722;
                    i68 = View.combineMeasuredStates(i68, view.getMeasuredState());
                    if (!z7) {
                    }
                    int max32 = Math.max(i19, measuredHeight32);
                    if (!z24) {
                    }
                    z11 = false;
                    if (((LinearLayout.LayoutParams) u6).weight <= 0.0f) {
                    }
                    int i752 = max2;
                    i64 = max32;
                    i22 = i752;
                    z24 = z11;
                }
            }
            i65 = i22;
            i63 = i18 + 1;
            c6 = c7;
            iArr3 = iArr2;
            iArr4 = iArr;
            z22 = z7;
            z23 = z8;
        }
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        char c8 = c6;
        boolean z27 = z22;
        boolean z28 = z23;
        int i78 = i64;
        int i79 = i65;
        int i80 = i66;
        if (v6.f11890b0 > 0 && v6.g(virtualChildCount2)) {
            v6.f11890b0 += v6.h0;
        }
        int i81 = iArr5[1];
        if (i81 == -1 && iArr5[0] == -1 && iArr5[c8] == -1 && iArr5[3] == -1) {
            max = i78;
        } else {
            max = Math.max(i78, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c8]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i81, iArr5[c8]))));
        }
        if (z28 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            v6.f11890b0 = 0;
            for (int i82 = 0; i82 < virtualChildCount2; i82++) {
                View childAt7 = v6.getChildAt(i82);
                if (childAt7 == null) {
                    v6.f11890b0 = v6.f11890b0;
                } else if (childAt7.getVisibility() != 8) {
                    U u12 = (U) childAt7.getLayoutParams();
                    if (z3) {
                        v6.f11890b0 = ((LinearLayout.LayoutParams) u12).leftMargin + i67 + ((LinearLayout.LayoutParams) u12).rightMargin + v6.f11890b0;
                    } else {
                        int i83 = v6.f11890b0;
                        v6.f11890b0 = Math.max(i83, i83 + i67 + ((LinearLayout.LayoutParams) u12).leftMargin + ((LinearLayout.LayoutParams) u12).rightMargin);
                    }
                }
            }
        }
        int paddingRight = v6.getPaddingRight() + v6.getPaddingLeft() + v6.f11890b0;
        v6.f11890b0 = paddingRight;
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, v6.getSuggestedMinimumWidth()), i62, 0);
        int i84 = (resolveSizeAndState2 & 16777215) - v6.f11890b0;
        if (!z26 && (i84 == 0 || f9 <= 0.0f)) {
            i11 = Math.max(i79, i80);
            if (z28 && mode3 != 1073741824) {
                for (int i85 = 0; i85 < virtualChildCount2; i85++) {
                    View childAt8 = v6.getChildAt(i85);
                    if (childAt8 != null && childAt8.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((U) childAt8.getLayoutParams())).weight > 0.0f) {
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(i67, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt8.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i8 = resolveSizeAndState2;
            i9 = -16777216;
            i10 = 0;
        } else {
            float f11 = v6.f11891c0;
            if (f11 > 0.0f) {
                f9 = f11;
            }
            iArr5[3] = -1;
            iArr5[c8] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[c8] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            v6.f11890b0 = 0;
            max = -1;
            int i86 = 0;
            while (i86 < virtualChildCount2) {
                View childAt9 = v6.getChildAt(i86);
                if (childAt9 == null || childAt9.getVisibility() == 8) {
                    i12 = resolveSizeAndState2;
                } else {
                    U u13 = (U) childAt9.getLayoutParams();
                    float f12 = ((LinearLayout.LayoutParams) u13).weight;
                    if (f12 > 0.0f) {
                        int i87 = (int) ((i84 * f12) / f9);
                        f9 -= f12;
                        i84 -= i87;
                        i12 = resolveSizeAndState2;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i7, v6.getPaddingBottom() + v6.getPaddingTop() + ((LinearLayout.LayoutParams) u13).topMargin + ((LinearLayout.LayoutParams) u13).bottomMargin, ((LinearLayout.LayoutParams) u13).height);
                        if (((LinearLayout.LayoutParams) u13).width == 0) {
                            i14 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i87 <= 0) {
                                    i87 = 0;
                                }
                                childAt9.measure(View.MeasureSpec.makeMeasureSpec(i87, 1073741824), childMeasureSpec2);
                                i68 = View.combineMeasuredStates(i68, childAt9.getMeasuredState() & (-16777216));
                            }
                        } else {
                            i14 = 1073741824;
                        }
                        int measuredWidth4 = childAt9.getMeasuredWidth() + i87;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i14), childMeasureSpec2);
                        i68 = View.combineMeasuredStates(i68, childAt9.getMeasuredState() & (-16777216));
                    } else {
                        i12 = resolveSizeAndState2;
                    }
                    if (z3) {
                        v6.f11890b0 = childAt9.getMeasuredWidth() + ((LinearLayout.LayoutParams) u13).leftMargin + ((LinearLayout.LayoutParams) u13).rightMargin + v6.f11890b0;
                    } else {
                        int i88 = v6.f11890b0;
                        v6.f11890b0 = Math.max(i88, childAt9.getMeasuredWidth() + i88 + ((LinearLayout.LayoutParams) u13).leftMargin + ((LinearLayout.LayoutParams) u13).rightMargin);
                    }
                    if (mode4 != 1073741824 && ((LinearLayout.LayoutParams) u13).height == -1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i89 = ((LinearLayout.LayoutParams) u13).topMargin + ((LinearLayout.LayoutParams) u13).bottomMargin;
                    int measuredHeight4 = childAt9.getMeasuredHeight() + i89;
                    max = Math.max(max, measuredHeight4);
                    if (!z4) {
                        i89 = measuredHeight4;
                    }
                    int max4 = Math.max(i79, i89);
                    if (z24) {
                        i13 = -1;
                        if (((LinearLayout.LayoutParams) u13).height == -1) {
                            z6 = true;
                            if (!z27 && (baseline = childAt9.getBaseline()) != i13) {
                                int i90 = ((LinearLayout.LayoutParams) u13).gravity;
                                if (i90 < 0) {
                                    i90 = v6.f11889a0;
                                }
                                int i91 = (((i90 & 112) >> 4) & (-2)) >> 1;
                                iArr5[i91] = Math.max(iArr5[i91], baseline);
                                iArr6[i91] = Math.max(iArr6[i91], measuredHeight4 - baseline);
                            }
                            z24 = z6;
                            i79 = max4;
                        }
                    } else {
                        i13 = -1;
                    }
                    z6 = false;
                    if (!z27) {
                    }
                    z24 = z6;
                    i79 = max4;
                }
                i86++;
                resolveSizeAndState2 = i12;
            }
            i8 = resolveSizeAndState2;
            i9 = -16777216;
            v6.f11890b0 = v6.getPaddingRight() + v6.getPaddingLeft() + v6.f11890b0;
            int i92 = iArr5[1];
            if (i92 == -1 && iArr5[0] == -1 && iArr5[c8] == -1 && iArr5[3] == -1) {
                i10 = 0;
            } else {
                i10 = 0;
                max = Math.max(max, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c8]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i92, iArr5[c8]))));
            }
            i11 = i79;
        }
        if (!z24 && mode4 != 1073741824) {
            max = i11;
        }
        v6.setMeasuredDimension(i8 | (i68 & i9), View.resolveSizeAndState(Math.max(v6.getPaddingBottom() + v6.getPaddingTop() + max, v6.getSuggestedMinimumHeight()), i7, i68 << 16));
        if (z25) {
            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(v6.getMeasuredHeight(), 1073741824);
            int i93 = i10;
            while (i93 < virtualChildCount2) {
                View childAt10 = v6.getChildAt(i93);
                if (childAt10.getVisibility() != 8) {
                    U u14 = (U) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) u14).height == -1) {
                        int i94 = ((LinearLayout.LayoutParams) u14).width;
                        ((LinearLayout.LayoutParams) u14).width = childAt10.getMeasuredWidth();
                        v6.measureChildWithMargins(childAt10, i62, 0, makeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) u14).width = i94;
                    }
                }
                i93++;
                v6 = this;
                i62 = i6;
            }
        }
    }

    public void setBaselineAligned(boolean z3) {
        this.f11885H = z3;
    }

    public void setBaselineAlignedChildIndex(int i6) {
        if (i6 >= 0 && i6 < getChildCount()) {
            this.f11886L = i6;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f11895g0) {
            return;
        }
        this.f11895g0 = drawable;
        boolean z3 = false;
        if (drawable != null) {
            this.h0 = drawable.getIntrinsicWidth();
            this.f11896i0 = drawable.getIntrinsicHeight();
        } else {
            this.h0 = 0;
            this.f11896i0 = 0;
        }
        if (drawable == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        requestLayout();
    }

    public void setDividerPadding(int i6) {
        this.f11898k0 = i6;
    }

    public void setGravity(int i6) {
        if (this.f11889a0 != i6) {
            if ((8388615 & i6) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & 112) == 0) {
                i6 |= 48;
            }
            this.f11889a0 = i6;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i6) {
        int i7 = i6 & 8388615;
        int i8 = this.f11889a0;
        if ((8388615 & i8) != i7) {
            this.f11889a0 = i7 | ((-8388616) & i8);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z3) {
        this.f11892d0 = z3;
    }

    public void setOrientation(int i6) {
        if (this.f11888Q != i6) {
            this.f11888Q = i6;
            requestLayout();
        }
    }

    public void setShowDividers(int i6) {
        if (i6 != this.f11897j0) {
            requestLayout();
        }
        this.f11897j0 = i6;
    }

    public void setVerticalGravity(int i6) {
        int i7 = i6 & 112;
        int i8 = this.f11889a0;
        if ((i8 & 112) != i7) {
            this.f11889a0 = i7 | (i8 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f2) {
        this.f11891c0 = Math.max(0.0f, f2);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
