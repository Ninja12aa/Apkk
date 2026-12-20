package androidx.appcompat.widget;

import E0.InterfaceC0595p;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.Iterator;
import p158k.q;
import p253q.h0;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends androidx.appcompat.widget.b implements f.b, k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public e f11260A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f11261p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f11262q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11263r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.appcompat.widget.a f11265t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public q.c f11266u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f.a f11267v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f11268w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f11269x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f11270y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f11271z;

    public interface a {
        boolean a();

        boolean b();
    }

    public static class b implements j.a {
        @Override // androidx.appcompat.view.menu.j.a
        public final void b(@NonNull f fVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean c(@NonNull f fVar) {
            return false;
        }
    }

    public static class c extends androidx.appcompat.widget.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f11272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f11273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f11274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f11275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f11276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f11277f;

        public c(int i10, int i11) {
            super(i10, i11);
            this.f11272a = false;
        }

        public c(int i10, int i11, boolean z10) {
            super(i10, i11);
            this.f11272a = z10;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super((ViewGroup.LayoutParams) cVar);
            this.f11272a = cVar.f11272a;
        }
    }

    public class d implements f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            boolean z10;
            boolean zOnMenuItemSelected;
            e eVar = ActionMenuView.this.f11260A;
            if (eVar == null) {
                return false;
            }
            Toolbar toolbar = Toolbar.this;
            Iterator<InterfaceC0595p> it = toolbar.f11411G.f1602b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (it.next().a(menuItem)) {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                zOnMenuItemSelected = true;
            } else {
                Toolbar.h hVar = toolbar.f11413I;
                zOnMenuItemSelected = hVar != null ? q.this.f30943b.onMenuItemSelected(0, menuItem) : false;
            }
            return zOnMenuItemSelected;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(@NonNull f fVar) {
            f.a aVar = ActionMenuView.this.f11267v;
            if (aVar != null) {
                aVar.b(fVar);
            }
        }
    }

    public interface e {
    }

    public ActionMenuView(@NonNull Context context) {
        this(context, null);
    }

    public ActionMenuView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f11270y = (int) (56.0f * f10);
        this.f11271z = (int) (f10 * 4.0f);
        this.f11262q = context;
        this.f11263r = 0;
    }

    public static c l(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            c cVar = new c(-2, -2);
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
            return cVar;
        }
        c cVar2 = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar2).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar2).gravity = 16;
        }
        return cVar2;
    }

    @Override // androidx.appcompat.view.menu.f.b
    public final boolean a(h hVar) {
        return this.f11261p.q(hVar, null, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public final void b(f fVar) {
        this.f11261p = fVar;
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return l(layoutParams);
    }

    public Menu getMenu() {
        if (this.f11261p == null) {
            Context context = getContext();
            f fVar = new f(context);
            this.f11261p = fVar;
            fVar.f11113e = new d();
            androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a(context);
            this.f11265t = aVar;
            aVar.f11468l = true;
            aVar.f11469m = true;
            j.a bVar = this.f11266u;
            if (bVar == null) {
                bVar = new b();
            }
            aVar.f11052e = bVar;
            this.f11261p.b(this.f11265t, this.f11262q);
            androidx.appcompat.widget.a aVar2 = this.f11265t;
            aVar2.f11055h = this;
            this.f11261p = aVar2.f11050c;
        }
        return this.f11261p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        androidx.appcompat.widget.a aVar = this.f11265t;
        androidx.appcompat.widget.a.d dVar = aVar.f11465i;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (aVar.f11467k) {
            return aVar.f11466j;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f11263r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.b
    /* JADX INFO: renamed from: h */
    public final androidx.appcompat.widget.b.a generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.b
    /* JADX INFO: renamed from: i */
    public final androidx.appcompat.widget.b.a generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.b
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ androidx.appcompat.widget.b.a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return l(layoutParams);
    }

    public final boolean m(int i10) {
        boolean zA = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof a)) {
            zA = ((a) childAt).a();
        }
        return (i10 <= 0 || !(childAt2 instanceof a)) ? zA : zA | ((a) childAt2).b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.a aVar = this.f11265t;
        if (aVar != null) {
            aVar.c(false);
            if (this.f11265t.n()) {
                this.f11265t.m();
                this.f11265t.o();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.a aVar = this.f11265t;
        if (aVar != null) {
            aVar.m();
            androidx.appcompat.widget.a.C0156a c0156a = aVar.f11476t;
            if (c0156a == null || !c0156a.b()) {
                return;
            }
            c0156a.f11175j.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int width;
        int paddingLeft;
        if (!this.f11268w) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i14 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i15 = i12 - i10;
        int paddingRight = (i15 - getPaddingRight()) - getPaddingLeft();
        boolean z11 = h0.f34779a;
        boolean z12 = getLayoutDirection() == 1;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f11272a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m(i18)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z12) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    m(i18);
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
        int iMax = Math.max(0, i22 > 0 ? paddingRight / i22 : 0);
        if (z12) {
            int width2 = getWidth() - getPaddingRight();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt3 = getChildAt(i23);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f11272a) {
                    int i24 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f11272a) {
                int i27 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft2 = p246p8.a.e(measuredWidth4, ((LinearLayout.LayoutParams) cVar3).rightMargin, iMax, i27);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36 */
    @Override // androidx.appcompat.widget.b, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        boolean z10;
        int i13;
        boolean z11;
        int i14;
        ?? r10;
        int i15;
        f fVar;
        boolean z12 = this.f11268w;
        boolean z13 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.f11268w = z13;
        if (z12 != z13) {
            this.f11269x = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f11268w && (fVar = this.f11261p) != null && size != this.f11269x) {
            this.f11269x = size;
            fVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f11268w || childCount <= 0) {
            for (int i16 = 0; i16 < childCount; i16++) {
                c cVar = (c) getChildAt(i16).getLayoutParams();
                ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
            }
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i10);
        int size3 = View.MeasureSpec.getSize(i11);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingBottom, -2);
        int i17 = size2 - paddingRight;
        int i18 = this.f11270y;
        int i19 = i17 / i18;
        int i20 = i17 % i18;
        if (i19 == 0) {
            setMeasuredDimension(i17, 0);
            return;
        }
        int i21 = (i20 / i19) + i18;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i22 = 0;
        int iMax2 = 0;
        int i23 = 0;
        boolean z14 = false;
        int i24 = 0;
        long j10 = 0;
        while (true) {
            i12 = this.f11271z;
            if (i23 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i23);
            int i25 = size3;
            int i26 = i17;
            if (childAt.getVisibility() != 8) {
                boolean z15 = childAt instanceof ActionMenuItemView;
                int i27 = i22 + 1;
                if (z15) {
                    childAt.setPadding(i12, 0, i12, 0);
                }
                c cVar2 = (c) childAt.getLayoutParams();
                cVar2.f11277f = false;
                cVar2.f11274c = 0;
                cVar2.f11273b = 0;
                cVar2.f11275d = false;
                ((LinearLayout.LayoutParams) cVar2).leftMargin = 0;
                ((LinearLayout.LayoutParams) cVar2).rightMargin = 0;
                cVar2.f11276e = z15 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i28 = cVar2.f11272a ? 1 : i19;
                c cVar3 = (c) childAt.getLayoutParams();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z15 ? (ActionMenuItemView) childAt : null;
                boolean z16 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                if (i28 <= 0 || (z16 && i28 < 2)) {
                    i15 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i28 * i21, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i15 = measuredWidth / i21;
                    if (measuredWidth % i21 != 0) {
                        i15++;
                    }
                    if (z16 && i15 < 2) {
                        i15 = 2;
                    }
                }
                cVar3.f11275d = !cVar3.f11272a && z16;
                cVar3.f11273b = i15;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i15 * i21, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i15);
                if (cVar2.f11275d) {
                    i24++;
                }
                if (cVar2.f11272a) {
                    z14 = true;
                }
                i19 -= i15;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i15 == 1) {
                    j10 |= (long) (1 << i23);
                }
                i22 = i27;
            }
            i23++;
            size3 = i25;
            i17 = i26;
            paddingBottom = paddingBottom;
            mode = mode;
        }
        int i29 = mode;
        int i30 = i17;
        int i31 = size3;
        boolean z17 = z14 && i22 == 2;
        boolean z18 = false;
        while (true) {
            if (i24 <= 0 || i19 <= 0) {
                z10 = z18;
                break;
            }
            int i32 = Integer.MAX_VALUE;
            int i33 = 0;
            int i34 = 0;
            long j11 = 0;
            while (i34 < childCount2) {
                c cVar4 = (c) getChildAt(i34).getLayoutParams();
                boolean z19 = z18;
                if (cVar4.f11275d) {
                    int i35 = cVar4.f11273b;
                    if (i35 < i32) {
                        j11 = 1 << i34;
                        i32 = i35;
                        i33 = 1;
                    } else if (i35 == i32) {
                        j11 |= 1 << i34;
                        i33++;
                    }
                }
                i34++;
                z18 = z19;
            }
            z10 = z18;
            j10 |= j11;
            if (i33 > i19) {
                break;
            }
            int i36 = i32 + 1;
            int i37 = 0;
            while (i37 < childCount2) {
                View childAt2 = getChildAt(i37);
                c cVar5 = (c) childAt2.getLayoutParams();
                int i38 = iMax;
                int i39 = childMeasureSpec;
                int i40 = childCount2;
                long j12 = 1 << i37;
                if ((j11 & j12) != 0) {
                    if (z17 && cVar5.f11276e) {
                        r10 = 1;
                        r10 = 1;
                        if (i19 == 1) {
                            childAt2.setPadding(i12 + i21, 0, i12, 0);
                        }
                    } else {
                        r10 = 1;
                    }
                    cVar5.f11273b += r10;
                    cVar5.f11277f = r10;
                    i19--;
                } else if (cVar5.f11273b == i36) {
                    j10 |= j12;
                }
                i37++;
                childMeasureSpec = i39;
                iMax = i38;
                childCount2 = i40;
            }
            z18 = true;
        }
        int i41 = iMax;
        int i42 = childMeasureSpec;
        int i43 = childCount2;
        boolean z20 = !z14 && i22 == 1;
        if (i19 <= 0 || j10 == 0 || (i19 >= i22 - 1 && !z20 && iMax2 <= 1)) {
            i13 = i43;
            z11 = z10;
        } else {
            float fBitCount = Long.bitCount(j10);
            if (!z20) {
                if ((j10 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f11276e) {
                    fBitCount -= 0.5f;
                }
                int i44 = i43 - 1;
                if ((j10 & ((long) (1 << i44))) != 0 && !((c) getChildAt(i44).getLayoutParams()).f11276e) {
                    fBitCount -= 0.5f;
                }
            }
            int i45 = fBitCount > 0.0f ? (int) ((i19 * i21) / fBitCount) : 0;
            boolean z21 = z10;
            i13 = i43;
            for (int i46 = 0; i46 < i13; i46++) {
                if ((j10 & ((long) (1 << i46))) != 0) {
                    View childAt3 = getChildAt(i46);
                    c cVar6 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar6.f11274c = i45;
                        cVar6.f11277f = true;
                        if (i46 == 0 && !cVar6.f11276e) {
                            ((LinearLayout.LayoutParams) cVar6).leftMargin = (-i45) / 2;
                        }
                        z21 = true;
                    } else if (cVar6.f11272a) {
                        cVar6.f11274c = i45;
                        cVar6.f11277f = true;
                        ((LinearLayout.LayoutParams) cVar6).rightMargin = (-i45) / 2;
                        z21 = true;
                    } else {
                        if (i46 != 0) {
                            ((LinearLayout.LayoutParams) cVar6).leftMargin = i45 / 2;
                        }
                        if (i46 != i13 - 1) {
                            ((LinearLayout.LayoutParams) cVar6).rightMargin = i45 / 2;
                        }
                    }
                }
            }
            z11 = z21;
        }
        if (z11) {
            int i47 = 0;
            while (i47 < i13) {
                View childAt4 = getChildAt(i47);
                c cVar7 = (c) childAt4.getLayoutParams();
                if (cVar7.f11277f) {
                    i14 = i42;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar7.f11273b * i21) + cVar7.f11274c, 1073741824), i14);
                } else {
                    i14 = i42;
                }
                i47++;
                i42 = i14;
            }
        }
        setMeasuredDimension(i30, i29 != 1073741824 ? i41 : i31);
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f11265t.f11473q = z10;
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.f11260A = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        androidx.appcompat.widget.a aVar = this.f11265t;
        androidx.appcompat.widget.a.d dVar = aVar.f11465i;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            aVar.f11467k = true;
            aVar.f11466j = drawable;
        }
    }

    public void setOverflowReserved(boolean z10) {
        this.f11264s = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f11263r != i10) {
            this.f11263r = i10;
            if (i10 == 0) {
                this.f11262q = getContext();
            } else {
                this.f11262q = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.a aVar) {
        this.f11265t = aVar;
        aVar.f11055h = this;
        this.f11261p = aVar.f11050c;
    }
}
