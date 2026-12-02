package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.MenuItemHoverListener;
import androidx.appcompat.widget.g0;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class CascadingMenuPopup extends i implements MenuPresenter, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int E = c.g.f5528e;
    private MenuPresenter.Callback A;
    ViewTreeObserver B;
    private PopupWindow.OnDismissListener C;
    boolean D;

    /* renamed from: e, reason: collision with root package name */
    private final Context f924e;

    /* renamed from: f, reason: collision with root package name */
    private final int f925f;

    /* renamed from: g, reason: collision with root package name */
    private final int f926g;

    /* renamed from: h, reason: collision with root package name */
    private final int f927h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f928i;

    /* renamed from: j, reason: collision with root package name */
    final Handler f929j;

    /* renamed from: r, reason: collision with root package name */
    private View f937r;

    /* renamed from: s, reason: collision with root package name */
    View f938s;

    /* renamed from: u, reason: collision with root package name */
    private boolean f940u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f941v;

    /* renamed from: w, reason: collision with root package name */
    private int f942w;

    /* renamed from: x, reason: collision with root package name */
    private int f943x;

    /* renamed from: z, reason: collision with root package name */
    private boolean f945z;

    /* renamed from: k, reason: collision with root package name */
    private final List f930k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    final List f931l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f932m = new a();

    /* renamed from: n, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f933n = new b();

    /* renamed from: o, reason: collision with root package name */
    private final MenuItemHoverListener f934o = new c();

    /* renamed from: p, reason: collision with root package name */
    private int f935p = 0;

    /* renamed from: q, reason: collision with root package name */
    private int f936q = 0;

    /* renamed from: y, reason: collision with root package name */
    private boolean f944y = false;

    /* renamed from: t, reason: collision with root package name */
    private int f939t = F();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface HorizPosition {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (CascadingMenuPopup.this.a() && CascadingMenuPopup.this.f931l.size() > 0 && !((d) CascadingMenuPopup.this.f931l.get(0)).f953a.B()) {
                View view = CascadingMenuPopup.this.f938s;
                if (view != null && view.isShown()) {
                    Iterator it = CascadingMenuPopup.this.f931l.iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).f953a.h();
                    }
                    return;
                }
                CascadingMenuPopup.this.dismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements MenuItemHoverListener {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f949b;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ MenuItem f950e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ MenuBuilder f951f;

            a(d dVar, MenuItem menuItem, MenuBuilder menuBuilder) {
                this.f949b = dVar;
                this.f950e = menuItem;
                this.f951f = menuBuilder;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f949b;
                if (dVar != null) {
                    CascadingMenuPopup.this.D = true;
                    dVar.f954b.e(false);
                    CascadingMenuPopup.this.D = false;
                }
                if (this.f950e.isEnabled() && this.f950e.hasSubMenu()) {
                    this.f951f.N(this.f950e, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        public void d(MenuBuilder menuBuilder, MenuItem menuItem) {
            d dVar = null;
            CascadingMenuPopup.this.f929j.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.f931l.size();
            int i6 = 0;
            while (true) {
                if (i6 < size) {
                    if (menuBuilder == ((d) CascadingMenuPopup.this.f931l.get(i6)).f954b) {
                        break;
                    } else {
                        i6++;
                    }
                } else {
                    i6 = -1;
                    break;
                }
            }
            if (i6 == -1) {
                return;
            }
            int i7 = i6 + 1;
            if (i7 < CascadingMenuPopup.this.f931l.size()) {
                dVar = (d) CascadingMenuPopup.this.f931l.get(i7);
            }
            CascadingMenuPopup.this.f929j.postAtTime(new a(dVar, menuItem, menuBuilder), menuBuilder, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        public void g(MenuBuilder menuBuilder, MenuItem menuItem) {
            CascadingMenuPopup.this.f929j.removeCallbacksAndMessages(menuBuilder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final g0 f953a;

        /* renamed from: b, reason: collision with root package name */
        public final MenuBuilder f954b;

        /* renamed from: c, reason: collision with root package name */
        public final int f955c;

        public d(g0 g0Var, MenuBuilder menuBuilder, int i6) {
            this.f953a = g0Var;
            this.f954b = menuBuilder;
            this.f955c = i6;
        }

        public ListView a() {
            return this.f953a.k();
        }
    }

    public CascadingMenuPopup(Context context, View view, int i6, int i7, boolean z6) {
        this.f924e = context;
        this.f937r = view;
        this.f926g = i6;
        this.f927h = i7;
        this.f928i = z6;
        Resources resources = context.getResources();
        this.f925f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(c.d.f5460b));
        this.f929j = new Handler();
    }

    private g0 B() {
        g0 g0Var = new g0(this.f924e, null, this.f926g, this.f927h);
        g0Var.U(this.f934o);
        g0Var.L(this);
        g0Var.K(this);
        g0Var.D(this.f937r);
        g0Var.G(this.f936q);
        g0Var.J(true);
        g0Var.I(2);
        return g0Var;
    }

    private int C(MenuBuilder menuBuilder) {
        int size = this.f931l.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (menuBuilder == ((d) this.f931l.get(i6)).f954b) {
                return i6;
            }
        }
        return -1;
    }

    private MenuItem D(MenuBuilder menuBuilder, MenuBuilder menuBuilder2) {
        int size = menuBuilder.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = menuBuilder.getItem(i6);
            if (item.hasSubMenu() && menuBuilder2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View E(d dVar, MenuBuilder menuBuilder) {
        e eVar;
        int i6;
        int firstVisiblePosition;
        MenuItem D = D(dVar.f954b, menuBuilder);
        if (D == null) {
            return null;
        }
        ListView a7 = dVar.a();
        ListAdapter adapter = a7.getAdapter();
        int i7 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i6 = headerViewListAdapter.getHeadersCount();
            eVar = (e) headerViewListAdapter.getWrappedAdapter();
        } else {
            eVar = (e) adapter;
            i6 = 0;
        }
        int count = eVar.getCount();
        while (true) {
            if (i7 < count) {
                if (D == eVar.getItem(i7)) {
                    break;
                }
                i7++;
            } else {
                i7 = -1;
                break;
            }
        }
        if (i7 == -1 || (firstVisiblePosition = (i7 + i6) - a7.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= a7.getChildCount()) {
            return null;
        }
        return a7.getChildAt(firstVisiblePosition);
    }

    private int F() {
        if (ViewCompat.B(this.f937r) != 1) {
            return 1;
        }
        return 0;
    }

    private int G(int i6) {
        List list = this.f931l;
        ListView a7 = ((d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        a7.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f938s.getWindowVisibleDisplayFrame(rect);
        if (this.f939t == 1) {
            if (iArr[0] + a7.getWidth() + i6 <= rect.right) {
                return 1;
            }
            return 0;
        }
        if (iArr[0] - i6 < 0) {
            return 1;
        }
        return 0;
    }

    private void H(MenuBuilder menuBuilder) {
        d dVar;
        View view;
        boolean z6;
        int i6;
        int i7;
        int i8;
        LayoutInflater from = LayoutInflater.from(this.f924e);
        e eVar = new e(menuBuilder, from, this.f928i, E);
        if (!a() && this.f944y) {
            eVar.d(true);
        } else if (a()) {
            eVar.d(i.z(menuBuilder));
        }
        int q6 = i.q(eVar, null, this.f924e, this.f925f);
        g0 B = B();
        B.p(eVar);
        B.F(q6);
        B.G(this.f936q);
        if (this.f931l.size() > 0) {
            List list = this.f931l;
            dVar = (d) list.get(list.size() - 1);
            view = E(dVar, menuBuilder);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            B.V(false);
            B.S(null);
            int G = G(q6);
            if (G == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f939t = G;
            if (Build.VERSION.SDK_INT >= 26) {
                B.D(view);
                i7 = 0;
                i6 = 0;
            } else {
                int[] iArr = new int[2];
                this.f937r.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f936q & 7) == 5) {
                    iArr[0] = iArr[0] + this.f937r.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i6 = iArr2[0] - iArr[0];
                i7 = iArr2[1] - iArr[1];
            }
            if ((this.f936q & 5) == 5) {
                if (!z6) {
                    q6 = view.getWidth();
                    i8 = i6 - q6;
                }
                i8 = i6 + q6;
            } else {
                if (z6) {
                    q6 = view.getWidth();
                    i8 = i6 + q6;
                }
                i8 = i6 - q6;
            }
            B.e(i8);
            B.N(true);
            B.l(i7);
        } else {
            if (this.f940u) {
                B.e(this.f942w);
            }
            if (this.f941v) {
                B.l(this.f943x);
            }
            B.H(p());
        }
        this.f931l.add(new d(B, menuBuilder, this.f939t));
        B.h();
        ListView k6 = B.k();
        k6.setOnKeyListener(this);
        if (dVar == null && this.f945z && menuBuilder.z() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(c.g.f5535l, (ViewGroup) k6, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(menuBuilder.z());
            k6.addHeaderView(frameLayout, null, false);
            B.h();
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public boolean a() {
        if (this.f931l.size() <= 0 || !((d) this.f931l.get(0)).f953a.a()) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void b(MenuBuilder menuBuilder, boolean z6) {
        int C = C(menuBuilder);
        if (C >= 0) {
            int i6 = C + 1;
            if (i6 < this.f931l.size()) {
                ((d) this.f931l.get(i6)).f954b.e(false);
            }
            d dVar = (d) this.f931l.remove(C);
            dVar.f954b.Q(this);
            if (this.D) {
                dVar.f953a.T(null);
                dVar.f953a.E(0);
            }
            dVar.f953a.dismiss();
            int size = this.f931l.size();
            if (size > 0) {
                this.f939t = ((d) this.f931l.get(size - 1)).f955c;
            } else {
                this.f939t = F();
            }
            if (size == 0) {
                dismiss();
                MenuPresenter.Callback callback = this.A;
                if (callback != null) {
                    callback.b(menuBuilder, true);
                }
                ViewTreeObserver viewTreeObserver = this.B;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.B.removeGlobalOnLayoutListener(this.f932m);
                    }
                    this.B = null;
                }
                this.f938s.removeOnAttachStateChangeListener(this.f933n);
                this.C.onDismiss();
                return;
            }
            if (z6) {
                ((d) this.f931l.get(0)).f954b.e(false);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void c(boolean z6) {
        Iterator it = this.f931l.iterator();
        while (it.hasNext()) {
            i.A(((d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        int size = this.f931l.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f931l.toArray(new d[size]);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                d dVar = dVarArr[i6];
                if (dVar.f953a.a()) {
                    dVar.f953a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void g(MenuPresenter.Callback callback) {
        this.A = callback;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void h() {
        boolean z6;
        if (!a()) {
            Iterator it = this.f930k.iterator();
            while (it.hasNext()) {
                H((MenuBuilder) it.next());
            }
            this.f930k.clear();
            View view = this.f937r;
            this.f938s = view;
            if (view != null) {
                if (this.B == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.B = viewTreeObserver;
                if (z6) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f932m);
                }
                this.f938s.addOnAttachStateChangeListener(this.f933n);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public ListView k() {
        if (this.f931l.isEmpty()) {
            return null;
        }
        return ((d) this.f931l.get(r0.size() - 1)).a();
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean l(m mVar) {
        for (d dVar : this.f931l) {
            if (mVar == dVar.f954b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (mVar.hasVisibleItems()) {
            n(mVar);
            MenuPresenter.Callback callback = this.A;
            if (callback != null) {
                callback.c(mVar);
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable m() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.i
    public void n(MenuBuilder menuBuilder) {
        menuBuilder.c(this, this.f924e);
        if (a()) {
            H(menuBuilder);
        } else {
            this.f930k.add(menuBuilder);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    protected boolean o() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f931l.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                dVar = (d) this.f931l.get(i6);
                if (!dVar.f953a.a()) {
                    break;
                } else {
                    i6++;
                }
            } else {
                dVar = null;
                break;
            }
        }
        if (dVar != null) {
            dVar.f954b.e(false);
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
        if (this.f937r != view) {
            this.f937r = view;
            this.f936q = androidx.core.view.e.b(this.f935p, ViewCompat.B(view));
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void t(boolean z6) {
        this.f944y = z6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void u(int i6) {
        if (this.f935p != i6) {
            this.f935p = i6;
            this.f936q = androidx.core.view.e.b(i6, ViewCompat.B(this.f937r));
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void v(int i6) {
        this.f940u = true;
        this.f942w = i6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.C = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void x(boolean z6) {
        this.f945z = z6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void y(int i6) {
        this.f941v = true;
        this.f943x = i6;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = CascadingMenuPopup.this.B;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    CascadingMenuPopup.this.B = view.getViewTreeObserver();
                }
                CascadingMenuPopup cascadingMenuPopup = CascadingMenuPopup.this;
                cascadingMenuPopup.B.removeGlobalOnLayoutListener(cascadingMenuPopup.f932m);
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
}
