package androidx.appcompat.widget;

import B0.P;
import O2.AbstractC0192d7;
import O2.AbstractC0262k7;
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
import com.github.dart_lang.jni.R;
import e3.m;
import i.AbstractC1040a;
import io.flutter.plugin.editing.a;
import io.flutter.plugins.googlemaps.r;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import l.C1377c;
import m.h;
import m.i;
import n.A0;
import n.B0;
import n.C0;
import n.C1407A;
import n.C1421g;
import n.C1427j;
import n.C1436q;
import n.D0;
import n.H;
import n.K0;
import n.m0;
import n.v0;
import n.w0;
import n.x0;
import n.y0;
import n.z0;
import n0.z;
import r0.AbstractC1632b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A0, reason: collision with root package name */
    public final ArrayList f5699A0;

    /* renamed from: B0, reason: collision with root package name */
    public final int[] f5700B0;

    /* renamed from: C0, reason: collision with root package name */
    public final m f5701C0;

    /* renamed from: D0, reason: collision with root package name */
    public ArrayList f5702D0;

    /* renamed from: E0, reason: collision with root package name */
    public final a f5703E0;

    /* renamed from: F0, reason: collision with root package name */
    public D0 f5704F0;

    /* renamed from: G0, reason: collision with root package name */
    public z0 f5705G0;

    /* renamed from: H, reason: collision with root package name */
    public ActionMenuView f5706H;

    /* renamed from: H0, reason: collision with root package name */
    public boolean f5707H0;

    /* renamed from: I0, reason: collision with root package name */
    public OnBackInvokedCallback f5708I0;

    /* renamed from: J0, reason: collision with root package name */
    public OnBackInvokedDispatcher f5709J0;

    /* renamed from: K0, reason: collision with root package name */
    public boolean f5710K0;

    /* renamed from: L, reason: collision with root package name */
    public C1407A f5711L;

    /* renamed from: L0, reason: collision with root package name */
    public final w0 f5712L0;

    /* renamed from: M, reason: collision with root package name */
    public C1407A f5713M;

    /* renamed from: Q, reason: collision with root package name */
    public C1436q f5714Q;

    /* renamed from: a0, reason: collision with root package name */
    public AppCompatImageView f5715a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Drawable f5716b0;

    /* renamed from: c0, reason: collision with root package name */
    public final CharSequence f5717c0;

    /* renamed from: d0, reason: collision with root package name */
    public C1436q f5718d0;

    /* renamed from: e0, reason: collision with root package name */
    public View f5719e0;

    /* renamed from: f0, reason: collision with root package name */
    public Context f5720f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f5721g0;
    public int h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f5722i0;

    /* renamed from: j0, reason: collision with root package name */
    public final int f5723j0;

    /* renamed from: k0, reason: collision with root package name */
    public final int f5724k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f5725l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f5726m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f5727n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f5728o0;

    /* renamed from: p0, reason: collision with root package name */
    public m0 f5729p0;

    /* renamed from: q0, reason: collision with root package name */
    public int f5730q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f5731r0;

    /* renamed from: s0, reason: collision with root package name */
    public final int f5732s0;
    public CharSequence t0;

    /* renamed from: u0, reason: collision with root package name */
    public CharSequence f5733u0;

    /* renamed from: v0, reason: collision with root package name */
    public ColorStateList f5734v0;

    /* renamed from: w0, reason: collision with root package name */
    public ColorStateList f5735w0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f5736x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f5737y0;

    /* renamed from: z0, reason: collision with root package name */
    public final ArrayList f5738z0;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f5732s0 = 8388627;
        this.f5738z0 = new ArrayList();
        this.f5699A0 = new ArrayList();
        this.f5700B0 = new int[2];
        this.f5701C0 = new m(new v0(this, 1));
        this.f5702D0 = new ArrayList();
        this.f5703E0 = new a(9, this);
        this.f5712L0 = new w0(0, this);
        Context context2 = getContext();
        int[] iArr = AbstractC1040a.f7699s;
        m O6 = m.O(context2, attributeSet, iArr, R.attr.toolbarStyle);
        z.d(this, context, iArr, attributeSet, (TypedArray) O6.f7338Q, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) O6.f7338Q;
        this.h0 = typedArray.getResourceId(28, 0);
        this.f5722i0 = typedArray.getResourceId(19, 0);
        this.f5732s0 = typedArray.getInteger(0, 8388627);
        this.f5723j0 = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f5728o0 = dimensionPixelOffset;
        this.f5727n0 = dimensionPixelOffset;
        this.f5726m0 = dimensionPixelOffset;
        this.f5725l0 = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f5725l0 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f5726m0 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f5727n0 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f5728o0 = dimensionPixelOffset5;
        }
        this.f5724k0 = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        m0 m0Var = this.f5729p0;
        m0Var.f11984h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            m0Var.f11981e = dimensionPixelSize;
            m0Var.f11977a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            m0Var.f11982f = dimensionPixelSize2;
            m0Var.f11978b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            m0Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f5730q0 = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f5731r0 = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f5716b0 = O6.J(4);
        this.f5717c0 = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f5720f0 = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable J6 = O6.J(16);
        if (J6 != null) {
            setNavigationIcon(J6);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable J7 = O6.J(11);
        if (J7 != null) {
            setLogo(J7);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(O6.I(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(O6.I(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        O6.R();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$MarginLayoutParams, n.A0] */
    public static A0 g() {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.f11806b = 0;
        marginLayoutParams.f11805a = 8388627;
        return marginLayoutParams;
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
        return new C1377c(getContext());
    }

    public static A0 h(ViewGroup.LayoutParams layoutParams) {
        boolean z3 = layoutParams instanceof A0;
        if (z3) {
            A0 a02 = (A0) layoutParams;
            A0 a03 = new A0(a02);
            a03.f11806b = 0;
            a03.f11806b = a02.f11806b;
            return a03;
        }
        if (z3) {
            A0 a04 = new A0((A0) layoutParams);
            a04.f11806b = 0;
            return a04;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            A0 a05 = new A0(marginLayoutParams);
            a05.f11806b = 0;
            ((ViewGroup.MarginLayoutParams) a05).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) a05).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) a05).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) a05).bottomMargin = marginLayoutParams.bottomMargin;
            return a05;
        }
        A0 a06 = new A0(layoutParams);
        a06.f11806b = 0;
        return a06;
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i6) {
        boolean z3;
        if (getLayoutDirection() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, getLayoutDirection());
        arrayList.clear();
        if (z3) {
            for (int i7 = childCount - 1; i7 >= 0; i7--) {
                View childAt = getChildAt(i7);
                A0 a02 = (A0) childAt.getLayoutParams();
                if (a02.f11806b == 0 && r(childAt)) {
                    int i8 = a02.f11805a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i8, layoutDirection) & 7;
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
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = getChildAt(i9);
            A0 a03 = (A0) childAt2.getLayoutParams();
            if (a03.f11806b == 0 && r(childAt2)) {
                int i10 = a03.f11805a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i10, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z3) {
        A0 a02;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            a02 = g();
        } else if (!checkLayoutParams(layoutParams)) {
            a02 = h(layoutParams);
        } else {
            a02 = (A0) layoutParams;
        }
        a02.f11806b = 1;
        if (z3 && this.f5719e0 != null) {
            view.setLayoutParams(a02);
            this.f5699A0.add(view);
        } else {
            addView(view, a02);
        }
    }

    public final void c() {
        if (this.f5718d0 == null) {
            C1436q c1436q = new C1436q(getContext());
            this.f5718d0 = c1436q;
            c1436q.setImageDrawable(this.f5716b0);
            this.f5718d0.setContentDescription(this.f5717c0);
            A0 g6 = g();
            g6.f11805a = (this.f5723j0 & 112) | 8388611;
            g6.f11806b = 2;
            this.f5718d0.setLayoutParams(g6);
            this.f5718d0.setOnClickListener(new x0(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof A0)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [n.m0, java.lang.Object] */
    public final void d() {
        if (this.f5729p0 == null) {
            ?? obj = new Object();
            obj.f11977a = 0;
            obj.f11978b = 0;
            obj.f11979c = Integer.MIN_VALUE;
            obj.f11980d = Integer.MIN_VALUE;
            obj.f11981e = 0;
            obj.f11982f = 0;
            obj.f11983g = false;
            obj.f11984h = false;
            this.f5729p0 = obj;
        }
    }

    public final void e() {
        if (this.f5706H == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f5706H = actionMenuView;
            actionMenuView.setPopupTheme(this.f5721g0);
            this.f5706H.setOnMenuItemClickListener(this.f5703E0);
            ActionMenuView actionMenuView2 = this.f5706H;
            r rVar = new r(this);
            actionMenuView2.getClass();
            actionMenuView2.f5634p0 = rVar;
            A0 g6 = g();
            g6.f11805a = (this.f5723j0 & 112) | 8388613;
            this.f5706H.setLayoutParams(g6);
            b(this.f5706H, false);
        }
        ActionMenuView actionMenuView3 = this.f5706H;
        if (actionMenuView3.f5630l0 == null) {
            h hVar = (h) actionMenuView3.getMenu();
            if (this.f5705G0 == null) {
                this.f5705G0 = new z0(this);
            }
            this.f5706H.setExpandedActionViewsExclusive(true);
            hVar.b(this.f5705G0, this.f5720f0);
            s();
        }
    }

    public final void f() {
        if (this.f5714Q == null) {
            this.f5714Q = new C1436q(getContext());
            A0 g6 = g();
            g6.f11805a = (this.f5723j0 & 112) | 8388611;
            this.f5714Q.setLayoutParams(g6);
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
        C1436q c1436q = this.f5718d0;
        if (c1436q != null) {
            return c1436q.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C1436q c1436q = this.f5718d0;
        if (c1436q != null) {
            return c1436q.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        m0 m0Var = this.f5729p0;
        if (m0Var != null) {
            if (m0Var.f11983g) {
                return m0Var.f11977a;
            }
            return m0Var.f11978b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i6 = this.f5731r0;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        m0 m0Var = this.f5729p0;
        if (m0Var != null) {
            return m0Var.f11977a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        m0 m0Var = this.f5729p0;
        if (m0Var != null) {
            return m0Var.f11978b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        m0 m0Var = this.f5729p0;
        if (m0Var != null) {
            if (m0Var.f11983g) {
                return m0Var.f11978b;
            }
            return m0Var.f11977a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i6 = this.f5730q0;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        h hVar;
        ActionMenuView actionMenuView = this.f5706H;
        if (actionMenuView != null && (hVar = actionMenuView.f5630l0) != null && hVar.hasVisibleItems()) {
            return Math.max(getContentInsetEnd(), Math.max(this.f5731r0, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f5730q0, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f5715a0;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f5715a0;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f5706H.getMenu();
    }

    public View getNavButtonView() {
        return this.f5714Q;
    }

    public CharSequence getNavigationContentDescription() {
        C1436q c1436q = this.f5714Q;
        if (c1436q != null) {
            return c1436q.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C1436q c1436q = this.f5714Q;
        if (c1436q != null) {
            return c1436q.getDrawable();
        }
        return null;
    }

    public C1427j getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f5706H.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f5720f0;
    }

    public int getPopupTheme() {
        return this.f5721g0;
    }

    public CharSequence getSubtitle() {
        return this.f5733u0;
    }

    public final TextView getSubtitleTextView() {
        return this.f5713M;
    }

    public CharSequence getTitle() {
        return this.t0;
    }

    public int getTitleMarginBottom() {
        return this.f5728o0;
    }

    public int getTitleMarginEnd() {
        return this.f5726m0;
    }

    public int getTitleMarginStart() {
        return this.f5725l0;
    }

    public int getTitleMarginTop() {
        return this.f5727n0;
    }

    public final TextView getTitleTextView() {
        return this.f5711L;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, n.D0] */
    public H getWrapper() {
        boolean z3;
        Drawable drawable;
        if (this.f5704F0 == null) {
            ?? obj = new Object();
            obj.f11819l = 0;
            obj.f11809a = this;
            obj.f11816h = getTitle();
            obj.f11817i = getSubtitle();
            if (obj.f11816h != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            obj.f11815g = z3;
            obj.f11814f = getNavigationIcon();
            String str = null;
            m O6 = m.O(getContext(), null, AbstractC1040a.f7682a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) O6.f7338Q;
            obj.f11820m = O6.J(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                obj.f11815g = true;
                obj.f11816h = text;
                if ((obj.f11810b & 8) != 0) {
                    setTitle(text);
                    if (obj.f11815g) {
                        z.f(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                obj.f11817i = text2;
                if ((obj.f11810b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable J6 = O6.J(20);
            if (J6 != null) {
                obj.f11813e = J6;
                obj.c();
            }
            Drawable J7 = O6.J(17);
            if (J7 != null) {
                obj.f11812d = J7;
                obj.c();
            }
            if (obj.f11814f == null && (drawable = obj.f11820m) != null) {
                obj.f11814f = drawable;
                if ((obj.f11810b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            obj.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = obj.f11811c;
                if (view != null && (obj.f11810b & 16) != 0) {
                    removeView(view);
                }
                obj.f11811c = inflate;
                if (inflate != null && (obj.f11810b & 16) != 0) {
                    addView(inflate);
                }
                obj.a(obj.f11810b | 16);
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
                this.f5729p0.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.h0 = resourceId2;
                C1407A c1407a = this.f5711L;
                if (c1407a != null) {
                    c1407a.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f5722i0 = resourceId3;
                C1407A c1407a2 = this.f5713M;
                if (c1407a2 != null) {
                    c1407a2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            O6.R();
            if (R.string.abc_action_bar_up_description != obj.f11819l) {
                obj.f11819l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i6 = obj.f11819l;
                    if (i6 != 0) {
                        str = getContext().getString(i6);
                    }
                    obj.j = str;
                    obj.b();
                }
            }
            obj.j = getNavigationContentDescription();
            setNavigationOnClickListener(new x0((D0) obj));
            this.f5704F0 = obj;
        }
        return this.f5704F0;
    }

    public final int i(View view, int i6) {
        int i7;
        A0 a02 = (A0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i6 > 0) {
            i7 = (measuredHeight - i6) / 2;
        } else {
            i7 = 0;
        }
        int i8 = a02.f11805a & 112;
        if (i8 != 16 && i8 != 48 && i8 != 80) {
            i8 = this.f5732s0 & 112;
        }
        if (i8 != 48) {
            if (i8 != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i9 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                int i10 = ((ViewGroup.MarginLayoutParams) a02).topMargin;
                if (i9 < i10) {
                    i9 = i10;
                } else {
                    int i11 = (((height - paddingBottom) - measuredHeight) - i9) - paddingTop;
                    int i12 = ((ViewGroup.MarginLayoutParams) a02).bottomMargin;
                    if (i11 < i12) {
                        i9 = Math.max(0, i9 - (i12 - i11));
                    }
                }
                return paddingTop + i9;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) a02).bottomMargin) - i7;
        }
        return getPaddingTop() - i7;
    }

    public final void l() {
        Iterator it = this.f5702D0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.f5701C0.f7338Q).iterator();
        while (it2.hasNext()) {
            ((P) it2.next()).f430a.k();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f5702D0 = currentMenuItems2;
    }

    public final boolean m(View view) {
        if (view.getParent() != this && !this.f5699A0.contains(view)) {
            return false;
        }
        return true;
    }

    public final int n(View view, int i6, int i7, int[] iArr) {
        A0 a02 = (A0) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) a02).leftMargin - iArr[0];
        int max = Math.max(0, i8) + i6;
        iArr[0] = Math.max(0, -i8);
        int i9 = i(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, i9, max + measuredWidth, view.getMeasuredHeight() + i9);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) a02).rightMargin + max;
    }

    public final int o(View view, int i6, int i7, int[] iArr) {
        A0 a02 = (A0) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) a02).rightMargin - iArr[1];
        int max = i6 - Math.max(0, i8);
        iArr[1] = Math.max(0, -i8);
        int i9 = i(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, i9, max, view.getMeasuredHeight() + i9);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) a02).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f5712L0);
        s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f5737y0 = false;
        }
        if (!this.f5737y0) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f5737y0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f5737y0 = false;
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
    /* JADX WARN: Removed duplicated region for block: B:48:0x02c7 A[LOOP:2: B:47:0x02c5->B:48:0x02c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x031a A[LOOP:3: B:56:0x0318->B:57:0x031a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0218  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        boolean z4;
        int i10;
        int i11;
        int i12;
        int max;
        boolean r6;
        boolean r7;
        boolean z6;
        int i13;
        C1407A c1407a;
        C1407A c1407a2;
        boolean z7;
        int i14;
        int paddingTop;
        int i15;
        int i16;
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
        if (getLayoutDirection() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i27 = width - paddingRight;
        int[] iArr = this.f5700B0;
        iArr[1] = 0;
        iArr[0] = 0;
        Field field = z.f12105a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight >= 0) {
            i10 = Math.min(minimumHeight, i9 - i7);
        } else {
            i10 = 0;
        }
        if (r(this.f5714Q)) {
            if (z4) {
                i12 = o(this.f5714Q, i27, i10, iArr);
                i11 = paddingLeft;
                if (r(this.f5718d0)) {
                    if (z4) {
                        i12 = o(this.f5718d0, i12, i10, iArr);
                    } else {
                        i11 = n(this.f5718d0, i11, i10, iArr);
                    }
                }
                if (r(this.f5706H)) {
                    if (z4) {
                        i11 = n(this.f5706H, i11, i10, iArr);
                    } else {
                        i12 = o(this.f5706H, i12, i10, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i11);
                iArr[1] = Math.max(0, currentContentInsetRight - (i27 - i12));
                max = Math.max(i11, currentContentInsetLeft);
                int min = Math.min(i12, i27 - currentContentInsetRight);
                if (r(this.f5719e0)) {
                    if (z4) {
                        min = o(this.f5719e0, min, i10, iArr);
                    } else {
                        max = n(this.f5719e0, max, i10, iArr);
                    }
                }
                if (r(this.f5715a0)) {
                    if (z4) {
                        min = o(this.f5715a0, min, i10, iArr);
                    } else {
                        max = n(this.f5715a0, max, i10, iArr);
                    }
                }
                r6 = r(this.f5711L);
                r7 = r(this.f5713M);
                if (!r6) {
                    A0 a02 = (A0) this.f5711L.getLayoutParams();
                    z6 = z4;
                    i13 = this.f5711L.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) a02).topMargin + ((ViewGroup.MarginLayoutParams) a02).bottomMargin;
                } else {
                    z6 = z4;
                    i13 = 0;
                }
                if (!r7) {
                    A0 a03 = (A0) this.f5713M.getLayoutParams();
                    i13 = this.f5713M.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) a03).topMargin + ((ViewGroup.MarginLayoutParams) a03).bottomMargin + i13;
                }
                if (!r6 || r7) {
                    if (!r6) {
                        c1407a = this.f5711L;
                    } else {
                        c1407a = this.f5713M;
                    }
                    if (!r7) {
                        c1407a2 = this.f5713M;
                    } else {
                        c1407a2 = this.f5711L;
                    }
                    A0 a04 = (A0) c1407a.getLayoutParams();
                    A0 a05 = (A0) c1407a2.getLayoutParams();
                    int i28 = i13;
                    if ((!r6 && this.f5711L.getMeasuredWidth() > 0) || (r7 && this.f5713M.getMeasuredWidth() > 0)) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    i14 = this.f5732s0 & 112;
                    int i29 = max;
                    if (i14 == 48) {
                        if (i14 != 80) {
                            int i30 = (((height - paddingTop2) - paddingBottom) - i28) / 2;
                            int i31 = ((ViewGroup.MarginLayoutParams) a04).topMargin + this.f5727n0;
                            if (i30 < i31) {
                                i30 = i31;
                            } else {
                                int i32 = (((height - paddingBottom) - i28) - i30) - paddingTop2;
                                int i33 = ((ViewGroup.MarginLayoutParams) a04).bottomMargin;
                                int i34 = this.f5728o0;
                                if (i32 < i33 + i34) {
                                    i30 = Math.max(0, i30 - ((((ViewGroup.MarginLayoutParams) a05).bottomMargin + i34) - i32));
                                }
                            }
                            paddingTop = paddingTop2 + i30;
                        } else {
                            paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) a05).bottomMargin) - this.f5728o0) - i28;
                        }
                    } else {
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) a04).topMargin + this.f5727n0;
                    }
                    if (!z6) {
                        if (z7) {
                            i18 = this.f5725l0;
                        } else {
                            i18 = 0;
                        }
                        int i35 = i18 - iArr[1];
                        min -= Math.max(0, i35);
                        iArr[1] = Math.max(0, -i35);
                        if (r6) {
                            A0 a06 = (A0) this.f5711L.getLayoutParams();
                            int measuredWidth = min - this.f5711L.getMeasuredWidth();
                            int measuredHeight = this.f5711L.getMeasuredHeight() + paddingTop;
                            this.f5711L.layout(measuredWidth, paddingTop, min, measuredHeight);
                            i19 = measuredWidth - this.f5726m0;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) a06).bottomMargin;
                        } else {
                            i19 = min;
                        }
                        if (r7) {
                            int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((A0) this.f5713M.getLayoutParams())).topMargin;
                            this.f5713M.layout(min - this.f5713M.getMeasuredWidth(), i36, min, this.f5713M.getMeasuredHeight() + i36);
                            i20 = min - this.f5726m0;
                        } else {
                            i20 = min;
                        }
                        if (z7) {
                            min = Math.min(i19, i20);
                        }
                        max = i29;
                    } else {
                        if (z7) {
                            i15 = this.f5725l0;
                        } else {
                            i15 = 0;
                        }
                        int i37 = i15 - iArr[0];
                        max = Math.max(0, i37) + i29;
                        iArr[0] = Math.max(0, -i37);
                        if (r6) {
                            A0 a07 = (A0) this.f5711L.getLayoutParams();
                            int measuredWidth2 = this.f5711L.getMeasuredWidth() + max;
                            int measuredHeight2 = this.f5711L.getMeasuredHeight() + paddingTop;
                            this.f5711L.layout(max, paddingTop, measuredWidth2, measuredHeight2);
                            i16 = measuredWidth2 + this.f5726m0;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) a07).bottomMargin;
                        } else {
                            i16 = max;
                        }
                        if (r7) {
                            int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((A0) this.f5713M.getLayoutParams())).topMargin;
                            int measuredWidth3 = this.f5713M.getMeasuredWidth() + max;
                            this.f5713M.layout(max, i38, measuredWidth3, this.f5713M.getMeasuredHeight() + i38);
                            i17 = measuredWidth3 + this.f5726m0;
                        } else {
                            i17 = max;
                        }
                        if (z7) {
                            max = Math.max(i16, i17);
                        }
                    }
                }
                ArrayList arrayList = this.f5738z0;
                a(arrayList, 3);
                size = arrayList.size();
                i21 = max;
                for (i22 = 0; i22 < size; i22++) {
                    i21 = n((View) arrayList.get(i22), i21, i10, iArr);
                }
                a(arrayList, 5);
                size2 = arrayList.size();
                for (i23 = 0; i23 < size2; i23++) {
                    min = o((View) arrayList.get(i23), min, i10, iArr);
                }
                a(arrayList, 1);
                int i39 = iArr[0];
                int i40 = iArr[1];
                size3 = arrayList.size();
                int i41 = i39;
                i24 = 0;
                int i42 = 0;
                while (i24 < size3) {
                    View view = (View) arrayList.get(i24);
                    A0 a08 = (A0) view.getLayoutParams();
                    int i43 = i40;
                    int i44 = ((ViewGroup.MarginLayoutParams) a08).leftMargin - i41;
                    int i45 = ((ViewGroup.MarginLayoutParams) a08).rightMargin - i43;
                    int max2 = Math.max(0, i44);
                    int max3 = Math.max(0, i45);
                    int max4 = Math.max(0, -i44);
                    int max5 = Math.max(0, -i45);
                    i42 += view.getMeasuredWidth() + max2 + max3;
                    i24++;
                    i41 = max4;
                    i40 = max5;
                }
                i26 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i42 / 2);
                int i46 = i42 + i26;
                if (i26 >= i21) {
                    if (i46 > min) {
                        i21 = i26 - (i46 - min);
                    } else {
                        i21 = i26;
                    }
                }
                size4 = arrayList.size();
                for (i25 = 0; i25 < size4; i25++) {
                    i21 = n((View) arrayList.get(i25), i21, i10, iArr);
                }
                arrayList.clear();
            }
            i11 = n(this.f5714Q, paddingLeft, i10, iArr);
        } else {
            i11 = paddingLeft;
        }
        i12 = i27;
        if (r(this.f5718d0)) {
        }
        if (r(this.f5706H)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i11);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i27 - i12));
        max = Math.max(i11, currentContentInsetLeft2);
        int min2 = Math.min(i12, i27 - currentContentInsetRight2);
        if (r(this.f5719e0)) {
        }
        if (r(this.f5715a0)) {
        }
        r6 = r(this.f5711L);
        r7 = r(this.f5713M);
        if (!r6) {
        }
        if (!r7) {
        }
        if (!r6) {
        }
        if (!r6) {
        }
        if (!r7) {
        }
        A0 a042 = (A0) c1407a.getLayoutParams();
        A0 a052 = (A0) c1407a2.getLayoutParams();
        int i282 = i13;
        if (!r6) {
        }
        z7 = false;
        i14 = this.f5732s0 & 112;
        int i292 = max;
        if (i14 == 48) {
        }
        if (!z6) {
        }
        ArrayList arrayList2 = this.f5738z0;
        a(arrayList2, 3);
        size = arrayList2.size();
        i21 = max;
        while (i22 < size) {
        }
        a(arrayList2, 5);
        size2 = arrayList2.size();
        while (i23 < size2) {
        }
        a(arrayList2, 1);
        int i392 = iArr[0];
        int i402 = iArr[1];
        size3 = arrayList2.size();
        int i412 = i392;
        i24 = 0;
        int i422 = 0;
        while (i24 < size3) {
        }
        i26 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i422 / 2);
        int i462 = i422 + i26;
        if (i26 >= i21) {
        }
        size4 = arrayList2.size();
        while (i25 < size4) {
        }
        arrayList2.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        char c6;
        Object[] objArr;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z3 = K0.f11864a;
        int i15 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c6 = 0;
        } else {
            c6 = 1;
            objArr = false;
        }
        if (r(this.f5714Q)) {
            q(this.f5714Q, i6, 0, i7, this.f5724k0);
            i8 = j(this.f5714Q) + this.f5714Q.getMeasuredWidth();
            i9 = Math.max(0, k(this.f5714Q) + this.f5714Q.getMeasuredHeight());
            i10 = View.combineMeasuredStates(0, this.f5714Q.getMeasuredState());
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        if (r(this.f5718d0)) {
            q(this.f5718d0, i6, 0, i7, this.f5724k0);
            i8 = j(this.f5718d0) + this.f5718d0.getMeasuredWidth();
            i9 = Math.max(i9, k(this.f5718d0) + this.f5718d0.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f5718d0.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i8);
        int max2 = Math.max(0, currentContentInsetStart - i8);
        Object[] objArr2 = objArr;
        int[] iArr = this.f5700B0;
        iArr[objArr2 == true ? 1 : 0] = max2;
        if (r(this.f5706H)) {
            q(this.f5706H, i6, max, i7, this.f5724k0);
            i11 = j(this.f5706H) + this.f5706H.getMeasuredWidth();
            i9 = Math.max(i9, k(this.f5706H) + this.f5706H.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f5706H.getMeasuredState());
        } else {
            i11 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i11);
        iArr[c6] = Math.max(0, currentContentInsetEnd - i11);
        if (r(this.f5719e0)) {
            max3 += p(this.f5719e0, i6, max3, i7, 0, iArr);
            i9 = Math.max(i9, k(this.f5719e0) + this.f5719e0.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f5719e0.getMeasuredState());
        }
        if (r(this.f5715a0)) {
            max3 += p(this.f5715a0, i6, max3, i7, 0, iArr);
            i9 = Math.max(i9, k(this.f5715a0) + this.f5715a0.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f5715a0.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (((A0) childAt.getLayoutParams()).f11806b == 0 && r(childAt)) {
                max3 += p(childAt, i6, max3, i7, 0, iArr);
                int max4 = Math.max(i9, k(childAt) + childAt.getMeasuredHeight());
                i10 = View.combineMeasuredStates(i10, childAt.getMeasuredState());
                i9 = max4;
            } else {
                max3 = max3;
            }
        }
        int i17 = max3;
        int i18 = this.f5727n0 + this.f5728o0;
        int i19 = this.f5725l0 + this.f5726m0;
        if (r(this.f5711L)) {
            p(this.f5711L, i6, i17 + i19, i7, i18, iArr);
            int j = j(this.f5711L) + this.f5711L.getMeasuredWidth();
            i12 = k(this.f5711L) + this.f5711L.getMeasuredHeight();
            i13 = View.combineMeasuredStates(i10, this.f5711L.getMeasuredState());
            i14 = j;
        } else {
            i12 = 0;
            i13 = i10;
            i14 = 0;
        }
        if (r(this.f5713M)) {
            i14 = Math.max(i14, p(this.f5713M, i6, i17 + i19, i7, i18 + i12, iArr));
            i12 += k(this.f5713M) + this.f5713M.getMeasuredHeight();
            i13 = View.combineMeasuredStates(i13, this.f5713M.getMeasuredState());
        }
        int max5 = Math.max(i9, i12);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i17 + i14;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i6, (-16777216) & i13);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i7, i13 << 16);
        if (this.f5707H0) {
            int childCount2 = getChildCount();
            for (int i20 = 0; i20 < childCount2; i20++) {
                View childAt2 = getChildAt(i20);
                if (!r(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i15);
        }
        i15 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i15);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        h hVar;
        MenuItem findItem;
        if (!(parcelable instanceof C0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0 c02 = (C0) parcelable;
        super.onRestoreInstanceState(c02.f12485H);
        ActionMenuView actionMenuView = this.f5706H;
        if (actionMenuView != null) {
            hVar = actionMenuView.f5630l0;
        } else {
            hVar = null;
        }
        int i6 = c02.f11807M;
        if (i6 != 0 && this.f5705G0 != null && hVar != null && (findItem = hVar.findItem(i6)) != null) {
            findItem.expandActionView();
        }
        if (c02.f11808Q) {
            w0 w0Var = this.f5712L0;
            removeCallbacks(w0Var);
            post(w0Var);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        d();
        m0 m0Var = this.f5729p0;
        boolean z3 = true;
        if (i6 != 1) {
            z3 = false;
        }
        if (z3 == m0Var.f11983g) {
            return;
        }
        m0Var.f11983g = z3;
        if (m0Var.f11984h) {
            if (z3) {
                int i7 = m0Var.f11980d;
                if (i7 == Integer.MIN_VALUE) {
                    i7 = m0Var.f11981e;
                }
                m0Var.f11977a = i7;
                int i8 = m0Var.f11979c;
                if (i8 == Integer.MIN_VALUE) {
                    i8 = m0Var.f11982f;
                }
                m0Var.f11978b = i8;
                return;
            }
            int i9 = m0Var.f11979c;
            if (i9 == Integer.MIN_VALUE) {
                i9 = m0Var.f11981e;
            }
            m0Var.f11977a = i9;
            int i10 = m0Var.f11980d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = m0Var.f11982f;
            }
            m0Var.f11978b = i10;
            return;
        }
        m0Var.f11977a = m0Var.f11981e;
        m0Var.f11978b = m0Var.f11982f;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, r0.b, n.C0] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z3;
        C1427j c1427j;
        C1421g c1421g;
        i iVar;
        ?? abstractC1632b = new AbstractC1632b(super.onSaveInstanceState());
        z0 z0Var = this.f5705G0;
        if (z0Var != null && (iVar = z0Var.f12032L) != null) {
            abstractC1632b.f11807M = iVar.f11645a;
        }
        ActionMenuView actionMenuView = this.f5706H;
        if (actionMenuView != null && (c1427j = actionMenuView.f5633o0) != null && (c1421g = c1427j.f11958k0) != null && c1421g.b()) {
            z3 = true;
        } else {
            z3 = false;
        }
        abstractC1632b.f11808Q = z3;
        return abstractC1632b;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5736x0 = false;
        }
        if (!this.f5736x0) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f5736x0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f5736x0 = false;
        return true;
    }

    public final int p(View view, int i6, int i7, int i8, int i9, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i10 = marginLayoutParams.leftMargin - iArr[0];
        int i11 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i11) + Math.max(0, i10);
        iArr[0] = Math.max(0, -i10);
        iArr[1] = Math.max(0, -i11);
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + max + i7, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i8, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void q(View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i8, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i9 >= 0) {
            if (mode != 0) {
                i9 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i9);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        if (view != null && view.getParent() == this && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void s() {
        boolean z3;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a6 = y0.a(this);
            z0 z0Var = this.f5705G0;
            if (z0Var != null && z0Var.f12032L != null && a6 != null && isAttachedToWindow() && this.f5710K0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.f5709J0 == null) {
                if (this.f5708I0 == null) {
                    this.f5708I0 = y0.b(new v0(this, 0));
                }
                y0.c(a6, this.f5708I0);
                this.f5709J0 = a6;
                return;
            }
            if (!z3 && (onBackInvokedDispatcher = this.f5709J0) != null) {
                y0.d(onBackInvokedDispatcher, this.f5708I0);
                this.f5709J0 = null;
            }
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z3) {
        if (this.f5710K0 != z3) {
            this.f5710K0 = z3;
            s();
        }
    }

    public void setCollapseContentDescription(int i6) {
        setCollapseContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setCollapseIcon(int i6) {
        setCollapseIcon(AbstractC0192d7.b(getContext(), i6));
    }

    public void setCollapsible(boolean z3) {
        this.f5707H0 = z3;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f5731r0) {
            this.f5731r0 = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f5730q0) {
            this.f5730q0 = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i6) {
        setLogo(AbstractC0192d7.b(getContext(), i6));
    }

    public void setLogoDescription(int i6) {
        setLogoDescription(getContext().getText(i6));
    }

    public void setNavigationContentDescription(int i6) {
        setNavigationContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setNavigationIcon(int i6) {
        setNavigationIcon(AbstractC0192d7.b(getContext(), i6));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.f5714Q.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f5706H.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i6) {
        if (this.f5721g0 != i6) {
            this.f5721g0 = i6;
            if (i6 == 0) {
                this.f5720f0 = getContext();
            } else {
                this.f5720f0 = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setSubtitle(int i6) {
        setSubtitle(getContext().getText(i6));
    }

    public void setSubtitleTextColor(int i6) {
        setSubtitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setTitle(int i6) {
        setTitle(getContext().getText(i6));
    }

    public void setTitleMarginBottom(int i6) {
        this.f5728o0 = i6;
        requestLayout();
    }

    public void setTitleMarginEnd(int i6) {
        this.f5726m0 = i6;
        requestLayout();
    }

    public void setTitleMarginStart(int i6) {
        this.f5725l0 = i6;
        requestLayout();
    }

    public void setTitleMarginTop(int i6) {
        this.f5727n0 = i6;
        requestLayout();
    }

    public void setTitleTextColor(int i6) {
        setTitleTextColor(ColorStateList.valueOf(i6));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, n.A0] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f11805a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1040a.f7683b);
        marginLayoutParams.f11805a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        marginLayoutParams.f11806b = 0;
        return marginLayoutParams;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C1436q c1436q = this.f5718d0;
        if (c1436q != null) {
            c1436q.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f5718d0.setImageDrawable(drawable);
        } else {
            C1436q c1436q = this.f5718d0;
            if (c1436q != null) {
                c1436q.setImageDrawable(this.f5716b0);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f5715a0 == null) {
                this.f5715a0 = new AppCompatImageView(getContext(), null);
            }
            if (!m(this.f5715a0)) {
                b(this.f5715a0, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f5715a0;
            if (appCompatImageView != null && m(appCompatImageView)) {
                removeView(this.f5715a0);
                this.f5699A0.remove(this.f5715a0);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f5715a0;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f5715a0 == null) {
            this.f5715a0 = new AppCompatImageView(getContext(), null);
        }
        AppCompatImageView appCompatImageView = this.f5715a0;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        C1436q c1436q = this.f5714Q;
        if (c1436q != null) {
            c1436q.setContentDescription(charSequence);
            AbstractC0262k7.a(this.f5714Q, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.f5714Q)) {
                b(this.f5714Q, true);
            }
        } else {
            C1436q c1436q = this.f5714Q;
            if (c1436q != null && m(c1436q)) {
                removeView(this.f5714Q);
                this.f5699A0.remove(this.f5714Q);
            }
        }
        C1436q c1436q2 = this.f5714Q;
        if (c1436q2 != null) {
            c1436q2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f5713M == null) {
                Context context = getContext();
                C1407A c1407a = new C1407A(context, null);
                this.f5713M = c1407a;
                c1407a.setSingleLine();
                this.f5713M.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f5722i0;
                if (i6 != 0) {
                    this.f5713M.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f5735w0;
                if (colorStateList != null) {
                    this.f5713M.setTextColor(colorStateList);
                }
            }
            if (!m(this.f5713M)) {
                b(this.f5713M, true);
            }
        } else {
            C1407A c1407a2 = this.f5713M;
            if (c1407a2 != null && m(c1407a2)) {
                removeView(this.f5713M);
                this.f5699A0.remove(this.f5713M);
            }
        }
        C1407A c1407a3 = this.f5713M;
        if (c1407a3 != null) {
            c1407a3.setText(charSequence);
        }
        this.f5733u0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f5735w0 = colorStateList;
        C1407A c1407a = this.f5713M;
        if (c1407a != null) {
            c1407a.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f5711L == null) {
                Context context = getContext();
                C1407A c1407a = new C1407A(context, null);
                this.f5711L = c1407a;
                c1407a.setSingleLine();
                this.f5711L.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.h0;
                if (i6 != 0) {
                    this.f5711L.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f5734v0;
                if (colorStateList != null) {
                    this.f5711L.setTextColor(colorStateList);
                }
            }
            if (!m(this.f5711L)) {
                b(this.f5711L, true);
            }
        } else {
            C1407A c1407a2 = this.f5711L;
            if (c1407a2 != null && m(c1407a2)) {
                removeView(this.f5711L);
                this.f5699A0.remove(this.f5711L);
            }
        }
        C1407A c1407a3 = this.f5711L;
        if (c1407a3 != null) {
            c1407a3.setText(charSequence);
        }
        this.t0 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f5734v0 = colorStateList;
        C1407A c1407a = this.f5711L;
        if (c1407a != null) {
            c1407a.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(B0 b02) {
    }
}
