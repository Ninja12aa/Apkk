package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.p;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NavigationMenuPresenter implements MenuPresenter {
    private int B;
    private int C;
    int D;

    /* renamed from: b, reason: collision with root package name */
    private NavigationMenuView f9618b;

    /* renamed from: e, reason: collision with root package name */
    LinearLayout f9619e;

    /* renamed from: f, reason: collision with root package name */
    private MenuPresenter.Callback f9620f;

    /* renamed from: g, reason: collision with root package name */
    MenuBuilder f9621g;

    /* renamed from: h, reason: collision with root package name */
    private int f9622h;

    /* renamed from: i, reason: collision with root package name */
    c f9623i;

    /* renamed from: j, reason: collision with root package name */
    LayoutInflater f9624j;

    /* renamed from: l, reason: collision with root package name */
    ColorStateList f9626l;

    /* renamed from: n, reason: collision with root package name */
    ColorStateList f9628n;

    /* renamed from: o, reason: collision with root package name */
    ColorStateList f9629o;

    /* renamed from: p, reason: collision with root package name */
    Drawable f9630p;

    /* renamed from: q, reason: collision with root package name */
    RippleDrawable f9631q;

    /* renamed from: r, reason: collision with root package name */
    int f9632r;

    /* renamed from: s, reason: collision with root package name */
    int f9633s;

    /* renamed from: t, reason: collision with root package name */
    int f9634t;

    /* renamed from: u, reason: collision with root package name */
    int f9635u;

    /* renamed from: v, reason: collision with root package name */
    int f9636v;

    /* renamed from: w, reason: collision with root package name */
    int f9637w;

    /* renamed from: x, reason: collision with root package name */
    int f9638x;

    /* renamed from: y, reason: collision with root package name */
    int f9639y;

    /* renamed from: z, reason: collision with root package name */
    boolean f9640z;

    /* renamed from: k, reason: collision with root package name */
    int f9625k = 0;

    /* renamed from: m, reason: collision with root package name */
    int f9627m = 0;
    boolean A = true;
    private int E = -1;
    final View.OnClickListener F = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface NavigationMenuItem {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z6 = true;
            NavigationMenuPresenter.this.X(true);
            androidx.appcompat.view.menu.g itemData = ((NavigationMenuItemView) view).getItemData();
            NavigationMenuPresenter navigationMenuPresenter = NavigationMenuPresenter.this;
            boolean O = navigationMenuPresenter.f9621g.O(itemData, navigationMenuPresenter, 0);
            if (itemData != null && itemData.isCheckable() && O) {
                NavigationMenuPresenter.this.f9623i.m(itemData);
            } else {
                z6 = false;
            }
            NavigationMenuPresenter.this.X(false);
            if (z6) {
                NavigationMenuPresenter.this.c(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends k {
        public b(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c extends RecyclerView.g {

        /* renamed from: a, reason: collision with root package name */
        private final ArrayList f9642a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private androidx.appcompat.view.menu.g f9643b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f9644c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class a extends androidx.core.view.a {

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f9646d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f9647e;

            a(int i6, boolean z6) {
                this.f9646d = i6;
                this.f9647e = z6;
            }

            @Override // androidx.core.view.a
            public void g(View view, p pVar) {
                super.g(view, pVar);
                pVar.e0(p.c.a(c.this.b(this.f9646d), 1, 1, 1, this.f9647e, view.isSelected()));
            }
        }

        c() {
            j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int b(int i6) {
            int i7 = i6;
            for (int i8 = 0; i8 < i6; i8++) {
                if (NavigationMenuPresenter.this.f9623i.getItemViewType(i8) == 2) {
                    i7--;
                }
            }
            if (NavigationMenuPresenter.this.f9619e.getChildCount() == 0) {
                return i7 - 1;
            }
            return i7;
        }

        private void c(int i6, int i7) {
            while (i6 < i7) {
                ((f) this.f9642a.get(i6)).f9652b = true;
                i6++;
            }
        }

        private void j() {
            if (this.f9644c) {
                return;
            }
            boolean z6 = true;
            this.f9644c = true;
            this.f9642a.clear();
            this.f9642a.add(new d());
            int size = NavigationMenuPresenter.this.f9621g.G().size();
            int i6 = -1;
            int i7 = 0;
            boolean z7 = false;
            int i8 = 0;
            while (i7 < size) {
                androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) NavigationMenuPresenter.this.f9621g.G().get(i7);
                if (gVar.isChecked()) {
                    m(gVar);
                }
                if (gVar.isCheckable()) {
                    gVar.t(false);
                }
                if (gVar.hasSubMenu()) {
                    SubMenu subMenu = gVar.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i7 != 0) {
                            this.f9642a.add(new e(NavigationMenuPresenter.this.D, 0));
                        }
                        this.f9642a.add(new f(gVar));
                        int size2 = this.f9642a.size();
                        int size3 = subMenu.size();
                        int i9 = 0;
                        boolean z8 = false;
                        while (i9 < size3) {
                            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) subMenu.getItem(i9);
                            if (gVar2.isVisible()) {
                                if (!z8 && gVar2.getIcon() != null) {
                                    z8 = z6;
                                }
                                if (gVar2.isCheckable()) {
                                    gVar2.t(false);
                                }
                                if (gVar.isChecked()) {
                                    m(gVar);
                                }
                                this.f9642a.add(new f(gVar2));
                            }
                            i9++;
                            z6 = true;
                        }
                        if (z8) {
                            c(size2, this.f9642a.size());
                        }
                    }
                } else {
                    int groupId = gVar.getGroupId();
                    if (groupId != i6) {
                        i8 = this.f9642a.size();
                        if (gVar.getIcon() != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (i7 != 0) {
                            i8++;
                            ArrayList arrayList = this.f9642a;
                            int i10 = NavigationMenuPresenter.this.D;
                            arrayList.add(new e(i10, i10));
                        }
                    } else if (!z7 && gVar.getIcon() != null) {
                        c(i8, this.f9642a.size());
                        z7 = true;
                    }
                    f fVar = new f(gVar);
                    fVar.f9652b = z7;
                    this.f9642a.add(fVar);
                    i6 = groupId;
                }
                i7++;
                z6 = true;
            }
            this.f9644c = false;
        }

        private void l(View view, int i6, boolean z6) {
            ViewCompat.p0(view, new a(i6, z6));
        }

        public Bundle d() {
            View view;
            Bundle bundle = new Bundle();
            androidx.appcompat.view.menu.g gVar = this.f9643b;
            if (gVar != null) {
                bundle.putInt("android:menu:checked", gVar.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f9642a.size();
            for (int i6 = 0; i6 < size; i6++) {
                NavigationMenuItem navigationMenuItem = (NavigationMenuItem) this.f9642a.get(i6);
                if (navigationMenuItem instanceof f) {
                    androidx.appcompat.view.menu.g a7 = ((f) navigationMenuItem).a();
                    if (a7 != null) {
                        view = a7.getActionView();
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        view.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(a7.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        public androidx.appcompat.view.menu.g e() {
            return this.f9643b;
        }

        int f() {
            int i6;
            if (NavigationMenuPresenter.this.f9619e.getChildCount() == 0) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            for (int i7 = 0; i7 < NavigationMenuPresenter.this.f9623i.getItemCount(); i7++) {
                int itemViewType = NavigationMenuPresenter.this.f9623i.getItemViewType(i7);
                if (itemViewType == 0 || itemViewType == 1) {
                    i6++;
                }
            }
            return i6;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(k kVar, int i6) {
            Drawable drawable;
            int itemViewType = getItemViewType(i6);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    if (itemViewType != 2) {
                        if (itemViewType != 3) {
                            return;
                        }
                        l(kVar.itemView, i6, true);
                        return;
                    } else {
                        e eVar = (e) this.f9642a.get(i6);
                        kVar.itemView.setPadding(NavigationMenuPresenter.this.f9636v, eVar.b(), NavigationMenuPresenter.this.f9637w, eVar.a());
                        return;
                    }
                }
                TextView textView = (TextView) kVar.itemView;
                textView.setText(((f) this.f9642a.get(i6)).a().getTitle());
                int i7 = NavigationMenuPresenter.this.f9625k;
                if (i7 != 0) {
                    TextViewCompat.n(textView, i7);
                }
                textView.setPadding(NavigationMenuPresenter.this.f9638x, textView.getPaddingTop(), NavigationMenuPresenter.this.f9639y, textView.getPaddingBottom());
                ColorStateList colorStateList = NavigationMenuPresenter.this.f9626l;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                l(textView, i6, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) kVar.itemView;
            navigationMenuItemView.setIconTintList(NavigationMenuPresenter.this.f9629o);
            int i8 = NavigationMenuPresenter.this.f9627m;
            if (i8 != 0) {
                navigationMenuItemView.setTextAppearance(i8);
            }
            ColorStateList colorStateList2 = NavigationMenuPresenter.this.f9628n;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable2 = NavigationMenuPresenter.this.f9630p;
            if (drawable2 != null) {
                drawable = drawable2.getConstantState().newDrawable();
            } else {
                drawable = null;
            }
            ViewCompat.t0(navigationMenuItemView, drawable);
            RippleDrawable rippleDrawable = NavigationMenuPresenter.this.f9631q;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            f fVar = (f) this.f9642a.get(i6);
            navigationMenuItemView.setNeedsEmptyIcon(fVar.f9652b);
            NavigationMenuPresenter navigationMenuPresenter = NavigationMenuPresenter.this;
            int i9 = navigationMenuPresenter.f9632r;
            int i10 = navigationMenuPresenter.f9633s;
            navigationMenuItemView.setPadding(i9, i10, i9, i10);
            navigationMenuItemView.setIconPadding(NavigationMenuPresenter.this.f9634t);
            NavigationMenuPresenter navigationMenuPresenter2 = NavigationMenuPresenter.this;
            if (navigationMenuPresenter2.f9640z) {
                navigationMenuItemView.setIconSize(navigationMenuPresenter2.f9635u);
            }
            navigationMenuItemView.setMaxLines(NavigationMenuPresenter.this.B);
            navigationMenuItemView.d(fVar.a(), 0);
            l(navigationMenuItemView, i6, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int getItemCount() {
            return this.f9642a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public long getItemId(int i6) {
            return i6;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int getItemViewType(int i6) {
            NavigationMenuItem navigationMenuItem = (NavigationMenuItem) this.f9642a.get(i6);
            if (navigationMenuItem instanceof e) {
                return 2;
            }
            if (navigationMenuItem instanceof d) {
                return 3;
            }
            if (navigationMenuItem instanceof f) {
                if (((f) navigationMenuItem).a().hasSubMenu()) {
                    return 1;
                }
                return 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public k onCreateViewHolder(ViewGroup viewGroup, int i6) {
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            return null;
                        }
                        return new b(NavigationMenuPresenter.this.f9619e);
                    }
                    return new i(NavigationMenuPresenter.this.f9624j, viewGroup);
                }
                return new j(NavigationMenuPresenter.this.f9624j, viewGroup);
            }
            NavigationMenuPresenter navigationMenuPresenter = NavigationMenuPresenter.this;
            return new h(navigationMenuPresenter.f9624j, viewGroup, navigationMenuPresenter.F);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(k kVar) {
            if (kVar instanceof h) {
                ((NavigationMenuItemView) kVar.itemView).B();
            }
        }

        public void k(Bundle bundle) {
            androidx.appcompat.view.menu.g a7;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            androidx.appcompat.view.menu.g a8;
            int i6 = bundle.getInt("android:menu:checked", 0);
            if (i6 != 0) {
                this.f9644c = true;
                int size = this.f9642a.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        break;
                    }
                    NavigationMenuItem navigationMenuItem = (NavigationMenuItem) this.f9642a.get(i7);
                    if ((navigationMenuItem instanceof f) && (a8 = ((f) navigationMenuItem).a()) != null && a8.getItemId() == i6) {
                        m(a8);
                        break;
                    }
                    i7++;
                }
                this.f9644c = false;
                j();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f9642a.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    NavigationMenuItem navigationMenuItem2 = (NavigationMenuItem) this.f9642a.get(i8);
                    if ((navigationMenuItem2 instanceof f) && (a7 = ((f) navigationMenuItem2).a()) != null && (actionView = a7.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(a7.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public void m(androidx.appcompat.view.menu.g gVar) {
            if (this.f9643b != gVar && gVar.isCheckable()) {
                androidx.appcompat.view.menu.g gVar2 = this.f9643b;
                if (gVar2 != null) {
                    gVar2.setChecked(false);
                }
                this.f9643b = gVar;
                gVar.setChecked(true);
            }
        }

        public void n(boolean z6) {
            this.f9644c = z6;
        }

        public void o() {
            j();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d implements NavigationMenuItem {
        d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e implements NavigationMenuItem {

        /* renamed from: a, reason: collision with root package name */
        private final int f9649a;

        /* renamed from: b, reason: collision with root package name */
        private final int f9650b;

        public e(int i6, int i7) {
            this.f9649a = i6;
            this.f9650b = i7;
        }

        public int a() {
            return this.f9650b;
        }

        public int b() {
            return this.f9649a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class f implements NavigationMenuItem {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f9651a;

        /* renamed from: b, reason: collision with root package name */
        boolean f9652b;

        f(androidx.appcompat.view.menu.g gVar) {
            this.f9651a = gVar;
        }

        public androidx.appcompat.view.menu.g a() {
            return this.f9651a;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class g extends androidx.recyclerview.widget.h {
        g(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.h, androidx.core.view.a
        public void g(View view, p pVar) {
            super.g(view, pVar);
            pVar.d0(p.b.a(NavigationMenuPresenter.this.f9623i.f(), 1, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class h extends k {
        public h(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(t2.h.f14810a, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class i extends k {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(t2.h.f14812c, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class j extends k {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(t2.h.f14813d, viewGroup, false));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static abstract class k extends RecyclerView.u {
        public k(View view) {
            super(view);
        }
    }

    private void Y() {
        int i6;
        if (this.f9619e.getChildCount() == 0 && this.A) {
            i6 = this.C;
        } else {
            i6 = 0;
        }
        NavigationMenuView navigationMenuView = this.f9618b;
        navigationMenuView.setPadding(0, i6, 0, navigationMenuView.getPaddingBottom());
    }

    public int A() {
        return this.f9639y;
    }

    public int B() {
        return this.f9638x;
    }

    public View C(int i6) {
        View inflate = this.f9624j.inflate(i6, (ViewGroup) this.f9619e, false);
        h(inflate);
        return inflate;
    }

    public void D(boolean z6) {
        if (this.A != z6) {
            this.A = z6;
            Y();
        }
    }

    public void E(androidx.appcompat.view.menu.g gVar) {
        this.f9623i.m(gVar);
    }

    public void F(int i6) {
        this.f9637w = i6;
        c(false);
    }

    public void G(int i6) {
        this.f9636v = i6;
        c(false);
    }

    public void H(int i6) {
        this.f9622h = i6;
    }

    public void I(Drawable drawable) {
        this.f9630p = drawable;
        c(false);
    }

    public void J(RippleDrawable rippleDrawable) {
        this.f9631q = rippleDrawable;
        c(false);
    }

    public void K(int i6) {
        this.f9632r = i6;
        c(false);
    }

    public void L(int i6) {
        this.f9634t = i6;
        c(false);
    }

    public void M(int i6) {
        if (this.f9635u != i6) {
            this.f9635u = i6;
            this.f9640z = true;
            c(false);
        }
    }

    public void N(ColorStateList colorStateList) {
        this.f9629o = colorStateList;
        c(false);
    }

    public void O(int i6) {
        this.B = i6;
        c(false);
    }

    public void P(int i6) {
        this.f9627m = i6;
        c(false);
    }

    public void Q(ColorStateList colorStateList) {
        this.f9628n = colorStateList;
        c(false);
    }

    public void R(int i6) {
        this.f9633s = i6;
        c(false);
    }

    public void S(int i6) {
        this.E = i6;
        NavigationMenuView navigationMenuView = this.f9618b;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i6);
        }
    }

    public void T(ColorStateList colorStateList) {
        this.f9626l = colorStateList;
        c(false);
    }

    public void U(int i6) {
        this.f9639y = i6;
        c(false);
    }

    public void V(int i6) {
        this.f9638x = i6;
        c(false);
    }

    public void W(int i6) {
        this.f9625k = i6;
        c(false);
    }

    public void X(boolean z6) {
        c cVar = this.f9623i;
        if (cVar != null) {
            cVar.n(z6);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void b(MenuBuilder menuBuilder, boolean z6) {
        MenuPresenter.Callback callback = this.f9620f;
        if (callback != null) {
            callback.b(menuBuilder, z6);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void c(boolean z6) {
        c cVar = this.f9623i;
        if (cVar != null) {
            cVar.o();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean e(MenuBuilder menuBuilder, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean f(MenuBuilder menuBuilder, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f9622h;
    }

    public void h(View view) {
        this.f9619e.addView(view);
        NavigationMenuView navigationMenuView = this.f9618b;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void i(Context context, MenuBuilder menuBuilder) {
        this.f9624j = LayoutInflater.from(context);
        this.f9621g = menuBuilder;
        this.D = context.getResources().getDimensionPixelOffset(t2.d.f14750f);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void j(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f9618b.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f9623i.k(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f9619e.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    public void k(WindowInsetsCompat windowInsetsCompat) {
        int m6 = windowInsetsCompat.m();
        if (this.C != m6) {
            this.C = m6;
            Y();
        }
        NavigationMenuView navigationMenuView = this.f9618b;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, windowInsetsCompat.j());
        ViewCompat.g(this.f9619e, windowInsetsCompat);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean l(androidx.appcompat.view.menu.m mVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable m() {
        Bundle bundle = new Bundle();
        if (this.f9618b != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f9618b.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f9623i;
        if (cVar != null) {
            bundle.putBundle("android:menu:adapter", cVar.d());
        }
        if (this.f9619e != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.f9619e.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    public androidx.appcompat.view.menu.g n() {
        return this.f9623i.e();
    }

    public int o() {
        return this.f9637w;
    }

    public int p() {
        return this.f9636v;
    }

    public int q() {
        return this.f9619e.getChildCount();
    }

    public View r(int i6) {
        return this.f9619e.getChildAt(i6);
    }

    public Drawable s() {
        return this.f9630p;
    }

    public int t() {
        return this.f9632r;
    }

    public int u() {
        return this.f9634t;
    }

    public int v() {
        return this.B;
    }

    public ColorStateList w() {
        return this.f9628n;
    }

    public ColorStateList x() {
        return this.f9629o;
    }

    public int y() {
        return this.f9633s;
    }

    public MenuView z(ViewGroup viewGroup) {
        if (this.f9618b == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f9624j.inflate(t2.h.f14814e, viewGroup, false);
            this.f9618b = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new g(this.f9618b));
            if (this.f9623i == null) {
                this.f9623i = new c();
            }
            int i6 = this.E;
            if (i6 != -1) {
                this.f9618b.setOverScrollMode(i6);
            }
            this.f9619e = (LinearLayout) this.f9624j.inflate(t2.h.f14811b, (ViewGroup) this.f9618b, false);
            this.f9618b.setAdapter(this.f9623i);
        }
        return this.f9618b;
    }
}
