package m;

import B0.d0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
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
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.github.dart_lang.jni.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import n.AbstractC1416d0;
import n.AbstractC1420f0;
import n.AbstractC1422g0;
import n.C1424h0;
import n.C1426i0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends j implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: L, reason: collision with root package name */
    public final Context f11593L;

    /* renamed from: M, reason: collision with root package name */
    public final int f11594M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f11595Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f11596X;

    /* renamed from: Y, reason: collision with root package name */
    public final Handler f11597Y;

    /* renamed from: g0, reason: collision with root package name */
    public View f11605g0;
    public View h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f11606i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f11607j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f11608k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f11609l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f11610m0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f11612o0;

    /* renamed from: p0, reason: collision with root package name */
    public m f11613p0;

    /* renamed from: q0, reason: collision with root package name */
    public ViewTreeObserver f11614q0;

    /* renamed from: r0, reason: collision with root package name */
    public PopupWindow.OnDismissListener f11615r0;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f11616s0;

    /* renamed from: Z, reason: collision with root package name */
    public final ArrayList f11598Z = new ArrayList();

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f11599a0 = new ArrayList();

    /* renamed from: b0, reason: collision with root package name */
    public final c f11600b0 = new c(this, 0);

    /* renamed from: c0, reason: collision with root package name */
    public final d0 f11601c0 = new d0(2, this);

    /* renamed from: d0, reason: collision with root package name */
    public final io.flutter.plugin.editing.a f11602d0 = new io.flutter.plugin.editing.a(7, this);

    /* renamed from: e0, reason: collision with root package name */
    public int f11603e0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public int f11604f0 = 0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f11611n0 = false;

    public e(Context context, View view, int i6, boolean z3) {
        this.f11593L = context;
        this.f11605g0 = view;
        this.f11595Q = i6;
        this.f11596X = z3;
        this.f11606i0 = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f11594M = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f11597Y = new Handler();
    }

    @Override // m.p
    public final void a() {
        boolean z3;
        if (!i()) {
            ArrayList arrayList = this.f11598Z;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                u((h) it.next());
            }
            arrayList.clear();
            View view = this.f11605g0;
            this.h0 = view;
            if (view != null) {
                if (this.f11614q0 == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f11614q0 = viewTreeObserver;
                if (z3) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f11600b0);
                }
                this.h0.addOnAttachStateChangeListener(this.f11601c0);
            }
        }
    }

    @Override // m.n
    public final void b(h hVar, boolean z3) {
        int i6;
        ArrayList arrayList = this.f11599a0;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 < size) {
                if (hVar == ((d) arrayList.get(i7)).f11591b) {
                    break;
                } else {
                    i7++;
                }
            } else {
                i7 = -1;
                break;
            }
        }
        if (i7 >= 0) {
            int i8 = i7 + 1;
            if (i8 < arrayList.size()) {
                ((d) arrayList.get(i8)).f11591b.c(false);
            }
            d dVar = (d) arrayList.remove(i7);
            h hVar2 = dVar.f11591b;
            C1426i0 c1426i0 = dVar.f11590a;
            n.r rVar = c1426i0.f11931o0;
            CopyOnWriteArrayList copyOnWriteArrayList = hVar2.f11640r;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                n nVar = (n) weakReference.get();
                if (nVar == null || nVar == this) {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            if (this.f11616s0) {
                AbstractC1420f0.b(rVar, null);
                rVar.setAnimationStyle(0);
            }
            c1426i0.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.f11606i0 = ((d) arrayList.get(size2 - 1)).f11592c;
            } else {
                if (this.f11605g0.getLayoutDirection() == 1) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
                this.f11606i0 = i6;
            }
            if (size2 == 0) {
                dismiss();
                m mVar = this.f11613p0;
                if (mVar != null) {
                    mVar.b(hVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f11614q0;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f11614q0.removeGlobalOnLayoutListener(this.f11600b0);
                    }
                    this.f11614q0 = null;
                }
                this.h0.removeOnAttachStateChangeListener(this.f11601c0);
                this.f11615r0.onDismiss();
                return;
            }
            if (z3) {
                ((d) arrayList.get(0)).f11591b.c(false);
            }
        }
    }

    @Override // m.n
    public final void c() {
        Iterator it = this.f11599a0.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).f11590a.f11913M.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((f) adapter).notifyDataSetChanged();
        }
    }

    @Override // m.p
    public final ListView d() {
        ArrayList arrayList = this.f11599a0;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) arrayList.get(arrayList.size() - 1)).f11590a.f11913M;
    }

    @Override // m.p
    public final void dismiss() {
        ArrayList arrayList = this.f11599a0;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                d dVar = dVarArr[i6];
                if (dVar.f11590a.f11931o0.isShowing()) {
                    dVar.f11590a.dismiss();
                }
            }
        }
    }

    @Override // m.n
    public final boolean g() {
        return false;
    }

    @Override // m.n
    public final boolean h(r rVar) {
        Iterator it = this.f11599a0.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (rVar == dVar.f11591b) {
                dVar.f11590a.f11913M.requestFocus();
                return true;
            }
        }
        if (rVar.hasVisibleItems()) {
            l(rVar);
            m mVar = this.f11613p0;
            if (mVar != null) {
                mVar.y(rVar);
            }
            return true;
        }
        return false;
    }

    @Override // m.p
    public final boolean i() {
        ArrayList arrayList = this.f11599a0;
        if (arrayList.size() <= 0 || !((d) arrayList.get(0)).f11590a.f11931o0.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // m.n
    public final void j(m mVar) {
        this.f11613p0 = mVar;
    }

    @Override // m.j
    public final void l(h hVar) {
        hVar.b(this, this.f11593L);
        if (i()) {
            u(hVar);
        } else {
            this.f11598Z.add(hVar);
        }
    }

    @Override // m.j
    public final void n(View view) {
        if (this.f11605g0 != view) {
            this.f11605g0 = view;
            this.f11604f0 = Gravity.getAbsoluteGravity(this.f11603e0, view.getLayoutDirection());
        }
    }

    @Override // m.j
    public final void o(boolean z3) {
        this.f11611n0 = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f11599a0;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                dVar = (d) arrayList.get(i6);
                if (!dVar.f11590a.f11931o0.isShowing()) {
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
            dVar.f11591b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i6 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // m.j
    public final void p(int i6) {
        if (this.f11603e0 != i6) {
            this.f11603e0 = i6;
            this.f11604f0 = Gravity.getAbsoluteGravity(i6, this.f11605g0.getLayoutDirection());
        }
    }

    @Override // m.j
    public final void q(int i6) {
        this.f11607j0 = true;
        this.f11609l0 = i6;
    }

    @Override // m.j
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f11615r0 = onDismissListener;
    }

    @Override // m.j
    public final void s(boolean z3) {
        this.f11612o0 = z3;
    }

    @Override // m.j
    public final void t(int i6) {
        this.f11608k0 = true;
        this.f11610m0 = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0173, code lost:
    
        if (((r9.getWidth() + r11[0]) + r5) > r10.right) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0175, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0178, code lost:
    
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x017d, code lost:
    
        if ((r11[0] - r5) < 0) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e8  */
    /* JADX WARN: Type inference failed for: r8v3, types: [n.i0, n.d0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(h hVar) {
        boolean z3;
        int i6;
        d dVar;
        View view;
        Rect rect;
        int i7;
        boolean z4;
        int i8;
        int i9;
        int width;
        MenuItem menuItem;
        f fVar;
        int i10;
        int firstVisiblePosition;
        Context context = this.f11593L;
        LayoutInflater from = LayoutInflater.from(context);
        f fVar2 = new f(hVar, from, this.f11596X, R.layout.abc_cascading_menu_item_layout);
        if (!i() && this.f11611n0) {
            fVar2.f11619c = true;
        } else if (i()) {
            int size = hVar.f11629f.size();
            int i11 = 0;
            while (true) {
                if (i11 < size) {
                    MenuItem item = hVar.getItem(i11);
                    if (item.isVisible() && item.getIcon() != null) {
                        z3 = true;
                        break;
                    }
                    i11++;
                } else {
                    z3 = false;
                    break;
                }
            }
            fVar2.f11619c = z3;
        }
        int m6 = j.m(fVar2, context, this.f11594M);
        ?? abstractC1416d0 = new AbstractC1416d0(context, this.f11595Q);
        abstractC1416d0.f11941r0 = this.f11602d0;
        abstractC1416d0.f11923f0 = this;
        abstractC1416d0.f11931o0.setOnDismissListener(this);
        abstractC1416d0.f11922e0 = this.f11605g0;
        abstractC1416d0.f11920c0 = this.f11604f0;
        abstractC1416d0.f11930n0 = true;
        abstractC1416d0.f11931o0.setFocusable(true);
        abstractC1416d0.f11931o0.setInputMethodMode(2);
        abstractC1416d0.b(fVar2);
        Drawable background = abstractC1416d0.f11931o0.getBackground();
        if (background != null) {
            Rect rect2 = abstractC1416d0.f11928l0;
            background.getPadding(rect2);
            abstractC1416d0.f11914Q = rect2.left + rect2.right + m6;
        } else {
            abstractC1416d0.f11914Q = m6;
        }
        abstractC1416d0.f11920c0 = this.f11604f0;
        ArrayList arrayList = this.f11599a0;
        if (arrayList.size() > 0) {
            dVar = (d) arrayList.get(arrayList.size() - 1);
            h hVar2 = dVar.f11591b;
            int size2 = hVar2.f11629f.size();
            int i12 = 0;
            while (true) {
                if (i12 < size2) {
                    menuItem = hVar2.getItem(i12);
                    if (menuItem.hasSubMenu() && hVar == menuItem.getSubMenu()) {
                        break;
                    } else {
                        i12++;
                    }
                } else {
                    menuItem = null;
                    break;
                }
            }
            if (menuItem == null) {
                i6 = 1;
            } else {
                C1424h0 c1424h0 = dVar.f11590a.f11913M;
                ListAdapter adapter = c1424h0.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i10 = headerViewListAdapter.getHeadersCount();
                    fVar = (f) headerViewListAdapter.getWrappedAdapter();
                } else {
                    fVar = (f) adapter;
                    i10 = 0;
                }
                int count = fVar.getCount();
                i6 = 1;
                int i13 = 0;
                while (true) {
                    if (i13 < count) {
                        if (menuItem == fVar.getItem(i13)) {
                            break;
                        } else {
                            i13++;
                        }
                    } else {
                        i13 = -1;
                        break;
                    }
                }
                if (i13 != -1 && (firstVisiblePosition = (i13 + i10) - c1424h0.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c1424h0.getChildCount()) {
                    view = c1424h0.getChildAt(firstVisiblePosition);
                    if (view == null) {
                        int i14 = Build.VERSION.SDK_INT;
                        n.r rVar = abstractC1416d0.f11931o0;
                        if (i14 <= 28) {
                            Method method = C1426i0.f11940s0;
                            if (method != null) {
                                try {
                                    method.invoke(rVar, Boolean.FALSE);
                                } catch (Exception unused) {
                                    Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                                }
                            }
                        } else {
                            AbstractC1422g0.a(rVar, false);
                        }
                        AbstractC1420f0.a(abstractC1416d0.f11931o0, null);
                        C1424h0 c1424h02 = ((d) arrayList.get(arrayList.size() - 1)).f11590a.f11913M;
                        int[] iArr = new int[2];
                        c1424h02.getLocationOnScreen(iArr);
                        Rect rect3 = new Rect();
                        this.h0.getWindowVisibleDisplayFrame(rect3);
                        if (this.f11606i0 == i6) {
                        }
                        if (i7 == 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        this.f11606i0 = i7;
                        if (Build.VERSION.SDK_INT >= 26) {
                            abstractC1416d0.f11922e0 = view;
                            i9 = 0;
                            i8 = 0;
                        } else {
                            int[] iArr2 = new int[2];
                            this.f11605g0.getLocationOnScreen(iArr2);
                            int[] iArr3 = new int[2];
                            view.getLocationOnScreen(iArr3);
                            if ((this.f11604f0 & 7) == 5) {
                                iArr2[0] = this.f11605g0.getWidth() + iArr2[0];
                                iArr3[0] = view.getWidth() + iArr3[0];
                            }
                            i8 = iArr3[0] - iArr2[0];
                            i9 = iArr3[1] - iArr2[1];
                        }
                        if ((this.f11604f0 & 5) == 5) {
                            if (z4) {
                                width = i8 + m6;
                                abstractC1416d0.f11915X = width;
                                abstractC1416d0.f11919b0 = true;
                                abstractC1416d0.f11918a0 = true;
                                abstractC1416d0.f11916Y = i9;
                                abstractC1416d0.f11917Z = true;
                            } else {
                                m6 = view.getWidth();
                                width = i8 - m6;
                                abstractC1416d0.f11915X = width;
                                abstractC1416d0.f11919b0 = true;
                                abstractC1416d0.f11918a0 = true;
                                abstractC1416d0.f11916Y = i9;
                                abstractC1416d0.f11917Z = true;
                            }
                        } else {
                            if (z4) {
                                width = i8 + view.getWidth();
                                abstractC1416d0.f11915X = width;
                                abstractC1416d0.f11919b0 = true;
                                abstractC1416d0.f11918a0 = true;
                                abstractC1416d0.f11916Y = i9;
                                abstractC1416d0.f11917Z = true;
                            }
                            width = i8 - m6;
                            abstractC1416d0.f11915X = width;
                            abstractC1416d0.f11919b0 = true;
                            abstractC1416d0.f11918a0 = true;
                            abstractC1416d0.f11916Y = i9;
                            abstractC1416d0.f11917Z = true;
                        }
                    } else {
                        if (this.f11607j0) {
                            abstractC1416d0.f11915X = this.f11609l0;
                        }
                        if (this.f11608k0) {
                            abstractC1416d0.f11916Y = this.f11610m0;
                            abstractC1416d0.f11917Z = true;
                        }
                        Rect rect4 = this.f11670H;
                        if (rect4 != null) {
                            rect = new Rect(rect4);
                        } else {
                            rect = null;
                        }
                        abstractC1416d0.f11929m0 = rect;
                    }
                    arrayList.add(new d(abstractC1416d0, hVar, this.f11606i0));
                    abstractC1416d0.a();
                    C1424h0 c1424h03 = abstractC1416d0.f11913M;
                    c1424h03.setOnKeyListener(this);
                    if (dVar != null && this.f11612o0 && hVar.f11634l != null) {
                        FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1424h03, false);
                        TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                        frameLayout.setEnabled(false);
                        textView.setText(hVar.f11634l);
                        c1424h03.addHeaderView(frameLayout, null, false);
                        abstractC1416d0.a();
                        return;
                    }
                    return;
                }
            }
        } else {
            i6 = 1;
            dVar = null;
        }
        view = null;
        if (view == null) {
        }
        arrayList.add(new d(abstractC1416d0, hVar, this.f11606i0));
        abstractC1416d0.a();
        C1424h0 c1424h032 = abstractC1416d0.f11913M;
        c1424h032.setOnKeyListener(this);
        if (dVar != null) {
        }
    }
}
