package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import g3.B;
import i1.n;
import m.InterfaceC1569h;
import m.MenuC1570i;
import m.MenuItemC1571j;
import n.C1599f;
import n.C1603h;
import n.C1605i;
import n.C1607k;
import n.H0;
import n.InterfaceC1606j;
import n.InterfaceC1608l;
import n.U;
import n.V;
import n.t0;

/* loaded from: classes.dex */
public class ActionMenuView extends V implements InterfaceC1569h {

    /* renamed from: k0, reason: collision with root package name */
    public MenuC1570i f5400k0;

    /* renamed from: l0, reason: collision with root package name */
    public Context f5401l0;
    public int m0;

    /* renamed from: n0, reason: collision with root package name */
    public C1605i f5402n0;

    /* renamed from: o0, reason: collision with root package name */
    public t0 f5403o0;
    public boolean p0;
    public int q0;

    /* renamed from: r0, reason: collision with root package name */
    public final int f5404r0;

    /* renamed from: s0, reason: collision with root package name */
    public final int f5405s0;

    /* renamed from: t0, reason: collision with root package name */
    public InterfaceC1608l f5406t0;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f5404r0 = (int) (56.0f * f6);
        this.f5405s0 = (int) (f6 * 4.0f);
        this.f5401l0 = context;
        this.m0 = 0;
    }

    public static C1607k h() {
        C1607k c1607k = new C1607k(-2, -2);
        c1607k.f11163a = false;
        ((LinearLayout.LayoutParams) c1607k).gravity = 16;
        return c1607k;
    }

    public static C1607k i(ViewGroup.LayoutParams layoutParams) {
        C1607k c1607k;
        if (layoutParams == null) {
            return h();
        }
        if (layoutParams instanceof C1607k) {
            C1607k c1607k2 = (C1607k) layoutParams;
            c1607k = new C1607k(c1607k2);
            c1607k.f11163a = c1607k2.f11163a;
        } else {
            c1607k = new C1607k(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c1607k).gravity <= 0) {
            ((LinearLayout.LayoutParams) c1607k).gravity = 16;
        }
        return c1607k;
    }

    @Override // m.InterfaceC1569h
    public final boolean a(MenuItemC1571j menuItemC1571j) {
        return this.f5400k0.p(menuItemC1571j, null, 0);
    }

    @Override // n.V, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1607k;
    }

    @Override // n.V
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ U generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // n.V
    /* renamed from: e */
    public final U generateLayoutParams(AttributeSet attributeSet) {
        return new C1607k(getContext(), attributeSet);
    }

    @Override // n.V
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ U generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    @Override // n.V, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // n.V, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public Menu getMenu() {
        if (this.f5400k0 == null) {
            Context context = getContext();
            MenuC1570i menuC1570i = new MenuC1570i(context);
            this.f5400k0 = menuC1570i;
            menuC1570i.f10788e = new n(9, this);
            C1605i c1605i = new C1605i(context);
            this.f5402n0 = c1605i;
            c1605i.f11151c0 = true;
            c1605i.f11152d0 = true;
            c1605i.f11145W = new B(12);
            this.f5400k0.b(c1605i, this.f5401l0);
            C1605i c1605i2 = this.f5402n0;
            c1605i2.f11147Y = this;
            this.f5400k0 = c1605i2.f11143U;
        }
        return this.f5400k0;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1605i c1605i = this.f5402n0;
        C1603h c1603h = c1605i.f11148Z;
        if (c1603h != null) {
            return c1603h.getDrawable();
        }
        if (c1605i.f11150b0) {
            return c1605i.f11149a0;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.m0;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i5) {
        boolean z2 = false;
        if (i5 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i5 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i5);
        if (i5 < getChildCount() && (childAt instanceof InterfaceC1606j)) {
            z2 = ((InterfaceC1606j) childAt).b();
        }
        return (i5 <= 0 || !(childAt2 instanceof InterfaceC1606j)) ? z2 : ((InterfaceC1606j) childAt2).c() | z2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1605i c1605i = this.f5402n0;
        if (c1605i != null) {
            c1605i.b();
            C1599f c1599f = this.f5402n0.f11158j0;
            if (c1599f == null || !c1599f.b()) {
                return;
            }
            this.f5402n0.h();
            this.f5402n0.k();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1605i c1605i = this.f5402n0;
        if (c1605i != null) {
            c1605i.h();
            C1599f c1599f = c1605i.f11159k0;
            if (c1599f == null || !c1599f.b()) {
                return;
            }
            c1599f.f10840i.dismiss();
        }
    }

    @Override // n.V, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i5, int i6, int i7, int i8) {
        int width;
        int i9;
        if (!this.p0) {
            super.onLayout(z2, i5, i6, i7, i8);
            return;
        }
        int childCount = getChildCount();
        int i10 = (i8 - i6) / 2;
        int dividerWidth = getDividerWidth();
        int i11 = i7 - i5;
        int paddingRight = (i11 - getPaddingRight()) - getPaddingLeft();
        boolean z6 = H0.f11056a;
        boolean z7 = getLayoutDirection() == 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C1607k c1607k = (C1607k) childAt.getLayoutParams();
                if (c1607k.f11163a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i14)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z7) {
                        i9 = getPaddingLeft() + ((LinearLayout.LayoutParams) c1607k).leftMargin;
                        width = i9 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c1607k).rightMargin;
                        i9 = width - measuredWidth;
                    }
                    int i15 = i10 - (measuredHeight / 2);
                    childAt.layout(i9, i15, width, measuredHeight + i15);
                    paddingRight -= measuredWidth;
                    i12 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1607k).leftMargin) + ((LinearLayout.LayoutParams) c1607k).rightMargin;
                    j(i14);
                    i13++;
                }
            }
        }
        if (childCount == 1 && i12 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i16 = (i11 / 2) - (measuredWidth2 / 2);
            int i17 = i10 - (measuredHeight2 / 2);
            childAt2.layout(i16, i17, measuredWidth2 + i16, measuredHeight2 + i17);
            return;
        }
        int i18 = i13 - (i12 ^ 1);
        int max = Math.max(0, i18 > 0 ? paddingRight / i18 : 0);
        if (z7) {
            int width2 = getWidth() - getPaddingRight();
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt3 = getChildAt(i19);
                C1607k c1607k2 = (C1607k) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1607k2.f11163a) {
                    int i20 = width2 - ((LinearLayout.LayoutParams) c1607k2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i21 = i10 - (measuredHeight3 / 2);
                    childAt3.layout(i20 - measuredWidth3, i21, i20, measuredHeight3 + i21);
                    width2 = i20 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c1607k2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt4 = getChildAt(i22);
            C1607k c1607k3 = (C1607k) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1607k3.f11163a) {
                int i23 = paddingLeft + ((LinearLayout.LayoutParams) c1607k3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i24 = i10 - (measuredHeight4 / 2);
                childAt4.layout(i23, i24, i23 + measuredWidth4, measuredHeight4 + i24);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) c1607k3).rightMargin + max + i23;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v40 */
    @Override // n.V, android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7;
        int i8;
        ?? r11;
        int i9;
        int i10;
        MenuC1570i menuC1570i;
        boolean z2 = this.p0;
        boolean z6 = View.MeasureSpec.getMode(i5) == 1073741824;
        this.p0 = z6;
        if (z2 != z6) {
            this.q0 = 0;
        }
        int size = View.MeasureSpec.getSize(i5);
        if (this.p0 && (menuC1570i = this.f5400k0) != null && size != this.q0) {
            this.q0 = size;
            menuC1570i.o(true);
        }
        int childCount = getChildCount();
        if (!this.p0 || childCount <= 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                C1607k c1607k = (C1607k) getChildAt(i11).getLayoutParams();
                ((LinearLayout.LayoutParams) c1607k).rightMargin = 0;
                ((LinearLayout.LayoutParams) c1607k).leftMargin = 0;
            }
            super.onMeasure(i5, i6);
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i5);
        int size3 = View.MeasureSpec.getSize(i6);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, paddingBottom, -2);
        int i12 = size2 - paddingRight;
        int i13 = this.f5404r0;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (i14 == 0) {
            setMeasuredDimension(i12, 0);
            return;
        }
        int i16 = (i15 / i14) + i13;
        int childCount2 = getChildCount();
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        boolean z7 = false;
        int i21 = 0;
        long j = 0;
        while (true) {
            i7 = this.f5405s0;
            if (i20 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i20);
            int i22 = size3;
            int i23 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i9 = i16;
            } else {
                boolean z8 = childAt instanceof ActionMenuItemView;
                i18++;
                if (z8) {
                    childAt.setPadding(i7, 0, i7, 0);
                }
                C1607k c1607k2 = (C1607k) childAt.getLayoutParams();
                c1607k2.f11168f = false;
                c1607k2.f11165c = 0;
                c1607k2.f11164b = 0;
                c1607k2.f11166d = false;
                ((LinearLayout.LayoutParams) c1607k2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c1607k2).rightMargin = 0;
                c1607k2.f11167e = z8 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i24 = c1607k2.f11163a ? 1 : i14;
                C1607k c1607k3 = (C1607k) childAt.getLayoutParams();
                int i25 = i14;
                i9 = i16;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i23, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z8 ? (ActionMenuItemView) childAt : null;
                boolean z9 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z10 = z9;
                if (i24 <= 0 || (z9 && i24 < 2)) {
                    i10 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i9 * i24, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i10 = measuredWidth / i9;
                    if (measuredWidth % i9 != 0) {
                        i10++;
                    }
                    if (z10 && i10 < 2) {
                        i10 = 2;
                    }
                }
                c1607k3.f11166d = !c1607k3.f11163a && z10;
                c1607k3.f11164b = i10;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10 * i9, 1073741824), makeMeasureSpec);
                i19 = Math.max(i19, i10);
                if (c1607k2.f11166d) {
                    i21++;
                }
                if (c1607k2.f11163a) {
                    z7 = true;
                }
                i14 = i25 - i10;
                i17 = Math.max(i17, childAt.getMeasuredHeight());
                if (i10 == 1) {
                    j |= 1 << i20;
                }
            }
            i20++;
            size3 = i22;
            paddingBottom = i23;
            i16 = i9;
        }
        int i26 = size3;
        int i27 = i14;
        int i28 = i16;
        boolean z11 = z7 && i18 == 2;
        int i29 = i27;
        boolean z12 = false;
        while (i21 > 0 && i29 > 0) {
            int i30 = Integer.MAX_VALUE;
            long j6 = 0;
            int i31 = 0;
            int i32 = 0;
            while (i32 < childCount2) {
                boolean z13 = z11;
                C1607k c1607k4 = (C1607k) getChildAt(i32).getLayoutParams();
                int i33 = i17;
                if (c1607k4.f11166d) {
                    int i34 = c1607k4.f11164b;
                    if (i34 < i30) {
                        j6 = 1 << i32;
                        i30 = i34;
                        i31 = 1;
                    } else if (i34 == i30) {
                        j6 |= 1 << i32;
                        i31++;
                    }
                }
                i32++;
                i17 = i33;
                z11 = z13;
            }
            boolean z14 = z11;
            i8 = i17;
            j |= j6;
            if (i31 > i29) {
                break;
            }
            int i35 = i30 + 1;
            int i36 = 0;
            while (i36 < childCount2) {
                View childAt2 = getChildAt(i36);
                C1607k c1607k5 = (C1607k) childAt2.getLayoutParams();
                boolean z15 = z7;
                long j7 = 1 << i36;
                if ((j6 & j7) != 0) {
                    if (z14 && c1607k5.f11167e) {
                        r11 = 1;
                        r11 = 1;
                        if (i29 == 1) {
                            childAt2.setPadding(i7 + i28, 0, i7, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c1607k5.f11164b += r11;
                    c1607k5.f11168f = r11;
                    i29--;
                } else if (c1607k5.f11164b == i35) {
                    j |= j7;
                }
                i36++;
                z7 = z15;
            }
            i17 = i8;
            z11 = z14;
            z12 = true;
        }
        i8 = i17;
        boolean z16 = !z7 && i18 == 1;
        if (i29 > 0 && j != 0 && (i29 < i18 - 1 || z16 || i19 > 1)) {
            float bitCount = Long.bitCount(j);
            if (!z16) {
                if ((j & 1) != 0 && !((C1607k) getChildAt(0).getLayoutParams()).f11167e) {
                    bitCount -= 0.5f;
                }
                int i37 = childCount2 - 1;
                if ((j & (1 << i37)) != 0 && !((C1607k) getChildAt(i37).getLayoutParams()).f11167e) {
                    bitCount -= 0.5f;
                }
            }
            int i38 = bitCount > 0.0f ? (int) ((i29 * i28) / bitCount) : 0;
            boolean z17 = z12;
            for (int i39 = 0; i39 < childCount2; i39++) {
                if ((j & (1 << i39)) != 0) {
                    View childAt3 = getChildAt(i39);
                    C1607k c1607k6 = (C1607k) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c1607k6.f11165c = i38;
                        c1607k6.f11168f = true;
                        if (i39 == 0 && !c1607k6.f11167e) {
                            ((LinearLayout.LayoutParams) c1607k6).leftMargin = (-i38) / 2;
                        }
                        z17 = true;
                    } else if (c1607k6.f11163a) {
                        c1607k6.f11165c = i38;
                        c1607k6.f11168f = true;
                        ((LinearLayout.LayoutParams) c1607k6).rightMargin = (-i38) / 2;
                        z17 = true;
                    } else {
                        if (i39 != 0) {
                            ((LinearLayout.LayoutParams) c1607k6).leftMargin = i38 / 2;
                        }
                        if (i39 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c1607k6).rightMargin = i38 / 2;
                        }
                    }
                }
            }
            z12 = z17;
        }
        if (z12) {
            for (int i40 = 0; i40 < childCount2; i40++) {
                View childAt4 = getChildAt(i40);
                C1607k c1607k7 = (C1607k) childAt4.getLayoutParams();
                if (c1607k7.f11168f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1607k7.f11164b * i28) + c1607k7.f11165c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i12, mode != 1073741824 ? i8 : i26);
    }

    public void setExpandedActionViewsExclusive(boolean z2) {
        this.f5402n0.f11156h0 = z2;
    }

    public void setOnMenuItemClickListener(InterfaceC1608l interfaceC1608l) {
        this.f5406t0 = interfaceC1608l;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C1605i c1605i = this.f5402n0;
        C1603h c1603h = c1605i.f11148Z;
        if (c1603h != null) {
            c1603h.setImageDrawable(drawable);
        } else {
            c1605i.f11150b0 = true;
            c1605i.f11149a0 = drawable;
        }
    }

    public void setOverflowReserved(boolean z2) {
    }

    public void setPopupTheme(int i5) {
        if (this.m0 != i5) {
            this.m0 = i5;
            if (i5 == 0) {
                this.f5401l0 = getContext();
            } else {
                this.f5401l0 = new ContextThemeWrapper(getContext(), i5);
            }
        }
    }

    public void setPresenter(C1605i c1605i) {
        this.f5402n0 = c1605i;
        c1605i.f11147Y = this;
        this.f5400k0 = c1605i.f11143U;
    }

    @Override // n.V, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1607k(getContext(), attributeSet);
    }
}
