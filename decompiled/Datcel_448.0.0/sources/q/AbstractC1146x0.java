package q;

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
import j.AbstractC0847a;
import o4.C1035e;

/* renamed from: q.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1146x0 extends ViewGroup {

    /* renamed from: A, reason: collision with root package name */
    public int f15401A;

    /* renamed from: B, reason: collision with root package name */
    public int f15402B;

    /* renamed from: a, reason: collision with root package name */
    public boolean f15403a;

    /* renamed from: b, reason: collision with root package name */
    public int f15404b;

    /* renamed from: c, reason: collision with root package name */
    public int f15405c;

    /* renamed from: d, reason: collision with root package name */
    public int f15406d;

    /* renamed from: e, reason: collision with root package name */
    public int f15407e;

    /* renamed from: f, reason: collision with root package name */
    public int f15408f;

    /* renamed from: t, reason: collision with root package name */
    public float f15409t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f15410u;

    /* renamed from: v, reason: collision with root package name */
    public int[] f15411v;

    /* renamed from: w, reason: collision with root package name */
    public int[] f15412w;

    /* renamed from: x, reason: collision with root package name */
    public Drawable f15413x;

    /* renamed from: y, reason: collision with root package name */
    public int f15414y;

    /* renamed from: z, reason: collision with root package name */
    public int f15415z;

    public AbstractC1146x0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f15403a = true;
        this.f15404b = -1;
        this.f15405c = 0;
        this.f15407e = 8388659;
        int[] iArr = AbstractC0847a.f13287n;
        C1035e z8 = C1035e.z(context, attributeSet, iArr, 0);
        U.L.l(this, context, iArr, attributeSet, (TypedArray) z8.f14638b, 0);
        TypedArray typedArray = (TypedArray) z8.f14638b;
        int i9 = typedArray.getInt(1, -1);
        if (i9 >= 0) {
            setOrientation(i9);
        }
        int i10 = typedArray.getInt(0, -1);
        if (i10 >= 0) {
            setGravity(i10);
        }
        boolean z9 = typedArray.getBoolean(2, true);
        if (!z9) {
            setBaselineAligned(z9);
        }
        this.f15409t = typedArray.getFloat(4, -1.0f);
        this.f15404b = typedArray.getInt(3, -1);
        this.f15410u = typedArray.getBoolean(7, false);
        setDividerDrawable(z8.u(5));
        this.f15401A = typedArray.getInt(8, 0);
        this.f15402B = typedArray.getDimensionPixelSize(6, 0);
        z8.A();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1144w0;
    }

    public final void d(Canvas canvas, int i9) {
        this.f15413x.setBounds(getPaddingLeft() + this.f15402B, i9, (getWidth() - getPaddingRight()) - this.f15402B, this.f15415z + i9);
        this.f15413x.draw(canvas);
    }

    public final void e(Canvas canvas, int i9) {
        this.f15413x.setBounds(i9, getPaddingTop() + this.f15402B, this.f15414y + i9, (getHeight() - getPaddingBottom()) - this.f15402B);
        this.f15413x.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C1144w0 generateDefaultLayoutParams() {
        int i9 = this.f15406d;
        if (i9 == 0) {
            return new C1144w0(-2, -2);
        }
        if (i9 == 1) {
            return new C1144w0(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C1144w0 generateLayoutParams(AttributeSet attributeSet) {
        return new C1144w0(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i9;
        if (this.f15404b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i10 = this.f15404b;
        if (childCount <= i10) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i10);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f15404b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i11 = this.f15405c;
        if (this.f15406d == 1 && (i9 = this.f15407e & 112) != 48) {
            if (i9 == 16) {
                i11 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f15408f) / 2;
            } else if (i9 == 80) {
                i11 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f15408f;
            }
        }
        return i11 + ((LinearLayout.LayoutParams) ((C1144w0) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f15404b;
    }

    public Drawable getDividerDrawable() {
        return this.f15413x;
    }

    public int getDividerPadding() {
        return this.f15402B;
    }

    public int getDividerWidth() {
        return this.f15414y;
    }

    public int getGravity() {
        return this.f15407e;
    }

    public int getOrientation() {
        return this.f15406d;
    }

    public int getShowDividers() {
        return this.f15401A;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f15409t;
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C1144w0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1144w0 ? new C1144w0((C1144w0) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1144w0((ViewGroup.MarginLayoutParams) layoutParams) : new C1144w0(layoutParams);
    }

    public final boolean i(int i9) {
        if (i9 == 0) {
            return (this.f15401A & 1) != 0;
        }
        if (i9 == getChildCount()) {
            return (this.f15401A & 4) != 0;
        }
        if ((this.f15401A & 2) != 0) {
            for (int i10 = i9 - 1; i10 >= 0; i10--) {
                if (getChildAt(i10).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i9;
        if (this.f15413x == null) {
            return;
        }
        int i10 = 0;
        if (this.f15406d == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i10 < virtualChildCount) {
                View childAt = getChildAt(i10);
                if (childAt != null && childAt.getVisibility() != 8 && i(i10)) {
                    d(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((C1144w0) childAt.getLayoutParams())).topMargin) - this.f15415z);
                }
                i10++;
            }
            if (i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                d(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f15415z : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((C1144w0) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean z8 = j1.f15300a;
        boolean z9 = getLayoutDirection() == 1;
        while (i10 < virtualChildCount2) {
            View childAt3 = getChildAt(i10);
            if (childAt3 != null && childAt3.getVisibility() != 8 && i(i10)) {
                C1144w0 c1144w0 = (C1144w0) childAt3.getLayoutParams();
                e(canvas, z9 ? childAt3.getRight() + ((LinearLayout.LayoutParams) c1144w0).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) c1144w0).leftMargin) - this.f15414y);
            }
            i10++;
        }
        if (i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                C1144w0 c1144w02 = (C1144w0) childAt4.getLayoutParams();
                if (z9) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) c1144w02).leftMargin;
                    i9 = this.f15414y;
                    right = left - i9;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) c1144w02).rightMargin;
                }
            } else if (z9) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i9 = this.f15414y;
                right = left - i9;
            }
            e(canvas, right);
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
    */
    public void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        char c3;
        int i22;
        int i23;
        int i24;
        int i25 = 8;
        char c9 = 2;
        if (this.f15406d == 1) {
            int paddingLeft = getPaddingLeft();
            int i26 = i11 - i9;
            int paddingRight = i26 - getPaddingRight();
            int paddingRight2 = (i26 - paddingLeft) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i27 = this.f15407e;
            int i28 = i27 & 112;
            int i29 = 8388615 & i27;
            int paddingTop = i28 != 16 ? i28 != 80 ? getPaddingTop() : ((getPaddingTop() + i12) - i10) - this.f15408f : getPaddingTop() + (((i12 - i10) - this.f15408f) / 2);
            int i30 = 0;
            while (i30 < virtualChildCount) {
                View childAt = getChildAt(i30);
                if (childAt == null || childAt.getVisibility() == i25) {
                    c3 = c9;
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    C1144w0 c1144w0 = (C1144w0) childAt.getLayoutParams();
                    c3 = c9;
                    int i31 = ((LinearLayout.LayoutParams) c1144w0).gravity;
                    if (i31 < 0) {
                        i31 = i29;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i31, getLayoutDirection()) & 7;
                    if (absoluteGravity == 1) {
                        i22 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) c1144w0).leftMargin;
                        i23 = ((LinearLayout.LayoutParams) c1144w0).rightMargin;
                    } else if (absoluteGravity != 5) {
                        i24 = ((LinearLayout.LayoutParams) c1144w0).leftMargin + paddingLeft;
                        if (i(i30)) {
                            paddingTop += this.f15415z;
                        }
                        int i32 = paddingTop + ((LinearLayout.LayoutParams) c1144w0).topMargin;
                        childAt.layout(i24, i32, measuredWidth + i24, i32 + measuredHeight);
                        paddingTop = measuredHeight + ((LinearLayout.LayoutParams) c1144w0).bottomMargin + i32;
                    } else {
                        i22 = paddingRight - measuredWidth;
                        i23 = ((LinearLayout.LayoutParams) c1144w0).rightMargin;
                    }
                    i24 = i22 - i23;
                    if (i(i30)) {
                    }
                    int i322 = paddingTop + ((LinearLayout.LayoutParams) c1144w0).topMargin;
                    childAt.layout(i24, i322, measuredWidth + i24, i322 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) c1144w0).bottomMargin + i322;
                }
                i30++;
                c9 = c3;
                i25 = 8;
            }
            return;
        }
        boolean z9 = j1.f15300a;
        boolean z10 = getLayoutDirection() == 1;
        int paddingTop2 = getPaddingTop();
        int i33 = i12 - i10;
        int paddingBottom = i33 - getPaddingBottom();
        int paddingBottom2 = (i33 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i34 = this.f15407e;
        int i35 = 8388615 & i34;
        int i36 = i34 & 112;
        boolean z11 = this.f15403a;
        int[] iArr = this.f15411v;
        int[] iArr2 = this.f15412w;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i35, getLayoutDirection());
        int paddingLeft2 = absoluteGravity2 != 1 ? absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i11) - i9) - this.f15408f : getPaddingLeft() + (((i11 - i9) - this.f15408f) / 2);
        if (z10) {
            i14 = virtualChildCount2 - 1;
            i13 = -1;
        } else {
            i13 = 1;
            i14 = 0;
        }
        int i37 = 0;
        while (i37 < virtualChildCount2) {
            int i38 = (i13 * i37) + i14;
            View childAt2 = getChildAt(i38);
            if (childAt2 == null) {
                i15 = i14;
            } else {
                i15 = i14;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    C1144w0 c1144w02 = (C1144w0) childAt2.getLayoutParams();
                    int i39 = paddingLeft2;
                    if (z11) {
                        i16 = paddingTop2;
                        if (((LinearLayout.LayoutParams) c1144w02).height != -1) {
                            i17 = childAt2.getBaseline();
                            i18 = ((LinearLayout.LayoutParams) c1144w02).gravity;
                            if (i18 < 0) {
                                i18 = i36;
                            }
                            i19 = i18 & 112;
                            if (i19 == 16) {
                                if (i19 == 48) {
                                    i20 = i16 + ((LinearLayout.LayoutParams) c1144w02).topMargin;
                                    if (i17 != -1) {
                                        i20 = (iArr[1] - i17) + i20;
                                    }
                                } else if (i19 != 80) {
                                    i20 = i16;
                                } else {
                                    i20 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) c1144w02).bottomMargin;
                                    if (i17 != -1) {
                                        i21 = iArr2[2] - (childAt2.getMeasuredHeight() - i17);
                                    }
                                }
                                int i40 = (i(i38) ? i39 + this.f15414y : i39) + ((LinearLayout.LayoutParams) c1144w02).leftMargin;
                                childAt2.layout(i40, i20, i40 + measuredWidth2, i20 + measuredHeight2);
                                paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) c1144w02).rightMargin + i40;
                                i37++;
                                i14 = i15;
                                paddingTop2 = i16;
                            } else {
                                i20 = ((paddingBottom2 - measuredHeight2) / 2) + i16 + ((LinearLayout.LayoutParams) c1144w02).topMargin;
                                i21 = ((LinearLayout.LayoutParams) c1144w02).bottomMargin;
                            }
                            i20 -= i21;
                            int i402 = (i(i38) ? i39 + this.f15414y : i39) + ((LinearLayout.LayoutParams) c1144w02).leftMargin;
                            childAt2.layout(i402, i20, i402 + measuredWidth2, i20 + measuredHeight2);
                            paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) c1144w02).rightMargin + i402;
                            i37++;
                            i14 = i15;
                            paddingTop2 = i16;
                        }
                    } else {
                        i16 = paddingTop2;
                    }
                    i17 = -1;
                    i18 = ((LinearLayout.LayoutParams) c1144w02).gravity;
                    if (i18 < 0) {
                    }
                    i19 = i18 & 112;
                    if (i19 == 16) {
                    }
                    i20 -= i21;
                    int i4022 = (i(i38) ? i39 + this.f15414y : i39) + ((LinearLayout.LayoutParams) c1144w02).leftMargin;
                    childAt2.layout(i4022, i20, i4022 + measuredWidth2, i20 + measuredHeight2);
                    paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) c1144w02).rightMargin + i4022;
                    i37++;
                    i14 = i15;
                    paddingTop2 = i16;
                }
            }
            i16 = paddingTop2;
            i37++;
            i14 = i15;
            paddingTop2 = i16;
        }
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
    */
    public void onMeasure(int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z8;
        int baseline;
        int i17;
        int i18;
        int[] iArr;
        int i19;
        int i20;
        boolean z9;
        boolean z10;
        C1144w0 c1144w0;
        int i21;
        int[] iArr2;
        int i22;
        View view;
        int i23;
        boolean z11;
        boolean z12;
        int max;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z13;
        int i32;
        int i33;
        int i34;
        View view2;
        boolean z14;
        boolean z15;
        AbstractC1146x0 abstractC1146x0 = this;
        int i35 = -2;
        int i36 = 1073741824;
        int i37 = 8;
        int i38 = 0;
        if (abstractC1146x0.f15406d == 1) {
            abstractC1146x0.f15408f = 0;
            int virtualChildCount = abstractC1146x0.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i9);
            int mode2 = View.MeasureSpec.getMode(i10);
            int i39 = abstractC1146x0.f15404b;
            boolean z16 = abstractC1146x0.f15410u;
            int i40 = 0;
            int i41 = 0;
            int i42 = 0;
            boolean z17 = false;
            int i43 = 0;
            boolean z18 = false;
            boolean z19 = true;
            float f9 = 0.0f;
            int i44 = 0;
            while (i40 < virtualChildCount) {
                int i45 = mode;
                View childAt = abstractC1146x0.getChildAt(i40);
                if (childAt == null) {
                    abstractC1146x0.f15408f = abstractC1146x0.f15408f;
                } else if (childAt.getVisibility() != i37) {
                    if (abstractC1146x0.i(i40)) {
                        abstractC1146x0.f15408f += abstractC1146x0.f15415z;
                    }
                    C1144w0 c1144w02 = (C1144w0) childAt.getLayoutParams();
                    float f10 = ((LinearLayout.LayoutParams) c1144w02).weight;
                    f9 += f10;
                    if (mode2 == i36 && ((LinearLayout.LayoutParams) c1144w02).height == 0 && f10 > 0.0f) {
                        int i46 = abstractC1146x0.f15408f;
                        abstractC1146x0.f15408f = Math.max(i46, ((LinearLayout.LayoutParams) c1144w02).topMargin + i46 + ((LinearLayout.LayoutParams) c1144w02).bottomMargin);
                        view2 = childAt;
                        i31 = mode2;
                        i32 = i39;
                        z13 = z16;
                        i33 = i40;
                        z17 = true;
                        i34 = i45;
                    } else {
                        if (((LinearLayout.LayoutParams) c1144w02).height != 0 || f10 <= 0.0f) {
                            i28 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) c1144w02).height = i35;
                            i28 = 0;
                        }
                        if (f9 == 0.0f) {
                            i29 = i40;
                            i30 = abstractC1146x0.f15408f;
                        } else {
                            i29 = i40;
                            i30 = 0;
                        }
                        i31 = mode2;
                        z13 = z16;
                        i32 = i39;
                        i33 = i29;
                        i34 = i45;
                        abstractC1146x0.measureChildWithMargins(childAt, i9, 0, i10, i30);
                        if (i28 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c1144w02).height = i28;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i47 = abstractC1146x0.f15408f;
                        view2 = childAt;
                        abstractC1146x0.f15408f = Math.max(i47, i47 + measuredHeight + ((LinearLayout.LayoutParams) c1144w02).topMargin + ((LinearLayout.LayoutParams) c1144w02).bottomMargin);
                        if (z13) {
                            i44 = Math.max(measuredHeight, i44);
                        }
                    }
                    if (i32 >= 0 && i32 == i33 + 1) {
                        abstractC1146x0.f15405c = abstractC1146x0.f15408f;
                    }
                    if (i33 < i32 && ((LinearLayout.LayoutParams) c1144w02).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (i34 == 1073741824 || ((LinearLayout.LayoutParams) c1144w02).width != -1) {
                        z14 = false;
                    } else {
                        z14 = true;
                        z18 = true;
                    }
                    int i48 = ((LinearLayout.LayoutParams) c1144w02).leftMargin + ((LinearLayout.LayoutParams) c1144w02).rightMargin;
                    int measuredWidth = view2.getMeasuredWidth() + i48;
                    int max2 = Math.max(i38, measuredWidth);
                    int measuredState = view2.getMeasuredState();
                    boolean z20 = z14;
                    int combineMeasuredStates = View.combineMeasuredStates(i43, measuredState);
                    if (z19) {
                        i43 = combineMeasuredStates;
                        if (((LinearLayout.LayoutParams) c1144w02).width == -1) {
                            z15 = true;
                            if (((LinearLayout.LayoutParams) c1144w02).weight <= 0.0f) {
                                if (!z20) {
                                    i48 = measuredWidth;
                                }
                                i42 = Math.max(i42, i48);
                            } else {
                                if (!z20) {
                                    i48 = measuredWidth;
                                }
                                i41 = Math.max(i41, i48);
                            }
                            z19 = z15;
                            i38 = max2;
                            i40 = i33 + 1;
                            i39 = i32;
                            mode = i34;
                            z16 = z13;
                            mode2 = i31;
                            i35 = -2;
                            i36 = 1073741824;
                            i37 = 8;
                        }
                    } else {
                        i43 = combineMeasuredStates;
                    }
                    z15 = false;
                    if (((LinearLayout.LayoutParams) c1144w02).weight <= 0.0f) {
                    }
                    z19 = z15;
                    i38 = max2;
                    i40 = i33 + 1;
                    i39 = i32;
                    mode = i34;
                    z16 = z13;
                    mode2 = i31;
                    i35 = -2;
                    i36 = 1073741824;
                    i37 = 8;
                }
                i31 = mode2;
                i32 = i39;
                z13 = z16;
                i33 = i40;
                i34 = i45;
                i40 = i33 + 1;
                i39 = i32;
                mode = i34;
                z16 = z13;
                mode2 = i31;
                i35 = -2;
                i36 = 1073741824;
                i37 = 8;
            }
            int i49 = mode;
            int i50 = mode2;
            boolean z21 = z16;
            int i51 = i43;
            int i52 = i10;
            if (abstractC1146x0.f15408f > 0 && abstractC1146x0.i(virtualChildCount)) {
                abstractC1146x0.f15408f += abstractC1146x0.f15415z;
            }
            if (z21 && (i50 == Integer.MIN_VALUE || i50 == 0)) {
                abstractC1146x0.f15408f = 0;
                for (int i53 = 0; i53 < virtualChildCount; i53++) {
                    View childAt2 = abstractC1146x0.getChildAt(i53);
                    if (childAt2 == null) {
                        abstractC1146x0.f15408f = abstractC1146x0.f15408f;
                    } else if (childAt2.getVisibility() != 8) {
                        C1144w0 c1144w03 = (C1144w0) childAt2.getLayoutParams();
                        int i54 = abstractC1146x0.f15408f;
                        abstractC1146x0.f15408f = Math.max(i54, i54 + i44 + ((LinearLayout.LayoutParams) c1144w03).topMargin + ((LinearLayout.LayoutParams) c1144w03).bottomMargin);
                    }
                }
            }
            int paddingBottom = abstractC1146x0.getPaddingBottom() + abstractC1146x0.getPaddingTop() + abstractC1146x0.f15408f;
            abstractC1146x0.f15408f = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, abstractC1146x0.getSuggestedMinimumHeight()), i52, 0);
            int i55 = (resolveSizeAndState & 16777215) - abstractC1146x0.f15408f;
            if (z17 || (i55 != 0 && f9 > 0.0f)) {
                float f11 = abstractC1146x0.f15409t;
                if (f11 > 0.0f) {
                    f9 = f11;
                }
                abstractC1146x0.f15408f = 0;
                int i56 = i51;
                int i57 = 0;
                while (i57 < virtualChildCount) {
                    View childAt3 = abstractC1146x0.getChildAt(i57);
                    if (childAt3.getVisibility() == 8) {
                        i25 = i57;
                    } else {
                        C1144w0 c1144w04 = (C1144w0) childAt3.getLayoutParams();
                        float f12 = ((LinearLayout.LayoutParams) c1144w04).weight;
                        if (f12 > 0.0f) {
                            int i58 = (int) ((i55 * f12) / f9);
                            f9 -= f12;
                            i55 -= i58;
                            i25 = i57;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, abstractC1146x0.getPaddingRight() + abstractC1146x0.getPaddingLeft() + ((LinearLayout.LayoutParams) c1144w04).leftMargin + ((LinearLayout.LayoutParams) c1144w04).rightMargin, ((LinearLayout.LayoutParams) c1144w04).width);
                            if (((LinearLayout.LayoutParams) c1144w04).height == 0) {
                                i27 = 1073741824;
                                if (i50 == 1073741824) {
                                    if (i58 <= 0) {
                                        i58 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i58, 1073741824));
                                    i56 = View.combineMeasuredStates(i56, childAt3.getMeasuredState() & (-256));
                                }
                            } else {
                                i27 = 1073741824;
                            }
                            int measuredHeight2 = childAt3.getMeasuredHeight() + i58;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i27));
                            i56 = View.combineMeasuredStates(i56, childAt3.getMeasuredState() & (-256));
                        } else {
                            i25 = i57;
                        }
                        int i59 = ((LinearLayout.LayoutParams) c1144w04).leftMargin + ((LinearLayout.LayoutParams) c1144w04).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i59;
                        i38 = Math.max(i38, measuredWidth2);
                        if (i49 != 1073741824) {
                            i26 = -1;
                            if (((LinearLayout.LayoutParams) c1144w04).width == -1) {
                                measuredWidth2 = i59;
                            }
                        } else {
                            i26 = -1;
                        }
                        i41 = Math.max(i41, measuredWidth2);
                        boolean z22 = z19 && ((LinearLayout.LayoutParams) c1144w04).width == i26;
                        int i60 = abstractC1146x0.f15408f;
                        abstractC1146x0.f15408f = Math.max(i60, childAt3.getMeasuredHeight() + i60 + ((LinearLayout.LayoutParams) c1144w04).topMargin + ((LinearLayout.LayoutParams) c1144w04).bottomMargin);
                        z19 = z22;
                    }
                    i57 = i25 + 1;
                }
                abstractC1146x0.f15408f = abstractC1146x0.getPaddingBottom() + abstractC1146x0.getPaddingTop() + abstractC1146x0.f15408f;
                i51 = i56;
            } else {
                i41 = Math.max(i41, i42);
                if (z21 && i50 != 1073741824) {
                    for (int i61 = 0; i61 < virtualChildCount; i61++) {
                        View childAt4 = abstractC1146x0.getChildAt(i61);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C1144w0) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i44, 1073741824));
                        }
                    }
                }
            }
            if (z19 || i49 == 1073741824) {
                i41 = i38;
            }
            abstractC1146x0.setMeasuredDimension(View.resolveSizeAndState(Math.max(abstractC1146x0.getPaddingRight() + abstractC1146x0.getPaddingLeft() + i41, abstractC1146x0.getSuggestedMinimumWidth()), i9, i51), resolveSizeAndState);
            if (z18) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(abstractC1146x0.getMeasuredWidth(), 1073741824);
                int i62 = 0;
                while (i62 < virtualChildCount) {
                    View childAt5 = abstractC1146x0.getChildAt(i62);
                    if (childAt5.getVisibility() != 8) {
                        C1144w0 c1144w05 = (C1144w0) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) c1144w05).width == -1) {
                            int i63 = ((LinearLayout.LayoutParams) c1144w05).height;
                            ((LinearLayout.LayoutParams) c1144w05).height = childAt5.getMeasuredHeight();
                            abstractC1146x0.measureChildWithMargins(childAt5, makeMeasureSpec, 0, i52, 0);
                            ((LinearLayout.LayoutParams) c1144w05).height = i63;
                        }
                    }
                    i62++;
                    i52 = i10;
                }
                return;
            }
            return;
        }
        int i64 = i9;
        abstractC1146x0.f15408f = 0;
        int virtualChildCount2 = abstractC1146x0.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i64);
        int mode4 = View.MeasureSpec.getMode(i10);
        if (abstractC1146x0.f15411v == null || abstractC1146x0.f15412w == null) {
            abstractC1146x0.f15411v = new int[4];
            abstractC1146x0.f15412w = new int[4];
        }
        int[] iArr3 = abstractC1146x0.f15411v;
        int[] iArr4 = abstractC1146x0.f15412w;
        iArr3[3] = -1;
        char c3 = 2;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z23 = abstractC1146x0.f15403a;
        boolean z24 = abstractC1146x0.f15410u;
        boolean z25 = mode3 == 1073741824;
        float f13 = 0.0f;
        boolean z26 = true;
        int i65 = 0;
        int i66 = 0;
        int i67 = 0;
        int i68 = 0;
        int i69 = 0;
        int i70 = 0;
        boolean z27 = false;
        boolean z28 = false;
        while (i65 < virtualChildCount2) {
            char c9 = c3;
            View childAt6 = abstractC1146x0.getChildAt(i65);
            if (childAt6 == null) {
                abstractC1146x0.f15408f = abstractC1146x0.f15408f;
                i20 = i65;
                i24 = i67;
                iArr2 = iArr3;
                iArr = iArr4;
                z9 = z23;
                z10 = z24;
            } else {
                int i71 = i66;
                if (childAt6.getVisibility() == 8) {
                    i64 = i9;
                    i20 = i65;
                    i24 = i67;
                    iArr = iArr4;
                    z9 = z23;
                    z10 = z24;
                    i66 = i71;
                    iArr2 = iArr3;
                } else {
                    if (abstractC1146x0.i(i65)) {
                        abstractC1146x0.f15408f += abstractC1146x0.f15414y;
                    }
                    C1144w0 c1144w06 = (C1144w0) childAt6.getLayoutParams();
                    float f14 = ((LinearLayout.LayoutParams) c1144w06).weight;
                    f13 += f14;
                    int i72 = i65;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) c1144w06).width == 0 && f14 > 0.0f) {
                        if (z25) {
                            abstractC1146x0.f15408f = ((LinearLayout.LayoutParams) c1144w06).leftMargin + ((LinearLayout.LayoutParams) c1144w06).rightMargin + abstractC1146x0.f15408f;
                        } else {
                            int i73 = abstractC1146x0.f15408f;
                            abstractC1146x0.f15408f = Math.max(i73, ((LinearLayout.LayoutParams) c1144w06).leftMargin + i73 + ((LinearLayout.LayoutParams) c1144w06).rightMargin);
                        }
                        if (z23) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            view = childAt6;
                            z9 = z23;
                            z10 = z24;
                            i21 = i71;
                            i20 = i72;
                            c1144w0 = c1144w06;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i64 = i9;
                            i22 = i67;
                            i19 = i68;
                        } else {
                            view = childAt6;
                            z9 = z23;
                            z10 = z24;
                            z28 = true;
                            i21 = i71;
                            i20 = i72;
                            i23 = 1073741824;
                            c1144w0 = c1144w06;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i64 = i9;
                            i22 = i67;
                            i19 = i68;
                            if (mode4 == i23 && ((LinearLayout.LayoutParams) c1144w0).height == -1) {
                                z11 = true;
                                z27 = true;
                            } else {
                                z11 = false;
                            }
                            int i74 = ((LinearLayout.LayoutParams) c1144w0).topMargin + ((LinearLayout.LayoutParams) c1144w0).bottomMargin;
                            int measuredHeight3 = view.getMeasuredHeight() + i74;
                            i70 = View.combineMeasuredStates(i70, view.getMeasuredState());
                            if (z9) {
                                z12 = z11;
                            } else {
                                int baseline2 = view.getBaseline();
                                z12 = z11;
                                if (baseline2 != -1) {
                                    int i75 = ((LinearLayout.LayoutParams) c1144w0).gravity;
                                    if (i75 < 0) {
                                        i75 = abstractC1146x0.f15407e;
                                    }
                                    int i76 = (((i75 & 112) >> 4) & (-2)) >> 1;
                                    iArr2[i76] = Math.max(iArr2[i76], baseline2);
                                    iArr[i76] = Math.max(iArr[i76], measuredHeight3 - baseline2);
                                }
                            }
                            int max3 = Math.max(i21, measuredHeight3);
                            boolean z29 = !z26 && ((LinearLayout.LayoutParams) c1144w0).height == -1;
                            if (((LinearLayout.LayoutParams) c1144w0).weight <= 0.0f) {
                                if (!z12) {
                                    i74 = measuredHeight3;
                                }
                                i68 = Math.max(i19, i74);
                                max = i22;
                            } else {
                                if (!z12) {
                                    i74 = measuredHeight3;
                                }
                                max = Math.max(i22, i74);
                                i68 = i19;
                            }
                            int i77 = max;
                            i66 = max3;
                            i24 = i77;
                            z26 = z29;
                        }
                    } else {
                        if (((LinearLayout.LayoutParams) c1144w06).width != 0 || f14 <= 0.0f) {
                            i18 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) c1144w06).width = -2;
                            i18 = 0;
                        }
                        iArr = iArr4;
                        i19 = i68;
                        i20 = i72;
                        z9 = z23;
                        z10 = z24;
                        int i78 = i18;
                        c1144w0 = c1144w06;
                        i21 = i71;
                        i64 = i9;
                        iArr2 = iArr3;
                        i22 = i67;
                        abstractC1146x0.measureChildWithMargins(childAt6, i64, f13 == 0.0f ? abstractC1146x0.f15408f : 0, i10, 0);
                        if (i78 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c1144w0).width = i78;
                        }
                        int measuredWidth3 = childAt6.getMeasuredWidth();
                        if (z25) {
                            view = childAt6;
                            abstractC1146x0.f15408f = ((LinearLayout.LayoutParams) c1144w0).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) c1144w0).rightMargin + abstractC1146x0.f15408f;
                        } else {
                            view = childAt6;
                            int i79 = abstractC1146x0.f15408f;
                            abstractC1146x0.f15408f = Math.max(i79, i79 + measuredWidth3 + ((LinearLayout.LayoutParams) c1144w0).leftMargin + ((LinearLayout.LayoutParams) c1144w0).rightMargin);
                        }
                        if (z10) {
                            i69 = Math.max(measuredWidth3, i69);
                        }
                    }
                    i23 = 1073741824;
                    if (mode4 == i23) {
                    }
                    z11 = false;
                    int i742 = ((LinearLayout.LayoutParams) c1144w0).topMargin + ((LinearLayout.LayoutParams) c1144w0).bottomMargin;
                    int measuredHeight32 = view.getMeasuredHeight() + i742;
                    i70 = View.combineMeasuredStates(i70, view.getMeasuredState());
                    if (z9) {
                    }
                    int max32 = Math.max(i21, measuredHeight32);
                    if (z26) {
                    }
                    if (((LinearLayout.LayoutParams) c1144w0).weight <= 0.0f) {
                    }
                    int i772 = max;
                    i66 = max32;
                    i24 = i772;
                    z26 = z29;
                }
            }
            i67 = i24;
            i65 = i20 + 1;
            c3 = c9;
            iArr3 = iArr2;
            iArr4 = iArr;
            z23 = z9;
            z24 = z10;
        }
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        char c10 = c3;
        boolean z30 = z23;
        boolean z31 = z24;
        int i80 = i66;
        int i81 = i67;
        int i82 = i68;
        if (abstractC1146x0.f15408f > 0 && abstractC1146x0.i(virtualChildCount2)) {
            abstractC1146x0.f15408f += abstractC1146x0.f15414y;
        }
        int i83 = iArr5[1];
        int max4 = (i83 == -1 && iArr5[0] == -1 && iArr5[c10] == -1 && iArr5[3] == -1) ? i80 : Math.max(i80, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c10]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i83, iArr5[c10]))));
        if (z31 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            abstractC1146x0.f15408f = 0;
            for (int i84 = 0; i84 < virtualChildCount2; i84++) {
                View childAt7 = abstractC1146x0.getChildAt(i84);
                if (childAt7 == null) {
                    abstractC1146x0.f15408f = abstractC1146x0.f15408f;
                } else if (childAt7.getVisibility() != 8) {
                    C1144w0 c1144w07 = (C1144w0) childAt7.getLayoutParams();
                    if (z25) {
                        abstractC1146x0.f15408f = ((LinearLayout.LayoutParams) c1144w07).leftMargin + i69 + ((LinearLayout.LayoutParams) c1144w07).rightMargin + abstractC1146x0.f15408f;
                    } else {
                        int i85 = abstractC1146x0.f15408f;
                        abstractC1146x0.f15408f = Math.max(i85, i85 + i69 + ((LinearLayout.LayoutParams) c1144w07).leftMargin + ((LinearLayout.LayoutParams) c1144w07).rightMargin);
                    }
                }
            }
        }
        int paddingRight = abstractC1146x0.getPaddingRight() + abstractC1146x0.getPaddingLeft() + abstractC1146x0.f15408f;
        abstractC1146x0.f15408f = paddingRight;
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, abstractC1146x0.getSuggestedMinimumWidth()), i64, 0);
        int i86 = (resolveSizeAndState2 & 16777215) - abstractC1146x0.f15408f;
        if (z28 || (i86 != 0 && f13 > 0.0f)) {
            float f15 = abstractC1146x0.f15409t;
            if (f15 > 0.0f) {
                f13 = f15;
            }
            iArr5[3] = -1;
            iArr5[c10] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[c10] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            abstractC1146x0.f15408f = 0;
            max4 = -1;
            int i87 = 0;
            while (i87 < virtualChildCount2) {
                View childAt8 = abstractC1146x0.getChildAt(i87);
                if (childAt8 == null || childAt8.getVisibility() == 8) {
                    i15 = resolveSizeAndState2;
                } else {
                    C1144w0 c1144w08 = (C1144w0) childAt8.getLayoutParams();
                    float f16 = ((LinearLayout.LayoutParams) c1144w08).weight;
                    if (f16 > 0.0f) {
                        int i88 = (int) ((i86 * f16) / f13);
                        f13 -= f16;
                        i86 -= i88;
                        i15 = resolveSizeAndState2;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, abstractC1146x0.getPaddingBottom() + abstractC1146x0.getPaddingTop() + ((LinearLayout.LayoutParams) c1144w08).topMargin + ((LinearLayout.LayoutParams) c1144w08).bottomMargin, ((LinearLayout.LayoutParams) c1144w08).height);
                        if (((LinearLayout.LayoutParams) c1144w08).width == 0) {
                            i17 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i88 <= 0) {
                                    i88 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i88, 1073741824), childMeasureSpec2);
                                i70 = View.combineMeasuredStates(i70, childAt8.getMeasuredState() & (-16777216));
                            }
                        } else {
                            i17 = 1073741824;
                        }
                        int measuredWidth4 = childAt8.getMeasuredWidth() + i88;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i17), childMeasureSpec2);
                        i70 = View.combineMeasuredStates(i70, childAt8.getMeasuredState() & (-16777216));
                    } else {
                        i15 = resolveSizeAndState2;
                    }
                    if (z25) {
                        abstractC1146x0.f15408f = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1144w08).leftMargin + ((LinearLayout.LayoutParams) c1144w08).rightMargin + abstractC1146x0.f15408f;
                    } else {
                        int i89 = abstractC1146x0.f15408f;
                        abstractC1146x0.f15408f = Math.max(i89, childAt8.getMeasuredWidth() + i89 + ((LinearLayout.LayoutParams) c1144w08).leftMargin + ((LinearLayout.LayoutParams) c1144w08).rightMargin);
                    }
                    boolean z32 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) c1144w08).height == -1;
                    int i90 = ((LinearLayout.LayoutParams) c1144w08).topMargin + ((LinearLayout.LayoutParams) c1144w08).bottomMargin;
                    int measuredHeight4 = childAt8.getMeasuredHeight() + i90;
                    max4 = Math.max(max4, measuredHeight4);
                    if (!z32) {
                        i90 = measuredHeight4;
                    }
                    int max5 = Math.max(i81, i90);
                    if (z26) {
                        i16 = -1;
                        if (((LinearLayout.LayoutParams) c1144w08).height == -1) {
                            z8 = true;
                            if (!z30 && (baseline = childAt8.getBaseline()) != i16) {
                                int i91 = ((LinearLayout.LayoutParams) c1144w08).gravity;
                                if (i91 < 0) {
                                    i91 = abstractC1146x0.f15407e;
                                }
                                int i92 = (((i91 & 112) >> 4) & (-2)) >> 1;
                                iArr5[i92] = Math.max(iArr5[i92], baseline);
                                iArr6[i92] = Math.max(iArr6[i92], measuredHeight4 - baseline);
                            }
                            z26 = z8;
                            i81 = max5;
                        }
                    } else {
                        i16 = -1;
                    }
                    z8 = false;
                    if (!z30) {
                    }
                    z26 = z8;
                    i81 = max5;
                }
                i87++;
                resolveSizeAndState2 = i15;
            }
            i11 = resolveSizeAndState2;
            i12 = -16777216;
            abstractC1146x0.f15408f = abstractC1146x0.getPaddingRight() + abstractC1146x0.getPaddingLeft() + abstractC1146x0.f15408f;
            int i93 = iArr5[1];
            if (i93 == -1 && iArr5[0] == -1 && iArr5[c10] == -1 && iArr5[3] == -1) {
                i13 = 0;
            } else {
                i13 = 0;
                max4 = Math.max(max4, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c10]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i93, iArr5[c10]))));
            }
            i14 = i81;
        } else {
            i14 = Math.max(i81, i82);
            if (z31 && mode3 != 1073741824) {
                for (int i94 = 0; i94 < virtualChildCount2; i94++) {
                    View childAt9 = abstractC1146x0.getChildAt(i94);
                    if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C1144w0) childAt9.getLayoutParams())).weight > 0.0f) {
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(i69, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i11 = resolveSizeAndState2;
            i12 = -16777216;
            i13 = 0;
        }
        if (!z26 && mode4 != 1073741824) {
            max4 = i14;
        }
        abstractC1146x0.setMeasuredDimension(i11 | (i70 & i12), View.resolveSizeAndState(Math.max(abstractC1146x0.getPaddingBottom() + abstractC1146x0.getPaddingTop() + max4, abstractC1146x0.getSuggestedMinimumHeight()), i10, i70 << 16));
        if (z27) {
            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(abstractC1146x0.getMeasuredHeight(), 1073741824);
            int i95 = i13;
            while (i95 < virtualChildCount2) {
                View childAt10 = abstractC1146x0.getChildAt(i95);
                if (childAt10.getVisibility() != 8) {
                    C1144w0 c1144w09 = (C1144w0) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) c1144w09).height == -1) {
                        int i96 = ((LinearLayout.LayoutParams) c1144w09).width;
                        ((LinearLayout.LayoutParams) c1144w09).width = childAt10.getMeasuredWidth();
                        abstractC1146x0.measureChildWithMargins(childAt10, i64, 0, makeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) c1144w09).width = i96;
                    }
                }
                i95++;
                abstractC1146x0 = this;
                i64 = i9;
            }
        }
    }

    public void setBaselineAligned(boolean z8) {
        this.f15403a = z8;
    }

    public void setBaselineAlignedChildIndex(int i9) {
        if (i9 >= 0 && i9 < getChildCount()) {
            this.f15404b = i9;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f15413x) {
            return;
        }
        this.f15413x = drawable;
        if (drawable != null) {
            this.f15414y = drawable.getIntrinsicWidth();
            this.f15415z = drawable.getIntrinsicHeight();
        } else {
            this.f15414y = 0;
            this.f15415z = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i9) {
        this.f15402B = i9;
    }

    public void setGravity(int i9) {
        if (this.f15407e != i9) {
            if ((8388615 & i9) == 0) {
                i9 |= 8388611;
            }
            if ((i9 & 112) == 0) {
                i9 |= 48;
            }
            this.f15407e = i9;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i9) {
        int i10 = i9 & 8388615;
        int i11 = this.f15407e;
        if ((8388615 & i11) != i10) {
            this.f15407e = i10 | ((-8388616) & i11);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z8) {
        this.f15410u = z8;
    }

    public void setOrientation(int i9) {
        if (this.f15406d != i9) {
            this.f15406d = i9;
            requestLayout();
        }
    }

    public void setShowDividers(int i9) {
        if (i9 != this.f15401A) {
            requestLayout();
        }
        this.f15401A = i9;
    }

    public void setVerticalGravity(int i9) {
        int i10 = i9 & 112;
        int i11 = this.f15407e;
        if ((i11 & 112) != i10) {
            this.f15407e = i10 | (i11 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f9) {
        this.f15409t = Math.max(0.0f, f9);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
