package k;

import U.L;
import U.O;
import U.P;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import j.AbstractC0847a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import q.InterfaceC1106d;
import q.InterfaceC1117i0;
import q.b1;
import r2.AbstractC1198l;

/* renamed from: k.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0890J extends AbstractC1198l implements InterfaceC1106d {

    /* renamed from: b, reason: collision with root package name */
    public Context f13495b;

    /* renamed from: c, reason: collision with root package name */
    public Context f13496c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarOverlayLayout f13497d;

    /* renamed from: e, reason: collision with root package name */
    public ActionBarContainer f13498e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC1117i0 f13499f;

    /* renamed from: g, reason: collision with root package name */
    public ActionBarContextView f13500g;

    /* renamed from: h, reason: collision with root package name */
    public final View f13501h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13502i;

    /* renamed from: j, reason: collision with root package name */
    public C0889I f13503j;

    /* renamed from: k, reason: collision with root package name */
    public C0889I f13504k;
    public b5.m l;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f13505n;

    /* renamed from: o, reason: collision with root package name */
    public int f13506o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13507p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f13508q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13509r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f13510s;

    /* renamed from: t, reason: collision with root package name */
    public Q6.b f13511t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f13512u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f13513v;

    /* renamed from: w, reason: collision with root package name */
    public final C0888H f13514w;

    /* renamed from: x, reason: collision with root package name */
    public final C0888H f13515x;

    /* renamed from: y, reason: collision with root package name */
    public final androidx.lifecycle.G f13516y;

    /* renamed from: z, reason: collision with root package name */
    public static final AccelerateInterpolator f13494z = new AccelerateInterpolator();

    /* renamed from: A, reason: collision with root package name */
    public static final DecelerateInterpolator f13493A = new DecelerateInterpolator();

    public C0890J(Activity activity, boolean z8) {
        new ArrayList();
        this.f13505n = new ArrayList();
        this.f13506o = 0;
        this.f13507p = true;
        this.f13510s = true;
        this.f13514w = new C0888H(this, 0);
        this.f13515x = new C0888H(this, 1);
        this.f13516y = new androidx.lifecycle.G(this, 17);
        View decorView = activity.getWindow().getDecorView();
        J(decorView);
        if (z8) {
            return;
        }
        this.f13501h = decorView.findViewById(R.id.content);
    }

    public final void H(boolean z8) {
        P i9;
        P p9;
        if (z8) {
            if (!this.f13509r) {
                this.f13509r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f13497d;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                M(false);
            }
        } else if (this.f13509r) {
            this.f13509r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f13497d;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            M(false);
        }
        if (!this.f13498e.isLaidOut()) {
            if (z8) {
                ((b1) this.f13499f).f15245a.setVisibility(4);
                this.f13500g.setVisibility(0);
                return;
            } else {
                ((b1) this.f13499f).f15245a.setVisibility(0);
                this.f13500g.setVisibility(8);
                return;
            }
        }
        if (z8) {
            b1 b1Var = (b1) this.f13499f;
            i9 = L.a(b1Var.f15245a);
            i9.a(0.0f);
            i9.c(100L);
            i9.d(new o.i(b1Var, 4));
            p9 = this.f13500g.i(0, 200L);
        } else {
            b1 b1Var2 = (b1) this.f13499f;
            P a2 = L.a(b1Var2.f15245a);
            a2.a(1.0f);
            a2.c(200L);
            a2.d(new o.i(b1Var2, 0));
            i9 = this.f13500g.i(8, 100L);
            p9 = a2;
        }
        Q6.b bVar = new Q6.b();
        ArrayList arrayList = (ArrayList) bVar.f5470c;
        arrayList.add(i9);
        View view = (View) i9.f6634a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) p9.f6634a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(p9);
        bVar.e();
    }

    public final Context I() {
        if (this.f13496c == null) {
            TypedValue typedValue = new TypedValue();
            this.f13495b.getTheme().resolveAttribute(com.linn.datcel.R.attr.actionBarWidgetTheme, typedValue, true);
            int i9 = typedValue.resourceId;
            if (i9 != 0) {
                this.f13496c = new ContextThemeWrapper(this.f13495b, i9);
            } else {
                this.f13496c = this.f13495b;
            }
        }
        return this.f13496c;
    }

    public final void J(View view) {
        InterfaceC1117i0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.linn.datcel.R.id.decor_content_parent);
        this.f13497d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.linn.datcel.R.id.action_bar);
        if (findViewById instanceof InterfaceC1117i0) {
            wrapper = (InterfaceC1117i0) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.f13499f = wrapper;
        this.f13500g = (ActionBarContextView) view.findViewById(com.linn.datcel.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.linn.datcel.R.id.action_bar_container);
        this.f13498e = actionBarContainer;
        InterfaceC1117i0 interfaceC1117i0 = this.f13499f;
        if (interfaceC1117i0 == null || this.f13500g == null || actionBarContainer == null) {
            throw new IllegalStateException(C0890J.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((b1) interfaceC1117i0).f15245a.getContext();
        this.f13495b = context;
        if ((((b1) this.f13499f).f15246b & 4) != 0) {
            this.f13502i = true;
        }
        int i9 = context.getApplicationInfo().targetSdkVersion;
        this.f13499f.getClass();
        L(context.getResources().getBoolean(com.linn.datcel.R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f13495b.obtainStyledAttributes(null, AbstractC0847a.f13276a, com.linn.datcel.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f13497d;
            if (!actionBarOverlayLayout2.f8634t) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f13513v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f13498e;
            WeakHashMap weakHashMap = L.f6624a;
            U.D.k(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void K(boolean z8) {
        if (this.f13502i) {
            return;
        }
        int i9 = z8 ? 4 : 0;
        b1 b1Var = (b1) this.f13499f;
        int i10 = b1Var.f15246b;
        this.f13502i = true;
        b1Var.a((i9 & 4) | (i10 & (-5)));
    }

    public final void L(boolean z8) {
        if (z8) {
            this.f13498e.setTabContainer(null);
            ((b1) this.f13499f).getClass();
        } else {
            ((b1) this.f13499f).getClass();
            this.f13498e.setTabContainer(null);
        }
        this.f13499f.getClass();
        ((b1) this.f13499f).f15245a.setCollapsible(false);
        this.f13497d.setHasNonEmbeddedTabs(false);
    }

    public final void M(boolean z8) {
        boolean z9 = this.f13509r || !this.f13508q;
        View view = this.f13501h;
        androidx.lifecycle.G g2 = this.f13516y;
        if (!z9) {
            if (this.f13510s) {
                this.f13510s = false;
                Q6.b bVar = this.f13511t;
                if (bVar != null) {
                    bVar.b();
                }
                int i9 = this.f13506o;
                C0888H c0888h = this.f13514w;
                if (i9 != 0 || (!this.f13512u && !z8)) {
                    c0888h.a();
                    return;
                }
                this.f13498e.setAlpha(1.0f);
                this.f13498e.setTransitioning(true);
                Q6.b bVar2 = new Q6.b();
                float f9 = -this.f13498e.getHeight();
                if (z8) {
                    this.f13498e.getLocationInWindow(new int[]{0, 0});
                    f9 -= r12[1];
                }
                P a2 = L.a(this.f13498e);
                a2.e(f9);
                View view2 = (View) a2.f6634a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(g2 != null ? new O(g2, view2) : null);
                }
                boolean z10 = bVar2.f5469b;
                ArrayList arrayList = (ArrayList) bVar2.f5470c;
                if (!z10) {
                    arrayList.add(a2);
                }
                if (this.f13507p && view != null) {
                    P a4 = L.a(view);
                    a4.e(f9);
                    if (!bVar2.f5469b) {
                        arrayList.add(a4);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f13494z;
                boolean z11 = bVar2.f5469b;
                if (!z11) {
                    bVar2.f5471d = accelerateInterpolator;
                }
                if (!z11) {
                    bVar2.f5468a = 250L;
                }
                if (!z11) {
                    bVar2.f5472e = c0888h;
                }
                this.f13511t = bVar2;
                bVar2.e();
                return;
            }
            return;
        }
        if (this.f13510s) {
            return;
        }
        this.f13510s = true;
        Q6.b bVar3 = this.f13511t;
        if (bVar3 != null) {
            bVar3.b();
        }
        this.f13498e.setVisibility(0);
        int i10 = this.f13506o;
        C0888H c0888h2 = this.f13515x;
        if (i10 == 0 && (this.f13512u || z8)) {
            this.f13498e.setTranslationY(0.0f);
            float f10 = -this.f13498e.getHeight();
            if (z8) {
                this.f13498e.getLocationInWindow(new int[]{0, 0});
                f10 -= r12[1];
            }
            this.f13498e.setTranslationY(f10);
            Q6.b bVar4 = new Q6.b();
            P a6 = L.a(this.f13498e);
            a6.e(0.0f);
            View view3 = (View) a6.f6634a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(g2 != null ? new O(g2, view3) : null);
            }
            boolean z12 = bVar4.f5469b;
            ArrayList arrayList2 = (ArrayList) bVar4.f5470c;
            if (!z12) {
                arrayList2.add(a6);
            }
            if (this.f13507p && view != null) {
                view.setTranslationY(f10);
                P a9 = L.a(view);
                a9.e(0.0f);
                if (!bVar4.f5469b) {
                    arrayList2.add(a9);
                }
            }
            DecelerateInterpolator decelerateInterpolator = f13493A;
            boolean z13 = bVar4.f5469b;
            if (!z13) {
                bVar4.f5471d = decelerateInterpolator;
            }
            if (!z13) {
                bVar4.f5468a = 250L;
            }
            if (!z13) {
                bVar4.f5472e = c0888h2;
            }
            this.f13511t = bVar4;
            bVar4.e();
        } else {
            this.f13498e.setAlpha(1.0f);
            this.f13498e.setTranslationY(0.0f);
            if (this.f13507p && view != null) {
                view.setTranslationY(0.0f);
            }
            c0888h2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f13497d;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = L.f6624a;
            U.B.c(actionBarOverlayLayout);
        }
    }

    public C0890J(Dialog dialog) {
        new ArrayList();
        this.f13505n = new ArrayList();
        this.f13506o = 0;
        this.f13507p = true;
        this.f13510s = true;
        this.f13514w = new C0888H(this, 0);
        this.f13515x = new C0888H(this, 1);
        this.f13516y = new androidx.lifecycle.G(this, 17);
        J(dialog.getWindow().getDecorView());
    }
}
