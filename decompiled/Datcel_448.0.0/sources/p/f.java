package p;

import a7.C0363a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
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
import com.linn.datcel.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import l0.ViewOnAttachStateChangeListenerC0936T;
import q.C1136s0;
import q.C1149z;
import q.H0;
import q.I0;
import q.K0;

/* loaded from: classes.dex */
public final class f extends t implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A, reason: collision with root package name */
    public View f14774A;

    /* renamed from: B, reason: collision with root package name */
    public View f14775B;

    /* renamed from: C, reason: collision with root package name */
    public int f14776C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f14777D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f14778E;

    /* renamed from: F, reason: collision with root package name */
    public int f14779F;

    /* renamed from: G, reason: collision with root package name */
    public int f14780G;

    /* renamed from: I, reason: collision with root package name */
    public boolean f14782I;

    /* renamed from: J, reason: collision with root package name */
    public w f14783J;

    /* renamed from: K, reason: collision with root package name */
    public ViewTreeObserver f14784K;

    /* renamed from: L, reason: collision with root package name */
    public u f14785L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f14786M;

    /* renamed from: b, reason: collision with root package name */
    public final Context f14787b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14788c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14789d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14790e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f14791f;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f14792t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f14793u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1052d f14794v = new ViewTreeObserverOnGlobalLayoutListenerC1052d(this, 0);

    /* renamed from: w, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0936T f14795w = new ViewOnAttachStateChangeListenerC0936T(this, 2);

    /* renamed from: x, reason: collision with root package name */
    public final C0363a f14796x = new C0363a(this, 19);

    /* renamed from: y, reason: collision with root package name */
    public int f14797y = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f14798z = 0;

    /* renamed from: H, reason: collision with root package name */
    public boolean f14781H = false;

    public f(Context context, View view, int i9, boolean z8) {
        this.f14787b = context;
        this.f14774A = view;
        this.f14789d = i9;
        this.f14790e = z8;
        this.f14776C = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f14788c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f14791f = new Handler();
    }

    @Override // p.x
    public final void a(l lVar, boolean z8) {
        ArrayList arrayList = this.f14793u;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            } else if (lVar == ((e) arrayList.get(i9)).f14772b) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 < 0) {
            return;
        }
        int i10 = i9 + 1;
        if (i10 < arrayList.size()) {
            ((e) arrayList.get(i10)).f14772b.c(false);
        }
        e eVar = (e) arrayList.remove(i9);
        eVar.f14772b.r(this);
        boolean z9 = this.f14786M;
        K0 k02 = eVar.f14771a;
        if (z9) {
            H0.b(k02.f15139M, null);
            k02.f15139M.setAnimationStyle(0);
        }
        k02.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f14776C = ((e) arrayList.get(size2 - 1)).f14773c;
        } else {
            this.f14776C = this.f14774A.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z8) {
                ((e) arrayList.get(0)).f14772b.c(false);
                return;
            }
            return;
        }
        dismiss();
        w wVar = this.f14783J;
        if (wVar != null) {
            wVar.a(lVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f14784K;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f14784K.removeGlobalOnLayoutListener(this.f14794v);
            }
            this.f14784K = null;
        }
        this.f14775B.removeOnAttachStateChangeListener(this.f14795w);
        this.f14785L.onDismiss();
    }

    @Override // p.B
    public final boolean b() {
        ArrayList arrayList = this.f14793u;
        return arrayList.size() > 0 && ((e) arrayList.get(0)).f14771a.f15139M.isShowing();
    }

    @Override // p.B
    public final void c() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.f14792t;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((l) it.next());
        }
        arrayList.clear();
        View view = this.f14774A;
        this.f14775B = view;
        if (view != null) {
            boolean z8 = this.f14784K == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f14784K = viewTreeObserver;
            if (z8) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f14794v);
            }
            this.f14775B.addOnAttachStateChangeListener(this.f14795w);
        }
    }

    @Override // p.x
    public final void d() {
        Iterator it = this.f14793u.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((e) it.next()).f14771a.f15142c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((i) adapter).notifyDataSetChanged();
        }
    }

    @Override // p.B
    public final void dismiss() {
        ArrayList arrayList = this.f14793u;
        int size = arrayList.size();
        if (size > 0) {
            e[] eVarArr = (e[]) arrayList.toArray(new e[size]);
            for (int i9 = size - 1; i9 >= 0; i9--) {
                e eVar = eVarArr[i9];
                if (eVar.f14771a.f15139M.isShowing()) {
                    eVar.f14771a.dismiss();
                }
            }
        }
    }

    @Override // p.x
    public final boolean e(D d4) {
        Iterator it = this.f14793u.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (d4 == eVar.f14772b) {
                eVar.f14771a.f15142c.requestFocus();
                return true;
            }
        }
        if (!d4.hasVisibleItems()) {
            return false;
        }
        l(d4);
        w wVar = this.f14783J;
        if (wVar != null) {
            wVar.j(d4);
        }
        return true;
    }

    @Override // p.B
    public final C1136s0 f() {
        ArrayList arrayList = this.f14793u;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((e) arrayList.get(arrayList.size() - 1)).f14771a.f15142c;
    }

    @Override // p.x
    public final boolean i() {
        return false;
    }

    @Override // p.x
    public final void j(w wVar) {
        this.f14783J = wVar;
    }

    @Override // p.t
    public final void l(l lVar) {
        lVar.b(this, this.f14787b);
        if (b()) {
            v(lVar);
        } else {
            this.f14792t.add(lVar);
        }
    }

    @Override // p.t
    public final void n(View view) {
        if (this.f14774A != view) {
            this.f14774A = view;
            this.f14798z = Gravity.getAbsoluteGravity(this.f14797y, view.getLayoutDirection());
        }
    }

    @Override // p.t
    public final void o(boolean z8) {
        this.f14781H = z8;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        e eVar;
        ArrayList arrayList = this.f14793u;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                eVar = null;
                break;
            }
            eVar = (e) arrayList.get(i9);
            if (!eVar.f14771a.f15139M.isShowing()) {
                break;
            } else {
                i9++;
            }
        }
        if (eVar != null) {
            eVar.f14772b.c(false);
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
        if (this.f14797y != i9) {
            this.f14797y = i9;
            this.f14798z = Gravity.getAbsoluteGravity(i9, this.f14774A.getLayoutDirection());
        }
    }

    @Override // p.t
    public final void q(int i9) {
        this.f14777D = true;
        this.f14779F = i9;
    }

    @Override // p.t
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f14785L = (u) onDismissListener;
    }

    @Override // p.t
    public final void s(boolean z8) {
        this.f14782I = z8;
    }

    @Override // p.t
    public final void t(int i9) {
        this.f14778E = true;
        this.f14780G = i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0146, code lost:
    
        if (((r8.getWidth() + r11[0]) + r5) > r9.right) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0148, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014b, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0150, code lost:
    
        if ((r11[0] - r5) < 0) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(l lVar) {
        int i9;
        e eVar;
        View view;
        int i10;
        int i11;
        int i12;
        int width;
        MenuItem menuItem;
        i iVar;
        int i13;
        int firstVisiblePosition;
        Context context = this.f14787b;
        LayoutInflater from = LayoutInflater.from(context);
        i iVar2 = new i(lVar, from, this.f14790e, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.f14781H) {
            iVar2.f14809c = true;
        } else if (b()) {
            iVar2.f14809c = t.u(lVar);
        }
        int m = t.m(iVar2, context, this.f14788c);
        K0 k02 = new K0(context, null, this.f14789d);
        k02.P = this.f14796x;
        k02.f15129C = this;
        k02.f15139M.setOnDismissListener(this);
        k02.f15128B = this.f14774A;
        k02.f15151y = this.f14798z;
        k02.f15138L = true;
        k02.f15139M.setFocusable(true);
        k02.f15139M.setInputMethodMode(2);
        k02.p(iVar2);
        k02.r(m);
        k02.f15151y = this.f14798z;
        ArrayList arrayList = this.f14793u;
        if (arrayList.size() > 0) {
            eVar = (e) arrayList.get(arrayList.size() - 1);
            l lVar2 = eVar.f14772b;
            int size = lVar2.f14830f.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    menuItem = null;
                    break;
                }
                menuItem = lVar2.getItem(i14);
                if (menuItem.hasSubMenu() && lVar == menuItem.getSubMenu()) {
                    break;
                } else {
                    i14++;
                }
            }
            if (menuItem == null) {
                i9 = 1;
                view = null;
            } else {
                C1136s0 c1136s0 = eVar.f14771a.f15142c;
                ListAdapter adapter = c1136s0.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i13 = headerViewListAdapter.getHeadersCount();
                    iVar = (i) headerViewListAdapter.getWrappedAdapter();
                } else {
                    iVar = (i) adapter;
                    i13 = 0;
                }
                int count = iVar.getCount();
                i9 = 1;
                int i15 = 0;
                while (true) {
                    if (i15 >= count) {
                        i15 = -1;
                        break;
                    } else if (menuItem == iVar.getItem(i15)) {
                        break;
                    } else {
                        i15++;
                    }
                }
                if (i15 != -1 && (firstVisiblePosition = (i15 + i13) - c1136s0.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c1136s0.getChildCount()) {
                    view = c1136s0.getChildAt(firstVisiblePosition);
                }
            }
            if (view == null) {
                int i16 = Build.VERSION.SDK_INT;
                C1149z c1149z = k02.f15139M;
                if (i16 <= 28) {
                    Method method = K0.f15167Q;
                    if (method != null) {
                        try {
                            method.invoke(c1149z, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    I0.a(c1149z, false);
                }
                H0.a(k02.f15139M, null);
                C1136s0 c1136s02 = ((e) arrayList.get(arrayList.size() - 1)).f14771a.f15142c;
                int[] iArr = new int[2];
                c1136s02.getLocationOnScreen(iArr);
                Rect rect = new Rect();
                this.f14775B.getWindowVisibleDisplayFrame(rect);
                if (this.f14776C == i9) {
                }
                boolean z8 = i10 == 1;
                this.f14776C = i10;
                if (Build.VERSION.SDK_INT >= 26) {
                    k02.f15128B = view;
                    i12 = 0;
                    i11 = 0;
                } else {
                    int[] iArr2 = new int[2];
                    this.f14774A.getLocationOnScreen(iArr2);
                    int[] iArr3 = new int[2];
                    view.getLocationOnScreen(iArr3);
                    if ((this.f14798z & 7) == 5) {
                        iArr2[0] = this.f14774A.getWidth() + iArr2[0];
                        iArr3[0] = view.getWidth() + iArr3[0];
                    }
                    i11 = iArr3[0] - iArr2[0];
                    i12 = iArr3[1] - iArr2[1];
                }
                if ((this.f14798z & 5) != 5) {
                    if (z8) {
                        width = i11 + view.getWidth();
                        k02.f15145f = width;
                        k02.f15150x = true;
                        k02.f15149w = true;
                        k02.i(i12);
                    }
                    width = i11 - m;
                    k02.f15145f = width;
                    k02.f15150x = true;
                    k02.f15149w = true;
                    k02.i(i12);
                } else if (z8) {
                    width = i11 + m;
                    k02.f15145f = width;
                    k02.f15150x = true;
                    k02.f15149w = true;
                    k02.i(i12);
                } else {
                    m = view.getWidth();
                    width = i11 - m;
                    k02.f15145f = width;
                    k02.f15150x = true;
                    k02.f15149w = true;
                    k02.i(i12);
                }
            } else {
                if (this.f14777D) {
                    k02.f15145f = this.f14779F;
                }
                if (this.f14778E) {
                    k02.i(this.f14780G);
                }
                Rect rect2 = this.f14879a;
                k02.f15137K = rect2 != null ? new Rect(rect2) : null;
            }
            arrayList.add(new e(k02, lVar, this.f14776C));
            k02.c();
            C1136s0 c1136s03 = k02.f15142c;
            c1136s03.setOnKeyListener(this);
            if (eVar == null || !this.f14782I || lVar.f14837z == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1136s03, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(lVar.f14837z);
            c1136s03.addHeaderView(frameLayout, null, false);
            k02.c();
            return;
        }
        i9 = 1;
        eVar = null;
        view = null;
        if (view == null) {
        }
        arrayList.add(new e(k02, lVar, this.f14776C));
        k02.c();
        C1136s0 c1136s032 = k02.f15142c;
        c1136s032.setOnKeyListener(this);
        if (eVar == null) {
        }
    }
}
