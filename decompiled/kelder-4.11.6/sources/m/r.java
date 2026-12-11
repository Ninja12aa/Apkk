package m;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import mx.kelder.R;
import n.C1604h0;
import n.i0;

/* loaded from: classes.dex */
public final class r extends AbstractC1572k implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: T, reason: collision with root package name */
    public final Context f10842T;

    /* renamed from: U, reason: collision with root package name */
    public final MenuC1570i f10843U;

    /* renamed from: V, reason: collision with root package name */
    public final C1568g f10844V;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f10845W;

    /* renamed from: X, reason: collision with root package name */
    public final int f10846X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f10847Y;

    /* renamed from: Z, reason: collision with root package name */
    public final i0 f10848Z;

    /* renamed from: a0, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1564c f10849a0;

    /* renamed from: b0, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC1565d f10850b0;

    /* renamed from: c0, reason: collision with root package name */
    public C1573l f10851c0;

    /* renamed from: d0, reason: collision with root package name */
    public View f10852d0;

    /* renamed from: e0, reason: collision with root package name */
    public View f10853e0;

    /* renamed from: f0, reason: collision with root package name */
    public InterfaceC1575n f10854f0;

    /* renamed from: g0, reason: collision with root package name */
    public ViewTreeObserver f10855g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f10856h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f10857i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f10858j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f10859k0 = 0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f10860l0;

    public r(int i5, Context context, View view, MenuC1570i menuC1570i, boolean z2) {
        int i6 = 1;
        this.f10849a0 = new ViewTreeObserverOnGlobalLayoutListenerC1564c(this, i6);
        this.f10850b0 = new ViewOnAttachStateChangeListenerC1565d(this, i6);
        this.f10842T = context;
        this.f10843U = menuC1570i;
        this.f10845W = z2;
        this.f10844V = new C1568g(menuC1570i, LayoutInflater.from(context), z2, R.layout.abc_popup_menu_item_layout);
        this.f10847Y = i5;
        Resources resources = context.getResources();
        this.f10846X = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f10852d0 = view;
        this.f10848Z = new i0(context, i5);
        menuC1570i.b(this, context);
    }

    @Override // m.InterfaceC1576o
    public final void a(MenuC1570i menuC1570i, boolean z2) {
        if (menuC1570i != this.f10843U) {
            return;
        }
        dismiss();
        InterfaceC1575n interfaceC1575n = this.f10854f0;
        if (interfaceC1575n != null) {
            interfaceC1575n.a(menuC1570i, z2);
        }
    }

    @Override // m.InterfaceC1576o
    public final void b() {
        this.f10857i0 = false;
        C1568g c1568g = this.f10844V;
        if (c1568g != null) {
            c1568g.notifyDataSetChanged();
        }
    }

    @Override // m.InterfaceC1578q
    public final ListView c() {
        return this.f10848Z.f11114U;
    }

    @Override // m.InterfaceC1578q
    public final void dismiss() {
        if (h()) {
            this.f10848Z.dismiss();
        }
    }

    @Override // m.InterfaceC1576o
    public final boolean f() {
        return false;
    }

    @Override // m.InterfaceC1576o
    public final boolean g(s sVar) {
        if (sVar.hasVisibleItems()) {
            C1574m c1574m = new C1574m(this.f10847Y, this.f10842T, this.f10853e0, sVar, this.f10845W);
            InterfaceC1575n interfaceC1575n = this.f10854f0;
            c1574m.f10839h = interfaceC1575n;
            AbstractC1572k abstractC1572k = c1574m.f10840i;
            if (abstractC1572k != null) {
                abstractC1572k.i(interfaceC1575n);
            }
            boolean t3 = AbstractC1572k.t(sVar);
            c1574m.f10838g = t3;
            AbstractC1572k abstractC1572k2 = c1574m.f10840i;
            if (abstractC1572k2 != null) {
                abstractC1572k2.n(t3);
            }
            c1574m.j = this.f10851c0;
            this.f10851c0 = null;
            this.f10843U.c(false);
            i0 i0Var = this.f10848Z;
            int i5 = i0Var.f11116W;
            int i6 = !i0Var.f11118Y ? 0 : i0Var.f11117X;
            if ((Gravity.getAbsoluteGravity(this.f10859k0, this.f10852d0.getLayoutDirection()) & 7) == 5) {
                i5 += this.f10852d0.getWidth();
            }
            if (!c1574m.b()) {
                if (c1574m.f10836e != null) {
                    c1574m.d(i5, i6, true, true);
                }
            }
            InterfaceC1575n interfaceC1575n2 = this.f10854f0;
            if (interfaceC1575n2 != null) {
                interfaceC1575n2.e(sVar);
            }
            return true;
        }
        return false;
    }

    @Override // m.InterfaceC1578q
    public final boolean h() {
        return !this.f10856h0 && this.f10848Z.f11132n0.isShowing();
    }

    @Override // m.InterfaceC1576o
    public final void i(InterfaceC1575n interfaceC1575n) {
        this.f10854f0 = interfaceC1575n;
    }

    @Override // m.AbstractC1572k
    public final void m(View view) {
        this.f10852d0 = view;
    }

    @Override // m.AbstractC1572k
    public final void n(boolean z2) {
        this.f10844V.f10779c = z2;
    }

    @Override // m.AbstractC1572k
    public final void o(int i5) {
        this.f10859k0 = i5;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f10856h0 = true;
        this.f10843U.c(true);
        ViewTreeObserver viewTreeObserver = this.f10855g0;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f10855g0 = this.f10853e0.getViewTreeObserver();
            }
            this.f10855g0.removeGlobalOnLayoutListener(this.f10849a0);
            this.f10855g0 = null;
        }
        this.f10853e0.removeOnAttachStateChangeListener(this.f10850b0);
        C1573l c1573l = this.f10851c0;
        if (c1573l != null) {
            c1573l.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i5, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i5 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // m.AbstractC1572k
    public final void p(int i5) {
        this.f10848Z.f11116W = i5;
    }

    @Override // m.AbstractC1572k
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.f10851c0 = (C1573l) onDismissListener;
    }

    @Override // m.AbstractC1572k
    public final void r(boolean z2) {
        this.f10860l0 = z2;
    }

    @Override // m.AbstractC1572k
    public final void s(int i5) {
        i0 i0Var = this.f10848Z;
        i0Var.f11117X = i5;
        i0Var.f11118Y = true;
    }

    @Override // m.InterfaceC1578q
    public final void show() {
        View view;
        if (h()) {
            return;
        }
        if (this.f10856h0 || (view = this.f10852d0) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f10853e0 = view;
        i0 i0Var = this.f10848Z;
        i0Var.f11132n0.setOnDismissListener(this);
        i0Var.f11124e0 = this;
        i0Var.m0 = true;
        i0Var.f11132n0.setFocusable(true);
        View view2 = this.f10853e0;
        boolean z2 = this.f10855g0 == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f10855g0 = viewTreeObserver;
        if (z2) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f10849a0);
        }
        view2.addOnAttachStateChangeListener(this.f10850b0);
        i0Var.f11123d0 = view2;
        i0Var.f11121b0 = this.f10859k0;
        boolean z6 = this.f10857i0;
        Context context = this.f10842T;
        C1568g c1568g = this.f10844V;
        if (!z6) {
            this.f10858j0 = AbstractC1572k.l(c1568g, context, this.f10846X);
            this.f10857i0 = true;
        }
        int i5 = this.f10858j0;
        Drawable background = i0Var.f11132n0.getBackground();
        if (background != null) {
            Rect rect = i0Var.f11130k0;
            background.getPadding(rect);
            i0Var.f11115V = rect.left + rect.right + i5;
        } else {
            i0Var.f11115V = i5;
        }
        i0Var.f11132n0.setInputMethodMode(2);
        Rect rect2 = this.f10830S;
        i0Var.f11131l0 = rect2 != null ? new Rect(rect2) : null;
        i0Var.show();
        C1604h0 c1604h0 = i0Var.f11114U;
        c1604h0.setOnKeyListener(this);
        if (this.f10860l0) {
            MenuC1570i menuC1570i = this.f10843U;
            if (menuC1570i.f10794l != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1604h0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC1570i.f10794l);
                }
                frameLayout.setEnabled(false);
                c1604h0.addHeaderView(frameLayout, null, false);
            }
        }
        i0Var.a(c1568g);
        i0Var.show();
    }

    @Override // m.AbstractC1572k
    public final void k(MenuC1570i menuC1570i) {
    }
}
