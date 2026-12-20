package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import p253q.C3173s;
import p253q.K;
import p253q.Q;
import p253q.S;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p237p.d implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f11056A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f11057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f11062g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f11070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f11071p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11073r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11074s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11075t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11076u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f11078w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j.a f11079x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewTreeObserver f11080y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public i.a f11081z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f11063h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f11064i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f11065j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0155b f11066k = new ViewOnAttachStateChangeListenerC0155b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f11067l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11068m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11069n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11077v = false;

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            b bVar = b.this;
            if (bVar.a()) {
                ArrayList arrayList = bVar.f11064i;
                if (arrayList.size() <= 0 || ((d) arrayList.get(0)).f11085a.f34672y) {
                    return;
                }
                View view = bVar.f11071p;
                if (view == null || !view.isShown()) {
                    bVar.dismiss();
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f11085a.show();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    public class ViewOnAttachStateChangeListenerC0155b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0155b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            b bVar = b.this;
            ViewTreeObserver viewTreeObserver = bVar.f11080y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    bVar.f11080y = view.getViewTreeObserver();
                }
                bVar.f11080y.removeGlobalOnLayoutListener(bVar.f11065j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    public class c implements Q {
        public c() {
        }

        @Override // p253q.Q
        public final void c(@NonNull f fVar, @NonNull h hVar) {
            b bVar = b.this;
            bVar.f11062g.removeCallbacksAndMessages(null);
            ArrayList arrayList = bVar.f11064i;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (fVar == ((d) arrayList.get(i10)).f11086b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            bVar.f11062g.postAtTime(new androidx.appcompat.view.menu.c(this, i11 < arrayList.size() ? (d) arrayList.get(i11) : null, hVar, fVar), fVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // p253q.Q
        public final void n(@NonNull f fVar, @NonNull h hVar) {
            b.this.f11062g.removeCallbacksAndMessages(fVar);
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S f11085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f11086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11087c;

        public d(@NonNull S s10, @NonNull f fVar, int i10) {
            this.f11085a = s10;
            this.f11086b = fVar;
            this.f11087c = i10;
        }
    }

    public b(@NonNull Context context, @NonNull View view, int i10, int i11, boolean z10) {
        this.f11057b = context;
        this.f11070o = view;
        this.f11059d = i10;
        this.f11060e = i11;
        this.f11061f = z10;
        this.f11072q = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f11058c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f11062g = new Handler();
    }

    @Override // p237p.f
    public final boolean a() {
        ArrayList arrayList = this.f11064i;
        return arrayList.size() > 0 && ((d) arrayList.get(0)).f11085a.f34673z.isShowing();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void b(f fVar, boolean z10) {
        ArrayList arrayList = this.f11064i;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (fVar == ((d) arrayList.get(i10)).f11086b) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            return;
        }
        int i11 = i10 + 1;
        if (i11 < arrayList.size()) {
            ((d) arrayList.get(i11)).f11086b.c(false);
        }
        d dVar = (d) arrayList.remove(i10);
        dVar.f11086b.r(this);
        boolean z11 = this.f11056A;
        S s10 = dVar.f11085a;
        if (z11) {
            S.a.b(s10.f34673z, null);
            s10.f34673z.setAnimationStyle(0);
        }
        s10.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f11072q = ((d) arrayList.get(size2 - 1)).f11087c;
        } else {
            this.f11072q = this.f11070o.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z10) {
                ((d) arrayList.get(0)).f11086b.c(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f11079x;
        if (aVar != null) {
            aVar.b(fVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f11080y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f11080y.removeGlobalOnLayoutListener(this.f11065j);
            }
            this.f11080y = null;
        }
        this.f11071p.removeOnAttachStateChangeListener(this.f11066k);
        this.f11081z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(boolean z10) {
        Iterator it = this.f11064i.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).f11085a.f34650c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((e) adapter).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // p237p.f
    public final void dismiss() {
        ArrayList arrayList = this.f11064i;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f11085a.f34673z.isShowing()) {
                    dVar.f11085a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(j.a aVar) {
        this.f11079x = aVar;
    }

    @Override // p237p.f
    public final K h() {
        ArrayList arrayList = this.f11064i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) arrayList.get(arrayList.size() - 1)).f11085a.f34650c;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean i(m mVar) {
        for (d dVar : this.f11064i) {
            if (mVar == dVar.f11086b) {
                dVar.f11085a.f34650c.requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        k(mVar);
        j.a aVar = this.f11079x;
        if (aVar != null) {
            aVar.c(mVar);
        }
        return true;
    }

    @Override // p237p.d
    public final void k(f fVar) {
        fVar.b(this, this.f11057b);
        if (a()) {
            u(fVar);
        } else {
            this.f11063h.add(fVar);
        }
    }

    @Override // p237p.d
    public final void m(@NonNull View view) {
        if (this.f11070o != view) {
            this.f11070o = view;
            this.f11069n = Gravity.getAbsoluteGravity(this.f11068m, view.getLayoutDirection());
        }
    }

    @Override // p237p.d
    public final void n(boolean z10) {
        this.f11077v = z10;
    }

    @Override // p237p.d
    public final void o(int i10) {
        if (this.f11068m != i10) {
            this.f11068m = i10;
            this.f11069n = Gravity.getAbsoluteGravity(i10, this.f11070o.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f11064i;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i10);
            if (!dVar.f11085a.f34673z.isShowing()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f11086b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p237p.d
    public final void p(int i10) {
        this.f11073r = true;
        this.f11075t = i10;
    }

    @Override // p237p.d
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.f11081z = (i.a) onDismissListener;
    }

    @Override // p237p.d
    public final void r(boolean z10) {
        this.f11078w = z10;
    }

    @Override // p237p.d
    public final void s(int i10) {
        this.f11074s = true;
        this.f11076u = i10;
    }

    @Override // p237p.f
    public final void show() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.f11063h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((f) it.next());
        }
        arrayList.clear();
        View view = this.f11070o;
        this.f11071p = view;
        if (view != null) {
            boolean z10 = this.f11080y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f11080y = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f11065j);
            }
            this.f11071p.addOnAttachStateChangeListener(this.f11066k);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:53:0x0109  */
    /* JADX WARN: Code duplicated, block: B:56:0x0137  */
    /* JADX WARN: Code duplicated, block: B:58:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x0149  */
    /* JADX WARN: Code duplicated, block: B:64:0x0151  */
    /* JADX WARN: Code duplicated, block: B:65:0x0153  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0161  */
    /* JADX WARN: Code duplicated, block: B:71:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x016a  */
    /* JADX WARN: Code duplicated, block: B:73:0x016f  */
    /* JADX WARN: Code duplicated, block: B:75:0x017c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:80:0x0188  */
    /* JADX WARN: Code duplicated, block: B:83:0x0191  */
    /* JADX WARN: Code duplicated, block: B:84:0x0197  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void u(@NonNull f fVar) {
        d dVar;
        View childAt;
        Rect rect;
        Rect rect2;
        int i10;
        C3173s c3173s;
        K k10;
        int[] iArr;
        Rect rect3;
        int i11;
        int i12;
        boolean z10;
        Method method;
        MenuItem item;
        e eVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f11057b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        e eVar2 = new e(fVar, layoutInflaterFrom, this.f11061f, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.f11077v) {
            eVar2.f11104c = true;
        } else if (a()) {
            eVar2.f11104c = p237p.d.t(fVar);
        }
        int iL = p237p.d.l(eVar2, context, this.f11058c);
        S s10 = new S(context, null, this.f11059d, this.f11060e);
        s10.f34680C = this.f11067l;
        s10.f34663p = this;
        s10.f34673z.setOnDismissListener(this);
        s10.f34662o = this.f11070o;
        s10.f34659l = this.f11069n;
        s10.f34672y = true;
        s10.f34673z.setFocusable(true);
        s10.f34673z.setInputMethodMode(2);
        s10.o(eVar2);
        s10.q(iL);
        s10.f34659l = this.f11069n;
        ArrayList arrayList = this.f11064i;
        if (arrayList.size() > 0) {
            dVar = (d) arrayList.get(arrayList.size() - 1);
            f fVar2 = dVar.f11086b;
            int size = fVar2.f11114f.size();
            int i13 = 0;
            while (true) {
                if (i13 >= size) {
                    item = null;
                    break;
                }
                item = fVar2.getItem(i13);
                if (item.hasSubMenu() && fVar == item.getSubMenu()) {
                    break;
                } else {
                    i13++;
                }
            }
            if (item == null) {
                childAt = null;
            } else {
                K k11 = dVar.f11085a.f34650c;
                ListAdapter adapter = k11.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    eVar = (e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eVar = (e) adapter;
                    headersCount = 0;
                }
                int count = eVar.getCount();
                int i14 = 0;
                while (true) {
                    if (i14 >= count) {
                        i14 = -1;
                        break;
                    } else if (item == eVar.getItem(i14)) {
                        break;
                    } else {
                        i14++;
                    }
                }
                if (i14 != -1 && (firstVisiblePosition = (i14 + headersCount) - k11.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < k11.getChildCount()) {
                    childAt = k11.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                i10 = Build.VERSION.SDK_INT;
                c3173s = s10.f34673z;
                if (i10 <= 28) {
                    method = S.f34679D;
                    if (method != null) {
                        try {
                            method.invoke(c3173s, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    S.b.a(c3173s, false);
                }
                S.a.a(s10.f34673z, null);
                k10 = ((d) arrayList.get(arrayList.size() - 1)).f11085a.f34650c;
                iArr = new int[2];
                k10.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.f11071p.getWindowVisibleDisplayFrame(rect3);
                if (this.f11072q == 1) {
                    if (k10.getWidth() + iArr[0] + iL > rect3.right) {
                        i12 = 0;
                        i11 = 1;
                    } else {
                        i11 = 1;
                        i12 = 1;
                    }
                } else if (iArr[0] - iL < 0) {
                    i11 = 1;
                    i12 = 1;
                } else {
                    i12 = 0;
                    i11 = 1;
                }
                if (i12 == i11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f11072q = i12;
                s10.f34662o = childAt;
                if ((this.f11069n & 5) == 5) {
                    if (!z10) {
                        iL = 0 - childAt.getWidth();
                    }
                } else if (z10) {
                    iL = childAt.getWidth();
                } else {
                    iL = 0 - iL;
                }
                s10.f34653f = iL;
                s10.f34658k = true;
                s10.f34657j = true;
                s10.j(0);
            } else {
                if (this.f11073r) {
                    s10.f34653f = this.f11075t;
                }
                if (this.f11074s) {
                    s10.j(this.f11076u);
                }
                rect = this.f34160a;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                s10.f34671x = rect2;
            }
            arrayList.add(new d(s10, fVar, this.f11072q));
            s10.show();
            K k12 = s10.f34650c;
            k12.setOnKeyListener(this);
            if (dVar == null || !this.f11078w || fVar.f11121m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) k12, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(fVar.f11121m);
            k12.addHeaderView(frameLayout, null, false);
            s10.show();
            return;
        }
        dVar = null;
        childAt = null;
        if (childAt != null) {
            i10 = Build.VERSION.SDK_INT;
            c3173s = s10.f34673z;
            if (i10 <= 28) {
                method = S.f34679D;
                if (method != null) {
                    method.invoke(c3173s, Boolean.FALSE);
                }
            } else {
                S.b.a(c3173s, false);
            }
            S.a.a(s10.f34673z, null);
            k10 = ((d) arrayList.get(arrayList.size() - 1)).f11085a.f34650c;
            iArr = new int[2];
            k10.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.f11071p.getWindowVisibleDisplayFrame(rect3);
            if (this.f11072q == 1) {
                if (k10.getWidth() + iArr[0] + iL > rect3.right) {
                    i12 = 0;
                    i11 = 1;
                } else {
                    i11 = 1;
                    i12 = 1;
                }
            } else if (iArr[0] - iL < 0) {
                i11 = 1;
                i12 = 1;
            } else {
                i12 = 0;
                i11 = 1;
            }
            if (i12 == i11) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f11072q = i12;
            s10.f34662o = childAt;
            if ((this.f11069n & 5) == 5) {
                if (!z10) {
                    iL = 0 - childAt.getWidth();
                }
            } else if (z10) {
                iL = childAt.getWidth();
            } else {
                iL = 0 - iL;
            }
            s10.f34653f = iL;
            s10.f34658k = true;
            s10.f34657j = true;
            s10.j(0);
        } else {
            if (this.f11073r) {
                s10.f34653f = this.f11075t;
            }
            if (this.f11074s) {
                s10.j(this.f11076u);
            }
            rect = this.f34160a;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            s10.f34671x = rect2;
        }
        arrayList.add(new d(s10, fVar, this.f11072q));
        s10.show();
        K k13 = s10.f34650c;
        k13.setOnKeyListener(this);
        if (dVar == null) {
        }
    }
}
