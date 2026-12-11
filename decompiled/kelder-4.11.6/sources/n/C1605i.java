package n;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import m.AbstractC1572k;
import m.InterfaceC1575n;
import m.InterfaceC1576o;
import m.InterfaceC1577p;
import m.MenuC1570i;
import m.MenuItemC1571j;
import mx.kelder.R;

/* renamed from: n.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1605i implements InterfaceC1576o {

    /* renamed from: S, reason: collision with root package name */
    public final Context f11141S;

    /* renamed from: T, reason: collision with root package name */
    public Context f11142T;

    /* renamed from: U, reason: collision with root package name */
    public MenuC1570i f11143U;

    /* renamed from: V, reason: collision with root package name */
    public final LayoutInflater f11144V;

    /* renamed from: W, reason: collision with root package name */
    public InterfaceC1575n f11145W;

    /* renamed from: Y, reason: collision with root package name */
    public ActionMenuView f11147Y;

    /* renamed from: Z, reason: collision with root package name */
    public C1603h f11148Z;

    /* renamed from: a0, reason: collision with root package name */
    public Drawable f11149a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f11150b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f11151c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f11152d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f11153e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f11154f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f11155g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f11156h0;

    /* renamed from: j0, reason: collision with root package name */
    public C1599f f11158j0;

    /* renamed from: k0, reason: collision with root package name */
    public C1599f f11159k0;

    /* renamed from: l0, reason: collision with root package name */
    public H.k f11160l0;
    public C1601g m0;

    /* renamed from: X, reason: collision with root package name */
    public final int f11146X = R.layout.abc_action_menu_item_layout;

    /* renamed from: i0, reason: collision with root package name */
    public final SparseBooleanArray f11157i0 = new SparseBooleanArray();

    /* renamed from: n0, reason: collision with root package name */
    public final i1.n f11161n0 = new i1.n(8, this);

    public C1605i(Context context) {
        this.f11141S = context;
        this.f11144V = LayoutInflater.from(context);
    }

    @Override // m.InterfaceC1576o
    public final void a(MenuC1570i menuC1570i, boolean z2) {
        h();
        C1599f c1599f = this.f11159k0;
        if (c1599f != null && c1599f.b()) {
            c1599f.f10840i.dismiss();
        }
        InterfaceC1575n interfaceC1575n = this.f11145W;
        if (interfaceC1575n != null) {
            interfaceC1575n.a(menuC1570i, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m.InterfaceC1576o
    public final void b() {
        int i5;
        ActionMenuView actionMenuView = this.f11147Y;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (actionMenuView != null) {
            MenuC1570i menuC1570i = this.f11143U;
            if (menuC1570i != null) {
                menuC1570i.i();
                ArrayList k6 = this.f11143U.k();
                int size = k6.size();
                i5 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    MenuItemC1571j menuItemC1571j = (MenuItemC1571j) k6.get(i6);
                    if ((menuItemC1571j.f10827x & 32) == 32) {
                        View childAt = actionMenuView.getChildAt(i5);
                        MenuItemC1571j itemData = childAt instanceof InterfaceC1577p ? ((InterfaceC1577p) childAt).getItemData() : null;
                        View c6 = c(menuItemC1571j, childAt, actionMenuView);
                        if (menuItemC1571j != itemData) {
                            c6.setPressed(false);
                            c6.jumpDrawablesToCurrentState();
                        }
                        if (c6 != childAt) {
                            ViewGroup viewGroup = (ViewGroup) c6.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(c6);
                            }
                            this.f11147Y.addView(c6, i5);
                        }
                        i5++;
                    }
                }
            } else {
                i5 = 0;
            }
            while (i5 < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i5) == this.f11148Z) {
                    i5++;
                } else {
                    actionMenuView.removeViewAt(i5);
                }
            }
        }
        this.f11147Y.requestLayout();
        MenuC1570i menuC1570i2 = this.f11143U;
        if (menuC1570i2 != null) {
            menuC1570i2.i();
            ArrayList arrayList2 = menuC1570i2.f10792i;
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((MenuItemC1571j) arrayList2.get(i7)).getClass();
            }
        }
        MenuC1570i menuC1570i3 = this.f11143U;
        if (menuC1570i3 != null) {
            menuC1570i3.i();
            arrayList = menuC1570i3.j;
        }
        if (this.f11151c0 && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((MenuItemC1571j) arrayList.get(0)).f10804B;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f11148Z == null) {
                this.f11148Z = new C1603h(this, this.f11141S);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f11148Z.getParent();
            if (viewGroup2 != this.f11147Y) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f11148Z);
                }
                ActionMenuView actionMenuView2 = this.f11147Y;
                C1603h c1603h = this.f11148Z;
                actionMenuView2.getClass();
                C1607k h6 = ActionMenuView.h();
                h6.f11163a = true;
                actionMenuView2.addView(c1603h, h6);
            }
        } else {
            C1603h c1603h2 = this.f11148Z;
            if (c1603h2 != null) {
                ViewParent parent = c1603h2.getParent();
                ActionMenuView actionMenuView3 = this.f11147Y;
                if (parent == actionMenuView3) {
                    actionMenuView3.removeView(this.f11148Z);
                }
            }
        }
        this.f11147Y.setOverflowReserved(this.f11151c0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v4, types: [m.p] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public final View c(MenuItemC1571j menuItemC1571j, View view, ActionMenuView actionMenuView) {
        View view2 = menuItemC1571j.f10829z;
        View view3 = view2 != null ? view2 : null;
        if (view3 == null || ((menuItemC1571j.f10828y & 8) != 0 && view2 != null)) {
            ActionMenuItemView actionMenuItemView = view instanceof InterfaceC1577p ? (InterfaceC1577p) view : (InterfaceC1577p) this.f11144V.inflate(this.f11146X, (ViewGroup) actionMenuView, false);
            actionMenuItemView.a(menuItemC1571j);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker(this.f11147Y);
            if (this.m0 == null) {
                this.m0 = new C1601g(this);
            }
            actionMenuItemView2.setPopupCallback(this.m0);
            view3 = actionMenuItemView;
        }
        view3.setVisibility(menuItemC1571j.f10804B ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof C1607k)) {
            view3.setLayoutParams(ActionMenuView.i(layoutParams));
        }
        return view3;
    }

    @Override // m.InterfaceC1576o
    public final boolean d(MenuItemC1571j menuItemC1571j) {
        return false;
    }

    @Override // m.InterfaceC1576o
    public final void e(Context context, MenuC1570i menuC1570i) {
        this.f11142T = context;
        LayoutInflater.from(context);
        this.f11143U = menuC1570i;
        Resources resources = context.getResources();
        if (!this.f11152d0) {
            this.f11151c0 = true;
        }
        int i5 = 2;
        this.f11153e0 = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i6 > 600 || ((i6 > 960 && i7 > 720) || (i6 > 720 && i7 > 960))) {
            i5 = 5;
        } else if (i6 >= 500 || ((i6 > 640 && i7 > 480) || (i6 > 480 && i7 > 640))) {
            i5 = 4;
        } else if (i6 >= 360) {
            i5 = 3;
        }
        this.f11155g0 = i5;
        int i8 = this.f11153e0;
        if (this.f11151c0) {
            if (this.f11148Z == null) {
                C1603h c1603h = new C1603h(this, this.f11141S);
                this.f11148Z = c1603h;
                if (this.f11150b0) {
                    c1603h.setImageDrawable(this.f11149a0);
                    this.f11149a0 = null;
                    this.f11150b0 = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f11148Z.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i8 -= this.f11148Z.getMeasuredWidth();
        } else {
            this.f11148Z = null;
        }
        this.f11154f0 = i8;
        float f6 = resources.getDisplayMetrics().density;
    }

    @Override // m.InterfaceC1576o
    public final boolean f() {
        int i5;
        ArrayList arrayList;
        int i6;
        boolean z2;
        C1605i c1605i = this;
        MenuC1570i menuC1570i = c1605i.f11143U;
        if (menuC1570i != null) {
            arrayList = menuC1570i.k();
            i5 = arrayList.size();
        } else {
            i5 = 0;
            arrayList = null;
        }
        int i7 = c1605i.f11155g0;
        int i8 = c1605i.f11154f0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = c1605i.f11147Y;
        int i9 = 0;
        boolean z6 = false;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i6 = 2;
            z2 = true;
            if (i9 >= i5) {
                break;
            }
            MenuItemC1571j menuItemC1571j = (MenuItemC1571j) arrayList.get(i9);
            int i12 = menuItemC1571j.f10828y;
            if ((i12 & 2) == 2) {
                i10++;
            } else if ((i12 & 1) == 1) {
                i11++;
            } else {
                z6 = true;
            }
            if (c1605i.f11156h0 && menuItemC1571j.f10804B) {
                i7 = 0;
            }
            i9++;
        }
        if (c1605i.f11151c0 && (z6 || i11 + i10 > i7)) {
            i7--;
        }
        int i13 = i7 - i10;
        SparseBooleanArray sparseBooleanArray = c1605i.f11157i0;
        sparseBooleanArray.clear();
        int i14 = 0;
        int i15 = 0;
        while (i14 < i5) {
            MenuItemC1571j menuItemC1571j2 = (MenuItemC1571j) arrayList.get(i14);
            int i16 = menuItemC1571j2.f10828y;
            boolean z7 = (i16 & 2) == i6 ? z2 : false;
            int i17 = menuItemC1571j2.f10806b;
            if (z7) {
                View c6 = c1605i.c(menuItemC1571j2, null, actionMenuView);
                c6.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = c6.getMeasuredWidth();
                i8 -= measuredWidth;
                if (i15 == 0) {
                    i15 = measuredWidth;
                }
                if (i17 != 0) {
                    sparseBooleanArray.put(i17, z2);
                }
                menuItemC1571j2.d(z2);
            } else if ((i16 & 1) == z2) {
                boolean z8 = sparseBooleanArray.get(i17);
                boolean z9 = ((i13 > 0 || z8) && i8 > 0) ? z2 : false;
                if (z9) {
                    View c7 = c1605i.c(menuItemC1571j2, null, actionMenuView);
                    c7.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = c7.getMeasuredWidth();
                    i8 -= measuredWidth2;
                    if (i15 == 0) {
                        i15 = measuredWidth2;
                    }
                    z9 &= i8 + i15 > 0;
                }
                if (z9 && i17 != 0) {
                    sparseBooleanArray.put(i17, true);
                } else if (z8) {
                    sparseBooleanArray.put(i17, false);
                    for (int i18 = 0; i18 < i14; i18++) {
                        MenuItemC1571j menuItemC1571j3 = (MenuItemC1571j) arrayList.get(i18);
                        if (menuItemC1571j3.f10806b == i17) {
                            if ((menuItemC1571j3.f10827x & 32) == 32) {
                                i13++;
                            }
                            menuItemC1571j3.d(false);
                        }
                    }
                }
                if (z9) {
                    i13--;
                }
                menuItemC1571j2.d(z9);
            } else {
                menuItemC1571j2.d(false);
                i14++;
                i6 = 2;
                c1605i = this;
                z2 = true;
            }
            i14++;
            i6 = 2;
            c1605i = this;
            z2 = true;
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m.InterfaceC1576o
    public final boolean g(m.s sVar) {
        boolean z2;
        if (sVar.hasVisibleItems()) {
            m.s sVar2 = sVar;
            while (true) {
                MenuC1570i menuC1570i = sVar2.f10861v;
                if (menuC1570i == this.f11143U) {
                    break;
                }
                sVar2 = (m.s) menuC1570i;
            }
            ActionMenuView actionMenuView = this.f11147Y;
            View view = null;
            if (actionMenuView != null) {
                int childCount = actionMenuView.getChildCount();
                int i5 = 0;
                while (true) {
                    if (i5 >= childCount) {
                        break;
                    }
                    View childAt = actionMenuView.getChildAt(i5);
                    if ((childAt instanceof InterfaceC1577p) && ((InterfaceC1577p) childAt).getItemData() == sVar2.f10862w) {
                        view = childAt;
                        break;
                    }
                    i5++;
                }
            }
            if (view != null) {
                sVar.f10862w.getClass();
                int size = sVar.f10789f.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        z2 = false;
                        break;
                    }
                    MenuItem item = sVar.getItem(i6);
                    if (item.isVisible() && item.getIcon() != null) {
                        z2 = true;
                        break;
                    }
                    i6++;
                }
                C1599f c1599f = new C1599f(this, this.f11142T, sVar, view);
                this.f11159k0 = c1599f;
                c1599f.f10838g = z2;
                AbstractC1572k abstractC1572k = c1599f.f10840i;
                if (abstractC1572k != null) {
                    abstractC1572k.n(z2);
                }
                C1599f c1599f2 = this.f11159k0;
                if (!c1599f2.b()) {
                    if (c1599f2.f10836e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c1599f2.d(0, 0, false, false);
                }
                InterfaceC1575n interfaceC1575n = this.f11145W;
                if (interfaceC1575n != null) {
                    interfaceC1575n.e(sVar);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        ActionMenuView actionMenuView;
        H.k kVar = this.f11160l0;
        if (kVar != null && (actionMenuView = this.f11147Y) != null) {
            actionMenuView.removeCallbacks(kVar);
            this.f11160l0 = null;
            return true;
        }
        C1599f c1599f = this.f11158j0;
        if (c1599f == null) {
            return false;
        }
        if (c1599f.b()) {
            c1599f.f10840i.dismiss();
        }
        return true;
    }

    @Override // m.InterfaceC1576o
    public final void i(InterfaceC1575n interfaceC1575n) {
        throw null;
    }

    @Override // m.InterfaceC1576o
    public final boolean j(MenuItemC1571j menuItemC1571j) {
        return false;
    }

    public final boolean k() {
        MenuC1570i menuC1570i;
        if (!this.f11151c0) {
            return false;
        }
        C1599f c1599f = this.f11158j0;
        if ((c1599f != null && c1599f.b()) || (menuC1570i = this.f11143U) == null || this.f11147Y == null || this.f11160l0 != null) {
            return false;
        }
        menuC1570i.i();
        if (menuC1570i.j.isEmpty()) {
            return false;
        }
        H.k kVar = new H.k(22, this, new C1599f(this, this.f11142T, this.f11143U, this.f11148Z), false);
        this.f11160l0 = kVar;
        this.f11147Y.post(kVar);
        return true;
    }
}
