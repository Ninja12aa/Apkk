package m;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import mx.kelder.R;
import n.AbstractC1600f0;
import n.i0;

/* renamed from: m.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1567f extends AbstractC1572k implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: T, reason: collision with root package name */
    public final Context f10755T;

    /* renamed from: U, reason: collision with root package name */
    public final int f10756U;

    /* renamed from: V, reason: collision with root package name */
    public final int f10757V;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f10758W;

    /* renamed from: X, reason: collision with root package name */
    public final Handler f10759X;

    /* renamed from: a0, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1564c f10762a0;

    /* renamed from: b0, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC1565d f10763b0;

    /* renamed from: f0, reason: collision with root package name */
    public View f10767f0;

    /* renamed from: g0, reason: collision with root package name */
    public View f10768g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f10769h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f10770i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f10771j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f10772k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f10773l0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f10774n0;

    /* renamed from: o0, reason: collision with root package name */
    public InterfaceC1575n f10775o0;
    public ViewTreeObserver p0;
    public C1573l q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f10776r0;

    /* renamed from: Y, reason: collision with root package name */
    public final ArrayList f10760Y = new ArrayList();

    /* renamed from: Z, reason: collision with root package name */
    public final ArrayList f10761Z = new ArrayList();

    /* renamed from: c0, reason: collision with root package name */
    public final i1.n f10764c0 = new i1.n(6, this);

    /* renamed from: d0, reason: collision with root package name */
    public int f10765d0 = 0;

    /* renamed from: e0, reason: collision with root package name */
    public int f10766e0 = 0;
    public boolean m0 = false;

    public ViewOnKeyListenerC1567f(Context context, View view, int i5, boolean z2) {
        int i6 = 0;
        this.f10762a0 = new ViewTreeObserverOnGlobalLayoutListenerC1564c(this, i6);
        this.f10763b0 = new ViewOnAttachStateChangeListenerC1565d(this, i6);
        this.f10755T = context;
        this.f10767f0 = view;
        this.f10757V = i5;
        this.f10758W = z2;
        this.f10769h0 = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f10756U = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f10759X = new Handler();
    }

    @Override // m.InterfaceC1576o
    public final void a(MenuC1570i menuC1570i, boolean z2) {
        ArrayList arrayList = this.f10761Z;
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (menuC1570i == ((C1566e) arrayList.get(i5)).f10753b) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 < 0) {
            return;
        }
        int i6 = i5 + 1;
        if (i6 < arrayList.size()) {
            ((C1566e) arrayList.get(i6)).f10753b.c(false);
        }
        C1566e c1566e = (C1566e) arrayList.remove(i5);
        CopyOnWriteArrayList copyOnWriteArrayList = c1566e.f10753b.f10800r;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1576o interfaceC1576o = (InterfaceC1576o) weakReference.get();
            if (interfaceC1576o == null || interfaceC1576o == this) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        boolean z6 = this.f10776r0;
        i0 i0Var = c1566e.f10752a;
        if (z6) {
            AbstractC1600f0.b(i0Var.f11132n0, null);
            i0Var.f11132n0.setAnimationStyle(0);
        }
        i0Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f10769h0 = ((C1566e) arrayList.get(size2 - 1)).f10754c;
        } else {
            this.f10769h0 = this.f10767f0.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z2) {
                ((C1566e) arrayList.get(0)).f10753b.c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC1575n interfaceC1575n = this.f10775o0;
        if (interfaceC1575n != null) {
            interfaceC1575n.a(menuC1570i, true);
        }
        ViewTreeObserver viewTreeObserver = this.p0;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.p0.removeGlobalOnLayoutListener(this.f10762a0);
            }
            this.p0 = null;
        }
        this.f10768g0.removeOnAttachStateChangeListener(this.f10763b0);
        this.q0.onDismiss();
    }

    @Override // m.InterfaceC1576o
    public final void b() {
        Iterator it = this.f10761Z.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C1566e) it.next()).f10752a.f11114U.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C1568g) adapter).notifyDataSetChanged();
        }
    }

    @Override // m.InterfaceC1578q
    public final ListView c() {
        ArrayList arrayList = this.f10761Z;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C1566e) arrayList.get(arrayList.size() - 1)).f10752a.f11114U;
    }

    @Override // m.InterfaceC1578q
    public final void dismiss() {
        ArrayList arrayList = this.f10761Z;
        int size = arrayList.size();
        if (size > 0) {
            C1566e[] c1566eArr = (C1566e[]) arrayList.toArray(new C1566e[size]);
            for (int i5 = size - 1; i5 >= 0; i5--) {
                C1566e c1566e = c1566eArr[i5];
                if (c1566e.f10752a.f11132n0.isShowing()) {
                    c1566e.f10752a.dismiss();
                }
            }
        }
    }

    @Override // m.InterfaceC1576o
    public final boolean f() {
        return false;
    }

    @Override // m.InterfaceC1576o
    public final boolean g(s sVar) {
        Iterator it = this.f10761Z.iterator();
        while (it.hasNext()) {
            C1566e c1566e = (C1566e) it.next();
            if (sVar == c1566e.f10753b) {
                c1566e.f10752a.f11114U.requestFocus();
                return true;
            }
        }
        if (!sVar.hasVisibleItems()) {
            return false;
        }
        k(sVar);
        InterfaceC1575n interfaceC1575n = this.f10775o0;
        if (interfaceC1575n != null) {
            interfaceC1575n.e(sVar);
        }
        return true;
    }

    @Override // m.InterfaceC1578q
    public final boolean h() {
        ArrayList arrayList = this.f10761Z;
        return arrayList.size() > 0 && ((C1566e) arrayList.get(0)).f10752a.f11132n0.isShowing();
    }

    @Override // m.InterfaceC1576o
    public final void i(InterfaceC1575n interfaceC1575n) {
        this.f10775o0 = interfaceC1575n;
    }

    @Override // m.AbstractC1572k
    public final void k(MenuC1570i menuC1570i) {
        menuC1570i.b(this, this.f10755T);
        if (h()) {
            u(menuC1570i);
        } else {
            this.f10760Y.add(menuC1570i);
        }
    }

    @Override // m.AbstractC1572k
    public final void m(View view) {
        if (this.f10767f0 != view) {
            this.f10767f0 = view;
            this.f10766e0 = Gravity.getAbsoluteGravity(this.f10765d0, view.getLayoutDirection());
        }
    }

    @Override // m.AbstractC1572k
    public final void n(boolean z2) {
        this.m0 = z2;
    }

    @Override // m.AbstractC1572k
    public final void o(int i5) {
        if (this.f10765d0 != i5) {
            this.f10765d0 = i5;
            this.f10766e0 = Gravity.getAbsoluteGravity(i5, this.f10767f0.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C1566e c1566e;
        ArrayList arrayList = this.f10761Z;
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                c1566e = null;
                break;
            }
            c1566e = (C1566e) arrayList.get(i5);
            if (!c1566e.f10752a.f11132n0.isShowing()) {
                break;
            } else {
                i5++;
            }
        }
        if (c1566e != null) {
            c1566e.f10753b.c(false);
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
        this.f10770i0 = true;
        this.f10772k0 = i5;
    }

    @Override // m.AbstractC1572k
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.q0 = (C1573l) onDismissListener;
    }

    @Override // m.AbstractC1572k
    public final void r(boolean z2) {
        this.f10774n0 = z2;
    }

    @Override // m.AbstractC1572k
    public final void s(int i5) {
        this.f10771j0 = true;
        this.f10773l0 = i5;
    }

    @Override // m.InterfaceC1578q
    public final void show() {
        if (h()) {
            return;
        }
        ArrayList arrayList = this.f10760Y;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((MenuC1570i) it.next());
        }
        arrayList.clear();
        View view = this.f10767f0;
        this.f10768g0 = view;
        if (view != null) {
            boolean z2 = this.p0 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.p0 = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f10762a0);
            }
            this.f10768g0.addOnAttachStateChangeListener(this.f10763b0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0158, code lost:
    
        if (((r8.getWidth() + r11[0]) + r5) > r9.right) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x015a, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x015d, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0162, code lost:
    
        if ((r11[0] - r5) < 0) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(m.MenuC1570i r18) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.ViewOnKeyListenerC1567f.u(m.i):void");
    }
}
