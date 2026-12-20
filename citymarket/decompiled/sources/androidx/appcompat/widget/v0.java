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
import com.google.android.material.badge.BadgeDrawable;
import com.google.common.primitives.Ints;

/* loaded from: classes.dex */
public abstract class v0 extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
    public static final int HORIZONTAL = 0;
    private static final int INDEX_BOTTOM = 2;
    private static final int INDEX_CENTER_VERTICAL = 0;
    private static final int INDEX_FILL = 3;
    private static final int INDEX_TOP = 1;
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public static final int VERTICAL = 1;
    private static final int VERTICAL_GRAVITY_COUNT = 4;
    private boolean mBaselineAligned;
    private int mBaselineAlignedChildIndex;
    private int mBaselineChildTop;
    private Drawable mDivider;
    private int mDividerHeight;
    private int mDividerPadding;
    private int mDividerWidth;
    private int mGravity;
    private int[] mMaxAscent;
    private int[] mMaxDescent;
    private int mOrientation;
    private int mShowDividers;
    private int mTotalLength;
    private boolean mUseLargestChild;
    private float mWeightSum;

    public static class a extends LinearLayout.LayoutParams {
        public a(int i10, int i11) {
            super(i10, i11);
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public v0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void k(int i10, int i11) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Ints.MAX_POWER_OF_TWO);
        for (int i12 = 0; i12 < i10; i12++) {
            View virtualChildAt = getVirtualChildAt(i12);
            if (virtualChildAt.getVisibility() != 8) {
                a aVar = (a) virtualChildAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i13 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = virtualChildAt.getMeasuredWidth();
                    measureChildWithMargins(virtualChildAt, i11, 0, makeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i13;
                }
            }
        }
    }

    private void m(int i10, int i11) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Ints.MAX_POWER_OF_TWO);
        for (int i12 = 0; i12 < i10; i12++) {
            View virtualChildAt = getVirtualChildAt(i12);
            if (virtualChildAt.getVisibility() != 8) {
                a aVar = (a) virtualChildAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i13 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = virtualChildAt.getMeasuredHeight();
                    measureChildWithMargins(virtualChildAt, makeMeasureSpec, 0, i11, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i13;
                }
            }
        }
    }

    private void n(View view, int i10, int i11, int i12, int i13) {
        view.layout(i10, i11, i12 + i10, i13 + i11);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void drawDividersHorizontal(Canvas canvas) {
        int right;
        int left;
        int i10;
        int virtualChildCount = getVirtualChildCount();
        boolean b10 = u1.b(this);
        for (int i11 = 0; i11 < virtualChildCount; i11++) {
            View virtualChildAt = getVirtualChildAt(i11);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i11)) {
                a aVar = (a) virtualChildAt.getLayoutParams();
                drawVerticalDivider(canvas, b10 ? virtualChildAt.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (virtualChildAt.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.mDividerWidth);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            if (virtualChildAt2 != null) {
                a aVar2 = (a) virtualChildAt2.getLayoutParams();
                if (b10) {
                    left = virtualChildAt2.getLeft();
                    i10 = ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    right = (left - i10) - this.mDividerWidth;
                } else {
                    right = virtualChildAt2.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (b10) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                i10 = getPaddingRight();
                right = (left - i10) - this.mDividerWidth;
            }
            drawVerticalDivider(canvas, right);
        }
    }

    void drawDividersVertical(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i10 = 0; i10 < virtualChildCount; i10++) {
            View virtualChildAt = getVirtualChildAt(i10);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i10)) {
                drawHorizontalDivider(canvas, (virtualChildAt.getTop() - ((LinearLayout.LayoutParams) ((a) virtualChildAt.getLayoutParams())).topMargin) - this.mDividerHeight);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            drawHorizontalDivider(canvas, virtualChildAt2 == null ? (getHeight() - getPaddingBottom()) - this.mDividerHeight : virtualChildAt2.getBottom() + ((LinearLayout.LayoutParams) ((a) virtualChildAt2.getLayoutParams())).bottomMargin);
        }
    }

    void drawHorizontalDivider(Canvas canvas, int i10) {
        this.mDivider.setBounds(getPaddingLeft() + this.mDividerPadding, i10, (getWidth() - getPaddingRight()) - this.mDividerPadding, this.mDividerHeight + i10);
        this.mDivider.draw(canvas);
    }

    void drawVerticalDivider(Canvas canvas, int i10) {
        this.mDivider.setBounds(i10, getPaddingTop() + this.mDividerPadding, this.mDividerWidth + i10, (getHeight() - getPaddingBottom()) - this.mDividerPadding);
        this.mDivider.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.mBaselineAlignedChildIndex < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.mBaselineAlignedChildIndex;
        if (childCount <= i11) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i11);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.mBaselineAlignedChildIndex == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i12 = this.mBaselineChildTop;
        if (this.mOrientation == 1 && (i10 = this.mGravity & 112) != 48) {
            if (i10 == 16) {
                i12 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.mTotalLength) / 2;
            } else if (i10 == 80) {
                i12 = ((getBottom() - getTop()) - getPaddingBottom()) - this.mTotalLength;
            }
        }
        return i12 + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.mBaselineAlignedChildIndex;
    }

    int getChildrenSkipCount(View view, int i10) {
        return 0;
    }

    public Drawable getDividerDrawable() {
        return this.mDivider;
    }

    public int getDividerPadding() {
        return this.mDividerPadding;
    }

    public int getDividerWidth() {
        return this.mDividerWidth;
    }

    public int getGravity() {
        return this.mGravity;
    }

    int getLocationOffset(View view) {
        return 0;
    }

    int getNextLocationOffset(View view) {
        return 0;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getShowDividers() {
        return this.mShowDividers;
    }

    View getVirtualChildAt(int i10) {
        return getChildAt(i10);
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.mWeightSum;
    }

    protected boolean hasDividerBeforeChildAt(int i10) {
        if (i10 == 0) {
            return (this.mShowDividers & 1) != 0;
        }
        if (i10 == getChildCount()) {
            return (this.mShowDividers & 4) != 0;
        }
        if ((this.mShowDividers & 2) == 0) {
            return false;
        }
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            if (getChildAt(i11).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    public boolean isBaselineAligned() {
        return this.mBaselineAligned;
    }

    public boolean isMeasureWithLargestChildEnabled() {
        return this.mUseLargestChild;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void layoutHorizontal(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean b10 = u1.b(this);
        int paddingTop = getPaddingTop();
        int i23 = i13 - i11;
        int paddingBottom = i23 - getPaddingBottom();
        int paddingBottom2 = (i23 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i24 = this.mGravity;
        int i25 = i24 & 112;
        boolean z10 = this.mBaselineAligned;
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        int b11 = androidx.core.view.o.b(8388615 & i24, androidx.core.view.k0.E(this));
        int paddingLeft = b11 != 1 ? b11 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i12) - i10) - this.mTotalLength : getPaddingLeft() + (((i12 - i10) - this.mTotalLength) / 2);
        if (b10) {
            i14 = virtualChildCount - 1;
            i15 = -1;
        } else {
            i14 = 0;
            i15 = 1;
        }
        int i26 = 0;
        while (i26 < virtualChildCount) {
            int i27 = i14 + (i15 * i26);
            View virtualChildAt = getVirtualChildAt(i27);
            if (virtualChildAt == null) {
                paddingLeft += measureNullChild(i27);
            } else if (virtualChildAt.getVisibility() != 8) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                a aVar = (a) virtualChildAt.getLayoutParams();
                int i28 = i26;
                if (z10) {
                    i16 = virtualChildCount;
                    if (((LinearLayout.LayoutParams) aVar).height != -1) {
                        i17 = virtualChildAt.getBaseline();
                        i18 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i18 < 0) {
                            i18 = i25;
                        }
                        i19 = i18 & 112;
                        i20 = i25;
                        if (i19 != 16) {
                            i21 = ((((paddingBottom2 - measuredHeight) / 2) + paddingTop) + ((LinearLayout.LayoutParams) aVar).topMargin) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        } else if (i19 == 48) {
                            i21 = ((LinearLayout.LayoutParams) aVar).topMargin + paddingTop;
                            if (i17 != -1) {
                                i21 += iArr[1] - i17;
                            }
                        } else if (i19 != 80) {
                            i21 = paddingTop;
                        } else {
                            i21 = (paddingBottom - measuredHeight) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            if (i17 != -1) {
                                i21 -= iArr2[2] - (virtualChildAt.getMeasuredHeight() - i17);
                            }
                        }
                        if (hasDividerBeforeChildAt(i27)) {
                            paddingLeft += this.mDividerWidth;
                        }
                        int i29 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        i22 = paddingTop;
                        n(virtualChildAt, i29 + getLocationOffset(virtualChildAt), i21, measuredWidth, measuredHeight);
                        int nextLocationOffset = i29 + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + getNextLocationOffset(virtualChildAt);
                        i26 = i28 + getChildrenSkipCount(virtualChildAt, i27);
                        paddingLeft = nextLocationOffset;
                        i26++;
                        virtualChildCount = i16;
                        i25 = i20;
                        paddingTop = i22;
                    }
                } else {
                    i16 = virtualChildCount;
                }
                i17 = -1;
                i18 = ((LinearLayout.LayoutParams) aVar).gravity;
                if (i18 < 0) {
                }
                i19 = i18 & 112;
                i20 = i25;
                if (i19 != 16) {
                }
                if (hasDividerBeforeChildAt(i27)) {
                }
                int i292 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                i22 = paddingTop;
                n(virtualChildAt, i292 + getLocationOffset(virtualChildAt), i21, measuredWidth, measuredHeight);
                int nextLocationOffset2 = i292 + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + getNextLocationOffset(virtualChildAt);
                i26 = i28 + getChildrenSkipCount(virtualChildAt, i27);
                paddingLeft = nextLocationOffset2;
                i26++;
                virtualChildCount = i16;
                i25 = i20;
                paddingTop = i22;
            }
            i22 = paddingTop;
            i16 = virtualChildCount;
            i20 = i25;
            i26++;
            virtualChildCount = i16;
            i25 = i20;
            paddingTop = i22;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void layoutVertical(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int paddingLeft = getPaddingLeft();
        int i16 = i12 - i10;
        int paddingRight = i16 - getPaddingRight();
        int paddingRight2 = (i16 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i17 = this.mGravity;
        int i18 = i17 & 112;
        int i19 = i17 & 8388615;
        int paddingTop = i18 != 16 ? i18 != 80 ? getPaddingTop() : ((getPaddingTop() + i13) - i11) - this.mTotalLength : getPaddingTop() + (((i13 - i11) - this.mTotalLength) / 2);
        int i20 = 0;
        while (i20 < virtualChildCount) {
            View virtualChildAt = getVirtualChildAt(i20);
            if (virtualChildAt == null) {
                paddingTop += measureNullChild(i20);
            } else if (virtualChildAt.getVisibility() != 8) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                a aVar = (a) virtualChildAt.getLayoutParams();
                int i21 = ((LinearLayout.LayoutParams) aVar).gravity;
                if (i21 < 0) {
                    i21 = i19;
                }
                int b10 = androidx.core.view.o.b(i21, androidx.core.view.k0.E(this)) & 7;
                if (b10 == 1) {
                    i14 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                } else if (b10 != 5) {
                    i15 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                    int i22 = i15;
                    if (hasDividerBeforeChildAt(i20)) {
                        paddingTop += this.mDividerHeight;
                    }
                    int i23 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    n(virtualChildAt, i22, i23 + getLocationOffset(virtualChildAt), measuredWidth, measuredHeight);
                    int nextLocationOffset = i23 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + getNextLocationOffset(virtualChildAt);
                    i20 += getChildrenSkipCount(virtualChildAt, i20);
                    paddingTop = nextLocationOffset;
                } else {
                    i14 = paddingRight - measuredWidth;
                }
                i15 = i14 - ((LinearLayout.LayoutParams) aVar).rightMargin;
                int i222 = i15;
                if (hasDividerBeforeChildAt(i20)) {
                }
                int i232 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                n(virtualChildAt, i222, i232 + getLocationOffset(virtualChildAt), measuredWidth, measuredHeight);
                int nextLocationOffset2 = i232 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + getNextLocationOffset(virtualChildAt);
                i20 += getChildrenSkipCount(virtualChildAt, i20);
                paddingTop = nextLocationOffset2;
            }
            i20++;
        }
    }

    void measureChildBeforeLayout(View view, int i10, int i11, int i12, int i13, int i14) {
        measureChildWithMargins(view, i11, i12, i13, i14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:179:0x03aa, code lost:
    
        if (r8 > 0) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03ad, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03ae, code lost:
    
        r14.measure(android.view.View.MeasureSpec.makeMeasureSpec(r8, r3), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03c1, code lost:
    
        r9 = android.view.View.combineMeasuredStates(r9, r14.getMeasuredState() & (-16777216));
        r0 = r0;
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x03be, code lost:
    
        if (r8 < 0) goto L169;
     */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void measureHorizontal(int i10, int i11) {
        int[] iArr;
        int i12;
        int max;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        float f10;
        int i19;
        boolean z10;
        int baseline;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z11;
        boolean z12;
        View view;
        int max2;
        int i25;
        boolean z13;
        int measuredHeight;
        int childrenSkipCount;
        int baseline2;
        int i26;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (this.mMaxAscent == null || this.mMaxDescent == null) {
            this.mMaxAscent = new int[4];
            this.mMaxDescent = new int[4];
        }
        int[] iArr2 = this.mMaxAscent;
        int[] iArr3 = this.mMaxDescent;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        boolean z14 = this.mBaselineAligned;
        boolean z15 = this.mUseLargestChild;
        int i27 = Ints.MAX_POWER_OF_TWO;
        boolean z16 = mode == 1073741824;
        float f11 = 0.0f;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        boolean z17 = false;
        int i33 = 0;
        boolean z18 = true;
        boolean z19 = false;
        while (true) {
            iArr = iArr3;
            if (i28 >= virtualChildCount) {
                break;
            }
            View virtualChildAt = getVirtualChildAt(i28);
            if (virtualChildAt == null) {
                this.mTotalLength += measureNullChild(i28);
            } else if (virtualChildAt.getVisibility() == 8) {
                i28 += getChildrenSkipCount(virtualChildAt, i28);
            } else {
                if (hasDividerBeforeChildAt(i28)) {
                    this.mTotalLength += this.mDividerWidth;
                }
                a aVar = (a) virtualChildAt.getLayoutParams();
                float f12 = ((LinearLayout.LayoutParams) aVar).weight;
                float f13 = f11 + f12;
                if (mode == i27 && ((LinearLayout.LayoutParams) aVar).width == 0 && f12 > 0.0f) {
                    int i34 = this.mTotalLength;
                    this.mTotalLength = z16 ? i34 + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin : Math.max(i34, ((LinearLayout.LayoutParams) aVar).leftMargin + i34 + ((LinearLayout.LayoutParams) aVar).rightMargin);
                    if (z14) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        virtualChildAt.measure(makeMeasureSpec, makeMeasureSpec);
                        i24 = i28;
                        z11 = z15;
                        z12 = z14;
                        view = virtualChildAt;
                    } else {
                        i24 = i28;
                        z11 = z15;
                        z12 = z14;
                        view = virtualChildAt;
                        i25 = Ints.MAX_POWER_OF_TWO;
                        z17 = true;
                        if (mode2 == i25 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                            z13 = true;
                            z19 = true;
                        } else {
                            z13 = false;
                        }
                        int i35 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i35;
                        i33 = View.combineMeasuredStates(i33, view.getMeasuredState());
                        if (z12 && (baseline2 = view.getBaseline()) != -1) {
                            i26 = ((LinearLayout.LayoutParams) aVar).gravity;
                            if (i26 < 0) {
                                i26 = this.mGravity;
                            }
                            int i36 = (((i26 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i36] = Math.max(iArr2[i36], baseline2);
                            iArr[i36] = Math.max(iArr[i36], measuredHeight - baseline2);
                        }
                        i30 = Math.max(i30, measuredHeight);
                        z18 = !z18 && ((LinearLayout.LayoutParams) aVar).height == -1;
                        if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                            if (!z13) {
                                i35 = measuredHeight;
                            }
                            i32 = Math.max(i32, i35);
                        } else {
                            int i37 = i32;
                            if (!z13) {
                                i35 = measuredHeight;
                            }
                            i31 = Math.max(i31, i35);
                            i32 = i37;
                        }
                        int i38 = i24;
                        childrenSkipCount = getChildrenSkipCount(view, i38) + i38;
                        f11 = f13;
                        i28 = childrenSkipCount + 1;
                        iArr3 = iArr;
                        z15 = z11;
                        z14 = z12;
                        i27 = Ints.MAX_POWER_OF_TWO;
                    }
                } else {
                    if (((LinearLayout.LayoutParams) aVar).width != 0 || f12 <= 0.0f) {
                        i23 = Integer.MIN_VALUE;
                    } else {
                        ((LinearLayout.LayoutParams) aVar).width = -2;
                        i23 = 0;
                    }
                    i24 = i28;
                    int i39 = i23;
                    z11 = z15;
                    z12 = z14;
                    measureChildBeforeLayout(virtualChildAt, i24, i10, f13 == 0.0f ? this.mTotalLength : 0, i11, 0);
                    if (i39 != Integer.MIN_VALUE) {
                        ((LinearLayout.LayoutParams) aVar).width = i39;
                    }
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    if (z16) {
                        view = virtualChildAt;
                        max2 = this.mTotalLength + ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + getNextLocationOffset(view);
                    } else {
                        view = virtualChildAt;
                        int i40 = this.mTotalLength;
                        max2 = Math.max(i40, i40 + measuredWidth + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + getNextLocationOffset(view));
                    }
                    this.mTotalLength = max2;
                    if (z11) {
                        i29 = Math.max(measuredWidth, i29);
                    }
                }
                i25 = Ints.MAX_POWER_OF_TWO;
                if (mode2 == i25) {
                }
                z13 = false;
                int i352 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                measuredHeight = view.getMeasuredHeight() + i352;
                i33 = View.combineMeasuredStates(i33, view.getMeasuredState());
                if (z12) {
                    i26 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i26 < 0) {
                    }
                    int i362 = (((i26 & 112) >> 4) & (-2)) >> 1;
                    iArr2[i362] = Math.max(iArr2[i362], baseline2);
                    iArr[i362] = Math.max(iArr[i362], measuredHeight - baseline2);
                }
                i30 = Math.max(i30, measuredHeight);
                if (z18) {
                }
                if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                }
                int i382 = i24;
                childrenSkipCount = getChildrenSkipCount(view, i382) + i382;
                f11 = f13;
                i28 = childrenSkipCount + 1;
                iArr3 = iArr;
                z15 = z11;
                z14 = z12;
                i27 = Ints.MAX_POWER_OF_TWO;
            }
            childrenSkipCount = i28;
            z11 = z15;
            z12 = z14;
            i28 = childrenSkipCount + 1;
            iArr3 = iArr;
            z15 = z11;
            z14 = z12;
            i27 = Ints.MAX_POWER_OF_TWO;
        }
        boolean z20 = z15;
        boolean z21 = z14;
        int i41 = i30;
        int i42 = i31;
        int i43 = i32;
        int i44 = i33;
        if (this.mTotalLength > 0 && hasDividerBeforeChildAt(virtualChildCount)) {
            this.mTotalLength += this.mDividerWidth;
        }
        int i45 = iArr2[1];
        if (i45 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) {
            max = i41;
            i12 = i44;
        } else {
            i12 = i44;
            max = Math.max(i41, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i45, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        }
        if (z20 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.mTotalLength = 0;
            int i46 = 0;
            while (i46 < virtualChildCount) {
                View virtualChildAt2 = getVirtualChildAt(i46);
                if (virtualChildAt2 == null) {
                    this.mTotalLength += measureNullChild(i46);
                } else if (virtualChildAt2.getVisibility() == 8) {
                    i46 += getChildrenSkipCount(virtualChildAt2, i46);
                } else {
                    a aVar2 = (a) virtualChildAt2.getLayoutParams();
                    int i47 = this.mTotalLength;
                    if (z16) {
                        this.mTotalLength = i47 + ((LinearLayout.LayoutParams) aVar2).leftMargin + i29 + ((LinearLayout.LayoutParams) aVar2).rightMargin + getNextLocationOffset(virtualChildAt2);
                    } else {
                        i22 = max;
                        this.mTotalLength = Math.max(i47, i47 + i29 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + getNextLocationOffset(virtualChildAt2));
                        i46++;
                        max = i22;
                    }
                }
                i22 = max;
                i46++;
                max = i22;
            }
        }
        int i48 = max;
        int paddingLeft = this.mTotalLength + getPaddingLeft() + getPaddingRight();
        this.mTotalLength = paddingLeft;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, 0);
        int i49 = (16777215 & resolveSizeAndState) - this.mTotalLength;
        if (z17 || (i49 != 0 && f11 > 0.0f)) {
            float f14 = this.mWeightSum;
            if (f14 > 0.0f) {
                f11 = f14;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.mTotalLength = 0;
            int i50 = i42;
            i13 = i12;
            int i51 = -1;
            int i52 = 0;
            while (i52 < virtualChildCount) {
                View virtualChildAt3 = getVirtualChildAt(i52);
                if (virtualChildAt3 == null || virtualChildAt3.getVisibility() == 8) {
                    i17 = i49;
                    i18 = virtualChildCount;
                } else {
                    a aVar3 = (a) virtualChildAt3.getLayoutParams();
                    float f15 = ((LinearLayout.LayoutParams) aVar3).weight;
                    if (f15 > 0.0f) {
                        int i53 = (int) ((i49 * f15) / f11);
                        float f16 = f11 - f15;
                        int i54 = i49 - i53;
                        i18 = virtualChildCount;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin, ((LinearLayout.LayoutParams) aVar3).height);
                        if (((LinearLayout.LayoutParams) aVar3).width == 0) {
                            i21 = Ints.MAX_POWER_OF_TWO;
                            if (mode == 1073741824) {
                            }
                        } else {
                            i21 = Ints.MAX_POWER_OF_TWO;
                        }
                        i53 = virtualChildAt3.getMeasuredWidth() + i53;
                    } else {
                        i17 = i49;
                        i18 = virtualChildCount;
                    }
                    int i55 = this.mTotalLength;
                    if (z16) {
                        this.mTotalLength = i55 + virtualChildAt3.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + getNextLocationOffset(virtualChildAt3);
                        f10 = f11;
                    } else {
                        f10 = f11;
                        this.mTotalLength = Math.max(i55, virtualChildAt3.getMeasuredWidth() + i55 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + getNextLocationOffset(virtualChildAt3));
                    }
                    boolean z22 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == -1;
                    int i56 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = virtualChildAt3.getMeasuredHeight() + i56;
                    i51 = Math.max(i51, measuredHeight2);
                    if (!z22) {
                        i56 = measuredHeight2;
                    }
                    int max3 = Math.max(i50, i56);
                    if (z18) {
                        i19 = -1;
                        if (((LinearLayout.LayoutParams) aVar3).height == -1) {
                            z10 = true;
                            if (z21 && (baseline = virtualChildAt3.getBaseline()) != i19) {
                                i20 = ((LinearLayout.LayoutParams) aVar3).gravity;
                                if (i20 < 0) {
                                    i20 = this.mGravity;
                                }
                                int i57 = (((i20 & 112) >> 4) & (-2)) >> 1;
                                iArr2[i57] = Math.max(iArr2[i57], baseline);
                                iArr[i57] = Math.max(iArr[i57], measuredHeight2 - baseline);
                            }
                            z18 = z10;
                            i50 = max3;
                            f11 = f10;
                        }
                    } else {
                        i19 = -1;
                    }
                    z10 = false;
                    if (z21) {
                        i20 = ((LinearLayout.LayoutParams) aVar3).gravity;
                        if (i20 < 0) {
                        }
                        int i572 = (((i20 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i572] = Math.max(iArr2[i572], baseline);
                        iArr[i572] = Math.max(iArr[i572], measuredHeight2 - baseline);
                    }
                    z18 = z10;
                    i50 = max3;
                    f11 = f10;
                }
                i52++;
                i49 = i17;
                virtualChildCount = i18;
            }
            i14 = i11;
            i15 = virtualChildCount;
            this.mTotalLength += getPaddingLeft() + getPaddingRight();
            int i58 = iArr2[1];
            i48 = (i58 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? i51 : Math.max(i51, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i58, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            i16 = i50;
        } else {
            i16 = Math.max(i42, i43);
            if (z20 && mode != 1073741824) {
                for (int i59 = 0; i59 < virtualChildCount; i59++) {
                    View virtualChildAt4 = getVirtualChildAt(i59);
                    if (virtualChildAt4 != null && virtualChildAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) virtualChildAt4.getLayoutParams())).weight > 0.0f) {
                        virtualChildAt4.measure(View.MeasureSpec.makeMeasureSpec(i29, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(virtualChildAt4.getMeasuredHeight(), Ints.MAX_POWER_OF_TWO));
                    }
                }
            }
            i14 = i11;
            i15 = virtualChildCount;
            i13 = i12;
        }
        if (z18 || mode2 == 1073741824) {
            i16 = i48;
        }
        setMeasuredDimension(resolveSizeAndState | ((-16777216) & i13), View.resolveSizeAndState(Math.max(i16 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i14, i13 << 16));
        if (z19) {
            k(i15, i10);
        }
    }

    int measureNullChild(int i10) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x02d1, code lost:
    
        if (r15 > 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02d4, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02d5, code lost:
    
        r13.measure(r0, android.view.View.MeasureSpec.makeMeasureSpec(r15, r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02e8, code lost:
    
        r1 = android.view.View.combineMeasuredStates(r1, r13.getMeasuredState() & (-256));
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0313, code lost:
    
        if (((android.widget.LinearLayout.LayoutParams) r14).width == (-1)) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02e5, code lost:
    
        if (r15 < 0) goto L133;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void measureVertical(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int max;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        View view;
        int max2;
        boolean z10;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i28 = this.mBaselineAlignedChildIndex;
        boolean z11 = this.mUseLargestChild;
        float f10 = 0.0f;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        boolean z12 = false;
        boolean z13 = true;
        boolean z14 = false;
        while (true) {
            int i35 = 8;
            int i36 = i32;
            if (i34 >= virtualChildCount) {
                int i37 = i29;
                int i38 = i31;
                int i39 = i33;
                int i40 = mode2;
                int i41 = i30;
                int i42 = virtualChildCount;
                if (this.mTotalLength > 0) {
                    i12 = i42;
                    if (hasDividerBeforeChildAt(i12)) {
                        this.mTotalLength += this.mDividerHeight;
                    }
                } else {
                    i12 = i42;
                }
                if (z11 && (i40 == Integer.MIN_VALUE || i40 == 0)) {
                    this.mTotalLength = 0;
                    int i43 = 0;
                    while (i43 < i12) {
                        View virtualChildAt = getVirtualChildAt(i43);
                        if (virtualChildAt == null) {
                            max = this.mTotalLength + measureNullChild(i43);
                        } else if (virtualChildAt.getVisibility() == i35) {
                            i43 += getChildrenSkipCount(virtualChildAt, i43);
                            i43++;
                            i35 = 8;
                        } else {
                            a aVar = (a) virtualChildAt.getLayoutParams();
                            int i44 = this.mTotalLength;
                            max = Math.max(i44, i44 + i38 + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + getNextLocationOffset(virtualChildAt));
                        }
                        this.mTotalLength = max;
                        i43++;
                        i35 = 8;
                    }
                }
                int paddingTop = this.mTotalLength + getPaddingTop() + getPaddingBottom();
                this.mTotalLength = paddingTop;
                int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, 0);
                int i45 = (16777215 & resolveSizeAndState) - this.mTotalLength;
                if (z12 || (i45 != 0 && f10 > 0.0f)) {
                    float f11 = this.mWeightSum;
                    if (f11 > 0.0f) {
                        f10 = f11;
                    }
                    this.mTotalLength = 0;
                    int i46 = i45;
                    int i47 = i39;
                    i13 = i37;
                    int i48 = 0;
                    while (i48 < i12) {
                        View virtualChildAt2 = getVirtualChildAt(i48);
                        if (virtualChildAt2.getVisibility() == 8) {
                            i16 = i46;
                        } else {
                            a aVar2 = (a) virtualChildAt2.getLayoutParams();
                            float f12 = ((LinearLayout.LayoutParams) aVar2).weight;
                            if (f12 > 0.0f) {
                                int i49 = (int) ((i46 * f12) / f10);
                                float f13 = f10 - f12;
                                i16 = i46 - i49;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin, ((LinearLayout.LayoutParams) aVar2).width);
                                if (((LinearLayout.LayoutParams) aVar2).height == 0) {
                                    i19 = Ints.MAX_POWER_OF_TWO;
                                    if (i40 == 1073741824) {
                                    }
                                } else {
                                    i19 = Ints.MAX_POWER_OF_TWO;
                                }
                                i49 = virtualChildAt2.getMeasuredHeight() + i49;
                            } else {
                                i16 = i46;
                            }
                            int i50 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                            int measuredWidth = virtualChildAt2.getMeasuredWidth() + i50;
                            i41 = Math.max(i41, measuredWidth);
                            float f14 = f10;
                            if (mode != 1073741824) {
                                i17 = i13;
                                i18 = -1;
                            } else {
                                i17 = i13;
                                i18 = -1;
                            }
                            i50 = measuredWidth;
                            int max3 = Math.max(i47, i50);
                            boolean z15 = z13 && ((LinearLayout.LayoutParams) aVar2).width == i18;
                            int i51 = this.mTotalLength;
                            this.mTotalLength = Math.max(i51, virtualChildAt2.getMeasuredHeight() + i51 + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + getNextLocationOffset(virtualChildAt2));
                            z13 = z15;
                            i13 = i17;
                            i47 = max3;
                            f10 = f14;
                        }
                        i48++;
                        i46 = i16;
                    }
                    i14 = i10;
                    this.mTotalLength += getPaddingTop() + getPaddingBottom();
                    i15 = i47;
                } else {
                    i15 = Math.max(i39, i36);
                    if (z11 && i40 != 1073741824) {
                        for (int i52 = 0; i52 < i12; i52++) {
                            View virtualChildAt3 = getVirtualChildAt(i52);
                            if (virtualChildAt3 != null && virtualChildAt3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) virtualChildAt3.getLayoutParams())).weight > 0.0f) {
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(virtualChildAt3.getMeasuredWidth(), Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(i38, Ints.MAX_POWER_OF_TWO));
                            }
                        }
                    }
                    i14 = i10;
                    i13 = i37;
                }
                if (z13 || mode == 1073741824) {
                    i15 = i41;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(i15 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i14, i13), resolveSizeAndState);
                if (z14) {
                    m(i12, i11);
                    return;
                }
                return;
            }
            View virtualChildAt4 = getVirtualChildAt(i34);
            if (virtualChildAt4 == null) {
                this.mTotalLength += measureNullChild(i34);
                i23 = mode2;
                i32 = i36;
                i25 = virtualChildCount;
            } else {
                int i53 = i29;
                if (virtualChildAt4.getVisibility() == 8) {
                    i34 += getChildrenSkipCount(virtualChildAt4, i34);
                    i32 = i36;
                    i29 = i53;
                    i25 = virtualChildCount;
                    i23 = mode2;
                } else {
                    if (hasDividerBeforeChildAt(i34)) {
                        this.mTotalLength += this.mDividerHeight;
                    }
                    a aVar3 = (a) virtualChildAt4.getLayoutParams();
                    float f15 = ((LinearLayout.LayoutParams) aVar3).weight;
                    float f16 = f10 + f15;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f15 > 0.0f) {
                        int i54 = this.mTotalLength;
                        this.mTotalLength = Math.max(i54, ((LinearLayout.LayoutParams) aVar3).topMargin + i54 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        max2 = i31;
                        view = virtualChildAt4;
                        i26 = i33;
                        i21 = i53;
                        i22 = i30;
                        z12 = true;
                        i23 = mode2;
                        i24 = i36;
                        i25 = virtualChildCount;
                        i27 = i34;
                    } else {
                        int i55 = i30;
                        if (((LinearLayout.LayoutParams) aVar3).height != 0 || f15 <= 0.0f) {
                            i20 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar3).height = -2;
                            i20 = 0;
                        }
                        i21 = i53;
                        int i56 = i20;
                        i22 = i55;
                        int i57 = i31;
                        i23 = mode2;
                        i24 = i36;
                        i25 = virtualChildCount;
                        i26 = i33;
                        i27 = i34;
                        measureChildBeforeLayout(virtualChildAt4, i34, i10, 0, i11, f16 == 0.0f ? this.mTotalLength : 0);
                        if (i56 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar3).height = i56;
                        }
                        int measuredHeight = virtualChildAt4.getMeasuredHeight();
                        int i58 = this.mTotalLength;
                        view = virtualChildAt4;
                        this.mTotalLength = Math.max(i58, i58 + measuredHeight + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin + getNextLocationOffset(view));
                        max2 = z11 ? Math.max(measuredHeight, i57) : i57;
                    }
                    if (i28 >= 0 && i28 == i27 + 1) {
                        this.mBaselineChildTop = this.mTotalLength;
                    }
                    if (i27 < i28 && ((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) aVar3).width != -1) {
                        z10 = false;
                    } else {
                        z10 = true;
                        z14 = true;
                    }
                    int i59 = ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i59;
                    int max4 = Math.max(i22, measuredWidth2);
                    int combineMeasuredStates = View.combineMeasuredStates(i21, view.getMeasuredState());
                    z13 = z13 && ((LinearLayout.LayoutParams) aVar3).width == -1;
                    if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        if (!z10) {
                            i59 = measuredWidth2;
                        }
                        i32 = Math.max(i24, i59);
                    } else {
                        if (!z10) {
                            i59 = measuredWidth2;
                        }
                        i26 = Math.max(i26, i59);
                        i32 = i24;
                    }
                    int childrenSkipCount = getChildrenSkipCount(view, i27) + i27;
                    i31 = max2;
                    i30 = max4;
                    f10 = f16;
                    i33 = i26;
                    i34 = childrenSkipCount;
                    i29 = combineMeasuredStates;
                }
            }
            i34++;
            virtualChildCount = i25;
            mode2 = i23;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mDivider == null) {
            return;
        }
        if (this.mOrientation == 1) {
            drawDividersVertical(canvas);
        } else {
            drawDividersHorizontal(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.mOrientation == 1) {
            layoutVertical(i10, i11, i12, i13);
        } else {
            layoutHorizontal(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.mOrientation == 1) {
            measureVertical(i10, i11);
        } else {
            measureHorizontal(i10, i11);
        }
    }

    public void setBaselineAligned(boolean z10) {
        this.mBaselineAligned = z10;
    }

    public void setBaselineAlignedChildIndex(int i10) {
        if (i10 >= 0 && i10 < getChildCount()) {
            this.mBaselineAlignedChildIndex = i10;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.mDivider) {
            return;
        }
        this.mDivider = drawable;
        if (drawable != null) {
            this.mDividerWidth = drawable.getIntrinsicWidth();
            this.mDividerHeight = drawable.getIntrinsicHeight();
        } else {
            this.mDividerWidth = 0;
            this.mDividerHeight = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i10) {
        this.mDividerPadding = i10;
    }

    public void setGravity(int i10) {
        if (this.mGravity != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.mGravity = i10;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i10) {
        int i11 = i10 & 8388615;
        int i12 = this.mGravity;
        if ((8388615 & i12) != i11) {
            this.mGravity = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z10) {
        this.mUseLargestChild = z10;
    }

    public void setOrientation(int i10) {
        if (this.mOrientation != i10) {
            this.mOrientation = i10;
            requestLayout();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.mShowDividers) {
            requestLayout();
        }
        this.mShowDividers = i10;
    }

    public void setVerticalGravity(int i10) {
        int i11 = i10 & 112;
        int i12 = this.mGravity;
        if ((i12 & 112) != i11) {
            this.mGravity = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f10) {
        this.mWeightSum = Math.max(0.0f, f10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public v0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mBaselineAligned = true;
        this.mBaselineAlignedChildIndex = -1;
        this.mBaselineChildTop = 0;
        this.mGravity = BadgeDrawable.TOP_START;
        k1 v10 = k1.v(context, attributeSet, f.j.f27654k1, i10, 0);
        androidx.core.view.k0.q0(this, context, f.j.f27654k1, attributeSet, v10.r(), i10, 0);
        int k10 = v10.k(f.j.f27664m1, -1);
        if (k10 >= 0) {
            setOrientation(k10);
        }
        int k11 = v10.k(f.j.f27659l1, -1);
        if (k11 >= 0) {
            setGravity(k11);
        }
        boolean a10 = v10.a(f.j.f27669n1, true);
        if (!a10) {
            setBaselineAligned(a10);
        }
        this.mWeightSum = v10.i(f.j.f27679p1, -1.0f);
        this.mBaselineAlignedChildIndex = v10.k(f.j.f27674o1, -1);
        this.mUseLargestChild = v10.a(f.j.f27694s1, false);
        setDividerDrawable(v10.g(f.j.f27684q1));
        this.mShowDividers = v10.k(f.j.f27699t1, 0);
        this.mDividerPadding = v10.f(f.j.f27689r1, 0);
        v10.w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public a generateDefaultLayoutParams() {
        int i10 = this.mOrientation;
        if (i10 == 0) {
            return new a(-2, -2);
        }
        if (i10 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }
}
