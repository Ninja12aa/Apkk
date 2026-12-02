package com.freshchat.consumer.sdk.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.freshchat.consumer.sdk.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class FlowLayout extends ViewGroup {
    private static final String md = "FlowLayout";

    /* renamed from: me, reason: collision with root package name */
    private boolean f35me;
    private int mf;
    private int mg;
    private int mh;
    private float mi;
    private float mj;
    private boolean mk;
    private int ml;
    private int mm;
    private int mn;
    private int mo;
    private List<Float> mp;
    private List<Integer> mq;
    private List<Integer> mr;
    private List<Integer> ms;

    public FlowLayout(Context context) {
        this(context, null);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f35me = true;
        this.mf = 0;
        this.mg = 0;
        this.mh = -65538;
        this.mi = 0.0f;
        this.mj = 0.0f;
        this.mk = false;
        this.ml = Integer.MAX_VALUE;
        this.mm = -1;
        this.mn = -65536;
        this.mp = new ArrayList();
        this.mq = new ArrayList();
        this.mr = new ArrayList();
        this.ms = new ArrayList();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.freshchatFlowLayout, 0, 0);
        try {
            this.f35me = obtainStyledAttributes.getBoolean(R.styleable.freshchatFlowLayout_freshchatFlFlow, true);
            try {
                this.mf = obtainStyledAttributes.getInt(R.styleable.freshchatFlowLayout_freshchatFlChildSpacing, 0);
            } catch (NumberFormatException unused) {
                this.mf = obtainStyledAttributes.getDimensionPixelSize(R.styleable.freshchatFlowLayout_freshchatFlChildSpacing, (int) a(0.0f));
            }
            try {
                this.mg = obtainStyledAttributes.getInt(R.styleable.freshchatFlowLayout_freshchatFlMinChildSpacing, 0);
            } catch (NumberFormatException unused2) {
                this.mg = obtainStyledAttributes.getDimensionPixelSize(R.styleable.freshchatFlowLayout_freshchatFlMinChildSpacing, (int) a(0.0f));
            }
            try {
                this.mh = obtainStyledAttributes.getInt(R.styleable.freshchatFlowLayout_freshchatFlChildSpacingForLastRow, -65538);
            } catch (NumberFormatException unused3) {
                this.mh = obtainStyledAttributes.getDimensionPixelSize(R.styleable.freshchatFlowLayout_freshchatFlChildSpacingForLastRow, (int) a(0.0f));
            }
            try {
                this.mi = obtainStyledAttributes.getInt(R.styleable.freshchatFlowLayout_freshchatFlRowSpacing, 0);
            } catch (NumberFormatException unused4) {
                this.mi = obtainStyledAttributes.getDimension(R.styleable.freshchatFlowLayout_freshchatFlRowSpacing, a(0.0f));
            }
            this.ml = obtainStyledAttributes.getInt(R.styleable.freshchatFlowLayout_freshchatFlMaxRows, Integer.MAX_VALUE);
            this.mk = obtainStyledAttributes.getBoolean(R.styleable.freshchatFlowLayout_freshchatFlRtl, false);
            this.mm = obtainStyledAttributes.getInt(R.styleable.freshchatFlowLayout_android_gravity, -1);
            this.mn = obtainStyledAttributes.getInt(R.styleable.freshchatFlowLayout_freshchatFlRowVerticalGravity, -65536);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private float a(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    private int a(int i, int i2, int i3, int i4) {
        if (this.mf == -65536 || i4 >= this.mr.size() || i4 >= this.ms.size() || this.ms.get(i4).intValue() <= 0) {
            return 0;
        }
        if (i == 1) {
            return ((i2 - i3) - this.mr.get(i4).intValue()) / 2;
        }
        if (i != 5) {
            return 0;
        }
        return (i2 - i3) - this.mr.get(i4).intValue();
    }

    private float b(int i, int i2, int i3, int i4) {
        if (i != -65536) {
            return i;
        }
        if (i4 > 1) {
            return (i2 - i3) / (i4 - 1);
        }
        return 0.0f;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public int getChildSpacing() {
        return this.mf;
    }

    public int getChildSpacingForLastRow() {
        return this.mh;
    }

    public int getMaxRows() {
        return this.ml;
    }

    public int getMinChildSpacing() {
        return this.mg;
    }

    public float getRowSpacing() {
        return this.mi;
    }

    public int getRowsCount() {
        return this.ms.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int size;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int width = this.mk ? getWidth() - paddingRight : paddingLeft;
        int i17 = this.mm;
        int i18 = i17 & 112;
        int i19 = i17 & 7;
        if (i18 != 16) {
            if (i18 == 80) {
                i5 = (((i4 - i2) - paddingTop) - paddingBottom) - this.mo;
            }
            int i20 = paddingLeft + paddingRight;
            int i21 = i3 - i;
            int a = width + a(i19, i21, i20, 0);
            int i22 = this.mn & 112;
            size = this.ms.size();
            i6 = 0;
            int i23 = 0;
            while (i6 < size) {
                int intValue = this.ms.get(i6).intValue();
                int intValue2 = this.mq.get(i6).intValue();
                float floatValue = this.mp.get(i6).floatValue();
                int i24 = 0;
                while (true) {
                    i7 = paddingLeft;
                    if (i24 >= intValue || i23 >= getChildCount()) {
                        break;
                    }
                    int i25 = i23 + 1;
                    View childAt = getChildAt(i23);
                    int i26 = size;
                    if (childAt.getVisibility() == 8) {
                        i23 = i25;
                        size = i26;
                        paddingLeft = i7;
                    } else {
                        int i27 = i24 + 1;
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            int i28 = marginLayoutParams.leftMargin;
                            i8 = i27;
                            int i29 = marginLayoutParams.rightMargin;
                            i12 = marginLayoutParams.topMargin;
                            i11 = marginLayoutParams.bottomMargin;
                            i9 = i20;
                            i13 = i29;
                            i10 = intValue;
                            i14 = i28;
                        } else {
                            i8 = i27;
                            i9 = i20;
                            i10 = intValue;
                            i11 = 0;
                            i12 = 0;
                            i13 = 0;
                            i14 = 0;
                        }
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i30 = paddingTop + i12;
                        int i31 = i19;
                        if (i22 == 80) {
                            i15 = ((paddingTop + intValue2) - i11) - measuredHeight;
                        } else {
                            if (i22 == 16) {
                                i30 += (((intValue2 - i12) - i11) - measuredHeight) / 2;
                            }
                            i15 = i30;
                        }
                        int i32 = i15 + measuredHeight;
                        if (this.mk) {
                            int i33 = a - i13;
                            i16 = i22;
                            childAt.layout(i33 - measuredWidth, i15, i33, i32);
                            f = a - (((measuredWidth + floatValue) + i14) + i13);
                        } else {
                            i16 = i22;
                            int i34 = a + i14;
                            childAt.layout(i34, i15, i34 + measuredWidth, i32);
                            f = a + measuredWidth + floatValue + i14 + i13;
                        }
                        a = (int) f;
                        i23 = i25;
                        size = i26;
                        i24 = i8;
                        intValue = i10;
                        paddingLeft = i7;
                        i20 = i9;
                        i22 = i16;
                        i19 = i31;
                    }
                }
                int i35 = i20;
                int i36 = i19;
                int i37 = i22;
                int i38 = size;
                i6++;
                int width2 = (this.mk ? getWidth() - paddingRight : i7) + a(i36, i21, i35, i6);
                paddingTop = (int) (paddingTop + intValue2 + this.mj);
                size = i38;
                i19 = i36;
                i20 = i35;
                i22 = i37;
                a = width2;
                paddingLeft = i7;
            }
        }
        i5 = ((((i4 - i2) - paddingTop) - paddingBottom) - this.mo) / 2;
        paddingTop += i5;
        int i202 = paddingLeft + paddingRight;
        int i212 = i3 - i;
        int a2 = width + a(i19, i212, i202, 0);
        int i222 = this.mn & 112;
        size = this.ms.size();
        i6 = 0;
        int i232 = 0;
        while (i6 < size) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0219 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        List<Float> list;
        Float valueOf;
        int paddingLeft;
        int i3;
        float f;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        View view;
        int i15;
        int i16;
        int measuredWidth;
        int i17;
        int i18;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.mp.clear();
        this.mq.clear();
        this.mr.clear();
        this.ms.clear();
        int childCount = getChildCount();
        int paddingLeft2 = (size - getPaddingLeft()) - getPaddingRight();
        boolean z = mode != 0 && this.f35me;
        int i19 = this.mf;
        int i20 = -65536;
        int i21 = (i19 == -65536 && mode == 0) ? 0 : i19;
        float f3 = i21 == -65536 ? this.mg : i21;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        while (i24 < childCount) {
            float f4 = f3;
            View childAt = getChildAt(i24);
            int i29 = i22;
            if (childAt.getVisibility() == 8) {
                i5 = i24;
                i17 = i21;
                i7 = mode;
                i8 = mode2;
                i9 = childCount;
                f2 = f4;
                i11 = -65536;
                measuredWidth = i23;
                i12 = size;
                i18 = i29;
                i13 = size2;
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    i9 = childCount;
                    i10 = i29;
                    i13 = size2;
                    i14 = i23;
                    i5 = i24;
                    i8 = mode2;
                    f2 = f4;
                    i12 = size;
                    view = childAt;
                    i6 = i21;
                    i7 = mode;
                    i11 = -65536;
                    measureChildWithMargins(childAt, i, 0, i2, i27);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i15 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    i16 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    i5 = i24;
                    i6 = i21;
                    i7 = mode;
                    i8 = mode2;
                    i9 = childCount;
                    f2 = f4;
                    i10 = i29;
                    i11 = -65536;
                    i12 = size;
                    i13 = size2;
                    i14 = i23;
                    view = childAt;
                    measureChild(view, i, i2);
                    i15 = 0;
                    i16 = 0;
                }
                measuredWidth = i15 + view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight() + i16;
                if (!z || i26 + measuredWidth <= paddingLeft2) {
                    i17 = i6;
                    i18 = i10 + 1;
                    i26 = (int) (i26 + measuredWidth + f2);
                    measuredWidth += i14;
                    i28 = Math.max(i28, measuredHeight);
                } else {
                    i17 = i6;
                    this.mp.add(Float.valueOf(b(i17, paddingLeft2, i14, i10)));
                    this.ms.add(Integer.valueOf(i10));
                    this.mq.add(Integer.valueOf(i28));
                    int i30 = (int) f2;
                    this.mr.add(Integer.valueOf(i26 - i30));
                    if (this.mp.size() <= this.ml) {
                        i27 += i28;
                    }
                    i25 = Math.max(i25, i26);
                    i26 = measuredWidth + i30;
                    i28 = measuredHeight;
                    i18 = 1;
                }
            }
            i23 = measuredWidth;
            i24 = i5 + 1;
            i21 = i17;
            i22 = i18;
            i20 = i11;
            f3 = f2;
            size = i12;
            size2 = i13;
            mode = i7;
            childCount = i9;
            mode2 = i8;
        }
        int i31 = i22;
        int i32 = size;
        int i33 = mode;
        int i34 = size2;
        int i35 = mode2;
        int i36 = i23;
        float f5 = f3;
        int i37 = i20;
        int i38 = i28;
        int i39 = i21;
        int i40 = this.mh;
        if (i40 == -65537) {
            if (this.mp.size() >= 1) {
                list = this.mp;
                valueOf = list.get(list.size() - 1);
                list.add(valueOf);
                this.ms.add(Integer.valueOf(i31));
                this.mq.add(Integer.valueOf(i38));
                this.mr.add(Integer.valueOf(i26 - ((int) f5)));
                if (this.mp.size() <= this.ml) {
                    i27 += i38;
                }
                int max = Math.max(i25, i26);
                if (i39 == i37) {
                    paddingLeft = i32;
                    i3 = paddingLeft;
                } else {
                    paddingLeft = max + getPaddingLeft() + getPaddingRight();
                    i3 = i32;
                    if (i33 != 0) {
                        paddingLeft = Math.min(paddingLeft, i3);
                    }
                }
                int paddingTop = i27 + getPaddingTop() + getPaddingBottom();
                int min = Math.min(this.mp.size(), this.ml);
                f = this.mi;
                if (f == -65536.0f && i35 == 0) {
                    f = 0.0f;
                }
                if (f == -65536.0f) {
                    if (min > 1) {
                        this.mj = (i34 - paddingTop) / (min - 1);
                    } else {
                        this.mj = 0.0f;
                    }
                    paddingTop = i34;
                    i4 = paddingTop;
                } else {
                    this.mj = f;
                    if (min > 1) {
                        paddingTop = (int) (paddingTop + (f * (min - 1)));
                        i4 = i34;
                        if (i35 != 0) {
                            paddingTop = Math.min(paddingTop, i4);
                        }
                    } else {
                        i4 = i34;
                    }
                }
                this.mo = paddingTop;
                setMeasuredDimension(i33 == 1073741824 ? i3 : paddingLeft, i35 == 1073741824 ? i4 : paddingTop);
            }
        } else if (i40 != -65538) {
            this.mp.add(Float.valueOf(b(i40, paddingLeft2, i36, i31)));
            this.ms.add(Integer.valueOf(i31));
            this.mq.add(Integer.valueOf(i38));
            this.mr.add(Integer.valueOf(i26 - ((int) f5)));
            if (this.mp.size() <= this.ml) {
            }
            int max2 = Math.max(i25, i26);
            if (i39 == i37) {
            }
            int paddingTop2 = i27 + getPaddingTop() + getPaddingBottom();
            int min2 = Math.min(this.mp.size(), this.ml);
            f = this.mi;
            if (f == -65536.0f) {
                f = 0.0f;
            }
            if (f == -65536.0f) {
            }
            this.mo = paddingTop2;
            setMeasuredDimension(i33 == 1073741824 ? i3 : paddingLeft, i35 == 1073741824 ? i4 : paddingTop2);
        }
        list = this.mp;
        valueOf = Float.valueOf(b(i39, paddingLeft2, i36, i31));
        list.add(valueOf);
        this.ms.add(Integer.valueOf(i31));
        this.mq.add(Integer.valueOf(i38));
        this.mr.add(Integer.valueOf(i26 - ((int) f5)));
        if (this.mp.size() <= this.ml) {
        }
        int max22 = Math.max(i25, i26);
        if (i39 == i37) {
        }
        int paddingTop22 = i27 + getPaddingTop() + getPaddingBottom();
        int min22 = Math.min(this.mp.size(), this.ml);
        f = this.mi;
        if (f == -65536.0f) {
        }
        if (f == -65536.0f) {
        }
        this.mo = paddingTop22;
        setMeasuredDimension(i33 == 1073741824 ? i3 : paddingLeft, i35 == 1073741824 ? i4 : paddingTop22);
    }

    public void setChildSpacing(int i) {
        this.mf = i;
        requestLayout();
    }

    public void setChildSpacingForLastRow(int i) {
        this.mh = i;
        requestLayout();
    }

    public void setFlow(boolean z) {
        this.f35me = z;
        requestLayout();
    }

    public void setGravity(int i) {
        if (this.mm != i) {
            this.mm = i;
            requestLayout();
        }
    }

    public void setMaxRows(int i) {
        this.ml = i;
        requestLayout();
    }

    public void setMinChildSpacing(int i) {
        this.mg = i;
        requestLayout();
    }

    public void setRowSpacing(float f) {
        this.mi = f;
        requestLayout();
    }

    public void setRowVerticalGravity(int i) {
        if (this.mn != i) {
            this.mn = i;
            requestLayout();
        }
    }

    public void setRtl(boolean z) {
        this.mk = z;
        requestLayout();
    }
}
