package androidx.appcompat.widget;

import E0.C0593n;
import E0.InterfaceC0590k;
import E0.InterfaceC0595p;
import E0.L;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import p158k.q;
import p253q.C3170o;
import p253q.C3172q;
import p253q.D;
import p253q.I;
import p253q.V;
import p253q.d0;
import p253q.f0;
import p253q.h0;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0590k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f11405A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f11406B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f11407C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ArrayList<View> f11408D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ArrayList<View> f11409E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int[] f11410F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C0593n f11411G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ArrayList<MenuItem> f11412H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public h f11413I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final a f11414J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public androidx.appcompat.widget.d f11415K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public androidx.appcompat.widget.a f11416L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public f f11417M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public q.c f11418N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public q.d f11419O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f11420P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public OnBackInvokedCallback f11421Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public OnBackInvokedDispatcher f11422R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f11423S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final b f11424T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f11425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f11426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public D f11427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3170o f11428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3172q f11429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f11430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f11431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C3170o f11432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f11433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f11434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11435k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11436l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11437m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f11438n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f11439o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11440p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11441q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11442r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11443s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public V f11444t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11445u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f11446v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f11447w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f11448x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f11449y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f11450z;

    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Toolbar.this.t();
        }
    }

    public class c implements androidx.appcompat.view.menu.f.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
            q.d dVar = Toolbar.this.f11419O;
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(@NonNull androidx.appcompat.view.menu.f fVar) {
            Toolbar toolbar = Toolbar.this;
            androidx.appcompat.widget.a aVar = toolbar.f11425a.f11265t;
            if (aVar == null || !aVar.n()) {
                Iterator<InterfaceC0595p> it = toolbar.f11411G.f1602b.iterator();
                while (it.hasNext()) {
                    it.next().d(fVar);
                }
            }
            q.d dVar = toolbar.f11419O;
            if (dVar != null) {
                dVar.b(fVar);
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f fVar = Toolbar.this.f11417M;
            androidx.appcompat.view.menu.h hVar = fVar == null ? null : fVar.f11456b;
            if (hVar != null) {
                hVar.collapseActionView();
            }
        }
    }

    public static class e {
        private e() {
        }

        public static OnBackInvokedDispatcher a(@NonNull View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @NonNull
        public static OnBackInvokedCallback b(@NonNull final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: q.e0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        public static void c(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        public static void d(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public class f implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.appcompat.view.menu.f f11455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.appcompat.view.menu.h f11456b;

        public f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public final void b(androidx.appcompat.view.menu.f fVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.j
        public final void c(boolean z10) {
            if (this.f11456b != null) {
                androidx.appcompat.view.menu.f fVar = this.f11455a;
                if (fVar != null) {
                    int size = fVar.f11114f.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f11455a.getItem(i10) == this.f11456b) {
                            return;
                        }
                    }
                }
                f(this.f11456b);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean f(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            KeyEvent.Callback callback = toolbar.f11433i;
            if (callback instanceof p221o.c) {
                ((p221o.c) callback).e();
            }
            toolbar.removeView(toolbar.f11433i);
            toolbar.removeView(toolbar.f11432h);
            toolbar.f11433i = null;
            ArrayList<View> arrayList = toolbar.f11409E;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                toolbar.addView(arrayList.get(size));
            }
            arrayList.clear();
            this.f11456b = null;
            toolbar.requestLayout();
            hVar.f11138C = false;
            hVar.f11152n.p(false);
            toolbar.u();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void g(Context context, androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.h hVar;
            androidx.appcompat.view.menu.f fVar2 = this.f11455a;
            if (fVar2 != null && (hVar = this.f11456b) != null) {
                fVar2.d(hVar);
            }
            this.f11455a = fVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean i(m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean j(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            toolbar.c();
            ViewParent parent = toolbar.f11432h.getParent();
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f11432h);
                }
                toolbar.addView(toolbar.f11432h);
            }
            View actionView = hVar.getActionView();
            toolbar.f11433i = actionView;
            this.f11456b = hVar;
            ViewParent parent2 = actionView.getParent();
            if (parent2 != toolbar) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar.f11433i);
                }
                g gVarG = Toolbar.g();
                gVarG.f30813a = (toolbar.f11438n & 112) | 8388611;
                gVarG.f11458b = 2;
                toolbar.f11433i.setLayoutParams(gVarG);
                toolbar.addView(toolbar.f11433i);
            }
            for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = toolbar.getChildAt(childCount);
                if (((g) childAt.getLayoutParams()).f11458b != 2 && childAt != toolbar.f11425a) {
                    toolbar.removeViewAt(childCount);
                    toolbar.f11409E.add(childAt);
                }
            }
            toolbar.requestLayout();
            hVar.f11138C = true;
            hVar.f11152n.p(false);
            KeyEvent.Callback callback = toolbar.f11433i;
            if (callback instanceof p221o.c) {
                ((p221o.c) callback).c();
            }
            toolbar.u();
            return true;
        }
    }

    public static class g extends p158k.a.C0380a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11458b;

        public g(int i10) {
            this(-2, -1, i10);
        }

        public g(int i10, int i11) {
            super(i10, i11);
            this.f11458b = 0;
            this.f30813a = 8388627;
        }

        public g(int i10, int i11, int i12) {
            super(i10, i11);
            this.f11458b = 0;
            this.f30813a = i12;
        }

        public g(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f11458b = 0;
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f11458b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f11458b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(g gVar) {
            super((p158k.a.C0380a) gVar);
            this.f11458b = 0;
            this.f11458b = gVar.f11458b;
        }

        public g(p158k.a.C0380a c0380a) {
            super(c0380a);
            this.f11458b = 0;
        }
    }

    public interface h {
    }

    public static class i extends M0.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11460d;

        public class a implements Parcelable.ClassLoaderCreator<i> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new i[i10];
            }
        }

        public i(Parcel parcel) {
            this(parcel, null);
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f11459c = parcel.readInt();
            this.f11460d = parcel.readInt() != 0;
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f11459c);
            parcel.writeInt(this.f11460d ? 1 : 0);
        }
    }

    public Toolbar(@NonNull Context context) {
        this(context, null);
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11447w = 8388627;
        this.f11408D = new ArrayList<>();
        this.f11409E = new ArrayList<>();
        this.f11410F = new int[2];
        this.f11411G = new C0593n(new p207n1.m(this, 2));
        this.f11412H = new ArrayList<>();
        this.f11414J = new a();
        this.f11424T = new b();
        Context context2 = getContext();
        int[] iArr = p142j.a.f30512z;
        d0 d0VarG = d0.g(context2, attributeSet, iArr, i10, 0);
        L.m(this, context, iArr, attributeSet, d0VarG.f34760b, i10);
        TypedArray typedArray = d0VarG.f34760b;
        this.f11436l = typedArray.getResourceId(28, 0);
        this.f11437m = typedArray.getResourceId(19, 0);
        this.f11447w = typedArray.getInteger(0, 8388627);
        this.f11438n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f11443s = dimensionPixelOffset;
        this.f11442r = dimensionPixelOffset;
        this.f11441q = dimensionPixelOffset;
        this.f11440p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f11440p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f11441q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f11442r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f11443s = dimensionPixelOffset5;
        }
        this.f11439o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        if (this.f11444t == null) {
            this.f11444t = new V();
        }
        V v10 = this.f11444t;
        v10.f34701h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            v10.f34698e = dimensionPixelSize;
            v10.f34694a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            v10.f34699f = dimensionPixelSize2;
            v10.f34695b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            v10.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f11445u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f11446v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f11430f = d0VarG.b(4);
        this.f11431g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f11434j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableB = d0VarG.b(16);
        if (drawableB != null) {
            setNavigationIcon(drawableB);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableB2 = d0VarG.b(11);
        if (drawableB2 != null) {
            setLogo(drawableB2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(d0VarG.a(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(d0VarG.a(20));
        }
        if (typedArray.hasValue(14)) {
            l(typedArray.getResourceId(14, 0));
        }
        d0VarG.h();
    }

    public static g g() {
        return new g(-2, -2);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new p221o.g(getContext());
    }

    public static g h(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof p158k.a.C0380a) {
            return new g((p158k.a.C0380a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i10, ArrayList arrayList) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection());
        arrayList.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f11458b == 0 && s(childAt)) {
                    int i12 = gVar.f30813a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i12, layoutDirection) & 7;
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
        for (int i13 = childCount - 1; i13 >= 0; i13--) {
            View childAt2 = getChildAt(i13);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f11458b == 0 && s(childAt2)) {
                int i14 = gVar2.f30813a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i14, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    @Override // E0.InterfaceC0590k
    public final void addMenuProvider(@NonNull InterfaceC0595p interfaceC0595p) {
        C0593n c0593n = this.f11411G;
        c0593n.f1602b.add(interfaceC0595p);
        c0593n.f1601a.run();
    }

    public final void b(View view, boolean z10) {
        g gVarH;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarH = g();
        } else {
            gVarH = !checkLayoutParams(layoutParams) ? h(layoutParams) : (g) layoutParams;
        }
        gVarH.f11458b = 1;
        if (!z10 || this.f11433i == null) {
            addView(view, gVarH);
        } else {
            view.setLayoutParams(gVarH);
            this.f11409E.add(view);
        }
    }

    public final void c() {
        if (this.f11432h == null) {
            C3170o c3170o = new C3170o(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f11432h = c3170o;
            c3170o.setImageDrawable(this.f11430f);
            this.f11432h.setContentDescription(this.f11431g);
            g gVarG = g();
            gVarG.f30813a = (this.f11438n & 112) | 8388611;
            gVarG.f11458b = 2;
            this.f11432h.setLayoutParams(gVarG);
            this.f11432h.setOnClickListener(new d());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public final void d() {
        e();
        ActionMenuView actionMenuView = this.f11425a;
        if (actionMenuView.f11261p == null) {
            androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) actionMenuView.getMenu();
            if (this.f11417M == null) {
                this.f11417M = new f();
            }
            this.f11425a.setExpandedActionViewsExclusive(true);
            fVar.b(this.f11417M, this.f11434j);
            u();
        }
    }

    public final void e() {
        if (this.f11425a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f11425a = actionMenuView;
            actionMenuView.setPopupTheme(this.f11435k);
            this.f11425a.setOnMenuItemClickListener(this.f11414J);
            ActionMenuView actionMenuView2 = this.f11425a;
            q.c cVar = this.f11418N;
            c cVar2 = new c();
            actionMenuView2.f11266u = cVar;
            actionMenuView2.f11267v = cVar2;
            g gVarG = g();
            gVarG.f30813a = (this.f11438n & 112) | 8388613;
            this.f11425a.setLayoutParams(gVarG);
            b(this.f11425a, false);
        }
    }

    public final void f() {
        if (this.f11428d == null) {
            this.f11428d = new C3170o(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            g gVarG = g();
            gVarG.f30813a = (this.f11438n & 112) | 8388611;
            this.f11428d.setLayoutParams(gVarG);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C3170o c3170o = this.f11432h;
        if (c3170o != null) {
            return c3170o.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C3170o c3170o = this.f11432h;
        if (c3170o != null) {
            return c3170o.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        V v10 = this.f11444t;
        if (v10 != null) {
            return v10.f34700g ? v10.f34694a : v10.f34695b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f11446v;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        V v10 = this.f11444t;
        if (v10 != null) {
            return v10.f34694a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        V v10 = this.f11444t;
        if (v10 != null) {
            return v10.f34695b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        V v10 = this.f11444t;
        if (v10 != null) {
            return v10.f34700g ? v10.f34695b : v10.f34694a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f11445u;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.f fVar;
        ActionMenuView actionMenuView = this.f11425a;
        return (actionMenuView == null || (fVar = actionMenuView.f11261p) == null || !fVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f11446v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f11445u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C3172q c3172q = this.f11429e;
        if (c3172q != null) {
            return c3172q.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C3172q c3172q = this.f11429e;
        if (c3172q != null) {
            return c3172q.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        d();
        return this.f11425a.getMenu();
    }

    public View getNavButtonView() {
        return this.f11428d;
    }

    public CharSequence getNavigationContentDescription() {
        C3170o c3170o = this.f11428d;
        if (c3170o != null) {
            return c3170o.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C3170o c3170o = this.f11428d;
        if (c3170o != null) {
            return c3170o.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.a getOuterActionMenuPresenter() {
        return this.f11416L;
    }

    public Drawable getOverflowIcon() {
        d();
        return this.f11425a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f11434j;
    }

    public int getPopupTheme() {
        return this.f11435k;
    }

    public CharSequence getSubtitle() {
        return this.f11449y;
    }

    public final TextView getSubtitleTextView() {
        return this.f11427c;
    }

    public CharSequence getTitle() {
        return this.f11448x;
    }

    public int getTitleMarginBottom() {
        return this.f11443s;
    }

    public int getTitleMarginEnd() {
        return this.f11441q;
    }

    public int getTitleMarginStart() {
        return this.f11440p;
    }

    public int getTitleMarginTop() {
        return this.f11442r;
    }

    public final TextView getTitleTextView() {
        return this.f11426b;
    }

    public I getWrapper() {
        if (this.f11415K == null) {
            this.f11415K = new androidx.appcompat.widget.d(this, true);
        }
        return this.f11415K;
    }

    public final int i(int i10, View view) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int i12 = gVar.f30813a & 112;
        if (i12 != 16 && i12 != 48 && i12 != 80) {
            i12 = this.f11447w & 112;
        }
        if (i12 == 48) {
            return getPaddingTop() - i11;
        }
        if (i12 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i13 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i13) {
            iMax = i13;
        } else {
            int i14 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i15 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i14 < i15) {
                iMax = Math.max(0, iMax - (i15 - i14));
            }
        }
        return paddingTop + iMax;
    }

    public void l(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    public final void m() {
        Iterator<MenuItem> it = this.f11412H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator<InterfaceC0595p> it2 = this.f11411G.f1602b.iterator();
        while (it2.hasNext()) {
            it2.next().c(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f11412H = currentMenuItems2;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.f11409E.contains(view);
    }

    public final int o(View view, int i10, int i11, int[] iArr) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i12) + i10;
        iArr[0] = Math.max(0, -i12);
        int i13 = i(i11, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, i13, iMax + measuredWidth, view.getMeasuredHeight() + i13);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin + iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f11424T);
        u();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f11407C = false;
        }
        if (!this.f11407C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f11407C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f11407C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0261  */
    /* JADX WARN: Code duplicated, block: B:101:0x0283  */
    /* JADX WARN: Code duplicated, block: B:103:0x0286  */
    /* JADX WARN: Code duplicated, block: B:106:0x0298 A[LOOP:0: B:105:0x0296->B:106:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02b5 A[LOOP:1: B:108:0x02b3->B:109:0x02b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02d3 A[LOOP:2: B:111:0x02d1->B:112:0x02d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x0314 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0316  */
    /* JADX WARN: Code duplicated, block: B:118:0x031a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0321 A[LOOP:3: B:120:0x031f->B:121:0x0321, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x0134  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:58:0x014f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x0216  */
    /* JADX WARN: Code duplicated, block: B:89:0x0219  */
    /* JADX WARN: Code duplicated, block: B:91:0x0221 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0223  */
    /* JADX WARN: Code duplicated, block: B:94:0x0227  */
    /* JADX WARN: Code duplicated, block: B:97:0x023b  */
    /* JADX WARN: Code duplicated, block: B:98:0x025e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iO;
        int iP;
        int iMax;
        int iMin;
        boolean zS;
        boolean zS2;
        int measuredHeight;
        D d10;
        D d11;
        g gVar;
        g gVar2;
        boolean z11;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iMax2;
        int i22;
        int i23;
        int i24;
        int i25;
        ArrayList<View> arrayList;
        int size;
        int iO2;
        int i26;
        int i27;
        int size2;
        int i28;
        int size3;
        int i29;
        int i30;
        int i31;
        int measuredWidth;
        int i32;
        int i33;
        int i34;
        int size4;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i35 = width - paddingRight;
        int[] iArr = this.f11410F;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap<View, E0.V> weakHashMap = L.f1469a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i13 - i11) : 0;
        if (s(this.f11428d)) {
            if (z12) {
                iP = p(this.f11428d, i35, iMin2, iArr);
                iO = paddingLeft;
            } else {
                iO = o(this.f11428d, paddingLeft, iMin2, iArr);
            }
            if (s(this.f11432h)) {
                if (z12) {
                    iP = p(this.f11432h, iP, iMin2, iArr);
                } else {
                    iO = o(this.f11432h, iO, iMin2, iArr);
                }
            }
            if (s(this.f11425a)) {
                if (z12) {
                    iO = o(this.f11425a, iO, iMin2, iArr);
                } else {
                    iP = p(this.f11425a, iP, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iO);
            iArr[1] = Math.max(0, currentContentInsetRight - (i35 - iP));
            iMax = Math.max(iO, currentContentInsetLeft);
            iMin = Math.min(iP, i35 - currentContentInsetRight);
            if (s(this.f11433i)) {
                if (z12) {
                    iMin = p(this.f11433i, iMin, iMin2, iArr);
                } else {
                    iMax = o(this.f11433i, iMax, iMin2, iArr);
                }
            }
            if (s(this.f11429e)) {
                if (z12) {
                    iMin = p(this.f11429e, iMin, iMin2, iArr);
                } else {
                    iMax = o(this.f11429e, iMax, iMin2, iArr);
                }
            }
            zS = s(this.f11426b);
            zS2 = s(this.f11427c);
            if (zS) {
                g gVar3 = (g) this.f11426b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin + this.f11426b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar3).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zS2) {
                g gVar4 = (g) this.f11427c.getLayoutParams();
                measuredHeight += this.f11427c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).topMargin + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin;
            }
            if (!zS || zS2) {
                if (zS) {
                    d10 = this.f11426b;
                } else {
                    d10 = this.f11427c;
                }
                if (zS2) {
                    d11 = this.f11427c;
                } else {
                    d11 = this.f11426b;
                }
                gVar = (g) d10.getLayoutParams();
                gVar2 = (g) d11.getLayoutParams();
                z11 = (!zS && this.f11426b.getMeasuredWidth() > 0) || (zS2 && this.f11427c.getMeasuredWidth() > 0);
                i14 = this.f11447w & 112;
                i15 = iMin2;
                if (i14 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f11442r;
                } else if (i14 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i22 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f11442r;
                    if (iMax2 < i22) {
                        iMax2 = i22;
                    } else {
                        i23 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i24 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i25 = this.f11443s;
                        if (i23 < i24 + i25) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i25) - i23));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f11443s) - measuredHeight;
                }
                if (z12) {
                    if (z11) {
                        i19 = this.f11440p;
                    } else {
                        i19 = 0;
                    }
                    int i36 = i19 - iArr[1];
                    iMin -= Math.max(0, i36);
                    iArr[1] = Math.max(0, -i36);
                    if (zS) {
                        g gVar5 = (g) this.f11426b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f11426b.getMeasuredWidth();
                        int measuredHeight2 = this.f11426b.getMeasuredHeight() + paddingTop;
                        this.f11426b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i20 = measuredWidth2 - this.f11441q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i20 = iMin;
                    }
                    if (zS2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11427c.getLayoutParams())).topMargin;
                        this.f11427c.layout(iMin - this.f11427c.getMeasuredWidth(), i37, iMin, this.f11427c.getMeasuredHeight() + i37);
                        i21 = iMin - this.f11441q;
                    } else {
                        i21 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i20, i21);
                    }
                    iMax = iMax;
                } else {
                    if (z11) {
                        i16 = this.f11440p;
                    } else {
                        i16 = 0;
                    }
                    int i38 = i16 - iArr[0];
                    iMax = Math.max(0, i38) + iMax;
                    iArr[0] = Math.max(0, -i38);
                    if (zS) {
                        g gVar6 = (g) this.f11426b.getLayoutParams();
                        int measuredWidth3 = this.f11426b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f11426b.getMeasuredHeight() + paddingTop;
                        this.f11426b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i17 = measuredWidth3 + this.f11441q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i17 = iMax;
                    }
                    if (zS2) {
                        int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11427c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f11427c.getMeasuredWidth() + iMax;
                        this.f11427c.layout(iMax, i39, measuredWidth4, this.f11427c.getMeasuredHeight() + i39);
                        i18 = measuredWidth4 + this.f11441q;
                    } else {
                        i18 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i17, i18);
                    }
                }
            } else {
                paddingLeft = paddingLeft;
                i15 = iMin2;
            }
            arrayList = this.f11408D;
            a(3, arrayList);
            size = arrayList.size();
            iO2 = iMax;
            for (i26 = 0; i26 < size; i26++) {
                iO2 = o(arrayList.get(i26), iO2, i15, iArr);
            }
            i27 = i15;
            a(5, arrayList);
            size2 = arrayList.size();
            for (i28 = 0; i28 < size2; i28++) {
                iMin = p(arrayList.get(i28), iMin, i27, iArr);
            }
            a(1, arrayList);
            int i40 = iArr[0];
            int i41 = iArr[1];
            size3 = arrayList.size();
            i29 = i41;
            i30 = i40;
            i31 = 0;
            measuredWidth = 0;
            while (i31 < size3) {
                View view = arrayList.get(i31);
                g gVar7 = (g) view.getLayoutParams();
                int i42 = ((ViewGroup.MarginLayoutParams) gVar7).leftMargin - i30;
                int i43 = ((ViewGroup.MarginLayoutParams) gVar7).rightMargin - i29;
                int iMax3 = Math.max(0, i42);
                int iMax4 = Math.max(0, i43);
                int iMax5 = Math.max(0, -i42);
                int iMax6 = Math.max(0, -i43);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i31++;
                i29 = iMax6;
                i30 = iMax5;
            }
            i33 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i34 = measuredWidth + i33;
            if (i33 >= iO2) {
                if (i34 > iMin) {
                    iO2 = i33 - (i34 - iMin);
                } else {
                    iO2 = i33;
                }
            }
            size4 = arrayList.size();
            for (i32 = 0; i32 < size4; i32++) {
                iO2 = o(arrayList.get(i32), iO2, i27, iArr);
            }
            arrayList.clear();
        }
        iO = paddingLeft;
        iP = i35;
        if (s(this.f11432h)) {
            if (z12) {
                iP = p(this.f11432h, iP, iMin2, iArr);
            } else {
                iO = o(this.f11432h, iO, iMin2, iArr);
            }
        }
        if (s(this.f11425a)) {
            if (z12) {
                iO = o(this.f11425a, iO, iMin2, iArr);
            } else {
                iP = p(this.f11425a, iP, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iO);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i35 - iP));
        iMax = Math.max(iO, currentContentInsetLeft2);
        iMin = Math.min(iP, i35 - currentContentInsetRight2);
        if (s(this.f11433i)) {
            if (z12) {
                iMin = p(this.f11433i, iMin, iMin2, iArr);
            } else {
                iMax = o(this.f11433i, iMax, iMin2, iArr);
            }
        }
        if (s(this.f11429e)) {
            if (z12) {
                iMin = p(this.f11429e, iMin, iMin2, iArr);
            } else {
                iMax = o(this.f11429e, iMax, iMin2, iArr);
            }
        }
        zS = s(this.f11426b);
        zS2 = s(this.f11427c);
        if (zS) {
            g gVar8 = (g) this.f11426b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin + this.f11426b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zS2) {
            g gVar9 = (g) this.f11427c.getLayoutParams();
            measuredHeight += this.f11427c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar9).topMargin + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin;
        }
        if (zS) {
            if (zS) {
                d10 = this.f11426b;
            } else {
                d10 = this.f11427c;
            }
            if (zS2) {
                d11 = this.f11427c;
            } else {
                d11 = this.f11426b;
            }
            gVar = (g) d10.getLayoutParams();
            gVar2 = (g) d11.getLayoutParams();
            if (zS) {
            }
            i14 = this.f11447w & 112;
            i15 = iMin2;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f11442r;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f11442r;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i25 = this.f11443s;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f11443s) - measuredHeight;
            }
            if (z12) {
                if (z11) {
                    i19 = this.f11440p;
                } else {
                    i19 = 0;
                }
                int i310 = i19 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zS) {
                    g gVar10 = (g) this.f11426b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f11426b.getMeasuredWidth();
                    int measuredHeight4 = this.f11426b.getMeasuredHeight() + paddingTop;
                    this.f11426b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i20 = measuredWidth5 - this.f11441q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zS2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11427c.getLayoutParams())).topMargin;
                    this.f11427c.layout(iMin - this.f11427c.getMeasuredWidth(), i311, iMin, this.f11427c.getMeasuredHeight() + i311);
                    i21 = iMin - this.f11441q;
                } else {
                    i21 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i20, i21);
                }
                iMax = iMax;
            } else {
                if (z11) {
                    i16 = this.f11440p;
                } else {
                    i16 = 0;
                }
                int i312 = i16 - iArr[0];
                iMax = Math.max(0, i312) + iMax;
                iArr[0] = Math.max(0, -i312);
                if (zS) {
                    g gVar11 = (g) this.f11426b.getLayoutParams();
                    int measuredWidth6 = this.f11426b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f11426b.getMeasuredHeight() + paddingTop;
                    this.f11426b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i17 = measuredWidth6 + this.f11441q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zS2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11427c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f11427c.getMeasuredWidth() + iMax;
                    this.f11427c.layout(iMax, i313, measuredWidth7, this.f11427c.getMeasuredHeight() + i313);
                    i18 = measuredWidth7 + this.f11441q;
                } else {
                    i18 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i17, i18);
                }
            }
        } else {
            if (zS) {
                d10 = this.f11426b;
            } else {
                d10 = this.f11427c;
            }
            if (zS2) {
                d11 = this.f11427c;
            } else {
                d11 = this.f11426b;
            }
            gVar = (g) d10.getLayoutParams();
            gVar2 = (g) d11.getLayoutParams();
            if (zS) {
            }
            i14 = this.f11447w & 112;
            i15 = iMin2;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f11442r;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f11442r;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i25 = this.f11443s;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f11443s) - measuredHeight;
            }
            if (z12) {
                if (z11) {
                    i19 = this.f11440p;
                } else {
                    i19 = 0;
                }
                int i314 = i19 - iArr[1];
                iMin -= Math.max(0, i314);
                iArr[1] = Math.max(0, -i314);
                if (zS) {
                    g gVar12 = (g) this.f11426b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f11426b.getMeasuredWidth();
                    int measuredHeight6 = this.f11426b.getMeasuredHeight() + paddingTop;
                    this.f11426b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i20 = measuredWidth8 - this.f11441q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zS2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11427c.getLayoutParams())).topMargin;
                    this.f11427c.layout(iMin - this.f11427c.getMeasuredWidth(), i315, iMin, this.f11427c.getMeasuredHeight() + i315);
                    i21 = iMin - this.f11441q;
                } else {
                    i21 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i20, i21);
                }
                iMax = iMax;
            } else {
                if (z11) {
                    i16 = this.f11440p;
                } else {
                    i16 = 0;
                }
                int i316 = i16 - iArr[0];
                iMax = Math.max(0, i316) + iMax;
                iArr[0] = Math.max(0, -i316);
                if (zS) {
                    g gVar13 = (g) this.f11426b.getLayoutParams();
                    int measuredWidth9 = this.f11426b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f11426b.getMeasuredHeight() + paddingTop;
                    this.f11426b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i17 = measuredWidth9 + this.f11441q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar13).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zS2) {
                    int i317 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11427c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f11427c.getMeasuredWidth() + iMax;
                    this.f11427c.layout(iMax, i317, measuredWidth10, this.f11427c.getMeasuredHeight() + i317);
                    i18 = measuredWidth10 + this.f11441q;
                } else {
                    i18 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i17, i18);
                }
            }
        }
        arrayList = this.f11408D;
        a(3, arrayList);
        size = arrayList.size();
        iO2 = iMax;
        while (i26 < size) {
            iO2 = o(arrayList.get(i26), iO2, i15, iArr);
        }
        i27 = i15;
        a(5, arrayList);
        size2 = arrayList.size();
        while (i28 < size2) {
            iMin = p(arrayList.get(i28), iMin, i27, iArr);
        }
        a(1, arrayList);
        int i44 = iArr[0];
        int i45 = iArr[1];
        size3 = arrayList.size();
        i29 = i45;
        i30 = i44;
        i31 = 0;
        measuredWidth = 0;
        while (i31 < size3) {
            View view2 = arrayList.get(i31);
            g gVar14 = (g) view2.getLayoutParams();
            int i46 = ((ViewGroup.MarginLayoutParams) gVar14).leftMargin - i30;
            int i47 = ((ViewGroup.MarginLayoutParams) gVar14).rightMargin - i29;
            int iMax7 = Math.max(0, i46);
            int iMax8 = Math.max(0, i47);
            int iMax9 = Math.max(0, -i46);
            int iMax10 = Math.max(0, -i47);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i31++;
            i29 = iMax10;
            i30 = iMax9;
        }
        i33 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i34 = measuredWidth + i33;
        if (i33 >= iO2) {
            if (i34 > iMin) {
                iO2 = i33 - (i34 - iMin);
            } else {
                iO2 = i33;
            }
        }
        size4 = arrayList.size();
        while (i32 < size4) {
            iO2 = o(arrayList.get(i32), iO2, i27, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        char c10;
        char c11;
        int iJ;
        int iMax;
        int iCombineMeasuredStates;
        int iJ2;
        int iK;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z10 = h0.f34779a;
        int i12 = 0;
        if (getLayoutDirection() == 1) {
            c11 = 1;
            c10 = 0;
        } else {
            c10 = 1;
            c11 = 0;
        }
        if (s(this.f11428d)) {
            r(this.f11428d, i10, 0, i11, this.f11439o);
            iJ = j(this.f11428d) + this.f11428d.getMeasuredWidth();
            iMax = Math.max(0, k(this.f11428d) + this.f11428d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f11428d.getMeasuredState());
        } else {
            iJ = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (s(this.f11432h)) {
            r(this.f11432h, i10, 0, i11, this.f11439o);
            iJ = j(this.f11432h) + this.f11432h.getMeasuredWidth();
            iMax = Math.max(iMax, k(this.f11432h) + this.f11432h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f11432h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iJ);
        int iMax4 = Math.max(0, currentContentInsetStart - iJ);
        int[] iArr = this.f11410F;
        iArr[c11] = iMax4;
        if (s(this.f11425a)) {
            r(this.f11425a, i10, iMax3, i11, this.f11439o);
            iJ2 = j(this.f11425a) + this.f11425a.getMeasuredWidth();
            iMax = Math.max(iMax, k(this.f11425a) + this.f11425a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f11425a.getMeasuredState());
        } else {
            iJ2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iJ2);
        iArr[c10] = Math.max(0, currentContentInsetEnd - iJ2);
        if (s(this.f11433i)) {
            iMax5 += q(this.f11433i, i10, iMax5, i11, 0, iArr);
            iMax = Math.max(iMax, k(this.f11433i) + this.f11433i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f11433i.getMeasuredState());
        }
        if (s(this.f11429e)) {
            iMax5 += q(this.f11429e, i10, iMax5, i11, 0, iArr);
            iMax = Math.max(iMax, k(this.f11429e) + this.f11429e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f11429e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((g) childAt.getLayoutParams()).f11458b == 0 && s(childAt)) {
                iMax5 += q(childAt, i10, iMax5, i11, 0, iArr);
                iMax = Math.max(iMax, k(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i14 = this.f11442r + this.f11443s;
        int i15 = this.f11440p + this.f11441q;
        if (s(this.f11426b)) {
            q(this.f11426b, i10, iMax5 + i15, i11, i14, iArr);
            int iJ3 = j(this.f11426b) + this.f11426b.getMeasuredWidth();
            iK = k(this.f11426b) + this.f11426b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f11426b.getMeasuredState());
            iMax2 = iJ3;
        } else {
            iK = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (s(this.f11427c)) {
            iMax2 = Math.max(iMax2, q(this.f11427c, i10, iMax5 + i15, i11, iK + i14, iArr));
            iK = k(this.f11427c) + this.f11427c.getMeasuredHeight() + iK;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f11427c.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iK);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16);
        if (!this.f11420P) {
            i12 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = getChildAt(i16);
            if (s(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i12 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i12);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.f4648a);
        ActionMenuView actionMenuView = this.f11425a;
        androidx.appcompat.view.menu.f fVar = actionMenuView != null ? actionMenuView.f11261p : null;
        int i10 = iVar.f11459c;
        if (i10 != 0 && this.f11417M != null && fVar != null && (menuItemFindItem = fVar.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f11460d) {
            b bVar = this.f11424T;
            removeCallbacks(bVar);
            post(bVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f11444t == null) {
            this.f11444t = new V();
        }
        V v10 = this.f11444t;
        boolean z10 = i10 == 1;
        if (z10 == v10.f34700g) {
            return;
        }
        v10.f34700g = z10;
        if (!v10.f34701h) {
            v10.f34694a = v10.f34698e;
            v10.f34695b = v10.f34699f;
            return;
        }
        if (z10) {
            int i11 = v10.f34697d;
            if (i11 == Integer.MIN_VALUE) {
                i11 = v10.f34698e;
            }
            v10.f34694a = i11;
            int i12 = v10.f34696c;
            if (i12 == Integer.MIN_VALUE) {
                i12 = v10.f34699f;
            }
            v10.f34695b = i12;
            return;
        }
        int i13 = v10.f34696c;
        if (i13 == Integer.MIN_VALUE) {
            i13 = v10.f34698e;
        }
        v10.f34694a = i13;
        int i14 = v10.f34697d;
        if (i14 == Integer.MIN_VALUE) {
            i14 = v10.f34699f;
        }
        v10.f34695b = i14;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.widget.a aVar;
        androidx.appcompat.view.menu.h hVar;
        i iVar = new i(super.onSaveInstanceState());
        f fVar = this.f11417M;
        if (fVar != null && (hVar = fVar.f11456b) != null) {
            iVar.f11459c = hVar.f11139a;
        }
        ActionMenuView actionMenuView = this.f11425a;
        iVar.f11460d = (actionMenuView == null || (aVar = actionMenuView.f11265t) == null || !aVar.n()) ? false : true;
        return iVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f11406B = false;
        }
        if (!this.f11406B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f11406B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f11406B = false;
        }
        return true;
    }

    public final int p(View view, int i10, int i11, int[] iArr) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int i13 = i(i11, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, i13, iMax, view.getMeasuredHeight() + i13);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    public final int q(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i15) + Math.max(0, i14);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void r(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i13 >= 0) {
            if (mode != 0) {
                i13 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i13);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    @Override // E0.InterfaceC0590k
    public final void removeMenuProvider(@NonNull InterfaceC0595p interfaceC0595p) {
        this.f11411G.a(interfaceC0595p);
    }

    public final boolean s(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f11423S != z10) {
            this.f11423S = z10;
            u();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C3170o c3170o = this.f11432h;
        if (c3170o != null) {
            c3170o.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(p175l.a.a(getContext(), i10));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f11432h.setImageDrawable(drawable);
        } else {
            C3170o c3170o = this.f11432h;
            if (c3170o != null) {
                c3170o.setImageDrawable(this.f11430f);
            }
        }
    }

    public void setCollapsible(boolean z10) {
        this.f11420P = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f11446v) {
            this.f11446v = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f11445u) {
            this.f11445u = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(p175l.a.a(getContext(), i10));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f11429e == null) {
                this.f11429e = new C3172q(getContext());
            }
            if (!n(this.f11429e)) {
                b(this.f11429e, true);
            }
        } else {
            C3172q c3172q = this.f11429e;
            if (c3172q != null && n(c3172q)) {
                removeView(this.f11429e);
                this.f11409E.remove(this.f11429e);
            }
        }
        C3172q c3172q2 = this.f11429e;
        if (c3172q2 != null) {
            c3172q2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f11429e == null) {
            this.f11429e = new C3172q(getContext());
        }
        C3172q c3172q = this.f11429e;
        if (c3172q != null) {
            c3172q.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        C3170o c3170o = this.f11428d;
        if (c3170o != null) {
            c3170o.setContentDescription(charSequence);
            f0.a(this.f11428d, charSequence);
        }
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(p175l.a.a(getContext(), i10));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!n(this.f11428d)) {
                b(this.f11428d, true);
            }
        } else {
            C3170o c3170o = this.f11428d;
            if (c3170o != null && n(c3170o)) {
                removeView(this.f11428d);
                this.f11409E.remove(this.f11428d);
            }
        }
        C3170o c3170o2 = this.f11428d;
        if (c3170o2 != null) {
            c3170o2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.f11428d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.f11413I = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        d();
        this.f11425a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f11435k != i10) {
            this.f11435k = i10;
            if (i10 == 0) {
                this.f11434j = getContext();
            } else {
                this.f11434j = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            D d10 = this.f11427c;
            if (d10 != null && n(d10)) {
                removeView(this.f11427c);
                this.f11409E.remove(this.f11427c);
            }
        } else {
            if (this.f11427c == null) {
                Context context = getContext();
                D d11 = new D(context);
                this.f11427c = d11;
                d11.setSingleLine();
                this.f11427c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f11437m;
                if (i10 != 0) {
                    this.f11427c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f11405A;
                if (colorStateList != null) {
                    this.f11427c.setTextColor(colorStateList);
                }
            }
            if (!n(this.f11427c)) {
                b(this.f11427c, true);
            }
        }
        D d12 = this.f11427c;
        if (d12 != null) {
            d12.setText(charSequence);
        }
        this.f11449y = charSequence;
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f11405A = colorStateList;
        D d10 = this.f11427c;
        if (d10 != null) {
            d10.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            D d10 = this.f11426b;
            if (d10 != null && n(d10)) {
                removeView(this.f11426b);
                this.f11409E.remove(this.f11426b);
            }
        } else {
            if (this.f11426b == null) {
                Context context = getContext();
                D d11 = new D(context);
                this.f11426b = d11;
                d11.setSingleLine();
                this.f11426b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f11436l;
                if (i10 != 0) {
                    this.f11426b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f11450z;
                if (colorStateList != null) {
                    this.f11426b.setTextColor(colorStateList);
                }
            }
            if (!n(this.f11426b)) {
                b(this.f11426b, true);
            }
        }
        D d12 = this.f11426b;
        if (d12 != null) {
            d12.setText(charSequence);
        }
        this.f11448x = charSequence;
    }

    public void setTitleMarginBottom(int i10) {
        this.f11443s = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f11441q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f11440p = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f11442r = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f11450z = colorStateList;
        D d10 = this.f11426b;
        if (d10 != null) {
            d10.setTextColor(colorStateList);
        }
    }

    public final boolean t() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f11425a;
        return (actionMenuView == null || (aVar = actionMenuView.f11265t) == null || !aVar.o()) ? false : true;
    }

    public final void u() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            f fVar = this.f11417M;
            boolean z10 = (fVar == null || fVar.f11456b == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.f11423S) ? false : true;
            if (z10 && this.f11422R == null) {
                if (this.f11421Q == null) {
                    this.f11421Q = e.b(new p163k4.b(this, 10));
                }
                e.c(onBackInvokedDispatcherA, this.f11421Q);
                this.f11422R = onBackInvokedDispatcherA;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f11422R) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f11421Q);
            this.f11422R = null;
        }
    }
}
