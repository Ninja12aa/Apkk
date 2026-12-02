package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements MenuBuilder.ItemInvoker, MenuView {
    private int A;
    private int B;
    private int C;
    OnMenuItemClickListener D;

    /* renamed from: s, reason: collision with root package name */
    private MenuBuilder f1207s;

    /* renamed from: t, reason: collision with root package name */
    private Context f1208t;

    /* renamed from: u, reason: collision with root package name */
    private int f1209u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1210v;

    /* renamed from: w, reason: collision with root package name */
    private ActionMenuPresenter f1211w;

    /* renamed from: x, reason: collision with root package name */
    private MenuPresenter.Callback f1212x;

    /* renamed from: y, reason: collision with root package name */
    MenuBuilder.Callback f1213y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f1214z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public interface ActionMenuChildView {
        boolean a();

        boolean b();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends LinearLayoutCompat.a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f1215a;

        /* renamed from: b, reason: collision with root package name */
        public int f1216b;

        /* renamed from: c, reason: collision with root package name */
        public int f1217c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1218d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f1219e;

        /* renamed from: f, reason: collision with root package name */
        boolean f1220f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public b(b bVar) {
            super(bVar);
            this.f1215a = bVar.f1215a;
        }

        public b(int i6, int i7) {
            super(i6, i7);
            this.f1215a = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements MenuBuilder.Callback {
        c() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean a(MenuBuilder menuBuilder, MenuItem menuItem) {
            OnMenuItemClickListener onMenuItemClickListener = ActionMenuView.this.D;
            if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(menuItem)) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void b(MenuBuilder menuBuilder) {
            MenuBuilder.Callback callback = ActionMenuView.this.f1213y;
            if (callback != null) {
                callback.b(menuBuilder);
            }
        }
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int J(View view, int i6, int i7, int i8, int i9) {
        ActionMenuItemView actionMenuItemView;
        boolean z6;
        int i10;
        b bVar = (b) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i8) - i9, View.MeasureSpec.getMode(i8));
        if (view instanceof ActionMenuItemView) {
            actionMenuItemView = (ActionMenuItemView) view;
        } else {
            actionMenuItemView = null;
        }
        boolean z7 = false;
        if (actionMenuItemView != null && actionMenuItemView.r()) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i7 > 0) {
            i10 = 2;
            if (!z6 || i7 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i7 * i6, Integer.MIN_VALUE), makeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i11 = measuredWidth / i6;
                if (measuredWidth % i6 != 0) {
                    i11++;
                }
                if (!z6 || i11 >= 2) {
                    i10 = i11;
                }
                if (!bVar.f1215a && z6) {
                    z7 = true;
                }
                bVar.f1218d = z7;
                bVar.f1216b = i10;
                view.measure(View.MeasureSpec.makeMeasureSpec(i6 * i10, 1073741824), makeMeasureSpec);
                return i10;
            }
        }
        i10 = 0;
        if (!bVar.f1215a) {
            z7 = true;
        }
        bVar.f1218d = z7;
        bVar.f1216b = i10;
        view.measure(View.MeasureSpec.makeMeasureSpec(i6 * i10, 1073741824), makeMeasureSpec);
        return i10;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v48 */
    private void K(int i6, int i7) {
        boolean z6;
        long j6;
        boolean z7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z8;
        boolean z9;
        ?? r32;
        boolean z10;
        int i12;
        int i13;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, paddingTop, -2);
        int i14 = size - paddingLeft;
        int i15 = this.B;
        int i16 = i14 / i15;
        int i17 = i14 % i15;
        if (i16 == 0) {
            setMeasuredDimension(i14, 0);
            return;
        }
        int i18 = i15 + (i17 / i16);
        int childCount = getChildCount();
        int i19 = 0;
        int i20 = 0;
        boolean z11 = false;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        long j7 = 0;
        while (i20 < childCount) {
            View childAt = getChildAt(i20);
            int i24 = size2;
            if (childAt.getVisibility() == 8) {
                i13 = i18;
            } else {
                boolean z12 = childAt instanceof ActionMenuItemView;
                i21++;
                if (z12) {
                    int i25 = this.C;
                    z9 = z12;
                    r32 = 0;
                    childAt.setPadding(i25, 0, i25, 0);
                } else {
                    z9 = z12;
                    r32 = 0;
                }
                b bVar = (b) childAt.getLayoutParams();
                bVar.f1220f = r32;
                bVar.f1217c = r32;
                bVar.f1216b = r32;
                bVar.f1218d = r32;
                ((LinearLayout.LayoutParams) bVar).leftMargin = r32;
                ((LinearLayout.LayoutParams) bVar).rightMargin = r32;
                if (z9 && ((ActionMenuItemView) childAt).r()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bVar.f1219e = z10;
                if (bVar.f1215a) {
                    i12 = 1;
                } else {
                    i12 = i16;
                }
                int J = J(childAt, i18, i12, childMeasureSpec, paddingTop);
                i22 = Math.max(i22, J);
                i13 = i18;
                if (bVar.f1218d) {
                    i23++;
                }
                if (bVar.f1215a) {
                    z11 = true;
                }
                i16 -= J;
                i19 = Math.max(i19, childAt.getMeasuredHeight());
                if (J == 1) {
                    j7 |= 1 << i20;
                }
            }
            i20++;
            size2 = i24;
            i18 = i13;
        }
        int i26 = size2;
        int i27 = i18;
        char c7 = 2;
        if (z11 && i21 == 2) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z13 = false;
        while (i23 > 0 && i16 > 0) {
            int i28 = Integer.MAX_VALUE;
            long j8 = 0;
            char c8 = c7;
            int i29 = 0;
            int i30 = 0;
            j6 = 1;
            while (i30 < childCount) {
                b bVar2 = (b) getChildAt(i30).getLayoutParams();
                boolean z14 = z6;
                if (bVar2.f1218d) {
                    int i31 = bVar2.f1216b;
                    if (i31 < i28) {
                        j8 = 1 << i30;
                        i28 = i31;
                        i29 = 1;
                    } else if (i31 == i28) {
                        j8 |= 1 << i30;
                        i29++;
                    }
                }
                i30++;
                z6 = z14;
            }
            boolean z15 = z6;
            j7 |= j8;
            if (i29 > i16) {
                break;
            }
            int i32 = i28 + 1;
            int i33 = 0;
            while (i33 < childCount) {
                View childAt2 = getChildAt(i33);
                b bVar3 = (b) childAt2.getLayoutParams();
                long j9 = 1 << i33;
                if ((j8 & j9) == 0) {
                    if (bVar3.f1216b == i32) {
                        j7 |= j9;
                    }
                    i11 = i33;
                } else {
                    if (z15 && bVar3.f1219e) {
                        if (i16 == 1) {
                            int i34 = this.C;
                            z8 = true;
                            i11 = i33;
                            childAt2.setPadding(i34 + i27, 0, i34, 0);
                        } else {
                            i11 = i33;
                            z8 = true;
                        }
                    } else {
                        i11 = i33;
                        z8 = true;
                    }
                    bVar3.f1216b++;
                    bVar3.f1220f = z8;
                    i16--;
                }
                i33 = i11 + 1;
            }
            c7 = c8;
            z6 = z15;
            z13 = true;
        }
        j6 = 1;
        if (!z11 && i21 == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (i16 <= 0 || j7 == 0 || (i16 >= i21 - 1 && !z7 && i22 <= 1)) {
            i8 = 0;
        } else {
            float bitCount = Long.bitCount(j7);
            if (!z7) {
                if ((j7 & j6) != 0) {
                    i8 = 0;
                    if (!((b) getChildAt(0).getLayoutParams()).f1219e) {
                        bitCount -= 0.5f;
                    }
                } else {
                    i8 = 0;
                }
                int i35 = childCount - 1;
                if ((j7 & (1 << i35)) != 0 && !((b) getChildAt(i35).getLayoutParams()).f1219e) {
                    bitCount -= 0.5f;
                }
            } else {
                i8 = 0;
            }
            if (bitCount > 0.0f) {
                i10 = (int) ((i16 * i27) / bitCount);
            } else {
                i10 = i8;
            }
            boolean z16 = z13;
            for (int i36 = i8; i36 < childCount; i36++) {
                if ((j7 & (1 << i36)) != 0) {
                    View childAt3 = getChildAt(i36);
                    b bVar4 = (b) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        bVar4.f1217c = i10;
                        bVar4.f1220f = true;
                        if (i36 == 0 && !bVar4.f1219e) {
                            ((LinearLayout.LayoutParams) bVar4).leftMargin = (-i10) / 2;
                        }
                        z16 = true;
                    } else {
                        if (bVar4.f1215a) {
                            bVar4.f1217c = i10;
                            bVar4.f1220f = true;
                            ((LinearLayout.LayoutParams) bVar4).rightMargin = (-i10) / 2;
                            z16 = true;
                        } else {
                            if (i36 != 0) {
                                ((LinearLayout.LayoutParams) bVar4).leftMargin = i10 / 2;
                            }
                            if (i36 != childCount - 1) {
                                ((LinearLayout.LayoutParams) bVar4).rightMargin = i10 / 2;
                            }
                        }
                    }
                }
            }
            z13 = z16;
        }
        if (z13) {
            for (int i37 = i8; i37 < childCount; i37++) {
                View childAt4 = getChildAt(i37);
                b bVar5 = (b) childAt4.getLayoutParams();
                if (bVar5.f1220f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((bVar5.f1216b * i27) + bVar5.f1217c, 1073741824), childMeasureSpec);
                }
            }
        }
        if (mode != 1073741824) {
            i9 = i19;
        } else {
            i9 = i26;
        }
        setMeasuredDimension(i14, i9);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        b bVar = new b(-2, -2);
        ((LinearLayout.LayoutParams) bVar).gravity = 16;
        return bVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        b bVar;
        if (layoutParams != null) {
            if (layoutParams instanceof b) {
                bVar = new b((b) layoutParams);
            } else {
                bVar = new b(layoutParams);
            }
            if (((LinearLayout.LayoutParams) bVar).gravity <= 0) {
                ((LinearLayout.LayoutParams) bVar).gravity = 16;
            }
            return bVar;
        }
        return generateDefaultLayoutParams();
    }

    public b D() {
        b generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.f1215a = true;
        return generateDefaultLayoutParams;
    }

    protected boolean E(int i6) {
        boolean z6 = false;
        if (i6 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i6 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i6);
        if (i6 < getChildCount() && (childAt instanceof ActionMenuChildView)) {
            z6 = ((ActionMenuChildView) childAt).a();
        }
        if (i6 > 0 && (childAt2 instanceof ActionMenuChildView)) {
            return ((ActionMenuChildView) childAt2).b() | z6;
        }
        return z6;
    }

    public boolean F() {
        ActionMenuPresenter actionMenuPresenter = this.f1211w;
        if (actionMenuPresenter != null && actionMenuPresenter.D()) {
            return true;
        }
        return false;
    }

    public boolean G() {
        ActionMenuPresenter actionMenuPresenter = this.f1211w;
        if (actionMenuPresenter != null && actionMenuPresenter.F()) {
            return true;
        }
        return false;
    }

    public boolean H() {
        ActionMenuPresenter actionMenuPresenter = this.f1211w;
        if (actionMenuPresenter != null && actionMenuPresenter.G()) {
            return true;
        }
        return false;
    }

    public boolean I() {
        return this.f1210v;
    }

    public MenuBuilder L() {
        return this.f1207s;
    }

    public void M(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f1212x = callback;
        this.f1213y = callback2;
    }

    public boolean N() {
        ActionMenuPresenter actionMenuPresenter = this.f1211w;
        if (actionMenuPresenter != null && actionMenuPresenter.M()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.ItemInvoker
    public boolean a(androidx.appcompat.view.menu.g gVar) {
        return this.f1207s.N(gVar, 0);
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public void b(MenuBuilder menuBuilder) {
        this.f1207s = menuBuilder;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f1207s == null) {
            Context context = getContext();
            MenuBuilder menuBuilder = new MenuBuilder(context);
            this.f1207s = menuBuilder;
            menuBuilder.V(new c());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f1211w = actionMenuPresenter;
            actionMenuPresenter.L(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f1211w;
            MenuPresenter.Callback callback = this.f1212x;
            if (callback == null) {
                callback = new a();
            }
            actionMenuPresenter2.g(callback);
            this.f1207s.c(this.f1211w, this.f1208t);
            this.f1211w.J(this);
        }
        return this.f1207s;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        getMenu();
        return this.f1211w.C();
    }

    public int getPopupTheme() {
        return this.f1209u;
    }

    @RestrictTo
    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f1211w;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.c(false);
            if (this.f1211w.G()) {
                this.f1211w.D();
                this.f1211w.M();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        int i10;
        int width;
        int i11;
        if (!this.f1214z) {
            super.onLayout(z6, i6, i7, i8, i9);
            return;
        }
        int childCount = getChildCount();
        int i12 = (i9 - i7) / 2;
        int dividerWidth = getDividerWidth();
        int i13 = i8 - i6;
        int paddingRight = (i13 - getPaddingRight()) - getPaddingLeft();
        boolean b7 = a1.b(this);
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                b bVar = (b) childAt.getLayoutParams();
                if (bVar.f1215a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (E(i16)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b7) {
                        i11 = getPaddingLeft() + ((LinearLayout.LayoutParams) bVar).leftMargin;
                        width = i11 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) bVar).rightMargin;
                        i11 = width - measuredWidth;
                    }
                    int i17 = i12 - (measuredHeight / 2);
                    childAt.layout(i11, i17, width, measuredHeight + i17);
                    paddingRight -= measuredWidth;
                    i14 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) bVar).leftMargin) + ((LinearLayout.LayoutParams) bVar).rightMargin;
                    E(i16);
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
        if (b7) {
            int width2 = getWidth() - getPaddingRight();
            for (int i21 = 0; i21 < childCount; i21++) {
                View childAt3 = getChildAt(i21);
                b bVar2 = (b) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !bVar2.f1215a) {
                    int i22 = width2 - ((LinearLayout.LayoutParams) bVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i23 = i12 - (measuredHeight3 / 2);
                    childAt3.layout(i22 - measuredWidth3, i23, i22, measuredHeight3 + i23);
                    width2 = i22 - ((measuredWidth3 + ((LinearLayout.LayoutParams) bVar2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt4 = getChildAt(i24);
            b bVar3 = (b) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !bVar3.f1215a) {
                int i25 = paddingLeft + ((LinearLayout.LayoutParams) bVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i26 = i12 - (measuredHeight4 / 2);
                childAt4.layout(i25, i26, i25 + measuredWidth4, measuredHeight4 + i26);
                paddingLeft = i25 + measuredWidth4 + ((LinearLayout.LayoutParams) bVar3).rightMargin + max;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i6, int i7) {
        boolean z6;
        MenuBuilder menuBuilder;
        boolean z7 = this.f1214z;
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f1214z = z6;
        if (z7 != z6) {
            this.A = 0;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (this.f1214z && (menuBuilder = this.f1207s) != null && size != this.A) {
            this.A = size;
            menuBuilder.M(true);
        }
        int childCount = getChildCount();
        if (this.f1214z && childCount > 0) {
            K(i6, i7);
            return;
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            b bVar = (b) getChildAt(i8).getLayoutParams();
            ((LinearLayout.LayoutParams) bVar).rightMargin = 0;
            ((LinearLayout.LayoutParams) bVar).leftMargin = 0;
        }
        super.onMeasure(i6, i7);
    }

    @RestrictTo
    public void setExpandedActionViewsExclusive(boolean z6) {
        this.f1211w.I(z6);
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.D = onMenuItemClickListener;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        getMenu();
        this.f1211w.K(drawable);
    }

    @RestrictTo
    public void setOverflowReserved(boolean z6) {
        this.f1210v = z6;
    }

    public void setPopupTheme(@StyleRes int i6) {
        if (this.f1209u != i6) {
            this.f1209u = i6;
            if (i6 == 0) {
                this.f1208t = getContext();
            } else {
                this.f1208t = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    @RestrictTo
    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f1211w = actionMenuPresenter;
        actionMenuPresenter.J(this);
    }

    public void z() {
        ActionMenuPresenter actionMenuPresenter = this.f1211w;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.A();
        }
    }

    public ActionMenuView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.B = (int) (56.0f * f6);
        this.C = (int) (f6 * 4.0f);
        this.f1208t = context;
        this.f1209u = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements MenuPresenter.Callback {
        a() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public boolean c(MenuBuilder menuBuilder) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public void b(MenuBuilder menuBuilder, boolean z6) {
        }
    }
}
