package androidx.appcompat.widget;

import A3.a;
import X2.AbstractC0322s4;
import Y2.P;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.C0644a0;
import g3.J1;
import i.AbstractC1449a;
import java.util.ArrayList;
import java.util.Iterator;
import l.C1512c;
import m.MenuC1570i;
import m.MenuItemC1571j;
import mx.kelder.R;
import n.A0;
import n.C1583A;
import n.C1599f;
import n.C1605i;
import n.C1613q;
import n.H;
import n.H0;
import n.m0;
import n.s0;
import n.t0;
import n.u0;
import n.v0;
import n.w0;
import n.x0;
import n.y0;
import n.z0;
import w0.C1826k;
import w0.I;
import w0.InterfaceC1823h;
import w0.InterfaceC1827l;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC1823h {

    /* renamed from: A0, reason: collision with root package name */
    public final int[] f5465A0;
    public final C1826k B0;

    /* renamed from: C0, reason: collision with root package name */
    public ArrayList f5466C0;

    /* renamed from: D0, reason: collision with root package name */
    public final t0 f5467D0;

    /* renamed from: E0, reason: collision with root package name */
    public A0 f5468E0;

    /* renamed from: F0, reason: collision with root package name */
    public w0 f5469F0;

    /* renamed from: G0, reason: collision with root package name */
    public boolean f5470G0;

    /* renamed from: H0, reason: collision with root package name */
    public OnBackInvokedCallback f5471H0;

    /* renamed from: I0, reason: collision with root package name */
    public OnBackInvokedDispatcher f5472I0;

    /* renamed from: J0, reason: collision with root package name */
    public boolean f5473J0;

    /* renamed from: K0, reason: collision with root package name */
    public final a f5474K0;

    /* renamed from: S, reason: collision with root package name */
    public ActionMenuView f5475S;

    /* renamed from: T, reason: collision with root package name */
    public C1583A f5476T;

    /* renamed from: U, reason: collision with root package name */
    public C1583A f5477U;

    /* renamed from: V, reason: collision with root package name */
    public C1613q f5478V;

    /* renamed from: W, reason: collision with root package name */
    public AppCompatImageView f5479W;

    /* renamed from: a0, reason: collision with root package name */
    public final Drawable f5480a0;

    /* renamed from: b0, reason: collision with root package name */
    public final CharSequence f5481b0;

    /* renamed from: c0, reason: collision with root package name */
    public C1613q f5482c0;

    /* renamed from: d0, reason: collision with root package name */
    public View f5483d0;

    /* renamed from: e0, reason: collision with root package name */
    public Context f5484e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f5485f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f5486g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f5487h0;

    /* renamed from: i0, reason: collision with root package name */
    public final int f5488i0;

    /* renamed from: j0, reason: collision with root package name */
    public final int f5489j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f5490k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f5491l0;
    public int m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f5492n0;

    /* renamed from: o0, reason: collision with root package name */
    public m0 f5493o0;
    public int p0;
    public int q0;

    /* renamed from: r0, reason: collision with root package name */
    public final int f5494r0;

    /* renamed from: s0, reason: collision with root package name */
    public CharSequence f5495s0;

    /* renamed from: t0, reason: collision with root package name */
    public CharSequence f5496t0;

    /* renamed from: u0, reason: collision with root package name */
    public ColorStateList f5497u0;

    /* renamed from: v0, reason: collision with root package name */
    public ColorStateList f5498v0;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f5499w0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f5500x0;

    /* renamed from: y0, reason: collision with root package name */
    public final ArrayList f5501y0;

    /* renamed from: z0, reason: collision with root package name */
    public final ArrayList f5502z0;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f5494r0 = 8388627;
        this.f5501y0 = new ArrayList();
        this.f5502z0 = new ArrayList();
        this.f5465A0 = new int[2];
        this.B0 = new C1826k(new s0(this, 1));
        this.f5466C0 = new ArrayList();
        this.f5467D0 = new t0(this);
        this.f5474K0 = new a(26, this);
        Context context2 = getContext();
        int[] iArr = AbstractC1449a.f9975s;
        J1 h6 = J1.h(context2, attributeSet, iArr, R.attr.toolbarStyle);
        I.d(this, context, iArr, attributeSet, (TypedArray) h6.f9191V, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) h6.f9191V;
        this.f5486g0 = typedArray.getResourceId(28, 0);
        this.f5487h0 = typedArray.getResourceId(19, 0);
        this.f5494r0 = typedArray.getInteger(0, 8388627);
        this.f5488i0 = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f5492n0 = dimensionPixelOffset;
        this.m0 = dimensionPixelOffset;
        this.f5491l0 = dimensionPixelOffset;
        this.f5490k0 = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f5490k0 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f5491l0 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.m0 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f5492n0 = dimensionPixelOffset5;
        }
        this.f5489j0 = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        m0 m0Var = this.f5493o0;
        m0Var.f11188h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            m0Var.f11185e = dimensionPixelSize;
            m0Var.f11181a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            m0Var.f11186f = dimensionPixelSize2;
            m0Var.f11182b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            m0Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.p0 = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.q0 = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f5480a0 = h6.e(4);
        this.f5481b0 = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f5484e0 = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable e6 = h6.e(16);
        if (e6 != null) {
            setNavigationIcon(e6);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable e7 = h6.e(11);
        if (e7 != null) {
            setLogo(e7);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(h6.d(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(h6.d(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        h6.j();
    }

    public static x0 g() {
        x0 x0Var = new x0(-2, -2);
        x0Var.f11232b = 0;
        x0Var.f11231a = 8388627;
        return x0Var;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i5 = 0; i5 < menu.size(); i5++) {
            arrayList.add(menu.getItem(i5));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C1512c(getContext());
    }

    public static x0 h(ViewGroup.LayoutParams layoutParams) {
        boolean z2 = layoutParams instanceof x0;
        if (z2) {
            x0 x0Var = (x0) layoutParams;
            x0 x0Var2 = new x0(x0Var);
            x0Var2.f11232b = 0;
            x0Var2.f11232b = x0Var.f11232b;
            return x0Var2;
        }
        if (z2) {
            x0 x0Var3 = new x0((x0) layoutParams);
            x0Var3.f11232b = 0;
            return x0Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            x0 x0Var4 = new x0(layoutParams);
            x0Var4.f11232b = 0;
            return x0Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        x0 x0Var5 = new x0(marginLayoutParams);
        x0Var5.f11232b = 0;
        ((ViewGroup.MarginLayoutParams) x0Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) x0Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) x0Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) x0Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return x0Var5;
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i5, ArrayList arrayList) {
        boolean z2 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, getLayoutDirection());
        arrayList.clear();
        if (!z2) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                x0 x0Var = (x0) childAt.getLayoutParams();
                if (x0Var.f11232b == 0 && r(childAt)) {
                    int i7 = x0Var.f11231a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i7, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            View childAt2 = getChildAt(i8);
            x0 x0Var2 = (x0) childAt2.getLayoutParams();
            if (x0Var2.f11232b == 0 && r(childAt2)) {
                int i9 = x0Var2.f11231a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i9, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    @Override // w0.InterfaceC1823h
    public final void addMenuProvider(InterfaceC1827l interfaceC1827l) {
        C1826k c1826k = this.B0;
        c1826k.f12356b.add(interfaceC1827l);
        c1826k.f12355a.run();
    }

    public final void b(View view, boolean z2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        x0 g2 = layoutParams == null ? g() : !checkLayoutParams(layoutParams) ? h(layoutParams) : (x0) layoutParams;
        g2.f11232b = 1;
        if (!z2 || this.f5483d0 == null) {
            addView(view, g2);
        } else {
            view.setLayoutParams(g2);
            this.f5502z0.add(view);
        }
    }

    public final void c() {
        if (this.f5482c0 == null) {
            C1613q c1613q = new C1613q(getContext());
            this.f5482c0 = c1613q;
            c1613q.setImageDrawable(this.f5480a0);
            this.f5482c0.setContentDescription(this.f5481b0);
            x0 g2 = g();
            g2.f11231a = (this.f5488i0 & 112) | 8388611;
            g2.f11232b = 2;
            this.f5482c0.setLayoutParams(g2);
            this.f5482c0.setOnClickListener(new u0(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof x0);
    }

    public final void d() {
        if (this.f5493o0 == null) {
            m0 m0Var = new m0();
            m0Var.f11181a = 0;
            m0Var.f11182b = 0;
            m0Var.f11183c = Integer.MIN_VALUE;
            m0Var.f11184d = Integer.MIN_VALUE;
            m0Var.f11185e = 0;
            m0Var.f11186f = 0;
            m0Var.f11187g = false;
            m0Var.f11188h = false;
            this.f5493o0 = m0Var;
        }
    }

    public final void e() {
        if (this.f5475S == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f5475S = actionMenuView;
            actionMenuView.setPopupTheme(this.f5485f0);
            this.f5475S.setOnMenuItemClickListener(this.f5467D0);
            ActionMenuView actionMenuView2 = this.f5475S;
            t0 t0Var = new t0(this);
            actionMenuView2.getClass();
            actionMenuView2.f5403o0 = t0Var;
            x0 g2 = g();
            g2.f11231a = (this.f5488i0 & 112) | 8388613;
            this.f5475S.setLayoutParams(g2);
            b(this.f5475S, false);
        }
        ActionMenuView actionMenuView3 = this.f5475S;
        if (actionMenuView3.f5400k0 == null) {
            MenuC1570i menuC1570i = (MenuC1570i) actionMenuView3.getMenu();
            if (this.f5469F0 == null) {
                this.f5469F0 = new w0(this);
            }
            this.f5475S.setExpandedActionViewsExclusive(true);
            menuC1570i.b(this.f5469F0, this.f5484e0);
            s();
        }
    }

    public final void f() {
        if (this.f5478V == null) {
            this.f5478V = new C1613q(getContext());
            x0 g2 = g();
            g2.f11231a = (this.f5488i0 & 112) | 8388611;
            this.f5478V.setLayoutParams(g2);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C1613q c1613q = this.f5482c0;
        if (c1613q != null) {
            return c1613q.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C1613q c1613q = this.f5482c0;
        if (c1613q != null) {
            return c1613q.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        m0 m0Var = this.f5493o0;
        if (m0Var != null) {
            return m0Var.f11187g ? m0Var.f11181a : m0Var.f11182b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i5 = this.q0;
        return i5 != Integer.MIN_VALUE ? i5 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        m0 m0Var = this.f5493o0;
        if (m0Var != null) {
            return m0Var.f11181a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        m0 m0Var = this.f5493o0;
        if (m0Var != null) {
            return m0Var.f11182b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        m0 m0Var = this.f5493o0;
        if (m0Var != null) {
            return m0Var.f11187g ? m0Var.f11182b : m0Var.f11181a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i5 = this.p0;
        return i5 != Integer.MIN_VALUE ? i5 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC1570i menuC1570i;
        ActionMenuView actionMenuView = this.f5475S;
        return (actionMenuView == null || (menuC1570i = actionMenuView.f5400k0) == null || !menuC1570i.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.q0, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.p0, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f5479W;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f5479W;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f5475S.getMenu();
    }

    public View getNavButtonView() {
        return this.f5478V;
    }

    public CharSequence getNavigationContentDescription() {
        C1613q c1613q = this.f5478V;
        if (c1613q != null) {
            return c1613q.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C1613q c1613q = this.f5478V;
        if (c1613q != null) {
            return c1613q.getDrawable();
        }
        return null;
    }

    public C1605i getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f5475S.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f5484e0;
    }

    public int getPopupTheme() {
        return this.f5485f0;
    }

    public CharSequence getSubtitle() {
        return this.f5496t0;
    }

    public final TextView getSubtitleTextView() {
        return this.f5477U;
    }

    public CharSequence getTitle() {
        return this.f5495s0;
    }

    public int getTitleMarginBottom() {
        return this.f5492n0;
    }

    public int getTitleMarginEnd() {
        return this.f5491l0;
    }

    public int getTitleMarginStart() {
        return this.f5490k0;
    }

    public int getTitleMarginTop() {
        return this.m0;
    }

    public final TextView getTitleTextView() {
        return this.f5476T;
    }

    public H getWrapper() {
        Drawable drawable;
        if (this.f5468E0 == null) {
            A0 a02 = new A0();
            a02.f11019l = 0;
            a02.f11009a = this;
            a02.f11016h = getTitle();
            a02.f11017i = getSubtitle();
            a02.f11015g = a02.f11016h != null;
            a02.f11014f = getNavigationIcon();
            J1 h6 = J1.h(getContext(), null, AbstractC1449a.f9958a, R.attr.actionBarStyle);
            a02.f11020m = h6.e(15);
            TypedArray typedArray = (TypedArray) h6.f9191V;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                a02.f11015g = true;
                a02.f11016h = text;
                if ((a02.f11010b & 8) != 0) {
                    Toolbar toolbar = a02.f11009a;
                    toolbar.setTitle(text);
                    if (a02.f11015g) {
                        I.f(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                a02.f11017i = text2;
                if ((a02.f11010b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable e6 = h6.e(20);
            if (e6 != null) {
                a02.f11013e = e6;
                a02.c();
            }
            Drawable e7 = h6.e(17);
            if (e7 != null) {
                a02.f11012d = e7;
                a02.c();
            }
            if (a02.f11014f == null && (drawable = a02.f11020m) != null) {
                a02.f11014f = drawable;
                int i5 = a02.f11010b & 4;
                Toolbar toolbar2 = a02.f11009a;
                if (i5 != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            a02.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = a02.f11011c;
                if (view != null && (a02.f11010b & 16) != 0) {
                    removeView(view);
                }
                a02.f11011c = inflate;
                if (inflate != null && (a02.f11010b & 16) != 0) {
                    addView(inflate);
                }
                a02.a(a02.f11010b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.f5493o0.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f5486g0 = resourceId2;
                C1583A c1583a = this.f5476T;
                if (c1583a != null) {
                    c1583a.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f5487h0 = resourceId3;
                C1583A c1583a2 = this.f5477U;
                if (c1583a2 != null) {
                    c1583a2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            h6.j();
            if (R.string.abc_action_bar_up_description != a02.f11019l) {
                a02.f11019l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i6 = a02.f11019l;
                    a02.j = i6 != 0 ? getContext().getString(i6) : null;
                    a02.b();
                }
            }
            a02.j = getNavigationContentDescription();
            setNavigationOnClickListener(new u0(a02));
            this.f5468E0 = a02;
        }
        return this.f5468E0;
    }

    public final int i(View view, int i5) {
        x0 x0Var = (x0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i6 = i5 > 0 ? (measuredHeight - i5) / 2 : 0;
        int i7 = x0Var.f11231a & 112;
        if (i7 != 16 && i7 != 48 && i7 != 80) {
            i7 = this.f5494r0 & 112;
        }
        if (i7 == 48) {
            return getPaddingTop() - i6;
        }
        if (i7 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) x0Var).bottomMargin) - i6;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i8 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i9 = ((ViewGroup.MarginLayoutParams) x0Var).topMargin;
        if (i8 < i9) {
            i8 = i9;
        } else {
            int i10 = (((height - paddingBottom) - measuredHeight) - i8) - paddingTop;
            int i11 = ((ViewGroup.MarginLayoutParams) x0Var).bottomMargin;
            if (i10 < i11) {
                i8 = Math.max(0, i8 - (i11 - i10));
            }
        }
        return paddingTop + i8;
    }

    public final void l() {
        Iterator it = this.f5466C0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = this.B0.f12356b.iterator();
        while (it2.hasNext()) {
            ((C0644a0) ((InterfaceC1827l) it2.next())).f5912a.k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f5466C0 = currentMenuItems2;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.f5502z0.contains(view);
    }

    public final int n(View view, int i5, int i6, int[] iArr) {
        x0 x0Var = (x0) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) x0Var).leftMargin - iArr[0];
        int max = Math.max(0, i7) + i5;
        iArr[0] = Math.max(0, -i7);
        int i8 = i(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, i8, max + measuredWidth, view.getMeasuredHeight() + i8);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) x0Var).rightMargin + max;
    }

    public final int o(View view, int i5, int i6, int[] iArr) {
        x0 x0Var = (x0) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) x0Var).rightMargin - iArr[1];
        int max = i5 - Math.max(0, i7);
        iArr[1] = Math.max(0, -i7);
        int i8 = i(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, i8, max, view.getMeasuredHeight() + i8);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) x0Var).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f5474K0);
        s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f5500x0 = false;
        }
        if (!this.f5500x0) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f5500x0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f5500x0 = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x028f A[LOOP:0: B:39:0x028d->B:40:0x028f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a7 A[LOOP:1: B:43:0x02a5->B:44:0x02a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02c8 A[LOOP:2: B:47:0x02c6->B:48:0x02c8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0318 A[LOOP:3: B:56:0x0316->B:57:0x0318, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0218  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        char c6;
        Object[] objArr;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z2 = H0.f11056a;
        int i14 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c6 = 0;
        } else {
            c6 = 1;
            objArr = false;
        }
        if (r(this.f5478V)) {
            q(this.f5478V, i5, 0, i6, this.f5489j0);
            i7 = j(this.f5478V) + this.f5478V.getMeasuredWidth();
            i8 = Math.max(0, k(this.f5478V) + this.f5478V.getMeasuredHeight());
            i9 = View.combineMeasuredStates(0, this.f5478V.getMeasuredState());
        } else {
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        if (r(this.f5482c0)) {
            q(this.f5482c0, i5, 0, i6, this.f5489j0);
            i7 = j(this.f5482c0) + this.f5482c0.getMeasuredWidth();
            i8 = Math.max(i8, k(this.f5482c0) + this.f5482c0.getMeasuredHeight());
            i9 = View.combineMeasuredStates(i9, this.f5482c0.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i7);
        int max2 = Math.max(0, currentContentInsetStart - i7);
        Object[] objArr2 = objArr;
        int[] iArr = this.f5465A0;
        iArr[objArr2 == true ? 1 : 0] = max2;
        if (r(this.f5475S)) {
            q(this.f5475S, i5, max, i6, this.f5489j0);
            i10 = j(this.f5475S) + this.f5475S.getMeasuredWidth();
            i8 = Math.max(i8, k(this.f5475S) + this.f5475S.getMeasuredHeight());
            i9 = View.combineMeasuredStates(i9, this.f5475S.getMeasuredState());
        } else {
            i10 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i10);
        iArr[c6] = Math.max(0, currentContentInsetEnd - i10);
        if (r(this.f5483d0)) {
            max3 += p(this.f5483d0, i5, max3, i6, 0, iArr);
            i8 = Math.max(i8, k(this.f5483d0) + this.f5483d0.getMeasuredHeight());
            i9 = View.combineMeasuredStates(i9, this.f5483d0.getMeasuredState());
        }
        if (r(this.f5479W)) {
            max3 += p(this.f5479W, i5, max3, i6, 0, iArr);
            i8 = Math.max(i8, k(this.f5479W) + this.f5479W.getMeasuredHeight());
            i9 = View.combineMeasuredStates(i9, this.f5479W.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (((x0) childAt.getLayoutParams()).f11232b == 0 && r(childAt)) {
                max3 += p(childAt, i5, max3, i6, 0, iArr);
                int max4 = Math.max(i8, k(childAt) + childAt.getMeasuredHeight());
                i9 = View.combineMeasuredStates(i9, childAt.getMeasuredState());
                i8 = max4;
            } else {
                max3 = max3;
            }
        }
        int i16 = max3;
        int i17 = this.m0 + this.f5492n0;
        int i18 = this.f5490k0 + this.f5491l0;
        if (r(this.f5476T)) {
            p(this.f5476T, i5, i16 + i18, i6, i17, iArr);
            int j = j(this.f5476T) + this.f5476T.getMeasuredWidth();
            i11 = k(this.f5476T) + this.f5476T.getMeasuredHeight();
            i12 = View.combineMeasuredStates(i9, this.f5476T.getMeasuredState());
            i13 = j;
        } else {
            i11 = 0;
            i12 = i9;
            i13 = 0;
        }
        if (r(this.f5477U)) {
            i13 = Math.max(i13, p(this.f5477U, i5, i16 + i18, i6, i17 + i11, iArr));
            i11 += k(this.f5477U) + this.f5477U.getMeasuredHeight();
            i12 = View.combineMeasuredStates(i12, this.f5477U.getMeasuredState());
        }
        int max5 = Math.max(i8, i11);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i16 + i13;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i5, (-16777216) & i12);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i6, i12 << 16);
        if (this.f5470G0) {
            int childCount2 = getChildCount();
            for (int i19 = 0; i19 < childCount2; i19++) {
                View childAt2 = getChildAt(i19);
                if (!r(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i14);
        }
        i14 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i14);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof z0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z0 z0Var = (z0) parcelable;
        super.onRestoreInstanceState(z0Var.f24S);
        ActionMenuView actionMenuView = this.f5475S;
        MenuC1570i menuC1570i = actionMenuView != null ? actionMenuView.f5400k0 : null;
        int i5 = z0Var.f11235U;
        if (i5 != 0 && this.f5469F0 != null && menuC1570i != null && (findItem = menuC1570i.findItem(i5)) != null) {
            findItem.expandActionView();
        }
        if (z0Var.f11236V) {
            a aVar = this.f5474K0;
            removeCallbacks(aVar);
            post(aVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i5) {
        super.onRtlPropertiesChanged(i5);
        d();
        m0 m0Var = this.f5493o0;
        boolean z2 = i5 == 1;
        if (z2 == m0Var.f11187g) {
            return;
        }
        m0Var.f11187g = z2;
        if (!m0Var.f11188h) {
            m0Var.f11181a = m0Var.f11185e;
            m0Var.f11182b = m0Var.f11186f;
            return;
        }
        if (z2) {
            int i6 = m0Var.f11184d;
            if (i6 == Integer.MIN_VALUE) {
                i6 = m0Var.f11185e;
            }
            m0Var.f11181a = i6;
            int i7 = m0Var.f11183c;
            if (i7 == Integer.MIN_VALUE) {
                i7 = m0Var.f11186f;
            }
            m0Var.f11182b = i7;
            return;
        }
        int i8 = m0Var.f11183c;
        if (i8 == Integer.MIN_VALUE) {
            i8 = m0Var.f11185e;
        }
        m0Var.f11181a = i8;
        int i9 = m0Var.f11184d;
        if (i9 == Integer.MIN_VALUE) {
            i9 = m0Var.f11186f;
        }
        m0Var.f11182b = i9;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C1605i c1605i;
        C1599f c1599f;
        MenuItemC1571j menuItemC1571j;
        z0 z0Var = new z0(super.onSaveInstanceState());
        w0 w0Var = this.f5469F0;
        if (w0Var != null && (menuItemC1571j = w0Var.f11229T) != null) {
            z0Var.f11235U = menuItemC1571j.f10805a;
        }
        ActionMenuView actionMenuView = this.f5475S;
        z0Var.f11236V = (actionMenuView == null || (c1605i = actionMenuView.f5402n0) == null || (c1599f = c1605i.f11158j0) == null || !c1599f.b()) ? false : true;
        return z0Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5499w0 = false;
        }
        if (!this.f5499w0) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f5499w0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f5499w0 = false;
        return true;
    }

    public final int p(View view, int i5, int i6, int i7, int i8, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i9 = marginLayoutParams.leftMargin - iArr[0];
        int i10 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i10) + Math.max(0, i9);
        iArr[0] = Math.max(0, -i9);
        iArr[1] = Math.max(0, -i10);
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingRight() + getPaddingLeft() + max + i6, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i7, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i8, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void q(View view, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i7, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i8 >= 0) {
            if (mode != 0) {
                i8 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i8);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    @Override // w0.InterfaceC1823h
    public final void removeMenuProvider(InterfaceC1827l interfaceC1827l) {
        this.B0.b(interfaceC1827l);
    }

    public final void s() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a3 = v0.a(this);
            w0 w0Var = this.f5469F0;
            boolean z2 = (w0Var == null || w0Var.f11229T == null || a3 == null || !isAttachedToWindow() || !this.f5473J0) ? false : true;
            if (z2 && this.f5472I0 == null) {
                if (this.f5471H0 == null) {
                    this.f5471H0 = v0.b(new s0(this, 0));
                }
                v0.c(a3, this.f5471H0);
                this.f5472I0 = a3;
                return;
            }
            if (z2 || (onBackInvokedDispatcher = this.f5472I0) == null) {
                return;
            }
            v0.d(onBackInvokedDispatcher, this.f5471H0);
            this.f5472I0 = null;
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z2) {
        if (this.f5473J0 != z2) {
            this.f5473J0 = z2;
            s();
        }
    }

    public void setCollapseContentDescription(int i5) {
        setCollapseContentDescription(i5 != 0 ? getContext().getText(i5) : null);
    }

    public void setCollapseIcon(int i5) {
        setCollapseIcon(AbstractC0322s4.b(getContext(), i5));
    }

    public void setCollapsible(boolean z2) {
        this.f5470G0 = z2;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i5) {
        if (i5 < 0) {
            i5 = Integer.MIN_VALUE;
        }
        if (i5 != this.q0) {
            this.q0 = i5;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i5) {
        if (i5 < 0) {
            i5 = Integer.MIN_VALUE;
        }
        if (i5 != this.p0) {
            this.p0 = i5;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i5) {
        setLogo(AbstractC0322s4.b(getContext(), i5));
    }

    public void setLogoDescription(int i5) {
        setLogoDescription(getContext().getText(i5));
    }

    public void setNavigationContentDescription(int i5) {
        setNavigationContentDescription(i5 != 0 ? getContext().getText(i5) : null);
    }

    public void setNavigationIcon(int i5) {
        setNavigationIcon(AbstractC0322s4.b(getContext(), i5));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.f5478V.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f5475S.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i5) {
        if (this.f5485f0 != i5) {
            this.f5485f0 = i5;
            if (i5 == 0) {
                this.f5484e0 = getContext();
            } else {
                this.f5484e0 = new ContextThemeWrapper(getContext(), i5);
            }
        }
    }

    public void setSubtitle(int i5) {
        setSubtitle(getContext().getText(i5));
    }

    public void setSubtitleTextColor(int i5) {
        setSubtitleTextColor(ColorStateList.valueOf(i5));
    }

    public void setTitle(int i5) {
        setTitle(getContext().getText(i5));
    }

    public void setTitleMarginBottom(int i5) {
        this.f5492n0 = i5;
        requestLayout();
    }

    public void setTitleMarginEnd(int i5) {
        this.f5491l0 = i5;
        requestLayout();
    }

    public void setTitleMarginStart(int i5) {
        this.f5490k0 = i5;
        requestLayout();
    }

    public void setTitleMarginTop(int i5) {
        this.m0 = i5;
        requestLayout();
    }

    public void setTitleTextColor(int i5) {
        setTitleTextColor(ColorStateList.valueOf(i5));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        x0 x0Var = new x0(context, attributeSet);
        x0Var.f11231a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1449a.f9959b);
        x0Var.f11231a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        x0Var.f11232b = 0;
        return x0Var;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C1613q c1613q = this.f5482c0;
        if (c1613q != null) {
            c1613q.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f5482c0.setImageDrawable(drawable);
        } else {
            C1613q c1613q = this.f5482c0;
            if (c1613q != null) {
                c1613q.setImageDrawable(this.f5480a0);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f5479W == null) {
                this.f5479W = new AppCompatImageView(getContext(), null);
            }
            if (!m(this.f5479W)) {
                b(this.f5479W, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f5479W;
            if (appCompatImageView != null && m(appCompatImageView)) {
                removeView(this.f5479W);
                this.f5502z0.remove(this.f5479W);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f5479W;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f5479W == null) {
            this.f5479W = new AppCompatImageView(getContext(), null);
        }
        AppCompatImageView appCompatImageView = this.f5479W;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        C1613q c1613q = this.f5478V;
        if (c1613q != null) {
            c1613q.setContentDescription(charSequence);
            P.a(this.f5478V, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.f5478V)) {
                b(this.f5478V, true);
            }
        } else {
            C1613q c1613q = this.f5478V;
            if (c1613q != null && m(c1613q)) {
                removeView(this.f5478V);
                this.f5502z0.remove(this.f5478V);
            }
        }
        C1613q c1613q2 = this.f5478V;
        if (c1613q2 != null) {
            c1613q2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C1583A c1583a = this.f5477U;
            if (c1583a != null && m(c1583a)) {
                removeView(this.f5477U);
                this.f5502z0.remove(this.f5477U);
            }
        } else {
            if (this.f5477U == null) {
                Context context = getContext();
                C1583A c1583a2 = new C1583A(context, null);
                this.f5477U = c1583a2;
                c1583a2.setSingleLine();
                this.f5477U.setEllipsize(TextUtils.TruncateAt.END);
                int i5 = this.f5487h0;
                if (i5 != 0) {
                    this.f5477U.setTextAppearance(context, i5);
                }
                ColorStateList colorStateList = this.f5498v0;
                if (colorStateList != null) {
                    this.f5477U.setTextColor(colorStateList);
                }
            }
            if (!m(this.f5477U)) {
                b(this.f5477U, true);
            }
        }
        C1583A c1583a3 = this.f5477U;
        if (c1583a3 != null) {
            c1583a3.setText(charSequence);
        }
        this.f5496t0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f5498v0 = colorStateList;
        C1583A c1583a = this.f5477U;
        if (c1583a != null) {
            c1583a.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C1583A c1583a = this.f5476T;
            if (c1583a != null && m(c1583a)) {
                removeView(this.f5476T);
                this.f5502z0.remove(this.f5476T);
            }
        } else {
            if (this.f5476T == null) {
                Context context = getContext();
                C1583A c1583a2 = new C1583A(context, null);
                this.f5476T = c1583a2;
                c1583a2.setSingleLine();
                this.f5476T.setEllipsize(TextUtils.TruncateAt.END);
                int i5 = this.f5486g0;
                if (i5 != 0) {
                    this.f5476T.setTextAppearance(context, i5);
                }
                ColorStateList colorStateList = this.f5497u0;
                if (colorStateList != null) {
                    this.f5476T.setTextColor(colorStateList);
                }
            }
            if (!m(this.f5476T)) {
                b(this.f5476T, true);
            }
        }
        C1583A c1583a3 = this.f5476T;
        if (c1583a3 != null) {
            c1583a3.setText(charSequence);
        }
        this.f5495s0 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f5497u0 = colorStateList;
        C1583A c1583a = this.f5476T;
        if (c1583a != null) {
            c1583a.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(y0 y0Var) {
    }
}
