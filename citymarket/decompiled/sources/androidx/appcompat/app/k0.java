package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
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
import androidx.appcompat.app.a;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m0;
import androidx.core.view.q0;
import androidx.core.view.r0;
import androidx.core.view.s0;
import androidx.core.view.t0;
import com.google.maps.android.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class k0 extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator D = new AccelerateInterpolator();
    private static final Interpolator E = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    Context f1179a;

    /* renamed from: b, reason: collision with root package name */
    private Context f1180b;

    /* renamed from: c, reason: collision with root package name */
    private Activity f1181c;

    /* renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f1182d;

    /* renamed from: e, reason: collision with root package name */
    ActionBarContainer f1183e;

    /* renamed from: f, reason: collision with root package name */
    m0 f1184f;

    /* renamed from: g, reason: collision with root package name */
    ActionBarContextView f1185g;

    /* renamed from: h, reason: collision with root package name */
    View f1186h;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1189k;

    /* renamed from: l, reason: collision with root package name */
    d f1190l;

    /* renamed from: m, reason: collision with root package name */
    androidx.appcompat.view.b f1191m;

    /* renamed from: n, reason: collision with root package name */
    b.a f1192n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1193o;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1195q;

    /* renamed from: t, reason: collision with root package name */
    boolean f1198t;

    /* renamed from: u, reason: collision with root package name */
    boolean f1199u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1200v;

    /* renamed from: x, reason: collision with root package name */
    androidx.appcompat.view.h f1202x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f1203y;

    /* renamed from: z, reason: collision with root package name */
    boolean f1204z;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f1187i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private int f1188j = -1;

    /* renamed from: p, reason: collision with root package name */
    private ArrayList f1194p = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    private int f1196r = 0;

    /* renamed from: s, reason: collision with root package name */
    boolean f1197s = true;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1201w = true;
    final r0 A = new a();
    final r0 B = new b();
    final t0 C = new c();

    class a extends s0 {
        a() {
        }

        @Override // androidx.core.view.r0
        public void b(View view) {
            View view2;
            k0 k0Var = k0.this;
            if (k0Var.f1197s && (view2 = k0Var.f1186h) != null) {
                view2.setTranslationY(0.0f);
                k0.this.f1183e.setTranslationY(0.0f);
            }
            k0.this.f1183e.setVisibility(8);
            k0.this.f1183e.setTransitioning(false);
            k0 k0Var2 = k0.this;
            k0Var2.f1202x = null;
            k0Var2.N();
            ActionBarOverlayLayout actionBarOverlayLayout = k0.this.f1182d;
            if (actionBarOverlayLayout != null) {
                androidx.core.view.k0.p0(actionBarOverlayLayout);
            }
        }
    }

    class b extends s0 {
        b() {
        }

        @Override // androidx.core.view.r0
        public void b(View view) {
            k0 k0Var = k0.this;
            k0Var.f1202x = null;
            k0Var.f1183e.requestLayout();
        }
    }

    class c implements t0 {
        c() {
        }

        @Override // androidx.core.view.t0
        public void a(View view) {
            ((View) k0.this.f1183e.getParent()).invalidate();
        }
    }

    public class d extends androidx.appcompat.view.b implements g.a {

        /* renamed from: c, reason: collision with root package name */
        private final Context f1208c;

        /* renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f1209d;

        /* renamed from: e, reason: collision with root package name */
        private b.a f1210e;

        /* renamed from: f, reason: collision with root package name */
        private WeakReference f1211f;

        public d(Context context, b.a aVar) {
            this.f1208c = context;
            this.f1210e = aVar;
            androidx.appcompat.view.menu.g defaultShowAsAction = new androidx.appcompat.view.menu.g(context).setDefaultShowAsAction(1);
            this.f1209d = defaultShowAsAction;
            defaultShowAsAction.setCallback(this);
        }

        @Override // androidx.appcompat.view.b
        public void a() {
            k0 k0Var = k0.this;
            if (k0Var.f1190l != this) {
                return;
            }
            if (k0.M(k0Var.f1198t, k0Var.f1199u, false)) {
                this.f1210e.a(this);
            } else {
                k0 k0Var2 = k0.this;
                k0Var2.f1191m = this;
                k0Var2.f1192n = this.f1210e;
            }
            this.f1210e = null;
            k0.this.L(false);
            k0.this.f1185g.g();
            k0 k0Var3 = k0.this;
            k0Var3.f1182d.setHideOnContentScrollEnabled(k0Var3.f1204z);
            k0.this.f1190l = null;
        }

        @Override // androidx.appcompat.view.b
        public View b() {
            WeakReference weakReference = this.f1211f;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu c() {
            return this.f1209d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater d() {
            return new androidx.appcompat.view.g(this.f1208c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence e() {
            return k0.this.f1185g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return k0.this.f1185g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void i() {
            if (k0.this.f1190l != this) {
                return;
            }
            this.f1209d.stopDispatchingItemsChanged();
            try {
                this.f1210e.c(this, this.f1209d);
            } finally {
                this.f1209d.startDispatchingItemsChanged();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean j() {
            return k0.this.f1185g.j();
        }

        @Override // androidx.appcompat.view.b
        public void k(View view) {
            k0.this.f1185g.setCustomView(view);
            this.f1211f = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void l(int i10) {
            m(k0.this.f1179a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void m(CharSequence charSequence) {
            k0.this.f1185g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void o(int i10) {
            p(k0.this.f1179a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean onMenuItemSelected(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            b.a aVar = this.f1210e;
            if (aVar != null) {
                return aVar.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void onMenuModeChange(androidx.appcompat.view.menu.g gVar) {
            if (this.f1210e == null) {
                return;
            }
            i();
            k0.this.f1185g.l();
        }

        @Override // androidx.appcompat.view.b
        public void p(CharSequence charSequence) {
            k0.this.f1185g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(boolean z10) {
            super.q(z10);
            k0.this.f1185g.setTitleOptional(z10);
        }

        public boolean r() {
            this.f1209d.stopDispatchingItemsChanged();
            try {
                return this.f1210e.b(this, this.f1209d);
            } finally {
                this.f1209d.startDispatchingItemsChanged();
            }
        }
    }

    public k0(Activity activity, boolean z10) {
        this.f1181c = activity;
        View decorView = activity.getWindow().getDecorView();
        V(decorView);
        if (z10) {
            return;
        }
        this.f1186h = decorView.findViewById(R.id.content);
    }

    static boolean M(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private m0 Q(View view) {
        if (view instanceof m0) {
            return (m0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : BuildConfig.TRAVIS);
        throw new IllegalStateException(sb2.toString());
    }

    private void U() {
        if (this.f1200v) {
            this.f1200v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f1182d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            a0(false);
        }
    }

    private void V(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(f.f.f27542q);
        this.f1182d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f1184f = Q(view.findViewById(f.f.f27526a));
        this.f1185g = (ActionBarContextView) view.findViewById(f.f.f27531f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(f.f.f27528c);
        this.f1183e = actionBarContainer;
        m0 m0Var = this.f1184f;
        if (m0Var == null || this.f1185g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f1179a = m0Var.getContext();
        boolean z10 = (this.f1184f.v() & 4) != 0;
        if (z10) {
            this.f1189k = true;
        }
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(this.f1179a);
        F(b10.a() || z10);
        W(b10.e());
        TypedArray obtainStyledAttributes = this.f1179a.obtainStyledAttributes(null, f.j.f27598a, f.a.f27454c, 0);
        if (obtainStyledAttributes.getBoolean(f.j.f27652k, false)) {
            X(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(f.j.f27642i, 0);
        if (dimensionPixelSize != 0) {
            B(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void W(boolean z10) {
        this.f1195q = z10;
        if (z10) {
            this.f1183e.setTabContainer(null);
            this.f1184f.i(null);
        } else {
            this.f1184f.i(null);
            this.f1183e.setTabContainer(null);
        }
        boolean z11 = false;
        boolean z12 = T() == 2;
        this.f1184f.B(!this.f1195q && z12);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1182d;
        if (!this.f1195q && z12) {
            z11 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z11);
    }

    private boolean Y() {
        return androidx.core.view.k0.W(this.f1183e);
    }

    private void Z() {
        if (this.f1200v) {
            return;
        }
        this.f1200v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1182d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        a0(false);
    }

    private void a0(boolean z10) {
        if (M(this.f1198t, this.f1199u, this.f1200v)) {
            if (this.f1201w) {
                return;
            }
            this.f1201w = true;
            P(z10);
            return;
        }
        if (this.f1201w) {
            this.f1201w = false;
            O(z10);
        }
    }

    @Override // androidx.appcompat.app.a
    public void A(boolean z10) {
        y(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void B(float f10) {
        androidx.core.view.k0.A0(this.f1183e, f10);
    }

    @Override // androidx.appcompat.app.a
    public void C(int i10) {
        this.f1184f.w(i10);
    }

    @Override // androidx.appcompat.app.a
    public void D(CharSequence charSequence) {
        this.f1184f.m(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void E(Drawable drawable) {
        this.f1184f.A(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void F(boolean z10) {
        this.f1184f.u(z10);
    }

    @Override // androidx.appcompat.app.a
    public void G(Drawable drawable) {
        this.f1184f.setIcon(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void H(boolean z10) {
        androidx.appcompat.view.h hVar;
        this.f1203y = z10;
        if (z10 || (hVar = this.f1202x) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void I(CharSequence charSequence) {
        this.f1184f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void J() {
        if (this.f1198t) {
            this.f1198t = false;
            a0(false);
        }
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b K(b.a aVar) {
        d dVar = this.f1190l;
        if (dVar != null) {
            dVar.a();
        }
        this.f1182d.setHideOnContentScrollEnabled(false);
        this.f1185g.k();
        d dVar2 = new d(this.f1185g.getContext(), aVar);
        if (!dVar2.r()) {
            return null;
        }
        this.f1190l = dVar2;
        dVar2.i();
        this.f1185g.h(dVar2);
        L(true);
        return dVar2;
    }

    public void L(boolean z10) {
        q0 q10;
        q0 f10;
        if (z10) {
            Z();
        } else {
            U();
        }
        if (!Y()) {
            if (z10) {
                this.f1184f.s(4);
                this.f1185g.setVisibility(0);
                return;
            } else {
                this.f1184f.s(0);
                this.f1185g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            f10 = this.f1184f.q(4, 100L);
            q10 = this.f1185g.f(0, 200L);
        } else {
            q10 = this.f1184f.q(0, 200L);
            f10 = this.f1185g.f(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(f10, q10);
        hVar.h();
    }

    void N() {
        b.a aVar = this.f1192n;
        if (aVar != null) {
            aVar.a(this.f1191m);
            this.f1191m = null;
            this.f1192n = null;
        }
    }

    public void O(boolean z10) {
        View view;
        androidx.appcompat.view.h hVar = this.f1202x;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f1196r != 0 || (!this.f1203y && !z10)) {
            this.A.b(null);
            return;
        }
        this.f1183e.setAlpha(1.0f);
        this.f1183e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f10 = -this.f1183e.getHeight();
        if (z10) {
            this.f1183e.getLocationInWindow(new int[]{0, 0});
            f10 -= r5[1];
        }
        q0 m10 = androidx.core.view.k0.e(this.f1183e).m(f10);
        m10.k(this.C);
        hVar2.c(m10);
        if (this.f1197s && (view = this.f1186h) != null) {
            hVar2.c(androidx.core.view.k0.e(view).m(f10));
        }
        hVar2.f(D);
        hVar2.e(250L);
        hVar2.g(this.A);
        this.f1202x = hVar2;
        hVar2.h();
    }

    public void P(boolean z10) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f1202x;
        if (hVar != null) {
            hVar.a();
        }
        this.f1183e.setVisibility(0);
        if (this.f1196r == 0 && (this.f1203y || z10)) {
            this.f1183e.setTranslationY(0.0f);
            float f10 = -this.f1183e.getHeight();
            if (z10) {
                this.f1183e.getLocationInWindow(new int[]{0, 0});
                f10 -= r5[1];
            }
            this.f1183e.setTranslationY(f10);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            q0 m10 = androidx.core.view.k0.e(this.f1183e).m(0.0f);
            m10.k(this.C);
            hVar2.c(m10);
            if (this.f1197s && (view2 = this.f1186h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(androidx.core.view.k0.e(this.f1186h).m(0.0f));
            }
            hVar2.f(E);
            hVar2.e(250L);
            hVar2.g(this.B);
            this.f1202x = hVar2;
            hVar2.h();
        } else {
            this.f1183e.setAlpha(1.0f);
            this.f1183e.setTranslationY(0.0f);
            if (this.f1197s && (view = this.f1186h) != null) {
                view.setTranslationY(0.0f);
            }
            this.B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1182d;
        if (actionBarOverlayLayout != null) {
            androidx.core.view.k0.p0(actionBarOverlayLayout);
        }
    }

    public int R() {
        return this.f1183e.getHeight();
    }

    public int S() {
        return this.f1182d.getActionBarHideOffset();
    }

    public int T() {
        return this.f1184f.p();
    }

    public void X(boolean z10) {
        if (z10 && !this.f1182d.q()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f1204z = z10;
        this.f1182d.setHideOnContentScrollEnabled(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f1199u) {
            this.f1199u = false;
            a0(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z10) {
        this.f1197s = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f1199u) {
            return;
        }
        this.f1199u = true;
        a0(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f1202x;
        if (hVar != null) {
            hVar.a();
            this.f1202x = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f(int i10) {
        this.f1196r = i10;
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        m0 m0Var = this.f1184f;
        if (m0Var == null || !m0Var.k()) {
            return false;
        }
        this.f1184f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z10) {
        if (z10 == this.f1193o) {
            return;
        }
        this.f1193o = z10;
        if (this.f1194p.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f1194p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f1184f.v();
    }

    @Override // androidx.appcompat.app.a
    public float k() {
        return androidx.core.view.k0.y(this.f1183e);
    }

    @Override // androidx.appcompat.app.a
    public Context l() {
        if (this.f1180b == null) {
            TypedValue typedValue = new TypedValue();
            this.f1179a.getTheme().resolveAttribute(f.a.f27456e, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f1180b = new ContextThemeWrapper(this.f1179a, i10);
            } else {
                this.f1180b = this.f1179a;
            }
        }
        return this.f1180b;
    }

    @Override // androidx.appcompat.app.a
    public void m() {
        if (this.f1198t) {
            return;
        }
        this.f1198t = true;
        a0(false);
    }

    @Override // androidx.appcompat.app.a
    public boolean o() {
        int R = R();
        return this.f1201w && (R == 0 || S() < R);
    }

    @Override // androidx.appcompat.app.a
    public void p(Configuration configuration) {
        W(androidx.appcompat.view.a.b(this.f1179a).e());
    }

    @Override // androidx.appcompat.app.a
    public boolean r(int i10, KeyEvent keyEvent) {
        Menu c10;
        d dVar = this.f1190l;
        if (dVar == null || (c10 = dVar.c()) == null) {
            return false;
        }
        c10.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return c10.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void u(Drawable drawable) {
        this.f1183e.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void v(View view, a.C0010a c0010a) {
        view.setLayoutParams(c0010a);
        this.f1184f.x(view);
    }

    @Override // androidx.appcompat.app.a
    public void w(boolean z10) {
        if (this.f1189k) {
            return;
        }
        x(z10);
    }

    @Override // androidx.appcompat.app.a
    public void x(boolean z10) {
        y(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void y(int i10, int i11) {
        int v10 = this.f1184f.v();
        if ((i11 & 4) != 0) {
            this.f1189k = true;
        }
        this.f1184f.l((i10 & i11) | ((~i11) & v10));
    }

    @Override // androidx.appcompat.app.a
    public void z(boolean z10) {
        y(z10 ? 2 : 0, 2);
    }

    public k0(Dialog dialog) {
        V(dialog.getWindow().getDecorView());
    }
}
