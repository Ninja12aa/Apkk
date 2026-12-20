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
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.x0;
import androidx.appcompat.widget.y0;
import androidx.core.view.k0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class d extends k implements View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = f.g.f27558g;
    boolean A;

    /* renamed from: b, reason: collision with root package name */
    private final Context f1347b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1348c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1349d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1350e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f1351f;

    /* renamed from: g, reason: collision with root package name */
    final Handler f1352g;

    /* renamed from: o, reason: collision with root package name */
    private View f1360o;

    /* renamed from: p, reason: collision with root package name */
    View f1361p;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1363r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1364s;

    /* renamed from: t, reason: collision with root package name */
    private int f1365t;

    /* renamed from: u, reason: collision with root package name */
    private int f1366u;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1368w;

    /* renamed from: x, reason: collision with root package name */
    private m.a f1369x;

    /* renamed from: y, reason: collision with root package name */
    ViewTreeObserver f1370y;

    /* renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1371z;

    /* renamed from: h, reason: collision with root package name */
    private final List f1353h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    final List f1354i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1355j = new a();

    /* renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1356k = new b();

    /* renamed from: l, reason: collision with root package name */
    private final x0 f1357l = new c();

    /* renamed from: m, reason: collision with root package name */
    private int f1358m = 0;

    /* renamed from: n, reason: collision with root package name */
    private int f1359n = 0;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1367v = false;

    /* renamed from: q, reason: collision with root package name */
    private int f1362q = u();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.a() || d.this.f1354i.size() <= 0 || ((C0013d) d.this.f1354i.get(0)).f1379a.z()) {
                return;
            }
            View view = d.this.f1361p;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator it = d.this.f1354i.iterator();
            while (it.hasNext()) {
                ((C0013d) it.next()).f1379a.show();
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.f1370y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.f1370y = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.f1370y.removeGlobalOnLayoutListener(dVar.f1355j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class c implements x0 {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ C0013d f1375a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f1376b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ g f1377c;

            a(C0013d c0013d, MenuItem menuItem, g gVar) {
                this.f1375a = c0013d;
                this.f1376b = menuItem;
                this.f1377c = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0013d c0013d = this.f1375a;
                if (c0013d != null) {
                    d.this.A = true;
                    c0013d.f1380b.close(false);
                    d.this.A = false;
                }
                if (this.f1376b.isEnabled() && this.f1376b.hasSubMenu()) {
                    this.f1377c.performItemAction(this.f1376b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.x0
        public void c(g gVar, MenuItem menuItem) {
            d.this.f1352g.removeCallbacksAndMessages(null);
            int size = d.this.f1354i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (gVar == ((C0013d) d.this.f1354i.get(i10)).f1380b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            d.this.f1352g.postAtTime(new a(i11 < d.this.f1354i.size() ? (C0013d) d.this.f1354i.get(i11) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.x0
        public void f(g gVar, MenuItem menuItem) {
            d.this.f1352g.removeCallbacksAndMessages(gVar);
        }
    }

    /* renamed from: androidx.appcompat.view.menu.d$d, reason: collision with other inner class name */
    private static class C0013d {

        /* renamed from: a, reason: collision with root package name */
        public final y0 f1379a;

        /* renamed from: b, reason: collision with root package name */
        public final g f1380b;

        /* renamed from: c, reason: collision with root package name */
        public final int f1381c;

        public C0013d(y0 y0Var, g gVar, int i10) {
            this.f1379a = y0Var;
            this.f1380b = gVar;
            this.f1381c = i10;
        }

        public ListView a() {
            return this.f1379a.h();
        }
    }

    public d(Context context, View view, int i10, int i11, boolean z10) {
        this.f1347b = context;
        this.f1360o = view;
        this.f1349d = i10;
        this.f1350e = i11;
        this.f1351f = z10;
        Resources resources = context.getResources();
        this.f1348c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(f.d.f27488b));
        this.f1352g = new Handler();
    }

    private y0 q() {
        y0 y0Var = new y0(this.f1347b, null, this.f1349d, this.f1350e);
        y0Var.R(this.f1357l);
        y0Var.J(this);
        y0Var.I(this);
        y0Var.B(this.f1360o);
        y0Var.E(this.f1359n);
        y0Var.H(true);
        y0Var.G(2);
        return y0Var;
    }

    private int r(g gVar) {
        int size = this.f1354i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (gVar == ((C0013d) this.f1354i.get(i10)).f1380b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem s(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = gVar.getItem(i10);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View t(C0013d c0013d, g gVar) {
        f fVar;
        int i10;
        int firstVisiblePosition;
        MenuItem s10 = s(c0013d.f1380b, gVar);
        if (s10 == null) {
            return null;
        }
        ListView a10 = c0013d.a();
        ListAdapter adapter = a10.getAdapter();
        int i11 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i10 = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            i10 = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i11 >= count) {
                i11 = -1;
                break;
            }
            if (s10 == fVar.getItem(i11)) {
                break;
            }
            i11++;
        }
        if (i11 != -1 && (firstVisiblePosition = (i11 + i10) - a10.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a10.getChildCount()) {
            return a10.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int u() {
        return k0.E(this.f1360o) == 1 ? 0 : 1;
    }

    private int v(int i10) {
        List list = this.f1354i;
        ListView a10 = ((C0013d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        a10.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f1361p.getWindowVisibleDisplayFrame(rect);
        return this.f1362q == 1 ? (iArr[0] + a10.getWidth()) + i10 > rect.right ? 0 : 1 : iArr[0] - i10 < 0 ? 1 : 0;
    }

    private void w(g gVar) {
        C0013d c0013d;
        View view;
        int i10;
        int i11;
        int i12;
        LayoutInflater from = LayoutInflater.from(this.f1347b);
        f fVar = new f(gVar, from, this.f1351f, B);
        if (!a() && this.f1367v) {
            fVar.d(true);
        } else if (a()) {
            fVar.d(k.o(gVar));
        }
        int e10 = k.e(fVar, null, this.f1347b, this.f1348c);
        y0 q10 = q();
        q10.n(fVar);
        q10.D(e10);
        q10.E(this.f1359n);
        if (this.f1354i.size() > 0) {
            List list = this.f1354i;
            c0013d = (C0013d) list.get(list.size() - 1);
            view = t(c0013d, gVar);
        } else {
            c0013d = null;
            view = null;
        }
        if (view != null) {
            q10.S(false);
            q10.P(null);
            int v10 = v(e10);
            boolean z10 = v10 == 1;
            this.f1362q = v10;
            if (Build.VERSION.SDK_INT >= 26) {
                q10.B(view);
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr = new int[2];
                this.f1360o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f1359n & 7) == 5) {
                    iArr[0] = iArr[0] + this.f1360o.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i10 = iArr2[0] - iArr[0];
                i11 = iArr2[1] - iArr[1];
            }
            if ((this.f1359n & 5) == 5) {
                if (!z10) {
                    e10 = view.getWidth();
                    i12 = i10 - e10;
                }
                i12 = i10 + e10;
            } else {
                if (z10) {
                    e10 = view.getWidth();
                    i12 = i10 + e10;
                }
                i12 = i10 - e10;
            }
            q10.d(i12);
            q10.K(true);
            q10.j(i11);
        } else {
            if (this.f1363r) {
                q10.d(this.f1365t);
            }
            if (this.f1364s) {
                q10.j(this.f1366u);
            }
            q10.F(d());
        }
        this.f1354i.add(new C0013d(q10, gVar, this.f1362q));
        q10.show();
        ListView h10 = q10.h();
        h10.setOnKeyListener(this);
        if (c0013d == null && this.f1368w && gVar.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(f.g.f27565n, (ViewGroup) h10, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.getHeaderTitle());
            h10.addHeaderView(frameLayout, null, false);
            q10.show();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.f1354i.size() > 0 && ((C0013d) this.f1354i.get(0)).f1379a.a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(g gVar) {
        gVar.addMenuPresenter(this, this.f1347b);
        if (a()) {
            w(gVar);
        } else {
            this.f1353h.add(gVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.f1354i.size();
        if (size > 0) {
            C0013d[] c0013dArr = (C0013d[]) this.f1354i.toArray(new C0013d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                C0013d c0013d = c0013dArr[i10];
                if (c0013d.f1379a.a()) {
                    c0013d.f1379a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void f(View view) {
        if (this.f1360o != view) {
            this.f1360o = view;
            this.f1359n = androidx.core.view.o.b(this.f1358m, k0.E(view));
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView h() {
        if (this.f1354i.isEmpty()) {
            return null;
        }
        return ((C0013d) this.f1354i.get(r0.size() - 1)).a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void i(boolean z10) {
        this.f1367v = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void j(int i10) {
        if (this.f1358m != i10) {
            this.f1358m = i10;
            this.f1359n = androidx.core.view.o.b(i10, k0.E(this.f1360o));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void k(int i10) {
        this.f1363r = true;
        this.f1365t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void l(PopupWindow.OnDismissListener onDismissListener) {
        this.f1371z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void m(boolean z10) {
        this.f1368w = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void n(int i10) {
        this.f1364s = true;
        this.f1366u = i10;
    }

    @Override // androidx.appcompat.view.menu.m
    public void onCloseMenu(g gVar, boolean z10) {
        int r10 = r(gVar);
        if (r10 < 0) {
            return;
        }
        int i10 = r10 + 1;
        if (i10 < this.f1354i.size()) {
            ((C0013d) this.f1354i.get(i10)).f1380b.close(false);
        }
        C0013d c0013d = (C0013d) this.f1354i.remove(r10);
        c0013d.f1380b.removeMenuPresenter(this);
        if (this.A) {
            c0013d.f1379a.Q(null);
            c0013d.f1379a.C(0);
        }
        c0013d.f1379a.dismiss();
        int size = this.f1354i.size();
        this.f1362q = size > 0 ? ((C0013d) this.f1354i.get(size - 1)).f1381c : u();
        if (size != 0) {
            if (z10) {
                ((C0013d) this.f1354i.get(0)).f1380b.close(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.f1369x;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f1370y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f1370y.removeGlobalOnLayoutListener(this.f1355j);
            }
            this.f1370y = null;
        }
        this.f1361p.removeOnAttachStateChangeListener(this.f1356k);
        this.f1371z.onDismiss();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0013d c0013d;
        int size = this.f1354i.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                c0013d = null;
                break;
            }
            c0013d = (C0013d) this.f1354i.get(i10);
            if (!c0013d.f1379a.a()) {
                break;
            } else {
                i10++;
            }
        }
        if (c0013d != null) {
            c0013d.f1380b.close(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean onSubMenuSelected(r rVar) {
        for (C0013d c0013d : this.f1354i) {
            if (rVar == c0013d.f1380b) {
                c0013d.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        b(rVar);
        m.a aVar = this.f1369x;
        if (aVar != null) {
            aVar.a(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void setCallback(m.a aVar) {
        this.f1369x = aVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public void show() {
        if (a()) {
            return;
        }
        Iterator it = this.f1353h.iterator();
        while (it.hasNext()) {
            w((g) it.next());
        }
        this.f1353h.clear();
        View view = this.f1360o;
        this.f1361p = view;
        if (view != null) {
            boolean z10 = this.f1370y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f1370y = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1355j);
            }
            this.f1361p.addOnAttachStateChangeListener(this.f1356k);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void updateMenuView(boolean z10) {
        Iterator it = this.f1354i.iterator();
        while (it.hasNext()) {
            k.p(((C0013d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }
}
