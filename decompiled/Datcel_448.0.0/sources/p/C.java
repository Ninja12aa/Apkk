package p;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.linn.datcel.R;
import l0.ViewOnAttachStateChangeListenerC0936T;
import q.C1136s0;
import q.K0;

/* loaded from: classes.dex */
public final class C extends t implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: A, reason: collision with root package name */
    public w f14730A;

    /* renamed from: B, reason: collision with root package name */
    public ViewTreeObserver f14731B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f14732C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f14733D;

    /* renamed from: E, reason: collision with root package name */
    public int f14734E;

    /* renamed from: G, reason: collision with root package name */
    public boolean f14736G;

    /* renamed from: b, reason: collision with root package name */
    public final Context f14737b;

    /* renamed from: c, reason: collision with root package name */
    public final l f14738c;

    /* renamed from: d, reason: collision with root package name */
    public final i f14739d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14740e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14741f;

    /* renamed from: t, reason: collision with root package name */
    public final int f14742t;

    /* renamed from: u, reason: collision with root package name */
    public final K0 f14743u;

    /* renamed from: x, reason: collision with root package name */
    public u f14746x;

    /* renamed from: y, reason: collision with root package name */
    public View f14747y;

    /* renamed from: z, reason: collision with root package name */
    public View f14748z;

    /* renamed from: v, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1052d f14744v = new ViewTreeObserverOnGlobalLayoutListenerC1052d(this, 1);

    /* renamed from: w, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0936T f14745w = new ViewOnAttachStateChangeListenerC0936T(this, 3);

    /* renamed from: F, reason: collision with root package name */
    public int f14735F = 0;

    public C(int i9, Context context, View view, l lVar, boolean z8) {
        this.f14737b = context;
        this.f14738c = lVar;
        this.f14740e = z8;
        this.f14739d = new i(lVar, LayoutInflater.from(context), z8, R.layout.abc_popup_menu_item_layout);
        this.f14742t = i9;
        Resources resources = context.getResources();
        this.f14741f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f14747y = view;
        this.f14743u = new K0(context, null, i9);
        lVar.b(this, context);
    }

    @Override // p.x
    public final void a(l lVar, boolean z8) {
        if (lVar != this.f14738c) {
            return;
        }
        dismiss();
        w wVar = this.f14730A;
        if (wVar != null) {
            wVar.a(lVar, z8);
        }
    }

    @Override // p.B
    public final boolean b() {
        return !this.f14732C && this.f14743u.f15139M.isShowing();
    }

    @Override // p.B
    public final void c() {
        View view;
        if (b()) {
            return;
        }
        if (this.f14732C || (view = this.f14747y) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f14748z = view;
        K0 k02 = this.f14743u;
        k02.f15139M.setOnDismissListener(this);
        k02.f15129C = this;
        k02.f15138L = true;
        k02.f15139M.setFocusable(true);
        View view2 = this.f14748z;
        boolean z8 = this.f14731B == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f14731B = viewTreeObserver;
        if (z8) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f14744v);
        }
        view2.addOnAttachStateChangeListener(this.f14745w);
        k02.f15128B = view2;
        k02.f15151y = this.f14735F;
        boolean z9 = this.f14733D;
        Context context = this.f14737b;
        i iVar = this.f14739d;
        if (!z9) {
            this.f14734E = t.m(iVar, context, this.f14741f);
            this.f14733D = true;
        }
        k02.r(this.f14734E);
        k02.f15139M.setInputMethodMode(2);
        Rect rect = this.f14879a;
        k02.f15137K = rect != null ? new Rect(rect) : null;
        k02.c();
        C1136s0 c1136s0 = k02.f15142c;
        c1136s0.setOnKeyListener(this);
        if (this.f14736G) {
            l lVar = this.f14738c;
            if (lVar.f14837z != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1136s0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(lVar.f14837z);
                }
                frameLayout.setEnabled(false);
                c1136s0.addHeaderView(frameLayout, null, false);
            }
        }
        k02.p(iVar);
        k02.c();
    }

    @Override // p.x
    public final void d() {
        this.f14733D = false;
        i iVar = this.f14739d;
        if (iVar != null) {
            iVar.notifyDataSetChanged();
        }
    }

    @Override // p.B
    public final void dismiss() {
        if (b()) {
            this.f14743u.dismiss();
        }
    }

    @Override // p.x
    public final boolean e(D d4) {
        if (d4.hasVisibleItems()) {
            View view = this.f14748z;
            v vVar = new v(this.f14742t, this.f14737b, view, d4, this.f14740e);
            w wVar = this.f14730A;
            vVar.f14888h = wVar;
            t tVar = vVar.f14889i;
            if (tVar != null) {
                tVar.j(wVar);
            }
            boolean u6 = t.u(d4);
            vVar.f14887g = u6;
            t tVar2 = vVar.f14889i;
            if (tVar2 != null) {
                tVar2.o(u6);
            }
            vVar.f14890j = this.f14746x;
            this.f14746x = null;
            this.f14738c.c(false);
            K0 k02 = this.f14743u;
            int i9 = k02.f15145f;
            int m = k02.m();
            if ((Gravity.getAbsoluteGravity(this.f14735F, this.f14747y.getLayoutDirection()) & 7) == 5) {
                i9 += this.f14747y.getWidth();
            }
            if (!vVar.b()) {
                if (vVar.f14885e != null) {
                    vVar.d(i9, m, true, true);
                }
            }
            w wVar2 = this.f14730A;
            if (wVar2 != null) {
                wVar2.j(d4);
            }
            return true;
        }
        return false;
    }

    @Override // p.B
    public final C1136s0 f() {
        return this.f14743u.f15142c;
    }

    @Override // p.x
    public final boolean i() {
        return false;
    }

    @Override // p.x
    public final void j(w wVar) {
        this.f14730A = wVar;
    }

    @Override // p.t
    public final void n(View view) {
        this.f14747y = view;
    }

    @Override // p.t
    public final void o(boolean z8) {
        this.f14739d.f14809c = z8;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f14732C = true;
        this.f14738c.c(true);
        ViewTreeObserver viewTreeObserver = this.f14731B;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f14731B = this.f14748z.getViewTreeObserver();
            }
            this.f14731B.removeGlobalOnLayoutListener(this.f14744v);
            this.f14731B = null;
        }
        this.f14748z.removeOnAttachStateChangeListener(this.f14745w);
        u uVar = this.f14746x;
        if (uVar != null) {
            uVar.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i9 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p.t
    public final void p(int i9) {
        this.f14735F = i9;
    }

    @Override // p.t
    public final void q(int i9) {
        this.f14743u.f15145f = i9;
    }

    @Override // p.t
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f14746x = (u) onDismissListener;
    }

    @Override // p.t
    public final void s(boolean z8) {
        this.f14736G = z8;
    }

    @Override // p.t
    public final void t(int i9) {
        this.f14743u.i(i9);
    }

    @Override // p.t
    public final void l(l lVar) {
    }
}
