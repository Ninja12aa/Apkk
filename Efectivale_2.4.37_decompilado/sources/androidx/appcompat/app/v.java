package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorUpdateListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class v extends ActionBar implements ActionBarOverlayLayout.ActionBarVisibilityCallback {
    private static final Interpolator D = new AccelerateInterpolator();
    private static final Interpolator E = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    Context f811a;

    /* renamed from: b, reason: collision with root package name */
    private Context f812b;

    /* renamed from: c, reason: collision with root package name */
    private Activity f813c;

    /* renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f814d;

    /* renamed from: e, reason: collision with root package name */
    ActionBarContainer f815e;

    /* renamed from: f, reason: collision with root package name */
    DecorToolbar f816f;

    /* renamed from: g, reason: collision with root package name */
    ActionBarContextView f817g;

    /* renamed from: h, reason: collision with root package name */
    View f818h;

    /* renamed from: k, reason: collision with root package name */
    private boolean f821k;

    /* renamed from: l, reason: collision with root package name */
    d f822l;

    /* renamed from: m, reason: collision with root package name */
    ActionMode f823m;

    /* renamed from: n, reason: collision with root package name */
    ActionMode.Callback f824n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f825o;

    /* renamed from: q, reason: collision with root package name */
    private boolean f827q;

    /* renamed from: t, reason: collision with root package name */
    boolean f830t;

    /* renamed from: u, reason: collision with root package name */
    boolean f831u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f832v;

    /* renamed from: x, reason: collision with root package name */
    androidx.appcompat.view.f f834x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f835y;

    /* renamed from: z, reason: collision with root package name */
    boolean f836z;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f819i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private int f820j = -1;

    /* renamed from: p, reason: collision with root package name */
    private ArrayList f826p = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    private int f828r = 0;

    /* renamed from: s, reason: collision with root package name */
    boolean f829s = true;

    /* renamed from: w, reason: collision with root package name */
    private boolean f833w = true;
    final ViewPropertyAnimatorListener A = new a();
    final ViewPropertyAnimatorListener B = new b();
    final ViewPropertyAnimatorUpdateListener C = new c();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends androidx.core.view.v {
        a() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void b(View view) {
            View view2;
            v vVar = v.this;
            if (vVar.f829s && (view2 = vVar.f818h) != null) {
                view2.setTranslationY(0.0f);
                v.this.f815e.setTranslationY(0.0f);
            }
            v.this.f815e.setVisibility(8);
            v.this.f815e.setTransitioning(false);
            v vVar2 = v.this;
            vVar2.f834x = null;
            vVar2.A();
            ActionBarOverlayLayout actionBarOverlayLayout = v.this.f814d;
            if (actionBarOverlayLayout != null) {
                ViewCompat.m0(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends androidx.core.view.v {
        b() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void b(View view) {
            v vVar = v.this;
            vVar.f834x = null;
            vVar.f815e.requestLayout();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements ViewPropertyAnimatorUpdateListener {
        c() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorUpdateListener
        public void a(View view) {
            ((View) v.this.f815e.getParent()).invalidate();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d extends ActionMode implements MenuBuilder.Callback {

        /* renamed from: f, reason: collision with root package name */
        private final Context f840f;

        /* renamed from: g, reason: collision with root package name */
        private final MenuBuilder f841g;

        /* renamed from: h, reason: collision with root package name */
        private ActionMode.Callback f842h;

        /* renamed from: i, reason: collision with root package name */
        private WeakReference f843i;

        public d(Context context, ActionMode.Callback callback) {
            this.f840f = context;
            this.f842h = callback;
            MenuBuilder W = new MenuBuilder(context).W(1);
            this.f841g = W;
            W.V(this);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean a(MenuBuilder menuBuilder, MenuItem menuItem) {
            ActionMode.Callback callback = this.f842h;
            if (callback != null) {
                return callback.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void b(MenuBuilder menuBuilder) {
            if (this.f842h == null) {
                return;
            }
            k();
            v.this.f817g.l();
        }

        @Override // androidx.appcompat.view.ActionMode
        public void c() {
            v vVar = v.this;
            if (vVar.f822l != this) {
                return;
            }
            if (!v.z(vVar.f830t, vVar.f831u, false)) {
                v vVar2 = v.this;
                vVar2.f823m = this;
                vVar2.f824n = this.f842h;
            } else {
                this.f842h.a(this);
            }
            this.f842h = null;
            v.this.y(false);
            v.this.f817g.g();
            v vVar3 = v.this;
            vVar3.f814d.setHideOnContentScrollEnabled(vVar3.f836z);
            v.this.f822l = null;
        }

        @Override // androidx.appcompat.view.ActionMode
        public View d() {
            WeakReference weakReference = this.f843i;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.ActionMode
        public Menu e() {
            return this.f841g;
        }

        @Override // androidx.appcompat.view.ActionMode
        public MenuInflater f() {
            return new androidx.appcompat.view.e(this.f840f);
        }

        @Override // androidx.appcompat.view.ActionMode
        public CharSequence g() {
            return v.this.f817g.getSubtitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        public CharSequence i() {
            return v.this.f817g.getTitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        public void k() {
            if (v.this.f822l != this) {
                return;
            }
            this.f841g.h0();
            try {
                this.f842h.c(this, this.f841g);
            } finally {
                this.f841g.g0();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        public boolean l() {
            return v.this.f817g.j();
        }

        @Override // androidx.appcompat.view.ActionMode
        public void m(View view) {
            v.this.f817g.setCustomView(view);
            this.f843i = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.ActionMode
        public void n(int i6) {
            o(v.this.f811a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.ActionMode
        public void o(CharSequence charSequence) {
            v.this.f817g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        public void q(int i6) {
            r(v.this.f811a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.ActionMode
        public void r(CharSequence charSequence) {
            v.this.f817g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        public void s(boolean z6) {
            super.s(z6);
            v.this.f817g.setTitleOptional(z6);
        }

        public boolean t() {
            this.f841g.h0();
            try {
                return this.f842h.b(this, this.f841g);
            } finally {
                this.f841g.g0();
            }
        }
    }

    public v(Activity activity, boolean z6) {
        this.f813c = activity;
        View decorView = activity.getWindow().getDecorView();
        G(decorView);
        if (z6) {
            return;
        }
        this.f818h = decorView.findViewById(R.id.content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private DecorToolbar D(View view) {
        String str;
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        if (view != 0) {
            str = view.getClass().getSimpleName();
        } else {
            str = "null";
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    private void F() {
        if (this.f832v) {
            this.f832v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f814d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void G(View view) {
        boolean z6;
        boolean z7;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(c.f.f5513p);
        this.f814d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f816f = D(view.findViewById(c.f.f5498a));
        this.f817g = (ActionBarContextView) view.findViewById(c.f.f5503f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(c.f.f5500c);
        this.f815e = actionBarContainer;
        DecorToolbar decorToolbar = this.f816f;
        if (decorToolbar != null && this.f817g != null && actionBarContainer != null) {
            this.f811a = decorToolbar.getContext();
            if ((this.f816f.t() & 4) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                this.f821k = true;
            }
            androidx.appcompat.view.a b7 = androidx.appcompat.view.a.b(this.f811a);
            if (!b7.a() && !z6) {
                z7 = false;
            } else {
                z7 = true;
            }
            L(z7);
            J(b7.e());
            TypedArray obtainStyledAttributes = this.f811a.obtainStyledAttributes(null, c.j.f5560a, c.a.f5426c, 0);
            if (obtainStyledAttributes.getBoolean(c.j.f5610k, false)) {
                K(true);
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(c.j.f5600i, 0);
            if (dimensionPixelSize != 0) {
                I(dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
    }

    private void J(boolean z6) {
        boolean z7;
        boolean z8;
        this.f827q = z6;
        if (!z6) {
            this.f816f.i(null);
            this.f815e.setTabContainer(null);
        } else {
            this.f815e.setTabContainer(null);
            this.f816f.i(null);
        }
        boolean z9 = false;
        if (E() == 2) {
            z7 = true;
        } else {
            z7 = false;
        }
        DecorToolbar decorToolbar = this.f816f;
        if (!this.f827q && z7) {
            z8 = true;
        } else {
            z8 = false;
        }
        decorToolbar.w(z8);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f814d;
        if (!this.f827q && z7) {
            z9 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z9);
    }

    private boolean M() {
        return ViewCompat.U(this.f815e);
    }

    private void N() {
        if (!this.f832v) {
            this.f832v = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f814d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            O(false);
        }
    }

    private void O(boolean z6) {
        if (z(this.f830t, this.f831u, this.f832v)) {
            if (!this.f833w) {
                this.f833w = true;
                C(z6);
                return;
            }
            return;
        }
        if (this.f833w) {
            this.f833w = false;
            B(z6);
        }
    }

    static boolean z(boolean z6, boolean z7, boolean z8) {
        if (z8) {
            return true;
        }
        if (!z6 && !z7) {
            return true;
        }
        return false;
    }

    void A() {
        ActionMode.Callback callback = this.f824n;
        if (callback != null) {
            callback.a(this.f823m);
            this.f823m = null;
            this.f824n = null;
        }
    }

    public void B(boolean z6) {
        View view;
        androidx.appcompat.view.f fVar = this.f834x;
        if (fVar != null) {
            fVar.a();
        }
        if (this.f828r == 0 && (this.f835y || z6)) {
            this.f815e.setAlpha(1.0f);
            this.f815e.setTransitioning(true);
            androidx.appcompat.view.f fVar2 = new androidx.appcompat.view.f();
            float f6 = -this.f815e.getHeight();
            if (z6) {
                this.f815e.getLocationInWindow(new int[]{0, 0});
                f6 -= r5[1];
            }
            androidx.core.view.u l6 = ViewCompat.e(this.f815e).l(f6);
            l6.j(this.C);
            fVar2.c(l6);
            if (this.f829s && (view = this.f818h) != null) {
                fVar2.c(ViewCompat.e(view).l(f6));
            }
            fVar2.f(D);
            fVar2.e(250L);
            fVar2.g(this.A);
            this.f834x = fVar2;
            fVar2.h();
            return;
        }
        this.A.b(null);
    }

    public void C(boolean z6) {
        View view;
        View view2;
        androidx.appcompat.view.f fVar = this.f834x;
        if (fVar != null) {
            fVar.a();
        }
        this.f815e.setVisibility(0);
        if (this.f828r == 0 && (this.f835y || z6)) {
            this.f815e.setTranslationY(0.0f);
            float f6 = -this.f815e.getHeight();
            if (z6) {
                this.f815e.getLocationInWindow(new int[]{0, 0});
                f6 -= r5[1];
            }
            this.f815e.setTranslationY(f6);
            androidx.appcompat.view.f fVar2 = new androidx.appcompat.view.f();
            androidx.core.view.u l6 = ViewCompat.e(this.f815e).l(0.0f);
            l6.j(this.C);
            fVar2.c(l6);
            if (this.f829s && (view2 = this.f818h) != null) {
                view2.setTranslationY(f6);
                fVar2.c(ViewCompat.e(this.f818h).l(0.0f));
            }
            fVar2.f(E);
            fVar2.e(250L);
            fVar2.g(this.B);
            this.f834x = fVar2;
            fVar2.h();
        } else {
            this.f815e.setAlpha(1.0f);
            this.f815e.setTranslationY(0.0f);
            if (this.f829s && (view = this.f818h) != null) {
                view.setTranslationY(0.0f);
            }
            this.B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f814d;
        if (actionBarOverlayLayout != null) {
            ViewCompat.m0(actionBarOverlayLayout);
        }
    }

    public int E() {
        return this.f816f.n();
    }

    public void H(int i6, int i7) {
        int t6 = this.f816f.t();
        if ((i7 & 4) != 0) {
            this.f821k = true;
        }
        this.f816f.k((i6 & i7) | ((~i7) & t6));
    }

    public void I(float f6) {
        ViewCompat.x0(this.f815e, f6);
    }

    public void K(boolean z6) {
        if (z6 && !this.f814d.w()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f836z = z6;
        this.f814d.setHideOnContentScrollEnabled(z6);
    }

    public void L(boolean z6) {
        this.f816f.s(z6);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public void a() {
        if (this.f831u) {
            this.f831u = false;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public void c(boolean z6) {
        this.f829s = z6;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public void d() {
        if (!this.f831u) {
            this.f831u = true;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public void e() {
        androidx.appcompat.view.f fVar = this.f834x;
        if (fVar != null) {
            fVar.a();
            this.f834x = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        DecorToolbar decorToolbar = this.f816f;
        if (decorToolbar != null && decorToolbar.j()) {
            this.f816f.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean z6) {
        if (z6 != this.f825o) {
            this.f825o = z6;
            int size = this.f826p.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((ActionBar.OnMenuVisibilityListener) this.f826p.get(i6)).onMenuVisibilityChanged(z6);
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.f816f.t();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        if (this.f812b == null) {
            TypedValue typedValue = new TypedValue();
            this.f811a.getTheme().resolveAttribute(c.a.f5428e, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                this.f812b = new ContextThemeWrapper(this.f811a, i6);
            } else {
                this.f812b = this.f811a;
            }
        }
        return this.f812b;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void k() {
        if (!this.f830t) {
            this.f830t = true;
            O(false);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void m(Configuration configuration) {
        J(androidx.appcompat.view.a.b(this.f811a).e());
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean o(int i6, KeyEvent keyEvent) {
        Menu e6;
        int i7;
        d dVar = this.f822l;
        if (dVar == null || (e6 = dVar.e()) == null) {
            return false;
        }
        if (keyEvent != null) {
            i7 = keyEvent.getDeviceId();
        } else {
            i7 = -1;
        }
        boolean z6 = true;
        if (KeyCharacterMap.load(i7).getKeyboardType() == 1) {
            z6 = false;
        }
        e6.setQwertyMode(z6);
        return e6.performShortcut(i6, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public void onWindowVisibilityChanged(int i6) {
        this.f828r = i6;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void r(boolean z6) {
        if (!this.f821k) {
            s(z6);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(boolean z6) {
        int i6;
        if (z6) {
            i6 = 4;
        } else {
            i6 = 0;
        }
        H(i6, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void t(boolean z6) {
        androidx.appcompat.view.f fVar;
        this.f835y = z6;
        if (!z6 && (fVar = this.f834x) != null) {
            fVar.a();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void u(CharSequence charSequence) {
        this.f816f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void v(CharSequence charSequence) {
        this.f816f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void w() {
        if (this.f830t) {
            this.f830t = false;
            O(false);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public ActionMode x(ActionMode.Callback callback) {
        d dVar = this.f822l;
        if (dVar != null) {
            dVar.c();
        }
        this.f814d.setHideOnContentScrollEnabled(false);
        this.f817g.k();
        d dVar2 = new d(this.f817g.getContext(), callback);
        if (dVar2.t()) {
            this.f822l = dVar2;
            dVar2.k();
            this.f817g.h(dVar2);
            y(true);
            return dVar2;
        }
        return null;
    }

    public void y(boolean z6) {
        androidx.core.view.u o6;
        androidx.core.view.u f6;
        if (z6) {
            N();
        } else {
            F();
        }
        if (M()) {
            if (z6) {
                f6 = this.f816f.o(4, 100L);
                o6 = this.f817g.f(0, 200L);
            } else {
                o6 = this.f816f.o(0, 200L);
                f6 = this.f817g.f(8, 100L);
            }
            androidx.appcompat.view.f fVar = new androidx.appcompat.view.f();
            fVar.d(f6, o6);
            fVar.h();
            return;
        }
        if (z6) {
            this.f816f.q(4);
            this.f817g.setVisibility(0);
        } else {
            this.f816f.q(0);
            this.f817g.setVisibility(8);
        }
    }

    public v(Dialog dialog) {
        G(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public void b() {
    }
}
