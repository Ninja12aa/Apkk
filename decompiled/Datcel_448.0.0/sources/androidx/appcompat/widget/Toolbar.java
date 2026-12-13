package androidx.appcompat.widget;

import C6.c;
import U.L;
import Y6.f;
import a7.C0363a;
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
import com.google.android.material.datepicker.j;
import com.linn.datcel.R;
import j.AbstractC0847a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import l0.C0922E;
import o.h;
import o4.C1035e;
import p.l;
import p.n;
import p2.b;
import q.C1120k;
import q.C1145x;
import q.InterfaceC1117i0;
import q.O0;
import q.U0;
import q.V0;
import q.W0;
import q.X0;
import q.Y0;
import q.Z;
import q.Z0;
import q.a1;
import q.b1;
import q.j1;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A, reason: collision with root package name */
    public final int f8713A;

    /* renamed from: B, reason: collision with root package name */
    public final int f8714B;

    /* renamed from: C, reason: collision with root package name */
    public int f8715C;

    /* renamed from: D, reason: collision with root package name */
    public int f8716D;

    /* renamed from: E, reason: collision with root package name */
    public int f8717E;

    /* renamed from: F, reason: collision with root package name */
    public int f8718F;

    /* renamed from: G, reason: collision with root package name */
    public O0 f8719G;

    /* renamed from: H, reason: collision with root package name */
    public int f8720H;

    /* renamed from: I, reason: collision with root package name */
    public int f8721I;

    /* renamed from: J, reason: collision with root package name */
    public final int f8722J;

    /* renamed from: K, reason: collision with root package name */
    public CharSequence f8723K;

    /* renamed from: L, reason: collision with root package name */
    public CharSequence f8724L;

    /* renamed from: M, reason: collision with root package name */
    public ColorStateList f8725M;

    /* renamed from: N, reason: collision with root package name */
    public ColorStateList f8726N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f8727O;
    public boolean P;

    /* renamed from: Q, reason: collision with root package name */
    public final ArrayList f8728Q;

    /* renamed from: R, reason: collision with root package name */
    public final ArrayList f8729R;

    /* renamed from: S, reason: collision with root package name */
    public final int[] f8730S;

    /* renamed from: T, reason: collision with root package name */
    public final b f8731T;

    /* renamed from: U, reason: collision with root package name */
    public ArrayList f8732U;

    /* renamed from: V, reason: collision with root package name */
    public final f f8733V;

    /* renamed from: W, reason: collision with root package name */
    public b1 f8734W;

    /* renamed from: a, reason: collision with root package name */
    public ActionMenuView f8735a;

    /* renamed from: a0, reason: collision with root package name */
    public C1120k f8736a0;

    /* renamed from: b, reason: collision with root package name */
    public Z f8737b;

    /* renamed from: b0, reason: collision with root package name */
    public W0 f8738b0;

    /* renamed from: c, reason: collision with root package name */
    public Z f8739c;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f8740c0;

    /* renamed from: d, reason: collision with root package name */
    public C1145x f8741d;
    public OnBackInvokedCallback d0;

    /* renamed from: e, reason: collision with root package name */
    public AppCompatImageView f8742e;

    /* renamed from: e0, reason: collision with root package name */
    public OnBackInvokedDispatcher f8743e0;

    /* renamed from: f, reason: collision with root package name */
    public final Drawable f8744f;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f8745f0;

    /* renamed from: g0, reason: collision with root package name */
    public final c f8746g0;

    /* renamed from: t, reason: collision with root package name */
    public final CharSequence f8747t;

    /* renamed from: u, reason: collision with root package name */
    public C1145x f8748u;

    /* renamed from: v, reason: collision with root package name */
    public View f8749v;

    /* renamed from: w, reason: collision with root package name */
    public Context f8750w;

    /* renamed from: x, reason: collision with root package name */
    public int f8751x;

    /* renamed from: y, reason: collision with root package name */
    public int f8752y;

    /* renamed from: z, reason: collision with root package name */
    public int f8753z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i9 = 0; i9 < menu.size(); i9++) {
            arrayList.add(menu.getItem(i9));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new h(getContext());
    }

    public static X0 h() {
        X0 x02 = new X0(-2, -2);
        x02.f15228b = 0;
        x02.f15227a = 8388627;
        return x02;
    }

    public static X0 i(ViewGroup.LayoutParams layoutParams) {
        boolean z8 = layoutParams instanceof X0;
        if (z8) {
            X0 x02 = (X0) layoutParams;
            X0 x03 = new X0(x02);
            x03.f15228b = 0;
            x03.f15228b = x02.f15228b;
            return x03;
        }
        if (z8) {
            X0 x04 = new X0((X0) layoutParams);
            x04.f15228b = 0;
            return x04;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            X0 x05 = new X0(layoutParams);
            x05.f15228b = 0;
            return x05;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        X0 x06 = new X0(marginLayoutParams);
        x06.f15228b = 0;
        ((ViewGroup.MarginLayoutParams) x06).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) x06).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) x06).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) x06).bottomMargin = marginLayoutParams.bottomMargin;
        return x06;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i9, ArrayList arrayList) {
        boolean z8 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, getLayoutDirection());
        arrayList.clear();
        if (!z8) {
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                X0 x02 = (X0) childAt.getLayoutParams();
                if (x02.f15228b == 0 && t(childAt)) {
                    int i11 = x02.f15227a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i11, layoutDirection) & 7;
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
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            X0 x03 = (X0) childAt2.getLayoutParams();
            if (x03.f15228b == 0 && t(childAt2)) {
                int i13 = x03.f15227a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i13, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z8) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        X0 h9 = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (X0) layoutParams;
        h9.f15228b = 1;
        if (!z8 || this.f8749v == null) {
            addView(view, h9);
        } else {
            view.setLayoutParams(h9);
            this.f8729R.add(view);
        }
    }

    public final void c() {
        if (this.f8748u == null) {
            C1145x c1145x = new C1145x(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f8748u = c1145x;
            c1145x.setImageDrawable(this.f8744f);
            this.f8748u.setContentDescription(this.f8747t);
            X0 h9 = h();
            h9.f15227a = (this.f8713A & 112) | 8388611;
            h9.f15228b = 2;
            this.f8748u.setLayoutParams(h9);
            this.f8748u.setOnClickListener(new j(this, 3));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof X0);
    }

    public final void d() {
        if (this.f8719G == null) {
            O0 o02 = new O0();
            o02.f15190a = 0;
            o02.f15191b = 0;
            o02.f15192c = Integer.MIN_VALUE;
            o02.f15193d = Integer.MIN_VALUE;
            o02.f15194e = 0;
            o02.f15195f = 0;
            o02.f15196g = false;
            o02.f15197h = false;
            this.f8719G = o02;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f8735a;
        if (actionMenuView.f8641C == null) {
            l lVar = (l) actionMenuView.getMenu();
            if (this.f8738b0 == null) {
                this.f8738b0 = new W0(this);
            }
            this.f8735a.setExpandedActionViewsExclusive(true);
            lVar.b(this.f8738b0, this.f8750w);
            u();
        }
    }

    public final void f() {
        if (this.f8735a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f8735a = actionMenuView;
            actionMenuView.setPopupTheme(this.f8751x);
            this.f8735a.setOnMenuItemClickListener(this.f8733V);
            ActionMenuView actionMenuView2 = this.f8735a;
            C0363a c0363a = new C0363a(this, 21);
            actionMenuView2.getClass();
            actionMenuView2.f8646H = c0363a;
            X0 h9 = h();
            h9.f15227a = (this.f8713A & 112) | 8388613;
            this.f8735a.setLayoutParams(h9);
            b(this.f8735a, false);
        }
    }

    public final void g() {
        if (this.f8741d == null) {
            this.f8741d = new C1145x(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            X0 h9 = h();
            h9.f15227a = (this.f8713A & 112) | 8388611;
            this.f8741d.setLayoutParams(h9);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C1145x c1145x = this.f8748u;
        if (c1145x != null) {
            return c1145x.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C1145x c1145x = this.f8748u;
        if (c1145x != null) {
            return c1145x.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        O0 o02 = this.f8719G;
        if (o02 != null) {
            return o02.f15196g ? o02.f15190a : o02.f15191b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i9 = this.f8721I;
        return i9 != Integer.MIN_VALUE ? i9 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        O0 o02 = this.f8719G;
        if (o02 != null) {
            return o02.f15190a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        O0 o02 = this.f8719G;
        if (o02 != null) {
            return o02.f15191b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        O0 o02 = this.f8719G;
        if (o02 != null) {
            return o02.f15196g ? o02.f15191b : o02.f15190a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i9 = this.f8720H;
        return i9 != Integer.MIN_VALUE ? i9 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        l lVar;
        ActionMenuView actionMenuView = this.f8735a;
        return (actionMenuView == null || (lVar = actionMenuView.f8641C) == null || !lVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f8721I, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f8720H, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f8742e;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f8742e;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f8735a.getMenu();
    }

    public View getNavButtonView() {
        return this.f8741d;
    }

    public CharSequence getNavigationContentDescription() {
        C1145x c1145x = this.f8741d;
        if (c1145x != null) {
            return c1145x.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C1145x c1145x = this.f8741d;
        if (c1145x != null) {
            return c1145x.getDrawable();
        }
        return null;
    }

    public C1120k getOuterActionMenuPresenter() {
        return this.f8736a0;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f8735a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f8750w;
    }

    public int getPopupTheme() {
        return this.f8751x;
    }

    public CharSequence getSubtitle() {
        return this.f8724L;
    }

    public final TextView getSubtitleTextView() {
        return this.f8739c;
    }

    public CharSequence getTitle() {
        return this.f8723K;
    }

    public int getTitleMarginBottom() {
        return this.f8718F;
    }

    public int getTitleMarginEnd() {
        return this.f8716D;
    }

    public int getTitleMarginStart() {
        return this.f8715C;
    }

    public int getTitleMarginTop() {
        return this.f8717E;
    }

    public final TextView getTitleTextView() {
        return this.f8737b;
    }

    public InterfaceC1117i0 getWrapper() {
        Drawable drawable;
        if (this.f8734W == null) {
            b1 b1Var = new b1();
            b1Var.f15256n = 0;
            b1Var.f15245a = this;
            b1Var.f15252h = getTitle();
            b1Var.f15253i = getSubtitle();
            b1Var.f15251g = b1Var.f15252h != null;
            b1Var.f15250f = getNavigationIcon();
            C1035e z8 = C1035e.z(getContext(), null, AbstractC0847a.f13276a, R.attr.actionBarStyle);
            b1Var.f15257o = z8.u(15);
            TypedArray typedArray = (TypedArray) z8.f14638b;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                b1Var.f15251g = true;
                b1Var.f15252h = text;
                if ((b1Var.f15246b & 8) != 0) {
                    Toolbar toolbar = b1Var.f15245a;
                    toolbar.setTitle(text);
                    if (b1Var.f15251g) {
                        L.n(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                b1Var.f15253i = text2;
                if ((b1Var.f15246b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable u6 = z8.u(20);
            if (u6 != null) {
                b1Var.f15249e = u6;
                b1Var.c();
            }
            Drawable u9 = z8.u(17);
            if (u9 != null) {
                b1Var.f15248d = u9;
                b1Var.c();
            }
            if (b1Var.f15250f == null && (drawable = b1Var.f15257o) != null) {
                b1Var.f15250f = drawable;
                int i9 = b1Var.f15246b & 4;
                Toolbar toolbar2 = b1Var.f15245a;
                if (i9 != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            b1Var.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = b1Var.f15247c;
                if (view != null && (b1Var.f15246b & 16) != 0) {
                    removeView(view);
                }
                b1Var.f15247c = inflate;
                if (inflate != null && (b1Var.f15246b & 16) != 0) {
                    addView(inflate);
                }
                b1Var.a(b1Var.f15246b | 16);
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
                this.f8719G.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f8752y = resourceId2;
                Z z9 = this.f8737b;
                if (z9 != null) {
                    z9.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f8753z = resourceId3;
                Z z10 = this.f8739c;
                if (z10 != null) {
                    z10.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            z8.A();
            if (R.string.abc_action_bar_up_description != b1Var.f15256n) {
                b1Var.f15256n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i10 = b1Var.f15256n;
                    b1Var.f15254j = i10 != 0 ? getContext().getString(i10) : null;
                    b1Var.b();
                }
            }
            b1Var.f15254j = getNavigationContentDescription();
            setNavigationOnClickListener(new a1(b1Var));
            this.f8734W = b1Var;
        }
        return this.f8734W;
    }

    public final int j(View view, int i9) {
        X0 x02 = (X0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i10 = i9 > 0 ? (measuredHeight - i9) / 2 : 0;
        int i11 = x02.f15227a & 112;
        if (i11 != 16 && i11 != 48 && i11 != 80) {
            i11 = this.f8722J & 112;
        }
        if (i11 == 48) {
            return getPaddingTop() - i10;
        }
        if (i11 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) x02).bottomMargin) - i10;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i12 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i13 = ((ViewGroup.MarginLayoutParams) x02).topMargin;
        if (i12 < i13) {
            i12 = i13;
        } else {
            int i14 = (((height - paddingBottom) - measuredHeight) - i12) - paddingTop;
            int i15 = ((ViewGroup.MarginLayoutParams) x02).bottomMargin;
            if (i14 < i15) {
                i12 = Math.max(0, i12 - (i15 - i14));
            }
        }
        return paddingTop + i12;
    }

    public void m(int i9) {
        getMenuInflater().inflate(i9, getMenu());
    }

    public final void n() {
        Iterator it = this.f8732U.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.f8731T.f14913c).iterator();
        while (it2.hasNext()) {
            ((C0922E) it2.next()).f13745a.k();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f8732U = currentMenuItems2;
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.f8729R.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f8746g0);
        u();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.P = false;
        }
        if (!this.P) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.P = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.P = false;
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
    */
    public void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        int i13;
        int i14;
        int max;
        boolean t5;
        boolean t6;
        boolean z9;
        int i15;
        int i16;
        int paddingTop;
        int i17;
        int i18;
        int i19;
        int i20;
        int size;
        int i21;
        int i22;
        int size2;
        int i23;
        int size3;
        int i24;
        int i25;
        int i26;
        int size4;
        boolean z10 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i27 = width - paddingRight;
        int[] iArr = this.f8730S;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = L.f6624a;
        int minimumHeight = getMinimumHeight();
        int min = minimumHeight >= 0 ? Math.min(minimumHeight, i12 - i10) : 0;
        if (!t(this.f8741d)) {
            i13 = paddingLeft;
        } else {
            if (z10) {
                i14 = q(this.f8741d, i27, min, iArr);
                i13 = paddingLeft;
                if (t(this.f8748u)) {
                    if (z10) {
                        i14 = q(this.f8748u, i14, min, iArr);
                    } else {
                        i13 = p(this.f8748u, i13, min, iArr);
                    }
                }
                if (t(this.f8735a)) {
                    if (z10) {
                        i13 = p(this.f8735a, i13, min, iArr);
                    } else {
                        i14 = q(this.f8735a, i14, min, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i13);
                iArr[1] = Math.max(0, currentContentInsetRight - (i27 - i14));
                max = Math.max(i13, currentContentInsetLeft);
                int min2 = Math.min(i14, i27 - currentContentInsetRight);
                if (t(this.f8749v)) {
                    if (z10) {
                        min2 = q(this.f8749v, min2, min, iArr);
                    } else {
                        max = p(this.f8749v, max, min, iArr);
                    }
                }
                if (t(this.f8742e)) {
                    if (z10) {
                        min2 = q(this.f8742e, min2, min, iArr);
                    } else {
                        max = p(this.f8742e, max, min, iArr);
                    }
                }
                t5 = t(this.f8737b);
                t6 = t(this.f8739c);
                if (t5) {
                    z9 = z10;
                    i15 = 0;
                } else {
                    X0 x02 = (X0) this.f8737b.getLayoutParams();
                    z9 = z10;
                    i15 = this.f8737b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) x02).topMargin + ((ViewGroup.MarginLayoutParams) x02).bottomMargin;
                }
                if (!t6) {
                    X0 x03 = (X0) this.f8739c.getLayoutParams();
                    i15 = this.f8739c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) x03).topMargin + ((ViewGroup.MarginLayoutParams) x03).bottomMargin + i15;
                }
                if (!t5 || t6) {
                    Z z11 = !t5 ? this.f8737b : this.f8739c;
                    Z z12 = !t6 ? this.f8739c : this.f8737b;
                    X0 x04 = (X0) z11.getLayoutParams();
                    X0 x05 = (X0) z12.getLayoutParams();
                    int i28 = i15;
                    boolean z13 = (!t5 && this.f8737b.getMeasuredWidth() > 0) || (t6 && this.f8739c.getMeasuredWidth() > 0);
                    i16 = this.f8722J & 112;
                    int i29 = max;
                    if (i16 != 48) {
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) x04).topMargin + this.f8717E;
                    } else if (i16 != 80) {
                        int i30 = (((height - paddingTop2) - paddingBottom) - i28) / 2;
                        int i31 = ((ViewGroup.MarginLayoutParams) x04).topMargin + this.f8717E;
                        if (i30 < i31) {
                            i30 = i31;
                        } else {
                            int i32 = (((height - paddingBottom) - i28) - i30) - paddingTop2;
                            int i33 = ((ViewGroup.MarginLayoutParams) x04).bottomMargin;
                            int i34 = this.f8718F;
                            if (i32 < i33 + i34) {
                                i30 = Math.max(0, i30 - ((((ViewGroup.MarginLayoutParams) x05).bottomMargin + i34) - i32));
                            }
                        }
                        paddingTop = paddingTop2 + i30;
                    } else {
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) x05).bottomMargin) - this.f8718F) - i28;
                    }
                    if (z9) {
                        int i35 = (z13 ? this.f8715C : 0) - iArr[0];
                        max = Math.max(0, i35) + i29;
                        iArr[0] = Math.max(0, -i35);
                        if (t5) {
                            X0 x06 = (X0) this.f8737b.getLayoutParams();
                            int measuredWidth = this.f8737b.getMeasuredWidth() + max;
                            int measuredHeight = this.f8737b.getMeasuredHeight() + paddingTop;
                            this.f8737b.layout(max, paddingTop, measuredWidth, measuredHeight);
                            i17 = measuredWidth + this.f8716D;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) x06).bottomMargin;
                        } else {
                            i17 = max;
                        }
                        if (t6) {
                            int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((X0) this.f8739c.getLayoutParams())).topMargin;
                            int measuredWidth2 = this.f8739c.getMeasuredWidth() + max;
                            this.f8739c.layout(max, i36, measuredWidth2, this.f8739c.getMeasuredHeight() + i36);
                            i18 = measuredWidth2 + this.f8716D;
                        } else {
                            i18 = max;
                        }
                        if (z13) {
                            max = Math.max(i17, i18);
                        }
                    } else {
                        int i37 = (z13 ? this.f8715C : 0) - iArr[1];
                        min2 -= Math.max(0, i37);
                        iArr[1] = Math.max(0, -i37);
                        if (t5) {
                            X0 x07 = (X0) this.f8737b.getLayoutParams();
                            int measuredWidth3 = min2 - this.f8737b.getMeasuredWidth();
                            int measuredHeight2 = this.f8737b.getMeasuredHeight() + paddingTop;
                            this.f8737b.layout(measuredWidth3, paddingTop, min2, measuredHeight2);
                            i19 = measuredWidth3 - this.f8716D;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) x07).bottomMargin;
                        } else {
                            i19 = min2;
                        }
                        if (t6) {
                            int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((X0) this.f8739c.getLayoutParams())).topMargin;
                            this.f8739c.layout(min2 - this.f8739c.getMeasuredWidth(), i38, min2, this.f8739c.getMeasuredHeight() + i38);
                            i20 = min2 - this.f8716D;
                        } else {
                            i20 = min2;
                        }
                        if (z13) {
                            min2 = Math.min(i19, i20);
                        }
                        max = i29;
                    }
                }
                ArrayList arrayList = this.f8728Q;
                a(3, arrayList);
                size = arrayList.size();
                i21 = max;
                for (i22 = 0; i22 < size; i22++) {
                    i21 = p((View) arrayList.get(i22), i21, min, iArr);
                }
                a(5, arrayList);
                size2 = arrayList.size();
                for (i23 = 0; i23 < size2; i23++) {
                    min2 = q((View) arrayList.get(i23), min2, min, iArr);
                }
                a(1, arrayList);
                int i39 = iArr[0];
                int i40 = iArr[1];
                size3 = arrayList.size();
                int i41 = i40;
                int i42 = i39;
                i24 = 0;
                int i43 = 0;
                while (i24 < size3) {
                    View view = (View) arrayList.get(i24);
                    X0 x08 = (X0) view.getLayoutParams();
                    int i44 = i24;
                    int i45 = ((ViewGroup.MarginLayoutParams) x08).leftMargin - i42;
                    int i46 = ((ViewGroup.MarginLayoutParams) x08).rightMargin - i41;
                    int max2 = Math.max(0, i45);
                    int max3 = Math.max(0, i46);
                    int max4 = Math.max(0, -i45);
                    int max5 = Math.max(0, -i46);
                    i43 += view.getMeasuredWidth() + max2 + max3;
                    i41 = max5;
                    i42 = max4;
                    i24 = i44 + 1;
                }
                i26 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i43 / 2);
                int i47 = i43 + i26;
                if (i26 >= i21) {
                    i21 = i47 > min2 ? i26 - (i47 - min2) : i26;
                }
                size4 = arrayList.size();
                for (i25 = 0; i25 < size4; i25++) {
                    i21 = p((View) arrayList.get(i25), i21, min, iArr);
                }
                arrayList.clear();
            }
            i13 = p(this.f8741d, paddingLeft, min, iArr);
        }
        i14 = i27;
        if (t(this.f8748u)) {
        }
        if (t(this.f8735a)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i13);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i27 - i14));
        max = Math.max(i13, currentContentInsetLeft2);
        int min22 = Math.min(i14, i27 - currentContentInsetRight2);
        if (t(this.f8749v)) {
        }
        if (t(this.f8742e)) {
        }
        t5 = t(this.f8737b);
        t6 = t(this.f8739c);
        if (t5) {
        }
        if (!t6) {
        }
        if (!t5) {
        }
        if (!t5) {
        }
        if (!t6) {
        }
        X0 x042 = (X0) z11.getLayoutParams();
        X0 x052 = (X0) z12.getLayoutParams();
        int i282 = i15;
        if (t5) {
        }
        i16 = this.f8722J & 112;
        int i292 = max;
        if (i16 != 48) {
        }
        if (z9) {
        }
        ArrayList arrayList2 = this.f8728Q;
        a(3, arrayList2);
        size = arrayList2.size();
        i21 = max;
        while (i22 < size) {
        }
        a(5, arrayList2);
        size2 = arrayList2.size();
        while (i23 < size2) {
        }
        a(1, arrayList2);
        int i392 = iArr[0];
        int i402 = iArr[1];
        size3 = arrayList2.size();
        int i412 = i402;
        int i422 = i392;
        i24 = 0;
        int i432 = 0;
        while (i24 < size3) {
        }
        i26 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i432 / 2);
        int i472 = i432 + i26;
        if (i26 >= i21) {
        }
        size4 = arrayList2.size();
        while (i25 < size4) {
        }
        arrayList2.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        char c3;
        Object[] objArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z8 = j1.f15300a;
        int i18 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c3 = 0;
        } else {
            c3 = 1;
            objArr = false;
        }
        if (t(this.f8741d)) {
            s(this.f8741d, i9, 0, i10, this.f8714B);
            i11 = k(this.f8741d) + this.f8741d.getMeasuredWidth();
            i12 = Math.max(0, l(this.f8741d) + this.f8741d.getMeasuredHeight());
            i13 = View.combineMeasuredStates(0, this.f8741d.getMeasuredState());
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
        }
        if (t(this.f8748u)) {
            s(this.f8748u, i9, 0, i10, this.f8714B);
            i11 = k(this.f8748u) + this.f8748u.getMeasuredWidth();
            i12 = Math.max(i12, l(this.f8748u) + this.f8748u.getMeasuredHeight());
            i13 = View.combineMeasuredStates(i13, this.f8748u.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i11);
        int max2 = Math.max(0, currentContentInsetStart - i11);
        Object[] objArr2 = objArr;
        int[] iArr = this.f8730S;
        iArr[objArr2 == true ? 1 : 0] = max2;
        if (t(this.f8735a)) {
            s(this.f8735a, i9, max, i10, this.f8714B);
            i14 = k(this.f8735a) + this.f8735a.getMeasuredWidth();
            i12 = Math.max(i12, l(this.f8735a) + this.f8735a.getMeasuredHeight());
            i13 = View.combineMeasuredStates(i13, this.f8735a.getMeasuredState());
        } else {
            i14 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i14);
        iArr[c3] = Math.max(0, currentContentInsetEnd - i14);
        if (t(this.f8749v)) {
            max3 += r(this.f8749v, i9, max3, i10, 0, iArr);
            i12 = Math.max(i12, l(this.f8749v) + this.f8749v.getMeasuredHeight());
            i13 = View.combineMeasuredStates(i13, this.f8749v.getMeasuredState());
        }
        if (t(this.f8742e)) {
            max3 += r(this.f8742e, i9, max3, i10, 0, iArr);
            i12 = Math.max(i12, l(this.f8742e) + this.f8742e.getMeasuredHeight());
            i13 = View.combineMeasuredStates(i13, this.f8742e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (((X0) childAt.getLayoutParams()).f15228b == 0 && t(childAt)) {
                max3 += r(childAt, i9, max3, i10, 0, iArr);
                int max4 = Math.max(i12, l(childAt) + childAt.getMeasuredHeight());
                i13 = View.combineMeasuredStates(i13, childAt.getMeasuredState());
                i12 = max4;
            } else {
                max3 = max3;
            }
        }
        int i20 = max3;
        int i21 = this.f8717E + this.f8718F;
        int i22 = this.f8715C + this.f8716D;
        if (t(this.f8737b)) {
            r(this.f8737b, i9, i20 + i22, i10, i21, iArr);
            int k2 = k(this.f8737b) + this.f8737b.getMeasuredWidth();
            i15 = l(this.f8737b) + this.f8737b.getMeasuredHeight();
            i16 = View.combineMeasuredStates(i13, this.f8737b.getMeasuredState());
            i17 = k2;
        } else {
            i15 = 0;
            i16 = i13;
            i17 = 0;
        }
        if (t(this.f8739c)) {
            i17 = Math.max(i17, r(this.f8739c, i9, i20 + i22, i10, i21 + i15, iArr));
            i15 += l(this.f8739c) + this.f8739c.getMeasuredHeight();
            i16 = View.combineMeasuredStates(i16, this.f8739c.getMeasuredState());
        }
        int max5 = Math.max(i12, i15);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i20 + i17;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i9, (-16777216) & i16);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, i16 << 16);
        if (this.f8740c0) {
            int childCount2 = getChildCount();
            for (int i23 = 0; i23 < childCount2; i23++) {
                View childAt2 = getChildAt(i23);
                if (!t(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i18);
        }
        i18 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i18);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof Z0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Z0 z02 = (Z0) parcelable;
        super.onRestoreInstanceState(z02.f8251a);
        ActionMenuView actionMenuView = this.f8735a;
        l lVar = actionMenuView != null ? actionMenuView.f8641C : null;
        int i9 = z02.f15237c;
        if (i9 != 0 && this.f8738b0 != null && lVar != null && (findItem = lVar.findItem(i9)) != null) {
            findItem.expandActionView();
        }
        if (z02.f15238d) {
            c cVar = this.f8746g0;
            removeCallbacks(cVar);
            post(cVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        d();
        O0 o02 = this.f8719G;
        boolean z8 = i9 == 1;
        if (z8 == o02.f15196g) {
            return;
        }
        o02.f15196g = z8;
        if (!o02.f15197h) {
            o02.f15190a = o02.f15194e;
            o02.f15191b = o02.f15195f;
            return;
        }
        if (z8) {
            int i10 = o02.f15193d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = o02.f15194e;
            }
            o02.f15190a = i10;
            int i11 = o02.f15192c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = o02.f15195f;
            }
            o02.f15191b = i11;
            return;
        }
        int i12 = o02.f15192c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = o02.f15194e;
        }
        o02.f15190a = i12;
        int i13 = o02.f15193d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = o02.f15195f;
        }
        o02.f15191b = i13;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C1120k c1120k;
        n nVar;
        Z0 z02 = new Z0(super.onSaveInstanceState());
        W0 w02 = this.f8738b0;
        if (w02 != null && (nVar = w02.f15224b) != null) {
            z02.f15237c = nVar.f14856a;
        }
        ActionMenuView actionMenuView = this.f8735a;
        z02.f15238d = (actionMenuView == null || (c1120k = actionMenuView.f8645G) == null || !c1120k.f()) ? false : true;
        return z02;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f8727O = false;
        }
        if (!this.f8727O) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f8727O = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f8727O = false;
        return true;
    }

    public final int p(View view, int i9, int i10, int[] iArr) {
        X0 x02 = (X0) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) x02).leftMargin - iArr[0];
        int max = Math.max(0, i11) + i9;
        iArr[0] = Math.max(0, -i11);
        int j9 = j(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, j9, max + measuredWidth, view.getMeasuredHeight() + j9);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) x02).rightMargin + max;
    }

    public final int q(View view, int i9, int i10, int[] iArr) {
        X0 x02 = (X0) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) x02).rightMargin - iArr[1];
        int max = i9 - Math.max(0, i11);
        iArr[1] = Math.max(0, -i11);
        int j9 = j(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, j9, max, view.getMeasuredHeight() + j9);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) x02).leftMargin);
    }

    public final int r(View view, int i9, int i10, int i11, int i12, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i13 = marginLayoutParams.leftMargin - iArr[0];
        int i14 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i14) + Math.max(0, i13);
        iArr[0] = Math.max(0, -i13);
        iArr[1] = Math.max(0, -i14);
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + max + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void s(View view, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i12 >= 0) {
            if (mode != 0) {
                i12 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i12);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void setBackInvokedCallbackEnabled(boolean z8) {
        if (this.f8745f0 != z8) {
            this.f8745f0 = z8;
            u();
        }
    }

    public void setCollapseContentDescription(int i9) {
        setCollapseContentDescription(i9 != 0 ? getContext().getText(i9) : null);
    }

    public void setCollapseIcon(int i9) {
        setCollapseIcon(AbstractC1404c.l(getContext(), i9));
    }

    public void setCollapsible(boolean z8) {
        this.f8740c0 = z8;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i9) {
        if (i9 < 0) {
            i9 = Integer.MIN_VALUE;
        }
        if (i9 != this.f8721I) {
            this.f8721I = i9;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i9) {
        if (i9 < 0) {
            i9 = Integer.MIN_VALUE;
        }
        if (i9 != this.f8720H) {
            this.f8720H = i9;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i9) {
        setLogo(AbstractC1404c.l(getContext(), i9));
    }

    public void setLogoDescription(int i9) {
        setLogoDescription(getContext().getText(i9));
    }

    public void setNavigationContentDescription(int i9) {
        setNavigationContentDescription(i9 != 0 ? getContext().getText(i9) : null);
    }

    public void setNavigationIcon(int i9) {
        setNavigationIcon(AbstractC1404c.l(getContext(), i9));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f8741d.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f8735a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i9) {
        if (this.f8751x != i9) {
            this.f8751x = i9;
            if (i9 == 0) {
                this.f8750w = getContext();
            } else {
                this.f8750w = new ContextThemeWrapper(getContext(), i9);
            }
        }
    }

    public void setSubtitle(int i9) {
        setSubtitle(getContext().getText(i9));
    }

    public void setSubtitleTextColor(int i9) {
        setSubtitleTextColor(ColorStateList.valueOf(i9));
    }

    public void setTitle(int i9) {
        setTitle(getContext().getText(i9));
    }

    public void setTitleMarginBottom(int i9) {
        this.f8718F = i9;
        requestLayout();
    }

    public void setTitleMarginEnd(int i9) {
        this.f8716D = i9;
        requestLayout();
    }

    public void setTitleMarginStart(int i9) {
        this.f8715C = i9;
        requestLayout();
    }

    public void setTitleMarginTop(int i9) {
        this.f8717E = i9;
        requestLayout();
    }

    public void setTitleTextColor(int i9) {
        setTitleTextColor(ColorStateList.valueOf(i9));
    }

    public final boolean t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void u() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a2 = V0.a(this);
            W0 w02 = this.f8738b0;
            boolean z8 = (w02 == null || w02.f15224b == null || a2 == null || !isAttachedToWindow() || !this.f8745f0) ? false : true;
            if (z8 && this.f8743e0 == null) {
                if (this.d0 == null) {
                    this.d0 = V0.b(new U0(this, 0));
                }
                V0.c(a2, this.d0);
                this.f8743e0 = a2;
                return;
            }
            if (z8 || (onBackInvokedDispatcher = this.f8743e0) == null) {
                return;
            }
            V0.d(onBackInvokedDispatcher, this.d0);
            this.f8743e0 = null;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f8722J = 8388627;
        this.f8728Q = new ArrayList();
        this.f8729R = new ArrayList();
        this.f8730S = new int[2];
        this.f8731T = new b(new U0(this, 1));
        this.f8732U = new ArrayList();
        this.f8733V = new f(this, 23);
        this.f8746g0 = new c(this, 28);
        Context context2 = getContext();
        int[] iArr = AbstractC0847a.f13297x;
        C1035e z8 = C1035e.z(context2, attributeSet, iArr, R.attr.toolbarStyle);
        L.l(this, context, iArr, attributeSet, (TypedArray) z8.f14638b, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) z8.f14638b;
        this.f8752y = typedArray.getResourceId(28, 0);
        this.f8753z = typedArray.getResourceId(19, 0);
        this.f8722J = typedArray.getInteger(0, 8388627);
        this.f8713A = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f8718F = dimensionPixelOffset;
        this.f8717E = dimensionPixelOffset;
        this.f8716D = dimensionPixelOffset;
        this.f8715C = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f8715C = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f8716D = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f8717E = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f8718F = dimensionPixelOffset5;
        }
        this.f8714B = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        O0 o02 = this.f8719G;
        o02.f15197h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            o02.f15194e = dimensionPixelSize;
            o02.f15190a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            o02.f15195f = dimensionPixelSize2;
            o02.f15191b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            o02.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f8720H = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f8721I = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f8744f = z8.u(4);
        this.f8747t = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f8750w = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable u6 = z8.u(16);
        if (u6 != null) {
            setNavigationIcon(u6);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable u9 = z8.u(11);
        if (u9 != null) {
            setLogo(u9);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(z8.t(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(z8.t(20));
        }
        if (typedArray.hasValue(14)) {
            m(typedArray.getResourceId(14, 0));
        }
        z8.A();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        X0 x02 = new X0(context, attributeSet);
        x02.f15227a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0847a.f13277b);
        x02.f15227a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        x02.f15228b = 0;
        return x02;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C1145x c1145x = this.f8748u;
        if (c1145x != null) {
            c1145x.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f8748u.setImageDrawable(drawable);
        } else {
            C1145x c1145x = this.f8748u;
            if (c1145x != null) {
                c1145x.setImageDrawable(this.f8744f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f8742e == null) {
                this.f8742e = new AppCompatImageView(getContext(), null);
            }
            if (!o(this.f8742e)) {
                b(this.f8742e, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f8742e;
            if (appCompatImageView != null && o(appCompatImageView)) {
                removeView(this.f8742e);
                this.f8729R.remove(this.f8742e);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f8742e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f8742e == null) {
            this.f8742e = new AppCompatImageView(getContext(), null);
        }
        AppCompatImageView appCompatImageView = this.f8742e;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        C1145x c1145x = this.f8741d;
        if (c1145x != null) {
            c1145x.setContentDescription(charSequence);
            D3.c.V(this.f8741d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.f8741d)) {
                b(this.f8741d, true);
            }
        } else {
            C1145x c1145x = this.f8741d;
            if (c1145x != null && o(c1145x)) {
                removeView(this.f8741d);
                this.f8729R.remove(this.f8741d);
            }
        }
        C1145x c1145x2 = this.f8741d;
        if (c1145x2 != null) {
            c1145x2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            Z z8 = this.f8739c;
            if (z8 != null && o(z8)) {
                removeView(this.f8739c);
                this.f8729R.remove(this.f8739c);
            }
        } else {
            if (this.f8739c == null) {
                Context context = getContext();
                Z z9 = new Z(context, null);
                this.f8739c = z9;
                z9.setSingleLine();
                this.f8739c.setEllipsize(TextUtils.TruncateAt.END);
                int i9 = this.f8753z;
                if (i9 != 0) {
                    this.f8739c.setTextAppearance(context, i9);
                }
                ColorStateList colorStateList = this.f8726N;
                if (colorStateList != null) {
                    this.f8739c.setTextColor(colorStateList);
                }
            }
            if (!o(this.f8739c)) {
                b(this.f8739c, true);
            }
        }
        Z z10 = this.f8739c;
        if (z10 != null) {
            z10.setText(charSequence);
        }
        this.f8724L = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f8726N = colorStateList;
        Z z8 = this.f8739c;
        if (z8 != null) {
            z8.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            Z z8 = this.f8737b;
            if (z8 != null && o(z8)) {
                removeView(this.f8737b);
                this.f8729R.remove(this.f8737b);
            }
        } else {
            if (this.f8737b == null) {
                Context context = getContext();
                Z z9 = new Z(context, null);
                this.f8737b = z9;
                z9.setSingleLine();
                this.f8737b.setEllipsize(TextUtils.TruncateAt.END);
                int i9 = this.f8752y;
                if (i9 != 0) {
                    this.f8737b.setTextAppearance(context, i9);
                }
                ColorStateList colorStateList = this.f8725M;
                if (colorStateList != null) {
                    this.f8737b.setTextColor(colorStateList);
                }
            }
            if (!o(this.f8737b)) {
                b(this.f8737b, true);
            }
        }
        Z z10 = this.f8737b;
        if (z10 != null) {
            z10.setText(charSequence);
        }
        this.f8723K = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f8725M = colorStateList;
        Z z8 = this.f8737b;
        if (z8 != null) {
            z8.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(Y0 y02) {
    }
}
