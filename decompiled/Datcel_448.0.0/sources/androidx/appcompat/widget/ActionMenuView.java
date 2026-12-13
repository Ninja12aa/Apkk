package androidx.appcompat.widget;

import a7.C0363a;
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
import com.google.android.gms.common.api.f;
import p.k;
import p.l;
import p.n;
import p.z;
import q.AbstractC1146x0;
import q.C1112g;
import q.C1118j;
import q.C1120k;
import q.C1124m;
import q.C1126n;
import q.C1144w0;
import q.InterfaceC1122l;
import q.InterfaceC1128o;
import q.j1;

/* loaded from: classes.dex */
public class ActionMenuView extends AbstractC1146x0 implements k, z {

    /* renamed from: C, reason: collision with root package name */
    public l f8641C;

    /* renamed from: D, reason: collision with root package name */
    public Context f8642D;

    /* renamed from: E, reason: collision with root package name */
    public int f8643E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f8644F;

    /* renamed from: G, reason: collision with root package name */
    public C1120k f8645G;

    /* renamed from: H, reason: collision with root package name */
    public C0363a f8646H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f8647I;

    /* renamed from: J, reason: collision with root package name */
    public int f8648J;

    /* renamed from: K, reason: collision with root package name */
    public final int f8649K;

    /* renamed from: L, reason: collision with root package name */
    public final int f8650L;

    /* renamed from: M, reason: collision with root package name */
    public InterfaceC1128o f8651M;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f9 = context.getResources().getDisplayMetrics().density;
        this.f8649K = (int) (56.0f * f9);
        this.f8650L = (int) (f9 * 4.0f);
        this.f8642D = context;
        this.f8643E = 0;
    }

    public static C1126n j() {
        C1126n c1126n = new C1126n(-2, -2);
        c1126n.f15335a = false;
        ((LinearLayout.LayoutParams) c1126n).gravity = 16;
        return c1126n;
    }

    public static C1126n k(ViewGroup.LayoutParams layoutParams) {
        C1126n c1126n;
        if (layoutParams == null) {
            return j();
        }
        if (layoutParams instanceof C1126n) {
            C1126n c1126n2 = (C1126n) layoutParams;
            c1126n = new C1126n(c1126n2);
            c1126n.f15335a = c1126n2.f15335a;
        } else {
            c1126n = new C1126n(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c1126n).gravity <= 0) {
            ((LinearLayout.LayoutParams) c1126n).gravity = 16;
        }
        return c1126n;
    }

    @Override // p.z
    public final void a(l lVar) {
        this.f8641C = lVar;
    }

    @Override // p.k
    public final boolean c(n nVar) {
        return this.f8641C.q(nVar, null, 0);
    }

    @Override // q.AbstractC1146x0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1126n;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // q.AbstractC1146x0
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C1144w0 generateDefaultLayoutParams() {
        return j();
    }

    @Override // q.AbstractC1146x0
    /* renamed from: g */
    public final C1144w0 generateLayoutParams(AttributeSet attributeSet) {
        return new C1126n(getContext(), attributeSet);
    }

    @Override // q.AbstractC1146x0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return j();
    }

    @Override // q.AbstractC1146x0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public Menu getMenu() {
        if (this.f8641C == null) {
            Context context = getContext();
            l lVar = new l(context);
            this.f8641C = lVar;
            lVar.f14829e = new C0363a(this, 20);
            C1120k c1120k = new C1120k(context);
            this.f8645G = c1120k;
            c1120k.f15324y = true;
            c1120k.f15325z = true;
            c1120k.f15317e = new C1124m();
            this.f8641C.b(c1120k, this.f8642D);
            C1120k c1120k2 = this.f8645G;
            c1120k2.f15320u = this;
            this.f8641C = c1120k2.f15315c;
        }
        return this.f8641C;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1120k c1120k = this.f8645G;
        C1118j c1118j = c1120k.f15321v;
        if (c1118j != null) {
            return c1118j.getDrawable();
        }
        if (c1120k.f15323x) {
            return c1120k.f15322w;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f8643E;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // q.AbstractC1146x0
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ C1144w0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public final boolean l(int i9) {
        boolean z8 = false;
        if (i9 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i9 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i9);
        if (i9 < getChildCount() && (childAt instanceof InterfaceC1122l)) {
            z8 = ((InterfaceC1122l) childAt).a();
        }
        return (i9 <= 0 || !(childAt2 instanceof InterfaceC1122l)) ? z8 : ((InterfaceC1122l) childAt2).c() | z8;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1120k c1120k = this.f8645G;
        if (c1120k != null) {
            c1120k.d();
            if (this.f8645G.f()) {
                this.f8645G.c();
                this.f8645G.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1120k c1120k = this.f8645G;
        if (c1120k != null) {
            c1120k.c();
            C1112g c1112g = c1120k.f15309G;
            if (c1112g == null || !c1112g.b()) {
                return;
            }
            c1112g.f14889i.dismiss();
        }
    }

    @Override // q.AbstractC1146x0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        int width;
        int i13;
        if (!this.f8647I) {
            super.onLayout(z8, i9, i10, i11, i12);
            return;
        }
        int childCount = getChildCount();
        int i14 = (i12 - i10) / 2;
        int dividerWidth = getDividerWidth();
        int i15 = i11 - i9;
        int paddingRight = (i15 - getPaddingRight()) - getPaddingLeft();
        boolean z9 = j1.f15300a;
        boolean z10 = getLayoutDirection() == 1;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                C1126n c1126n = (C1126n) childAt.getLayoutParams();
                if (c1126n.f15335a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (l(i18)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z10) {
                        i13 = getPaddingLeft() + ((LinearLayout.LayoutParams) c1126n).leftMargin;
                        width = i13 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c1126n).rightMargin;
                        i13 = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(i13, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1126n).leftMargin) + ((LinearLayout.LayoutParams) c1126n).rightMargin;
                    l(i18);
                    i17++;
                }
            }
        }
        if (childCount == 1 && i16 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i20 = (i15 / 2) - (measuredWidth2 / 2);
            int i21 = i14 - (measuredHeight2 / 2);
            childAt2.layout(i20, i21, measuredWidth2 + i20, measuredHeight2 + i21);
            return;
        }
        int i22 = i17 - (i16 ^ 1);
        int max = Math.max(0, i22 > 0 ? paddingRight / i22 : 0);
        if (z10) {
            int width2 = getWidth() - getPaddingRight();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt3 = getChildAt(i23);
                C1126n c1126n2 = (C1126n) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1126n2.f15335a) {
                    int i24 = width2 - ((LinearLayout.LayoutParams) c1126n2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c1126n2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            C1126n c1126n3 = (C1126n) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1126n3.f15335a) {
                int i27 = paddingLeft + ((LinearLayout.LayoutParams) c1126n3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) c1126n3).rightMargin + max + i27;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v40 */
    @Override // q.AbstractC1146x0, android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11;
        int i12;
        ?? r11;
        int i13;
        int i14;
        l lVar;
        boolean z8 = this.f8647I;
        boolean z9 = View.MeasureSpec.getMode(i9) == 1073741824;
        this.f8647I = z9;
        if (z8 != z9) {
            this.f8648J = 0;
        }
        int size = View.MeasureSpec.getSize(i9);
        if (this.f8647I && (lVar = this.f8641C) != null && size != this.f8648J) {
            this.f8648J = size;
            lVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f8647I || childCount <= 0) {
            for (int i15 = 0; i15 < childCount; i15++) {
                C1126n c1126n = (C1126n) getChildAt(i15).getLayoutParams();
                ((LinearLayout.LayoutParams) c1126n).rightMargin = 0;
                ((LinearLayout.LayoutParams) c1126n).leftMargin = 0;
            }
            super.onMeasure(i9, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i9);
        int size3 = View.MeasureSpec.getSize(i10);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, paddingBottom, -2);
        int i16 = size2 - paddingRight;
        int i17 = this.f8649K;
        int i18 = i16 / i17;
        int i19 = i16 % i17;
        if (i18 == 0) {
            setMeasuredDimension(i16, 0);
            return;
        }
        int i20 = (i19 / i18) + i17;
        int childCount2 = getChildCount();
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        boolean z10 = false;
        int i25 = 0;
        long j9 = 0;
        while (true) {
            i11 = this.f8650L;
            if (i24 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i24);
            int i26 = size3;
            int i27 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i13 = i20;
            } else {
                boolean z11 = childAt instanceof ActionMenuItemView;
                i22++;
                if (z11) {
                    childAt.setPadding(i11, 0, i11, 0);
                }
                C1126n c1126n2 = (C1126n) childAt.getLayoutParams();
                c1126n2.f15340f = false;
                c1126n2.f15337c = 0;
                c1126n2.f15336b = 0;
                c1126n2.f15338d = false;
                ((LinearLayout.LayoutParams) c1126n2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c1126n2).rightMargin = 0;
                c1126n2.f15339e = z11 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i28 = c1126n2.f15335a ? 1 : i18;
                C1126n c1126n3 = (C1126n) childAt.getLayoutParams();
                int i29 = i18;
                i13 = i20;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i27, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z11 ? (ActionMenuItemView) childAt : null;
                boolean z12 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z13 = z12;
                if (i28 <= 0 || (z12 && i28 < 2)) {
                    i14 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i13 * i28, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i14 = measuredWidth / i13;
                    if (measuredWidth % i13 != 0) {
                        i14++;
                    }
                    if (z13 && i14 < 2) {
                        i14 = 2;
                    }
                }
                c1126n3.f15338d = !c1126n3.f15335a && z13;
                c1126n3.f15336b = i14;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14 * i13, 1073741824), makeMeasureSpec);
                i23 = Math.max(i23, i14);
                if (c1126n2.f15338d) {
                    i25++;
                }
                if (c1126n2.f15335a) {
                    z10 = true;
                }
                i18 = i29 - i14;
                i21 = Math.max(i21, childAt.getMeasuredHeight());
                if (i14 == 1) {
                    j9 |= 1 << i24;
                }
            }
            i24++;
            size3 = i26;
            paddingBottom = i27;
            i20 = i13;
        }
        int i30 = size3;
        int i31 = i18;
        int i32 = i20;
        boolean z14 = z10 && i22 == 2;
        int i33 = i31;
        boolean z15 = false;
        while (i25 > 0 && i33 > 0) {
            int i34 = f.API_PRIORITY_OTHER;
            long j10 = 0;
            int i35 = 0;
            int i36 = 0;
            while (i36 < childCount2) {
                boolean z16 = z14;
                C1126n c1126n4 = (C1126n) getChildAt(i36).getLayoutParams();
                int i37 = i21;
                if (c1126n4.f15338d) {
                    int i38 = c1126n4.f15336b;
                    if (i38 < i34) {
                        j10 = 1 << i36;
                        i34 = i38;
                        i35 = 1;
                    } else if (i38 == i34) {
                        j10 |= 1 << i36;
                        i35++;
                    }
                }
                i36++;
                i21 = i37;
                z14 = z16;
            }
            boolean z17 = z14;
            i12 = i21;
            j9 |= j10;
            if (i35 > i33) {
                break;
            }
            int i39 = i34 + 1;
            int i40 = 0;
            while (i40 < childCount2) {
                View childAt2 = getChildAt(i40);
                C1126n c1126n5 = (C1126n) childAt2.getLayoutParams();
                boolean z18 = z10;
                long j11 = 1 << i40;
                if ((j10 & j11) != 0) {
                    if (z17 && c1126n5.f15339e) {
                        r11 = 1;
                        r11 = 1;
                        if (i33 == 1) {
                            childAt2.setPadding(i11 + i32, 0, i11, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c1126n5.f15336b += r11;
                    c1126n5.f15340f = r11;
                    i33--;
                } else if (c1126n5.f15336b == i39) {
                    j9 |= j11;
                }
                i40++;
                z10 = z18;
            }
            i21 = i12;
            z14 = z17;
            z15 = true;
        }
        i12 = i21;
        boolean z19 = !z10 && i22 == 1;
        if (i33 > 0 && j9 != 0 && (i33 < i22 - 1 || z19 || i23 > 1)) {
            float bitCount = Long.bitCount(j9);
            if (!z19) {
                if ((j9 & 1) != 0 && !((C1126n) getChildAt(0).getLayoutParams()).f15339e) {
                    bitCount -= 0.5f;
                }
                int i41 = childCount2 - 1;
                if ((j9 & (1 << i41)) != 0 && !((C1126n) getChildAt(i41).getLayoutParams()).f15339e) {
                    bitCount -= 0.5f;
                }
            }
            int i42 = bitCount > 0.0f ? (int) ((i33 * i32) / bitCount) : 0;
            boolean z20 = z15;
            for (int i43 = 0; i43 < childCount2; i43++) {
                if ((j9 & (1 << i43)) != 0) {
                    View childAt3 = getChildAt(i43);
                    C1126n c1126n6 = (C1126n) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c1126n6.f15337c = i42;
                        c1126n6.f15340f = true;
                        if (i43 == 0 && !c1126n6.f15339e) {
                            ((LinearLayout.LayoutParams) c1126n6).leftMargin = (-i42) / 2;
                        }
                        z20 = true;
                    } else if (c1126n6.f15335a) {
                        c1126n6.f15337c = i42;
                        c1126n6.f15340f = true;
                        ((LinearLayout.LayoutParams) c1126n6).rightMargin = (-i42) / 2;
                        z20 = true;
                    } else {
                        if (i43 != 0) {
                            ((LinearLayout.LayoutParams) c1126n6).leftMargin = i42 / 2;
                        }
                        if (i43 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c1126n6).rightMargin = i42 / 2;
                        }
                    }
                }
            }
            z15 = z20;
        }
        if (z15) {
            for (int i44 = 0; i44 < childCount2; i44++) {
                View childAt4 = getChildAt(i44);
                C1126n c1126n7 = (C1126n) childAt4.getLayoutParams();
                if (c1126n7.f15340f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1126n7.f15336b * i32) + c1126n7.f15337c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i16, mode != 1073741824 ? i12 : i30);
    }

    public void setExpandedActionViewsExclusive(boolean z8) {
        this.f8645G.f15306D = z8;
    }

    public void setOnMenuItemClickListener(InterfaceC1128o interfaceC1128o) {
        this.f8651M = interfaceC1128o;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C1120k c1120k = this.f8645G;
        C1118j c1118j = c1120k.f15321v;
        if (c1118j != null) {
            c1118j.setImageDrawable(drawable);
        } else {
            c1120k.f15323x = true;
            c1120k.f15322w = drawable;
        }
    }

    public void setOverflowReserved(boolean z8) {
        this.f8644F = z8;
    }

    public void setPopupTheme(int i9) {
        if (this.f8643E != i9) {
            this.f8643E = i9;
            if (i9 == 0) {
                this.f8642D = getContext();
            } else {
                this.f8642D = new ContextThemeWrapper(getContext(), i9);
            }
        }
    }

    public void setPresenter(C1120k c1120k) {
        this.f8645G = c1120k;
        c1120k.f15320u = this;
        this.f8641C = c1120k.f15315c;
    }

    @Override // q.AbstractC1146x0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1126n(getContext(), attributeSet);
    }
}
