package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.g0;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l extends i implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, MenuPresenter, View.OnKeyListener {

    /* renamed from: y, reason: collision with root package name */
    private static final int f1110y = c.g.f5536m;

    /* renamed from: e, reason: collision with root package name */
    private final Context f1111e;

    /* renamed from: f, reason: collision with root package name */
    private final MenuBuilder f1112f;

    /* renamed from: g, reason: collision with root package name */
    private final e f1113g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f1114h;

    /* renamed from: i, reason: collision with root package name */
    private final int f1115i;

    /* renamed from: j, reason: collision with root package name */
    private final int f1116j;

    /* renamed from: k, reason: collision with root package name */
    private final int f1117k;

    /* renamed from: l, reason: collision with root package name */
    final g0 f1118l;

    /* renamed from: o, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1121o;

    /* renamed from: p, reason: collision with root package name */
    private View f1122p;

    /* renamed from: q, reason: collision with root package name */
    View f1123q;

    /* renamed from: r, reason: collision with root package name */
    private MenuPresenter.Callback f1124r;

    /* renamed from: s, reason: collision with root package name */
    ViewTreeObserver f1125s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f1126t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f1127u;

    /* renamed from: v, reason: collision with root package name */
    private int f1128v;

    /* renamed from: x, reason: collision with root package name */
    private boolean f1130x;

    /* renamed from: m, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1119m = new a();

    /* renamed from: n, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1120n = new b();

    /* renamed from: w, reason: collision with root package name */
    private int f1129w = 0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (l.this.a() && !l.this.f1118l.B()) {
                View view = l.this.f1123q;
                if (view != null && view.isShown()) {
                    l.this.f1118l.h();
                } else {
                    l.this.dismiss();
                }
            }
        }
    }

    public l(Context context, MenuBuilder menuBuilder, View view, int i6, int i7, boolean z6) {
        this.f1111e = context;
        this.f1112f = menuBuilder;
        this.f1114h = z6;
        this.f1113g = new e(menuBuilder, LayoutInflater.from(context), z6, f1110y);
        this.f1116j = i6;
        this.f1117k = i7;
        Resources resources = context.getResources();
        this.f1115i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(c.d.f5460b));
        this.f1122p = view;
        this.f1118l = new g0(context, null, i6, i7);
        menuBuilder.c(this, context);
    }

    private boolean B() {
        View view;
        boolean z6;
        if (a()) {
            return true;
        }
        if (this.f1126t || (view = this.f1122p) == null) {
            return false;
        }
        this.f1123q = view;
        this.f1118l.K(this);
        this.f1118l.L(this);
        this.f1118l.J(true);
        View view2 = this.f1123q;
        if (this.f1125s == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1125s = viewTreeObserver;
        if (z6) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1119m);
        }
        view2.addOnAttachStateChangeListener(this.f1120n);
        this.f1118l.D(view2);
        this.f1118l.G(this.f1129w);
        if (!this.f1127u) {
            this.f1128v = i.q(this.f1113g, null, this.f1111e, this.f1115i);
            this.f1127u = true;
        }
        this.f1118l.F(this.f1128v);
        this.f1118l.I(2);
        this.f1118l.H(p());
        this.f1118l.h();
        ListView k6 = this.f1118l.k();
        k6.setOnKeyListener(this);
        if (this.f1130x && this.f1112f.z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1111e).inflate(c.g.f5535l, (ViewGroup) k6, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f1112f.z());
            }
            frameLayout.setEnabled(false);
            k6.addHeaderView(frameLayout, null, false);
        }
        this.f1118l.p(this.f1113g);
        this.f1118l.h();
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public boolean a() {
        if (!this.f1126t && this.f1118l.a()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void b(MenuBuilder menuBuilder, boolean z6) {
        if (menuBuilder == this.f1112f) {
            dismiss();
            MenuPresenter.Callback callback = this.f1124r;
            if (callback != null) {
                callback.b(menuBuilder, z6);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void c(boolean z6) {
        this.f1127u = false;
        e eVar = this.f1113g;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        if (a()) {
            this.f1118l.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void g(MenuPresenter.Callback callback) {
        this.f1124r = callback;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void h() {
        if (B()) {
        } else {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public ListView k() {
        return this.f1118l.k();
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean l(m mVar) {
        if (mVar.hasVisibleItems()) {
            j jVar = new j(this.f1111e, mVar, this.f1123q, this.f1114h, this.f1116j, this.f1117k);
            jVar.j(this.f1124r);
            jVar.g(i.z(mVar));
            jVar.i(this.f1121o);
            this.f1121o = null;
            this.f1112f.e(false);
            int c7 = this.f1118l.c();
            int o6 = this.f1118l.o();
            if ((Gravity.getAbsoluteGravity(this.f1129w, ViewCompat.B(this.f1122p)) & 7) == 5) {
                c7 += this.f1122p.getWidth();
            }
            if (jVar.n(c7, o6)) {
                MenuPresenter.Callback callback = this.f1124r;
                if (callback != null) {
                    callback.c(mVar);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable m() {
        return null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1126t = true;
        this.f1112f.close();
        ViewTreeObserver viewTreeObserver = this.f1125s;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1125s = this.f1123q.getViewTreeObserver();
            }
            this.f1125s.removeGlobalOnLayoutListener(this.f1119m);
            this.f1125s = null;
        }
        this.f1123q.removeOnAttachStateChangeListener(this.f1120n);
        PopupWindow.OnDismissListener onDismissListener = this.f1121o;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i6 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void r(View view) {
        this.f1122p = view;
    }

    @Override // androidx.appcompat.view.menu.i
    public void t(boolean z6) {
        this.f1113g.d(z6);
    }

    @Override // androidx.appcompat.view.menu.i
    public void u(int i6) {
        this.f1129w = i6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void v(int i6) {
        this.f1118l.e(i6);
    }

    @Override // androidx.appcompat.view.menu.i
    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.f1121o = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void x(boolean z6) {
        this.f1130x = z6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void y(int i6) {
        this.f1118l.l(i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.f1125s;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.f1125s = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.f1125s.removeGlobalOnLayoutListener(lVar.f1119m);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void j(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.i
    public void n(MenuBuilder menuBuilder) {
    }
}
