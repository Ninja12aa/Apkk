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
import io.flutter.plugin.editing.a;
import io.flutter.plugins.googlemaps.r;
import m.g;
import m.h;
import m.i;
import n.C1421g;
import n.C1425i;
import n.C1427j;
import n.C1431l;
import n.InterfaceC1429k;
import n.InterfaceC1432m;
import n.K0;
import n.U;
import n.V;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ActionMenuView extends V implements g {

    /* renamed from: l0, reason: collision with root package name */
    public h f5630l0;

    /* renamed from: m0, reason: collision with root package name */
    public Context f5631m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f5632n0;

    /* renamed from: o0, reason: collision with root package name */
    public C1427j f5633o0;

    /* renamed from: p0, reason: collision with root package name */
    public r f5634p0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f5635q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f5636r0;

    /* renamed from: s0, reason: collision with root package name */
    public final int f5637s0;
    public final int t0;

    /* renamed from: u0, reason: collision with root package name */
    public InterfaceC1432m f5638u0;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f5637s0 = (int) (56.0f * f2);
        this.t0 = (int) (f2 * 4.0f);
        this.f5631m0 = context;
        this.f5632n0 = 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, n.l] */
    public static C1431l h() {
        ?? layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.f11971a = false;
        ((LinearLayout.LayoutParams) layoutParams).gravity = 16;
        return layoutParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.widget.LinearLayout$LayoutParams, n.l] */
    public static C1431l i(ViewGroup.LayoutParams layoutParams) {
        C1431l c1431l;
        if (layoutParams != null) {
            if (layoutParams instanceof C1431l) {
                C1431l c1431l2 = (C1431l) layoutParams;
                ?? layoutParams2 = new LinearLayout.LayoutParams((ViewGroup.LayoutParams) c1431l2);
                layoutParams2.f11971a = c1431l2.f11971a;
                c1431l = layoutParams2;
            } else {
                c1431l = new LinearLayout.LayoutParams(layoutParams);
            }
            if (((LinearLayout.LayoutParams) c1431l).gravity <= 0) {
                ((LinearLayout.LayoutParams) c1431l).gravity = 16;
            }
            return c1431l;
        }
        return h();
    }

    @Override // m.g
    public final boolean a(i iVar) {
        return this.f5630l0.p(iVar, null, 0);
    }

    @Override // n.V, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1431l;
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

    /* JADX WARN: Type inference failed for: r0v0, types: [n.U, android.widget.LinearLayout$LayoutParams] */
    @Override // n.V
    /* renamed from: e */
    public final U generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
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

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, m.m] */
    public Menu getMenu() {
        if (this.f5630l0 == null) {
            Context context = getContext();
            h hVar = new h(context);
            this.f5630l0 = hVar;
            hVar.f11628e = new a(8, this);
            C1427j c1427j = new C1427j(context);
            this.f5633o0 = c1427j;
            c1427j.f11952d0 = true;
            c1427j.f11953e0 = true;
            c1427j.f11946X = new Object();
            this.f5630l0.b(c1427j, this.f5631m0);
            C1427j c1427j2 = this.f5633o0;
            c1427j2.f11948Z = this;
            this.f5630l0 = c1427j2.f11944M;
        }
        return this.f5630l0;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1427j c1427j = this.f5633o0;
        C1425i c1425i = c1427j.f11949a0;
        if (c1425i != null) {
            return c1425i.getDrawable();
        }
        if (c1427j.f11951c0) {
            return c1427j.f11950b0;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f5632n0;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i6) {
        boolean z3 = false;
        if (i6 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i6 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i6);
        if (i6 < getChildCount() && (childAt instanceof InterfaceC1429k)) {
            z3 = ((InterfaceC1429k) childAt).b();
        }
        if (i6 > 0 && (childAt2 instanceof InterfaceC1429k)) {
            return ((InterfaceC1429k) childAt2).c() | z3;
        }
        return z3;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1427j c1427j = this.f5633o0;
        if (c1427j != null) {
            c1427j.c();
            C1421g c1421g = this.f5633o0.f11958k0;
            if (c1421g != null && c1421g.b()) {
                this.f5633o0.d();
                this.f5633o0.i();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1427j c1427j = this.f5633o0;
        if (c1427j != null) {
            c1427j.d();
            C1421g c1421g = c1427j.f11959l0;
            if (c1421g != null && c1421g.b()) {
                c1421g.f11680i.dismiss();
            }
        }
    }

    @Override // n.V, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        boolean z4;
        int i10;
        int width;
        int i11;
        if (!this.f5635q0) {
            super.onLayout(z3, i6, i7, i8, i9);
            return;
        }
        int childCount = getChildCount();
        int i12 = (i9 - i7) / 2;
        int dividerWidth = getDividerWidth();
        int i13 = i8 - i6;
        int paddingRight = (i13 - getPaddingRight()) - getPaddingLeft();
        boolean z6 = K0.f11864a;
        if (getLayoutDirection() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                C1431l c1431l = (C1431l) childAt.getLayoutParams();
                if (c1431l.f11971a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i16)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z4) {
                        i11 = getPaddingLeft() + ((LinearLayout.LayoutParams) c1431l).leftMargin;
                        width = i11 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c1431l).rightMargin;
                        i11 = width - measuredWidth;
                    }
                    int i17 = i12 - (measuredHeight / 2);
                    childAt.layout(i11, i17, width, measuredHeight + i17);
                    paddingRight -= measuredWidth;
                    i14 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1431l).leftMargin) + ((LinearLayout.LayoutParams) c1431l).rightMargin;
                    j(i16);
                    i15++;
                }
            }
        }
        if (childCount == 1 && i14 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i18 = (i13 / 2) - (measuredWidth2 / 2);
            int i19 = i12 - (measuredHeight2 / 2);
            childAt2.layout(i18, i19, measuredWidth2 + i18, measuredHeight2 + i19);
            return;
        }
        int i20 = i15 - (i14 ^ 1);
        if (i20 > 0) {
            i10 = paddingRight / i20;
        } else {
            i10 = 0;
        }
        int max = Math.max(0, i10);
        if (z4) {
            int width2 = getWidth() - getPaddingRight();
            for (int i21 = 0; i21 < childCount; i21++) {
                View childAt3 = getChildAt(i21);
                C1431l c1431l2 = (C1431l) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1431l2.f11971a) {
                    int i22 = width2 - ((LinearLayout.LayoutParams) c1431l2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i23 = i12 - (measuredHeight3 / 2);
                    childAt3.layout(i22 - measuredWidth3, i23, i22, measuredHeight3 + i23);
                    width2 = i22 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c1431l2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt4 = getChildAt(i24);
            C1431l c1431l3 = (C1431l) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1431l3.f11971a) {
                int i25 = paddingLeft + ((LinearLayout.LayoutParams) c1431l3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i26 = i12 - (measuredHeight4 / 2);
                childAt4.layout(i25, i26, i25 + measuredWidth4, measuredHeight4 + i26);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) c1431l3).rightMargin + max + i25;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // n.V, android.view.View
    public final void onMeasure(int i6, int i7) {
        boolean z3;
        int i8;
        boolean z4;
        int i9;
        boolean z6;
        int i10;
        int i11;
        ?? r11;
        boolean z7;
        int i12;
        int i13;
        ActionMenuItemView actionMenuItemView;
        boolean z8;
        int i14;
        boolean z9;
        h hVar;
        boolean z10 = this.f5635q0;
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f5635q0 = z3;
        if (z10 != z3) {
            this.f5636r0 = 0;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (this.f5635q0 && (hVar = this.f5630l0) != null && size != this.f5636r0) {
            this.f5636r0 = size;
            hVar.o(true);
        }
        int childCount = getChildCount();
        if (this.f5635q0 && childCount > 0) {
            int mode = View.MeasureSpec.getMode(i7);
            int size2 = View.MeasureSpec.getSize(i6);
            int size3 = View.MeasureSpec.getSize(i7);
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, paddingBottom, -2);
            int i15 = size2 - paddingRight;
            int i16 = this.f5637s0;
            int i17 = i15 / i16;
            int i18 = i15 % i16;
            if (i17 == 0) {
                setMeasuredDimension(i15, 0);
                return;
            }
            int i19 = (i18 / i17) + i16;
            int childCount2 = getChildCount();
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            boolean z11 = false;
            int i24 = 0;
            long j = 0;
            while (true) {
                i8 = this.t0;
                if (i23 >= childCount2) {
                    break;
                }
                View childAt = getChildAt(i23);
                int i25 = size3;
                int i26 = paddingBottom;
                if (childAt.getVisibility() == 8) {
                    i13 = i19;
                } else {
                    boolean z12 = childAt instanceof ActionMenuItemView;
                    i21++;
                    if (z12) {
                        childAt.setPadding(i8, 0, i8, 0);
                    }
                    C1431l c1431l = (C1431l) childAt.getLayoutParams();
                    c1431l.f11976f = false;
                    c1431l.f11973c = 0;
                    c1431l.f11972b = 0;
                    c1431l.f11974d = false;
                    ((LinearLayout.LayoutParams) c1431l).leftMargin = 0;
                    ((LinearLayout.LayoutParams) c1431l).rightMargin = 0;
                    if (z12 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText())) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    c1431l.f11975e = z7;
                    if (c1431l.f11971a) {
                        i12 = 1;
                    } else {
                        i12 = i17;
                    }
                    C1431l c1431l2 = (C1431l) childAt.getLayoutParams();
                    int i27 = i17;
                    i13 = i19;
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i26, View.MeasureSpec.getMode(childMeasureSpec));
                    if (z12) {
                        actionMenuItemView = (ActionMenuItemView) childAt;
                    } else {
                        actionMenuItemView = null;
                    }
                    if (actionMenuItemView != null && !TextUtils.isEmpty(actionMenuItemView.getText())) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z13 = z8;
                    if (i12 > 0 && (!z8 || i12 >= 2)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i13 * i12, Integer.MIN_VALUE), makeMeasureSpec);
                        int measuredWidth = childAt.getMeasuredWidth();
                        i14 = measuredWidth / i13;
                        if (measuredWidth % i13 != 0) {
                            i14++;
                        }
                        if (z13 && i14 < 2) {
                            i14 = 2;
                        }
                    } else {
                        i14 = 0;
                    }
                    if (!c1431l2.f11971a && z13) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    c1431l2.f11974d = z9;
                    c1431l2.f11972b = i14;
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i14 * i13, 1073741824), makeMeasureSpec);
                    i22 = Math.max(i22, i14);
                    if (c1431l.f11974d) {
                        i24++;
                    }
                    if (c1431l.f11971a) {
                        z11 = true;
                    }
                    i17 = i27 - i14;
                    i20 = Math.max(i20, childAt.getMeasuredHeight());
                    if (i14 == 1) {
                        j |= 1 << i23;
                    }
                }
                i23++;
                size3 = i25;
                paddingBottom = i26;
                i19 = i13;
            }
            int i28 = size3;
            int i29 = i17;
            int i30 = i19;
            if (z11 && i21 == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i31 = i29;
            boolean z14 = false;
            while (i24 > 0 && i31 > 0) {
                int i32 = Integer.MAX_VALUE;
                long j6 = 0;
                int i33 = 0;
                int i34 = 0;
                while (i34 < childCount2) {
                    int i35 = i20;
                    C1431l c1431l3 = (C1431l) getChildAt(i34).getLayoutParams();
                    boolean z15 = z4;
                    if (c1431l3.f11974d) {
                        int i36 = c1431l3.f11972b;
                        if (i36 < i32) {
                            j6 = 1 << i34;
                            i32 = i36;
                            i33 = 1;
                        } else if (i36 == i32) {
                            j6 |= 1 << i34;
                            i33++;
                        }
                    }
                    i34++;
                    z4 = z15;
                    i20 = i35;
                }
                i9 = i20;
                boolean z16 = z4;
                j |= j6;
                if (i33 > i31) {
                    break;
                }
                int i37 = i32 + 1;
                int i38 = 0;
                while (i38 < childCount2) {
                    View childAt2 = getChildAt(i38);
                    C1431l c1431l4 = (C1431l) childAt2.getLayoutParams();
                    boolean z17 = z11;
                    long j7 = 1 << i38;
                    if ((j6 & j7) == 0) {
                        if (c1431l4.f11972b == i37) {
                            j |= j7;
                        }
                    } else {
                        if (z16 && c1431l4.f11975e) {
                            r11 = 1;
                            r11 = 1;
                            if (i31 == 1) {
                                childAt2.setPadding(i8 + i30, 0, i8, 0);
                            }
                        } else {
                            r11 = 1;
                        }
                        c1431l4.f11972b += r11;
                        c1431l4.f11976f = r11;
                        i31--;
                    }
                    i38++;
                    z11 = z17;
                }
                z4 = z16;
                i20 = i9;
                z14 = true;
            }
            i9 = i20;
            if (!z11 && i21 == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (i31 > 0 && j != 0 && (i31 < i21 - 1 || z6 || i22 > 1)) {
                float bitCount = Long.bitCount(j);
                if (!z6) {
                    if ((j & 1) != 0 && !((C1431l) getChildAt(0).getLayoutParams()).f11975e) {
                        bitCount -= 0.5f;
                    }
                    int i39 = childCount2 - 1;
                    if ((j & (1 << i39)) != 0 && !((C1431l) getChildAt(i39).getLayoutParams()).f11975e) {
                        bitCount -= 0.5f;
                    }
                }
                if (bitCount > 0.0f) {
                    i11 = (int) ((i31 * i30) / bitCount);
                } else {
                    i11 = 0;
                }
                boolean z18 = z14;
                for (int i40 = 0; i40 < childCount2; i40++) {
                    if ((j & (1 << i40)) != 0) {
                        View childAt3 = getChildAt(i40);
                        C1431l c1431l5 = (C1431l) childAt3.getLayoutParams();
                        if (childAt3 instanceof ActionMenuItemView) {
                            c1431l5.f11973c = i11;
                            c1431l5.f11976f = true;
                            if (i40 == 0 && !c1431l5.f11975e) {
                                ((LinearLayout.LayoutParams) c1431l5).leftMargin = (-i11) / 2;
                            }
                            z18 = true;
                        } else if (c1431l5.f11971a) {
                            c1431l5.f11973c = i11;
                            c1431l5.f11976f = true;
                            ((LinearLayout.LayoutParams) c1431l5).rightMargin = (-i11) / 2;
                            z18 = true;
                        } else {
                            if (i40 != 0) {
                                ((LinearLayout.LayoutParams) c1431l5).leftMargin = i11 / 2;
                            }
                            if (i40 != childCount2 - 1) {
                                ((LinearLayout.LayoutParams) c1431l5).rightMargin = i11 / 2;
                            }
                        }
                    }
                }
                z14 = z18;
            }
            if (z14) {
                for (int i41 = 0; i41 < childCount2; i41++) {
                    View childAt4 = getChildAt(i41);
                    C1431l c1431l6 = (C1431l) childAt4.getLayoutParams();
                    if (c1431l6.f11976f) {
                        childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1431l6.f11972b * i30) + c1431l6.f11973c, 1073741824), childMeasureSpec);
                    }
                }
            }
            if (mode != 1073741824) {
                i10 = i9;
            } else {
                i10 = i28;
            }
            setMeasuredDimension(i15, i10);
            return;
        }
        for (int i42 = 0; i42 < childCount; i42++) {
            C1431l c1431l7 = (C1431l) getChildAt(i42).getLayoutParams();
            ((LinearLayout.LayoutParams) c1431l7).rightMargin = 0;
            ((LinearLayout.LayoutParams) c1431l7).leftMargin = 0;
        }
        super.onMeasure(i6, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z3) {
        this.f5633o0.f11956i0 = z3;
    }

    public void setOnMenuItemClickListener(InterfaceC1432m interfaceC1432m) {
        this.f5638u0 = interfaceC1432m;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C1427j c1427j = this.f5633o0;
        C1425i c1425i = c1427j.f11949a0;
        if (c1425i != null) {
            c1425i.setImageDrawable(drawable);
        } else {
            c1427j.f11951c0 = true;
            c1427j.f11950b0 = drawable;
        }
    }

    public void setPopupTheme(int i6) {
        if (this.f5632n0 != i6) {
            this.f5632n0 = i6;
            if (i6 == 0) {
                this.f5631m0 = getContext();
            } else {
                this.f5631m0 = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setPresenter(C1427j c1427j) {
        this.f5633o0 = c1427j;
        c1427j.f11948Z = this;
        this.f5630l0 = c1427j.f11944M;
    }

    @Override // n.V, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    public void setOverflowReserved(boolean z3) {
    }
}
