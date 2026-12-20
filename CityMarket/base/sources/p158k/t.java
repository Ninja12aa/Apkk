package p158k;

import E0.L;
import E0.T;
import E0.V;
import E0.X;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p221o.g;
import p221o.h;
import p253q.I;

/* JADX INFO: compiled from: WindowDecorActionBar.java */
/* JADX INFO: loaded from: classes.dex */
public class t extends p158k.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final AccelerateInterpolator f30966y = new AccelerateInterpolator();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final DecelerateInterpolator f30967z = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f30968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f30969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f30970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f30971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I f30972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f30973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f30974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f30976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f30977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o.b.a f30978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f30979l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<k.a.b> f30980m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f30981n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f30982o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f30983p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f30984q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f30985r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f30986s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f30987t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f30988u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f30989v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b f30990w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f30991x;

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class a extends X {
        public a() {
        }

        @Override // E0.X, E0.W
        public final void b() {
            View view;
            t tVar = t.this;
            if (tVar.f30982o && (view = tVar.f30974g) != null) {
                view.setTranslationY(0.0f);
                tVar.f30971d.setTranslationY(0.0f);
            }
            tVar.f30971d.setVisibility(8);
            tVar.f30971d.setTransitioning(false);
            tVar.f30986s = null;
            o.b.a aVar = tVar.f30978k;
            if (aVar != null) {
                aVar.d(tVar.f30977j);
                tVar.f30977j = null;
                tVar.f30978k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = tVar.f30970c;
            if (actionBarOverlayLayout != null) {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                L.c.c(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class b extends X {
        public b() {
        }

        @Override // E0.X, E0.W
        public final void b() {
            t tVar = t.this;
            tVar.f30986s = null;
            tVar.f30971d.requestLayout();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class c {
        public c() {
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class d extends p221o.b implements f.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f30995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f f30996d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o.b.a f30997e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public WeakReference<View> f30998f;

        public d(Context context, o.b.a aVar) {
            this.f30995c = context;
            this.f30997e = aVar;
            f fVar = new f(context);
            fVar.f11120l = 1;
            this.f30996d = fVar;
            fVar.f11113e = this;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            o.b.a aVar = this.f30997e;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(@NonNull f fVar) {
            if (this.f30997e == null) {
                return;
            }
            i();
            androidx.appcompat.widget.a aVar = t.this.f30973f.f34733d;
            if (aVar != null) {
                aVar.o();
            }
        }

        @Override // p221o.b
        public final void c() {
            t tVar = t.this;
            if (tVar.f30976i != this) {
                return;
            }
            if (tVar.f30983p) {
                tVar.f30977j = this;
                tVar.f30978k = this.f30997e;
            } else {
                this.f30997e.d(this);
            }
            this.f30997e = null;
            tVar.u(false);
            ActionBarContextView actionBarContextView = tVar.f30973f;
            if (actionBarContextView.f11215k == null) {
                actionBarContextView.h();
            }
            tVar.f30970c.setHideOnContentScrollEnabled(tVar.f30988u);
            tVar.f30976i = null;
        }

        @Override // p221o.b
        public final View d() {
            WeakReference<View> weakReference = this.f30998f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p221o.b
        public final f e() {
            return this.f30996d;
        }

        @Override // p221o.b
        public final MenuInflater f() {
            return new g(this.f30995c);
        }

        @Override // p221o.b
        public final CharSequence g() {
            return t.this.f30973f.getSubtitle();
        }

        @Override // p221o.b
        public final CharSequence h() {
            return t.this.f30973f.getTitle();
        }

        @Override // p221o.b
        public final void i() {
            if (t.this.f30976i != this) {
                return;
            }
            f fVar = this.f30996d;
            fVar.w();
            try {
                this.f30997e.b(this, fVar);
            } finally {
                fVar.v();
            }
        }

        @Override // p221o.b
        public final boolean j() {
            return t.this.f30973f.f11223s;
        }

        @Override // p221o.b
        public final void k(View view) {
            t.this.f30973f.setCustomView(view);
            this.f30998f = new WeakReference<>(view);
        }

        @Override // p221o.b
        public final void l(int i10) {
            m(t.this.f30968a.getResources().getString(i10));
        }

        @Override // p221o.b
        public final void m(CharSequence charSequence) {
            t.this.f30973f.setSubtitle(charSequence);
        }

        @Override // p221o.b
        public final void n(int i10) {
            o(t.this.f30968a.getResources().getString(i10));
        }

        @Override // p221o.b
        public final void o(CharSequence charSequence) {
            t.this.f30973f.setTitle(charSequence);
        }

        @Override // p221o.b
        public final void p(boolean z10) {
            this.f33760b = z10;
            t.this.f30973f.setTitleOptional(z10);
        }
    }

    public t(Activity activity, boolean z10) {
        new ArrayList();
        this.f30980m = new ArrayList<>();
        this.f30981n = 0;
        this.f30982o = true;
        this.f30985r = true;
        this.f30989v = new a();
        this.f30990w = new b();
        this.f30991x = new c();
        View decorView = activity.getWindow().getDecorView();
        v(decorView);
        if (z10) {
            return;
        }
        this.f30974g = decorView.findViewById(R.id.content);
    }

    public t(Dialog dialog) {
        new ArrayList();
        this.f30980m = new ArrayList<>();
        this.f30981n = 0;
        this.f30982o = true;
        this.f30985r = true;
        this.f30989v = new a();
        this.f30990w = new b();
        this.f30991x = new c();
        v(dialog.getWindow().getDecorView());
    }

    public t(View view) {
        new ArrayList();
        this.f30980m = new ArrayList<>();
        this.f30981n = 0;
        this.f30982o = true;
        this.f30985r = true;
        this.f30989v = new a();
        this.f30990w = new b();
        this.f30991x = new c();
        v(view);
    }

    @Override // p158k.a
    public final boolean b() {
        I i10 = this.f30972e;
        if (i10 == null || !i10.i()) {
            return false;
        }
        this.f30972e.collapseActionView();
        return true;
    }

    @Override // p158k.a
    public final void c(boolean z10) {
        if (z10 == this.f30979l) {
            return;
        }
        this.f30979l = z10;
        ArrayList<k.a.b> arrayList = this.f30980m;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
    }

    @Override // p158k.a
    public final int d() {
        return this.f30972e.o();
    }

    @Override // p158k.a
    public final Context e() {
        if (this.f30969b == null) {
            TypedValue typedValue = new TypedValue();
            this.f30968a.getTheme().resolveAttribute(com.citymarket.nuevaapp.R.attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f30969b = new ContextThemeWrapper(this.f30968a, i10);
            } else {
                this.f30969b = this.f30968a;
            }
        }
        return this.f30969b;
    }

    @Override // p158k.a
    public final void g() {
        w(p221o.a.a(this.f30968a).f33758a.getResources().getBoolean(com.citymarket.nuevaapp.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // p158k.a
    public final boolean i(int i10, KeyEvent keyEvent) {
        f fVar;
        d dVar = this.f30976i;
        if (dVar == null || (fVar = dVar.f30996d) == null) {
            return false;
        }
        fVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return fVar.performShortcut(i10, keyEvent, 0);
    }

    @Override // p158k.a
    public final void l(ColorDrawable colorDrawable) {
        this.f30971d.setPrimaryBackground(colorDrawable);
    }

    @Override // p158k.a
    public final void m(boolean z10) {
        if (this.f30975h) {
            return;
        }
        n(z10);
    }

    @Override // p158k.a
    public final void n(boolean z10) {
        int i10 = z10 ? 4 : 0;
        int iO = this.f30972e.o();
        this.f30975h = true;
        this.f30972e.j((i10 & 4) | (iO & (-5)));
    }

    @Override // p158k.a
    public final void o() {
        this.f30972e.j(this.f30972e.o() & (-9));
    }

    @Override // p158k.a
    public final void p(String str) {
        this.f30972e.q(str);
    }

    @Override // p158k.a
    public final void q(boolean z10) {
        h hVar;
        this.f30987t = z10;
        if (z10 || (hVar = this.f30986s) == null) {
            return;
        }
        hVar.a();
    }

    @Override // p158k.a
    public final void r() {
        this.f30972e.setTitle(this.f30968a.getString(com.citymarket.nuevaapp.R.string.app_name));
    }

    @Override // p158k.a
    public final void s(CharSequence charSequence) {
        this.f30972e.setWindowTitle(charSequence);
    }

    @Override // p158k.a
    public final p221o.b t(g.d dVar) {
        d dVar2 = this.f30976i;
        if (dVar2 != null) {
            dVar2.c();
        }
        this.f30970c.setHideOnContentScrollEnabled(false);
        this.f30973f.h();
        d dVar3 = new d(this.f30973f.getContext(), dVar);
        f fVar = dVar3.f30996d;
        fVar.w();
        try {
            boolean zC = dVar3.f30997e.c(dVar3, fVar);
            fVar.v();
            if (!zC) {
                return null;
            }
            this.f30976i = dVar3;
            dVar3.i();
            this.f30973f.f(dVar3);
            u(true);
            return dVar3;
        } catch (Throwable th) {
            fVar.v();
            throw th;
        }
    }

    public final void u(boolean z10) {
        V vM;
        V vE;
        if (z10) {
            if (!this.f30984q) {
                this.f30984q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f30970c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                x(false);
            }
        } else if (this.f30984q) {
            this.f30984q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f30970c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            x(false);
        }
        if (!this.f30971d.isLaidOut()) {
            if (z10) {
                this.f30972e.n(4);
                this.f30973f.setVisibility(0);
                return;
            } else {
                this.f30972e.n(0);
                this.f30973f.setVisibility(8);
                return;
            }
        }
        if (z10) {
            vE = this.f30972e.m(4, 100L);
            vM = this.f30973f.e(0, 200L);
        } else {
            vM = this.f30972e.m(0, 200L);
            vE = this.f30973f.e(8, 100L);
        }
        h hVar = new h();
        ArrayList<V> arrayList = hVar.f33819a;
        arrayList.add(vE);
        View view = vE.f1492a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = vM.f1492a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(vM);
        hVar.b();
    }

    public final void v(View view) {
        I wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.citymarket.nuevaapp.R.id.decor_content_parent);
        this.f30970c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.citymarket.nuevaapp.R.id.action_bar);
        if (callbackFindViewById instanceof I) {
            wrapper = (I) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f30972e = wrapper;
        this.f30973f = (ActionBarContextView) view.findViewById(com.citymarket.nuevaapp.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.citymarket.nuevaapp.R.id.action_bar_container);
        this.f30971d = actionBarContainer;
        I i10 = this.f30972e;
        if (i10 == null || this.f30973f == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.f30968a = i10.getContext();
        if ((this.f30972e.o() & 4) != 0) {
            this.f30975h = true;
        }
        p221o.a aVarA = p221o.a.a(this.f30968a);
        int i11 = aVarA.f33758a.getApplicationInfo().targetSdkVersion;
        this.f30972e.getClass();
        w(aVarA.f33758a.getResources().getBoolean(com.citymarket.nuevaapp.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f30968a.obtainStyledAttributes(null, p142j.a.f30487a, com.citymarket.nuevaapp.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f30970c;
            if (!actionBarOverlayLayout2.f11237g) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f30988u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f30971d;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            L.d.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void w(boolean z10) {
        if (z10) {
            this.f30971d.setTabContainer(null);
            this.f30972e.k();
        } else {
            this.f30972e.k();
            this.f30971d.setTabContainer(null);
        }
        this.f30972e.getClass();
        this.f30972e.s(false);
        this.f30970c.setHasNonEmbeddedTabs(false);
    }

    public final void x(boolean z10) {
        boolean z11 = this.f30984q || !this.f30983p;
        c cVar = this.f30991x;
        View view = this.f30974g;
        if (!z11) {
            if (this.f30985r) {
                this.f30985r = false;
                h hVar = this.f30986s;
                if (hVar != null) {
                    hVar.a();
                }
                int i10 = this.f30981n;
                a aVar = this.f30989v;
                if (i10 != 0 || (!this.f30987t && !z10)) {
                    aVar.b();
                    return;
                }
                this.f30971d.setAlpha(1.0f);
                this.f30971d.setTransitioning(true);
                h hVar2 = new h();
                float f10 = -this.f30971d.getHeight();
                if (z10) {
                    int[] iArr = {0, 0};
                    this.f30971d.getLocationInWindow(iArr);
                    f10 -= iArr[1];
                }
                V vA = L.a(this.f30971d);
                vA.e(f10);
                View view2 = vA.f1492a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(cVar != null ? new T(cVar, view2) : null);
                }
                boolean z12 = hVar2.f33823e;
                ArrayList<V> arrayList = hVar2.f33819a;
                if (!z12) {
                    arrayList.add(vA);
                }
                if (this.f30982o && view != null) {
                    V vA2 = L.a(view);
                    vA2.e(f10);
                    if (!hVar2.f33823e) {
                        arrayList.add(vA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f30966y;
                boolean z13 = hVar2.f33823e;
                if (!z13) {
                    hVar2.f33821c = accelerateInterpolator;
                }
                if (!z13) {
                    hVar2.f33820b = 250L;
                }
                if (!z13) {
                    hVar2.f33822d = aVar;
                }
                this.f30986s = hVar2;
                hVar2.b();
                return;
            }
            return;
        }
        if (this.f30985r) {
            return;
        }
        this.f30985r = true;
        h hVar3 = this.f30986s;
        if (hVar3 != null) {
            hVar3.a();
        }
        this.f30971d.setVisibility(0);
        int i11 = this.f30981n;
        b bVar = this.f30990w;
        if (i11 == 0 && (this.f30987t || z10)) {
            this.f30971d.setTranslationY(0.0f);
            float f11 = -this.f30971d.getHeight();
            if (z10) {
                int[] iArr2 = {0, 0};
                this.f30971d.getLocationInWindow(iArr2);
                f11 -= iArr2[1];
            }
            this.f30971d.setTranslationY(f11);
            h hVar4 = new h();
            V vA3 = L.a(this.f30971d);
            vA3.e(0.0f);
            View view3 = vA3.f1492a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(cVar != null ? new T(cVar, view3) : null);
            }
            boolean z14 = hVar4.f33823e;
            ArrayList<V> arrayList2 = hVar4.f33819a;
            if (!z14) {
                arrayList2.add(vA3);
            }
            if (this.f30982o && view != null) {
                view.setTranslationY(f11);
                V vA4 = L.a(view);
                vA4.e(0.0f);
                if (!hVar4.f33823e) {
                    arrayList2.add(vA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = f30967z;
            boolean z15 = hVar4.f33823e;
            if (!z15) {
                hVar4.f33821c = decelerateInterpolator;
            }
            if (!z15) {
                hVar4.f33820b = 250L;
            }
            if (!z15) {
                hVar4.f33822d = bVar;
            }
            this.f30986s = hVar4;
            hVar4.b();
        } else {
            this.f30971d.setAlpha(1.0f);
            this.f30971d.setTranslationY(0.0f);
            if (this.f30982o && view != null) {
                view.setTranslationY(0.0f);
            }
            bVar.b();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f30970c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            L.c.c(actionBarOverlayLayout);
        }
    }
}
