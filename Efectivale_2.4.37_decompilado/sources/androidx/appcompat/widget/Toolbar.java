package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.ColorInt;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements MenuHost {
    private CharSequence A;
    private CharSequence B;
    private ColorStateList C;
    private ColorStateList D;
    private boolean E;
    private boolean F;
    private final ArrayList G;
    private final ArrayList H;
    private final int[] I;
    final androidx.core.view.j J;
    private ArrayList K;
    OnMenuItemClickListener L;
    private final ActionMenuView.OnMenuItemClickListener M;
    private t0 N;
    private ActionMenuPresenter O;
    private f P;
    private MenuPresenter.Callback Q;
    MenuBuilder.Callback R;
    private boolean S;
    private OnBackInvokedCallback T;
    private OnBackInvokedDispatcher U;
    private boolean V;
    private final Runnable W;

    /* renamed from: b, reason: collision with root package name */
    ActionMenuView f1350b;

    /* renamed from: e, reason: collision with root package name */
    private TextView f1351e;

    /* renamed from: f, reason: collision with root package name */
    private TextView f1352f;

    /* renamed from: g, reason: collision with root package name */
    private ImageButton f1353g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f1354h;

    /* renamed from: i, reason: collision with root package name */
    private Drawable f1355i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f1356j;

    /* renamed from: k, reason: collision with root package name */
    ImageButton f1357k;

    /* renamed from: l, reason: collision with root package name */
    View f1358l;

    /* renamed from: m, reason: collision with root package name */
    private Context f1359m;

    /* renamed from: n, reason: collision with root package name */
    private int f1360n;

    /* renamed from: o, reason: collision with root package name */
    private int f1361o;

    /* renamed from: p, reason: collision with root package name */
    private int f1362p;

    /* renamed from: q, reason: collision with root package name */
    int f1363q;

    /* renamed from: r, reason: collision with root package name */
    private int f1364r;

    /* renamed from: s, reason: collision with root package name */
    private int f1365s;

    /* renamed from: t, reason: collision with root package name */
    private int f1366t;

    /* renamed from: u, reason: collision with root package name */
    private int f1367u;

    /* renamed from: v, reason: collision with root package name */
    private int f1368v;

    /* renamed from: w, reason: collision with root package name */
    private i0 f1369w;

    /* renamed from: x, reason: collision with root package name */
    private int f1370x;

    /* renamed from: y, reason: collision with root package name */
    private int f1371y;

    /* renamed from: z, reason: collision with root package name */
    private int f1372z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ActionMenuView.OnMenuItemClickListener {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.J.h(menuItem)) {
                return true;
            }
            OnMenuItemClickListener onMenuItemClickListener = Toolbar.this.L;
            if (onMenuItemClickListener != null) {
                return onMenuItemClickListener.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.Q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements MenuBuilder.Callback {
        c() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean a(MenuBuilder menuBuilder, MenuItem menuItem) {
            MenuBuilder.Callback callback = Toolbar.this.R;
            if (callback != null && callback.a(menuBuilder, menuItem)) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void b(MenuBuilder menuBuilder) {
            if (!Toolbar.this.f1350b.H()) {
                Toolbar.this.J.i(menuBuilder);
            }
            MenuBuilder.Callback callback = Toolbar.this.R;
            if (callback != null) {
                callback.b(menuBuilder);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e {
        @Nullable
        @DoNotInline
        static OnBackInvokedDispatcher a(@NonNull View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @NonNull
        @DoNotInline
        static OnBackInvokedCallback b(@NonNull final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.s0
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        @DoNotInline
        static void c(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        @DoNotInline
        static void d(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, c.a.L);
    }

    private int C(View view, int i6, int[] iArr, int i7) {
        g gVar = (g) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int max = i6 + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        int q6 = q(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, q6, max + measuredWidth, view.getMeasuredHeight() + q6);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i6, int[] iArr, int i7) {
        g gVar = (g) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int max = i6 - Math.max(0, i8);
        iArr[1] = Math.max(0, -i8);
        int q6 = q(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, q6, max, view.getMeasuredHeight() + q6);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i6, int i7, int i8, int i9, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i10 = marginLayoutParams.leftMargin - iArr[0];
        int i11 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i10) + Math.max(0, i11);
        iArr[0] = Math.max(0, -i10);
        iArr[1] = Math.max(0, -i11);
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + max + i7, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private void F(View view, int i6, int i7, int i8, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i10 >= 0) {
            if (mode != 0) {
                i10 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i10);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.J.f(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.K = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.W);
        post(this.W);
    }

    private boolean O() {
        if (!this.S) {
            return false;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean P(View view) {
        if (view != null && view.getParent() == this && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    private void b(List list, int i6) {
        boolean z6;
        if (ViewCompat.B(this) == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        int childCount = getChildCount();
        int b7 = androidx.core.view.e.b(i6, ViewCompat.B(this));
        list.clear();
        if (z6) {
            for (int i7 = childCount - 1; i7 >= 0; i7--) {
                View childAt = getChildAt(i7);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f1382b == 0 && P(childAt) && p(gVar.f593a) == b7) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt2 = getChildAt(i8);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f1382b == 0 && P(childAt2) && p(gVar2.f593a) == b7) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z6) {
        g gVar;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVar = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams)) {
            gVar = generateLayoutParams(layoutParams);
        } else {
            gVar = (g) layoutParams;
        }
        gVar.f1382b = 1;
        if (z6 && this.f1358l != null) {
            view.setLayoutParams(gVar);
            this.H.add(view);
        } else {
            addView(view, gVar);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i6 = 0; i6 < menu.size(); i6++) {
            arrayList.add(menu.getItem(i6));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.e(getContext());
    }

    private void h() {
        if (this.f1369w == null) {
            this.f1369w = new i0();
        }
    }

    private void i() {
        if (this.f1354h == null) {
            this.f1354h = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f1350b.L() == null) {
            MenuBuilder menuBuilder = (MenuBuilder) this.f1350b.getMenu();
            if (this.P == null) {
                this.P = new f();
            }
            this.f1350b.setExpandedActionViewsExclusive(true);
            menuBuilder.c(this.P, this.f1359m);
            R();
        }
    }

    private void k() {
        if (this.f1350b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1350b = actionMenuView;
            actionMenuView.setPopupTheme(this.f1360n);
            this.f1350b.setOnMenuItemClickListener(this.M);
            this.f1350b.M(this.Q, new c());
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f593a = (this.f1363q & 112) | 8388613;
            this.f1350b.setLayoutParams(generateDefaultLayoutParams);
            c(this.f1350b, false);
        }
    }

    private void l() {
        if (this.f1353g == null) {
            this.f1353g = new o(getContext(), null, c.a.K);
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f593a = (this.f1363q & 112) | 8388611;
            this.f1353g.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    private int p(int i6) {
        int B = ViewCompat.B(this);
        int b7 = androidx.core.view.e.b(i6, B) & 7;
        if (b7 != 1 && b7 != 3 && b7 != 5) {
            if (B != 1) {
                return 3;
            }
            return 5;
        }
        return b7;
    }

    private int q(View view, int i6) {
        int i7;
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i6 > 0) {
            i7 = (measuredHeight - i6) / 2;
        } else {
            i7 = 0;
        }
        int r6 = r(gVar.f593a);
        if (r6 != 48) {
            if (r6 != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i8 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                int i9 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                if (i8 < i9) {
                    i8 = i9;
                } else {
                    int i10 = (((height - paddingBottom) - measuredHeight) - i8) - paddingTop;
                    int i11 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    if (i10 < i11) {
                        i8 = Math.max(0, i8 - (i11 - i10));
                    }
                }
                return paddingTop + i8;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i7;
        }
        return getPaddingTop() - i7;
    }

    private int r(int i6) {
        int i7 = i6 & 112;
        if (i7 != 16 && i7 != 48 && i7 != 80) {
            return this.f1372z & 112;
        }
        return i7;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return androidx.core.view.g.b(marginLayoutParams) + androidx.core.view.g.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List list, int[] iArr) {
        int i6 = iArr[0];
        int i7 = iArr[1];
        int size = list.size();
        int i8 = 0;
        int i9 = 0;
        while (i8 < size) {
            View view = (View) list.get(i8);
            g gVar = (g) view.getLayoutParams();
            int i10 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i6;
            int i11 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i7;
            int max = Math.max(0, i10);
            int max2 = Math.max(0, i11);
            int max3 = Math.max(0, -i10);
            int max4 = Math.max(0, -i11);
            i9 += max + view.getMeasuredWidth() + max2;
            i8++;
            i7 = max4;
            i6 = max3;
        }
        return i9;
    }

    private boolean z(View view) {
        if (view.getParent() != this && !this.H.contains(view)) {
            return false;
        }
        return true;
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f1350b;
        if (actionMenuView != null && actionMenuView.G()) {
            return true;
        }
        return false;
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f1350b;
        if (actionMenuView != null && actionMenuView.H()) {
            return true;
        }
        return false;
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f1382b != 2 && childAt != this.f1350b) {
                removeViewAt(childCount);
                this.H.add(childAt);
            }
        }
    }

    public void J(int i6, int i7) {
        h();
        this.f1369w.g(i6, i7);
    }

    public void K(MenuBuilder menuBuilder, ActionMenuPresenter actionMenuPresenter) {
        if (menuBuilder != null || this.f1350b != null) {
            k();
            MenuBuilder L = this.f1350b.L();
            if (L == menuBuilder) {
                return;
            }
            if (L != null) {
                L.Q(this.O);
                L.Q(this.P);
            }
            if (this.P == null) {
                this.P = new f();
            }
            actionMenuPresenter.I(true);
            if (menuBuilder != null) {
                menuBuilder.c(actionMenuPresenter, this.f1359m);
                menuBuilder.c(this.P, this.f1359m);
            } else {
                actionMenuPresenter.i(this.f1359m, null);
                this.P.i(this.f1359m, null);
                actionMenuPresenter.c(true);
                this.P.c(true);
            }
            this.f1350b.setPopupTheme(this.f1360n);
            this.f1350b.setPresenter(actionMenuPresenter);
            this.O = actionMenuPresenter;
            R();
        }
    }

    public void L(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.Q = callback;
        this.R = callback2;
        ActionMenuView actionMenuView = this.f1350b;
        if (actionMenuView != null) {
            actionMenuView.M(callback, callback2);
        }
    }

    public void M(Context context, int i6) {
        this.f1362p = i6;
        TextView textView = this.f1352f;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public void N(Context context, int i6) {
        this.f1361o = i6;
        TextView textView = this.f1351e;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public boolean Q() {
        ActionMenuView actionMenuView = this.f1350b;
        if (actionMenuView != null && actionMenuView.N()) {
            return true;
        }
        return false;
    }

    void R() {
        boolean z6;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a7 = e.a(this);
            if (v() && a7 != null && ViewCompat.T(this) && this.V) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6 && this.U == null) {
                if (this.T == null) {
                    this.T = e.b(new Runnable() { // from class: androidx.appcompat.widget.q0
                        @Override // java.lang.Runnable
                        public final void run() {
                            Toolbar.this.e();
                        }
                    });
                }
                e.c(a7, this.T);
                this.U = a7;
                return;
            }
            if (!z6 && (onBackInvokedDispatcher = this.U) != null) {
                e.d(onBackInvokedDispatcher, this.T);
                this.U = null;
            }
        }
    }

    void a() {
        for (int size = this.H.size() - 1; size >= 0; size--) {
            addView((View) this.H.get(size));
        }
        this.H.clear();
    }

    @Override // androidx.core.view.MenuHost
    public void addMenuProvider(MenuProvider menuProvider) {
        this.J.c(menuProvider);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof g)) {
            return true;
        }
        return false;
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        if (getVisibility() == 0 && (actionMenuView = this.f1350b) != null && actionMenuView.I()) {
            return true;
        }
        return false;
    }

    public void e() {
        androidx.appcompat.view.menu.g gVar;
        f fVar = this.P;
        if (fVar == null) {
            gVar = null;
        } else {
            gVar = fVar.f1380e;
        }
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f1350b;
        if (actionMenuView != null) {
            actionMenuView.z();
        }
    }

    void g() {
        if (this.f1357k == null) {
            o oVar = new o(getContext(), null, c.a.K);
            this.f1357k = oVar;
            oVar.setImageDrawable(this.f1355i);
            this.f1357k.setContentDescription(this.f1356j);
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f593a = (this.f1363q & 112) | 8388611;
            generateDefaultLayoutParams.f1382b = 2;
            this.f1357k.setLayoutParams(generateDefaultLayoutParams);
            this.f1357k.setOnClickListener(new d());
        }
    }

    @Nullable
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1357k;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1357k;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        i0 i0Var = this.f1369w;
        if (i0Var != null) {
            return i0Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i6 = this.f1371y;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        i0 i0Var = this.f1369w;
        if (i0Var != null) {
            return i0Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        i0 i0Var = this.f1369w;
        if (i0Var != null) {
            return i0Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        i0 i0Var = this.f1369w;
        if (i0Var != null) {
            return i0Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i6 = this.f1370x;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuBuilder L;
        ActionMenuView actionMenuView = this.f1350b;
        if (actionMenuView != null && (L = actionMenuView.L()) != null && L.hasVisibleItems()) {
            return Math.max(getContentInsetEnd(), Math.max(this.f1371y, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (ViewCompat.B(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (ViewCompat.B(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f1370x, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1354h;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1354h;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f1350b.getMenu();
    }

    @Nullable
    @RestrictTo
    View getNavButtonView() {
        return this.f1353g;
    }

    @Nullable
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1353g;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1353g;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.O;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        j();
        return this.f1350b.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f1359m;
    }

    @StyleRes
    public int getPopupTheme() {
        return this.f1360n;
    }

    public CharSequence getSubtitle() {
        return this.B;
    }

    @Nullable
    @RestrictTo
    final TextView getSubtitleTextView() {
        return this.f1352f;
    }

    public CharSequence getTitle() {
        return this.A;
    }

    public int getTitleMarginBottom() {
        return this.f1368v;
    }

    public int getTitleMarginEnd() {
        return this.f1366t;
    }

    public int getTitleMarginStart() {
        return this.f1365s;
    }

    public int getTitleMarginTop() {
        return this.f1367u;
    }

    @Nullable
    @RestrictTo
    final TextView getTitleTextView() {
        return this.f1351e;
    }

    @RestrictTo
    public DecorToolbar getWrapper() {
        if (this.N == null) {
            this.N = new t0(this, true);
        }
        return this.N;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof ActionBar.a) {
            return new g((ActionBar.a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new g((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new g(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.F = false;
        }
        if (!this.F) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.F = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.F = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0297 A[LOOP:0: B:40:0x0295->B:41:0x0297, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02b5 A[LOOP:1: B:44:0x02b3->B:45:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02ec A[LOOP:2: B:53:0x02ea->B:54:0x02ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        boolean z7;
        int i10;
        int i11;
        int i12;
        int max;
        boolean P;
        boolean P2;
        boolean z8;
        int i13;
        TextView textView;
        TextView textView2;
        boolean z9;
        int i14;
        int paddingTop;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int size;
        int i22;
        int i23;
        int size2;
        int i24;
        int i25;
        int size3;
        if (ViewCompat.B(this) == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.I;
        iArr[1] = 0;
        iArr[0] = 0;
        int C = ViewCompat.C(this);
        if (C >= 0) {
            i10 = Math.min(C, i9 - i7);
        } else {
            i10 = 0;
        }
        if (P(this.f1353g)) {
            if (z7) {
                i12 = D(this.f1353g, i26, iArr, i10);
                i11 = paddingLeft;
                if (P(this.f1357k)) {
                    if (z7) {
                        i12 = D(this.f1357k, i12, iArr, i10);
                    } else {
                        i11 = C(this.f1357k, i11, iArr, i10);
                    }
                }
                if (P(this.f1350b)) {
                    if (z7) {
                        i11 = C(this.f1350b, i11, iArr, i10);
                    } else {
                        i12 = D(this.f1350b, i12, iArr, i10);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i11);
                iArr[1] = Math.max(0, currentContentInsetRight - (i26 - i12));
                max = Math.max(i11, currentContentInsetLeft);
                int min = Math.min(i12, i26 - currentContentInsetRight);
                if (P(this.f1358l)) {
                    if (z7) {
                        min = D(this.f1358l, min, iArr, i10);
                    } else {
                        max = C(this.f1358l, max, iArr, i10);
                    }
                }
                if (P(this.f1354h)) {
                    if (z7) {
                        min = D(this.f1354h, min, iArr, i10);
                    } else {
                        max = C(this.f1354h, max, iArr, i10);
                    }
                }
                P = P(this.f1351e);
                P2 = P(this.f1352f);
                if (!P) {
                    g gVar = (g) this.f1351e.getLayoutParams();
                    z8 = z7;
                    i13 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f1351e.getMeasuredHeight();
                } else {
                    z8 = z7;
                    i13 = 0;
                }
                if (!P2) {
                    g gVar2 = (g) this.f1352f.getLayoutParams();
                    i13 += ((ViewGroup.MarginLayoutParams) gVar2).topMargin + this.f1352f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin;
                }
                if (!P || P2) {
                    if (!P) {
                        textView = this.f1351e;
                    } else {
                        textView = this.f1352f;
                    }
                    if (!P2) {
                        textView2 = this.f1352f;
                    } else {
                        textView2 = this.f1351e;
                    }
                    g gVar3 = (g) textView.getLayoutParams();
                    g gVar4 = (g) textView2.getLayoutParams();
                    int i27 = i13;
                    if ((!P && this.f1351e.getMeasuredWidth() > 0) || (P2 && this.f1352f.getMeasuredWidth() > 0)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    i14 = this.f1372z & 112;
                    int i28 = max;
                    if (i14 == 48) {
                        if (i14 != 80) {
                            int i29 = (((height - paddingTop2) - paddingBottom) - i27) / 2;
                            int i30 = ((ViewGroup.MarginLayoutParams) gVar3).topMargin;
                            int i31 = this.f1367u;
                            if (i29 < i30 + i31) {
                                i29 = i30 + i31;
                            } else {
                                int i32 = (((height - paddingBottom) - i27) - i29) - paddingTop2;
                                int i33 = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin;
                                int i34 = this.f1368v;
                                if (i32 < i33 + i34) {
                                    i29 = Math.max(0, i29 - ((((ViewGroup.MarginLayoutParams) gVar4).bottomMargin + i34) - i32));
                                }
                            }
                            paddingTop = paddingTop2 + i29;
                        } else {
                            paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin) - this.f1368v) - i27;
                        }
                    } else {
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f1367u;
                    }
                    if (!z8) {
                        if (z9) {
                            i19 = this.f1365s;
                        } else {
                            i19 = 0;
                        }
                        int i35 = i19 - iArr[1];
                        min -= Math.max(0, i35);
                        iArr[1] = Math.max(0, -i35);
                        if (P) {
                            g gVar5 = (g) this.f1351e.getLayoutParams();
                            int measuredWidth = min - this.f1351e.getMeasuredWidth();
                            int measuredHeight = this.f1351e.getMeasuredHeight() + paddingTop;
                            this.f1351e.layout(measuredWidth, paddingTop, min, measuredHeight);
                            i20 = measuredWidth - this.f1366t;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                        } else {
                            i20 = min;
                        }
                        if (P2) {
                            int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f1352f.getLayoutParams())).topMargin;
                            this.f1352f.layout(min - this.f1352f.getMeasuredWidth(), i36, min, this.f1352f.getMeasuredHeight() + i36);
                            i21 = min - this.f1366t;
                        } else {
                            i21 = min;
                        }
                        if (z9) {
                            min = Math.min(i20, i21);
                        }
                        max = i28;
                    } else {
                        if (z9) {
                            i15 = this.f1365s;
                        } else {
                            i15 = 0;
                        }
                        i16 = 0;
                        int i37 = i15 - iArr[0];
                        max = i28 + Math.max(0, i37);
                        iArr[0] = Math.max(0, -i37);
                        if (P) {
                            g gVar6 = (g) this.f1351e.getLayoutParams();
                            int measuredWidth2 = this.f1351e.getMeasuredWidth() + max;
                            int measuredHeight2 = this.f1351e.getMeasuredHeight() + paddingTop;
                            this.f1351e.layout(max, paddingTop, measuredWidth2, measuredHeight2);
                            i17 = measuredWidth2 + this.f1366t;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                        } else {
                            i17 = max;
                        }
                        if (P2) {
                            int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f1352f.getLayoutParams())).topMargin;
                            int measuredWidth3 = this.f1352f.getMeasuredWidth() + max;
                            this.f1352f.layout(max, i38, measuredWidth3, this.f1352f.getMeasuredHeight() + i38);
                            i18 = measuredWidth3 + this.f1366t;
                        } else {
                            i18 = max;
                        }
                        if (z9) {
                            max = Math.max(i17, i18);
                        }
                        b(this.G, 3);
                        size = this.G.size();
                        i22 = max;
                        for (i23 = i16; i23 < size; i23++) {
                            i22 = C((View) this.G.get(i23), i22, iArr, i10);
                        }
                        b(this.G, 5);
                        size2 = this.G.size();
                        for (i24 = i16; i24 < size2; i24++) {
                            min = D((View) this.G.get(i24), min, iArr, i10);
                        }
                        b(this.G, 1);
                        int u6 = u(this.G, iArr);
                        i25 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (u6 / 2);
                        int i39 = u6 + i25;
                        if (i25 >= i22) {
                            if (i39 > min) {
                                i22 = i25 - (i39 - min);
                            } else {
                                i22 = i25;
                            }
                        }
                        size3 = this.G.size();
                        while (i16 < size3) {
                            i22 = C((View) this.G.get(i16), i22, iArr, i10);
                            i16++;
                        }
                        this.G.clear();
                        return;
                    }
                }
                i16 = 0;
                b(this.G, 3);
                size = this.G.size();
                i22 = max;
                while (i23 < size) {
                }
                b(this.G, 5);
                size2 = this.G.size();
                while (i24 < size2) {
                }
                b(this.G, 1);
                int u62 = u(this.G, iArr);
                i25 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (u62 / 2);
                int i392 = u62 + i25;
                if (i25 >= i22) {
                }
                size3 = this.G.size();
                while (i16 < size3) {
                }
                this.G.clear();
                return;
            }
            i11 = C(this.f1353g, paddingLeft, iArr, i10);
        } else {
            i11 = paddingLeft;
        }
        i12 = i26;
        if (P(this.f1357k)) {
        }
        if (P(this.f1350b)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i11);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - i12));
        max = Math.max(i11, currentContentInsetLeft2);
        int min2 = Math.min(i12, i26 - currentContentInsetRight2);
        if (P(this.f1358l)) {
        }
        if (P(this.f1354h)) {
        }
        P = P(this.f1351e);
        P2 = P(this.f1352f);
        if (!P) {
        }
        if (!P2) {
        }
        if (!P) {
        }
        if (!P) {
        }
        if (!P2) {
        }
        g gVar32 = (g) textView.getLayoutParams();
        g gVar42 = (g) textView2.getLayoutParams();
        int i272 = i13;
        if (!P) {
        }
        z9 = false;
        i14 = this.f1372z & 112;
        int i282 = max;
        if (i14 == 48) {
        }
        if (!z8) {
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int[] iArr2 = this.I;
        boolean b7 = a1.b(this);
        int i15 = !b7 ? 1 : 0;
        int i16 = 0;
        if (P(this.f1353g)) {
            F(this.f1353g, i6, 0, i7, 0, this.f1364r);
            i8 = this.f1353g.getMeasuredWidth() + s(this.f1353g);
            i9 = Math.max(0, this.f1353g.getMeasuredHeight() + t(this.f1353g));
            i10 = View.combineMeasuredStates(0, this.f1353g.getMeasuredState());
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        if (P(this.f1357k)) {
            F(this.f1357k, i6, 0, i7, 0, this.f1364r);
            i8 = this.f1357k.getMeasuredWidth() + s(this.f1357k);
            i9 = Math.max(i9, this.f1357k.getMeasuredHeight() + t(this.f1357k));
            i10 = View.combineMeasuredStates(i10, this.f1357k.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i8);
        iArr2[b7 ? 1 : 0] = Math.max(0, currentContentInsetStart - i8);
        if (P(this.f1350b)) {
            F(this.f1350b, i6, max, i7, 0, this.f1364r);
            i11 = this.f1350b.getMeasuredWidth() + s(this.f1350b);
            i9 = Math.max(i9, this.f1350b.getMeasuredHeight() + t(this.f1350b));
            i10 = View.combineMeasuredStates(i10, this.f1350b.getMeasuredState());
        } else {
            i11 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i11);
        iArr2[i15] = Math.max(0, currentContentInsetEnd - i11);
        if (P(this.f1358l)) {
            iArr = iArr2;
            max2 += E(this.f1358l, i6, max2, i7, 0, iArr);
            i9 = Math.max(i9, this.f1358l.getMeasuredHeight() + t(this.f1358l));
            i10 = View.combineMeasuredStates(i10, this.f1358l.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (P(this.f1354h)) {
            max2 += E(this.f1354h, i6, max2, i7, 0, iArr);
            i9 = Math.max(i9, this.f1354h.getMeasuredHeight() + t(this.f1354h));
            i10 = View.combineMeasuredStates(i10, this.f1354h.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (((g) childAt.getLayoutParams()).f1382b == 0 && P(childAt)) {
                max2 += E(childAt, i6, max2, i7, 0, iArr);
                int max3 = Math.max(i9, childAt.getMeasuredHeight() + t(childAt));
                i10 = View.combineMeasuredStates(i10, childAt.getMeasuredState());
                i9 = max3;
            } else {
                max2 = max2;
            }
        }
        int i18 = max2;
        int i19 = this.f1367u + this.f1368v;
        int i20 = this.f1365s + this.f1366t;
        if (P(this.f1351e)) {
            E(this.f1351e, i6, i18 + i20, i7, i19, iArr);
            int measuredWidth = this.f1351e.getMeasuredWidth() + s(this.f1351e);
            int measuredHeight = this.f1351e.getMeasuredHeight() + t(this.f1351e);
            i12 = measuredWidth;
            i13 = View.combineMeasuredStates(i10, this.f1351e.getMeasuredState());
            i14 = measuredHeight;
        } else {
            i12 = 0;
            i13 = i10;
            i14 = 0;
        }
        if (P(this.f1352f)) {
            i12 = Math.max(i12, E(this.f1352f, i6, i18 + i20, i7, i19 + i14, iArr));
            i14 += this.f1352f.getMeasuredHeight() + t(this.f1352f);
            i13 = View.combineMeasuredStates(i13, this.f1352f.getMeasuredState());
        }
        int max4 = Math.max(i9, i14);
        int paddingLeft = i18 + i12 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max4 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i6, (-16777216) & i13);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i7, i13 << 16);
        if (!O()) {
            i16 = resolveSizeAndState2;
        }
        setMeasuredDimension(resolveSizeAndState, i16);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuBuilder menuBuilder;
        MenuItem findItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        ActionMenuView actionMenuView = this.f1350b;
        if (actionMenuView != null) {
            menuBuilder = actionMenuView.L();
        } else {
            menuBuilder = null;
        }
        int i6 = savedState.f1373f;
        if (i6 != 0 && this.P != null && menuBuilder != null && (findItem = menuBuilder.findItem(i6)) != null) {
            findItem.expandActionView();
        }
        if (savedState.f1374g) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        h();
        i0 i0Var = this.f1369w;
        boolean z6 = true;
        if (i6 != 1) {
            z6 = false;
        }
        i0Var.f(z6);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        f fVar = this.P;
        if (fVar != null && (gVar = fVar.f1380e) != null) {
            savedState.f1373f = gVar.getItemId();
        }
        savedState.f1374g = B();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.E = false;
        }
        if (!this.E) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.E = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.E = false;
        }
        return true;
    }

    @Override // androidx.core.view.MenuHost
    public void removeMenuProvider(MenuProvider menuProvider) {
        this.J.j(menuProvider);
    }

    public void setBackInvokedCallbackEnabled(boolean z6) {
        if (this.V != z6) {
            this.V = z6;
            R();
        }
    }

    public void setCollapseContentDescription(@StringRes int i6) {
        setCollapseContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setCollapseIcon(@DrawableRes int i6) {
        setCollapseIcon(d.a.b(getContext(), i6));
    }

    @RestrictTo
    public void setCollapsible(boolean z6) {
        this.S = z6;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f1371y) {
            this.f1371y = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f1370x) {
            this.f1370x = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(@DrawableRes int i6) {
        setLogo(d.a.b(getContext(), i6));
    }

    public void setLogoDescription(@StringRes int i6) {
        setLogoDescription(getContext().getText(i6));
    }

    public void setNavigationContentDescription(@StringRes int i6) {
        setNavigationContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setNavigationIcon(@DrawableRes int i6) {
        setNavigationIcon(d.a.b(getContext(), i6));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f1353g.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.L = onMenuItemClickListener;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        j();
        this.f1350b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(@StyleRes int i6) {
        if (this.f1360n != i6) {
            this.f1360n = i6;
            if (i6 == 0) {
                this.f1359m = getContext();
            } else {
                this.f1359m = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setSubtitle(@StringRes int i6) {
        setSubtitle(getContext().getText(i6));
    }

    public void setSubtitleTextColor(@ColorInt int i6) {
        setSubtitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setTitle(@StringRes int i6) {
        setTitle(getContext().getText(i6));
    }

    public void setTitleMarginBottom(int i6) {
        this.f1368v = i6;
        requestLayout();
    }

    public void setTitleMarginEnd(int i6) {
        this.f1366t = i6;
        requestLayout();
    }

    public void setTitleMarginStart(int i6) {
        this.f1365s = i6;
        requestLayout();
    }

    public void setTitleMarginTop(int i6) {
        this.f1367u = i6;
        requestLayout();
    }

    public void setTitleTextColor(@ColorInt int i6) {
        setTitleTextColor(ColorStateList.valueOf(i6));
    }

    public boolean v() {
        f fVar = this.P;
        if (fVar != null && fVar.f1380e != null) {
            return true;
        }
        return false;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f1350b;
        if (actionMenuView != null && actionMenuView.F()) {
            return true;
        }
        return false;
    }

    public void x(int i6) {
        getMenuInflater().inflate(i6, getMenu());
    }

    public void y() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        G();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class g extends ActionBar.a {

        /* renamed from: b, reason: collision with root package name */
        int f1382b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1382b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i6, int i7) {
            super(i6, i7);
            this.f1382b = 0;
            this.f593a = 8388627;
        }

        public g(g gVar) {
            super((ActionBar.a) gVar);
            this.f1382b = 0;
            this.f1382b = gVar.f1382b;
        }

        public g(ActionBar.a aVar) {
            super(aVar);
            this.f1382b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1382b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1382b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1372z = 8388627;
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new int[2];
        this.J = new androidx.core.view.j(new Runnable() { // from class: androidx.appcompat.widget.r0
            @Override // java.lang.Runnable
            public final void run() {
                Toolbar.this.y();
            }
        });
        this.K = new ArrayList();
        this.M = new a();
        this.W = new b();
        Context context2 = getContext();
        int[] iArr = c.j.O2;
        p0 v6 = p0.v(context2, attributeSet, iArr, i6, 0);
        ViewCompat.n0(this, context, iArr, attributeSet, v6.r(), i6, 0);
        this.f1361o = v6.n(c.j.f5644q3, 0);
        this.f1362p = v6.n(c.j.f5599h3, 0);
        this.f1372z = v6.l(c.j.P2, this.f1372z);
        this.f1363q = v6.l(c.j.Q2, 48);
        int e6 = v6.e(c.j.f5614k3, 0);
        int i7 = c.j.f5639p3;
        e6 = v6.s(i7) ? v6.e(i7, e6) : e6;
        this.f1368v = e6;
        this.f1367u = e6;
        this.f1366t = e6;
        this.f1365s = e6;
        int e7 = v6.e(c.j.f5629n3, -1);
        if (e7 >= 0) {
            this.f1365s = e7;
        }
        int e8 = v6.e(c.j.f5624m3, -1);
        if (e8 >= 0) {
            this.f1366t = e8;
        }
        int e9 = v6.e(c.j.f5634o3, -1);
        if (e9 >= 0) {
            this.f1367u = e9;
        }
        int e10 = v6.e(c.j.f5619l3, -1);
        if (e10 >= 0) {
            this.f1368v = e10;
        }
        this.f1364r = v6.f(c.j.f5569b3, -1);
        int e11 = v6.e(c.j.X2, Integer.MIN_VALUE);
        int e12 = v6.e(c.j.T2, Integer.MIN_VALUE);
        int f6 = v6.f(c.j.V2, 0);
        int f7 = v6.f(c.j.W2, 0);
        h();
        this.f1369w.e(f6, f7);
        if (e11 != Integer.MIN_VALUE || e12 != Integer.MIN_VALUE) {
            this.f1369w.g(e11, e12);
        }
        this.f1370x = v6.e(c.j.Y2, Integer.MIN_VALUE);
        this.f1371y = v6.e(c.j.U2, Integer.MIN_VALUE);
        this.f1355i = v6.g(c.j.S2);
        this.f1356j = v6.p(c.j.R2);
        CharSequence p6 = v6.p(c.j.f5609j3);
        if (!TextUtils.isEmpty(p6)) {
            setTitle(p6);
        }
        CharSequence p7 = v6.p(c.j.f5594g3);
        if (!TextUtils.isEmpty(p7)) {
            setSubtitle(p7);
        }
        this.f1359m = getContext();
        setPopupTheme(v6.n(c.j.f5589f3, 0));
        Drawable g6 = v6.g(c.j.f5584e3);
        if (g6 != null) {
            setNavigationIcon(g6);
        }
        CharSequence p8 = v6.p(c.j.f5579d3);
        if (!TextUtils.isEmpty(p8)) {
            setNavigationContentDescription(p8);
        }
        Drawable g7 = v6.g(c.j.Z2);
        if (g7 != null) {
            setLogo(g7);
        }
        CharSequence p9 = v6.p(c.j.f5564a3);
        if (!TextUtils.isEmpty(p9)) {
            setLogoDescription(p9);
        }
        int i8 = c.j.f5649r3;
        if (v6.s(i8)) {
            setTitleTextColor(v6.c(i8));
        }
        int i9 = c.j.f5604i3;
        if (v6.s(i9)) {
            setSubtitleTextColor(v6.c(i9));
        }
        int i10 = c.j.f5574c3;
        if (v6.s(i10)) {
            x(v6.n(i10, 0));
        }
        v6.w();
    }

    public void setCollapseContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f1357k;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            g();
            this.f1357k.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f1357k;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f1355i);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f1354h)) {
                c(this.f1354h, true);
            }
        } else {
            ImageView imageView = this.f1354h;
            if (imageView != null && z(imageView)) {
                removeView(this.f1354h);
                this.H.remove(this.f1354h);
            }
        }
        ImageView imageView2 = this.f1354h;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f1354h;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f1353g;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            u0.a(this.f1353g, charSequence);
        }
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f1353g)) {
                c(this.f1353g, true);
            }
        } else {
            ImageButton imageButton = this.f1353g;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f1353g);
                this.H.remove(this.f1353g);
            }
        }
        ImageButton imageButton2 = this.f1353g;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1352f == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1352f = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1352f.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f1362p;
                if (i6 != 0) {
                    this.f1352f.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.D;
                if (colorStateList != null) {
                    this.f1352f.setTextColor(colorStateList);
                }
            }
            if (!z(this.f1352f)) {
                c(this.f1352f, true);
            }
        } else {
            TextView textView = this.f1352f;
            if (textView != null && z(textView)) {
                removeView(this.f1352f);
                this.H.remove(this.f1352f);
            }
        }
        TextView textView2 = this.f1352f;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.B = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.D = colorStateList;
        TextView textView = this.f1352f;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1351e == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1351e = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1351e.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f1361o;
                if (i6 != 0) {
                    this.f1351e.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.C;
                if (colorStateList != null) {
                    this.f1351e.setTextColor(colorStateList);
                }
            }
            if (!z(this.f1351e)) {
                c(this.f1351e, true);
            }
        } else {
            TextView textView = this.f1351e;
            if (textView != null && z(textView)) {
                removeView(this.f1351e);
                this.H.remove(this.f1351e);
            }
        }
        TextView textView2 = this.f1351e;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.A = charSequence;
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.C = colorStateList;
        TextView textView = this.f1351e;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        int f1373f;

        /* renamed from: g, reason: collision with root package name */
        boolean f1374g;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1373f = parcel.readInt();
            this.f1374g = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f1373f);
            parcel.writeInt(this.f1374g ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f implements MenuPresenter {

        /* renamed from: b, reason: collision with root package name */
        MenuBuilder f1379b;

        /* renamed from: e, reason: collision with root package name */
        androidx.appcompat.view.menu.g f1380e;

        f() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void c(boolean z6) {
            if (this.f1380e != null) {
                MenuBuilder menuBuilder = this.f1379b;
                if (menuBuilder != null) {
                    int size = menuBuilder.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        if (this.f1379b.getItem(i6) == this.f1380e) {
                            return;
                        }
                    }
                }
                e(this.f1379b, this.f1380e);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean e(MenuBuilder menuBuilder, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f1358l;
            if (callback instanceof CollapsibleActionView) {
                ((CollapsibleActionView) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1358l);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1357k);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1358l = null;
            toolbar3.a();
            this.f1380e = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean f(MenuBuilder menuBuilder, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f1357k.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1357k);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1357k);
            }
            Toolbar.this.f1358l = gVar.getActionView();
            this.f1380e = gVar;
            ViewParent parent2 = Toolbar.this.f1358l.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1358l);
                }
                g generateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                generateDefaultLayoutParams.f593a = (toolbar4.f1363q & 112) | 8388611;
                generateDefaultLayoutParams.f1382b = 2;
                toolbar4.f1358l.setLayoutParams(generateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1358l);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f1358l;
            if (callback instanceof CollapsibleActionView) {
                ((CollapsibleActionView) callback).onActionViewExpanded();
            }
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void i(Context context, MenuBuilder menuBuilder) {
            androidx.appcompat.view.menu.g gVar;
            MenuBuilder menuBuilder2 = this.f1379b;
            if (menuBuilder2 != null && (gVar = this.f1380e) != null) {
                menuBuilder2.f(gVar);
            }
            this.f1379b = menuBuilder;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean l(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public Parcelable m() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void j(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void b(MenuBuilder menuBuilder, boolean z6) {
        }
    }
}
