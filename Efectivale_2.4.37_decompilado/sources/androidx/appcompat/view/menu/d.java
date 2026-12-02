package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements MenuPresenter, AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    Context f1035b;

    /* renamed from: e, reason: collision with root package name */
    LayoutInflater f1036e;

    /* renamed from: f, reason: collision with root package name */
    MenuBuilder f1037f;

    /* renamed from: g, reason: collision with root package name */
    ExpandedMenuView f1038g;

    /* renamed from: h, reason: collision with root package name */
    int f1039h;

    /* renamed from: i, reason: collision with root package name */
    int f1040i;

    /* renamed from: j, reason: collision with root package name */
    int f1041j;

    /* renamed from: k, reason: collision with root package name */
    private MenuPresenter.Callback f1042k;

    /* renamed from: l, reason: collision with root package name */
    a f1043l;

    /* renamed from: m, reason: collision with root package name */
    private int f1044m;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends BaseAdapter {

        /* renamed from: b, reason: collision with root package name */
        private int f1045b = -1;

        public a() {
            a();
        }

        void a() {
            g x6 = d.this.f1037f.x();
            if (x6 != null) {
                ArrayList B = d.this.f1037f.B();
                int size = B.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (((g) B.get(i6)) == x6) {
                        this.f1045b = i6;
                        return;
                    }
                }
            }
            this.f1045b = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i6) {
            ArrayList B = d.this.f1037f.B();
            int i7 = i6 + d.this.f1039h;
            int i8 = this.f1045b;
            if (i8 >= 0 && i7 >= i8) {
                i7++;
            }
            return (g) B.get(i7);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = d.this.f1037f.B().size() - d.this.f1039h;
            if (this.f1045b < 0) {
                return size;
            }
            return size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            if (view == null) {
                d dVar = d.this;
                view = dVar.f1036e.inflate(dVar.f1041j, viewGroup, false);
            }
            ((MenuView.ItemView) view).d(getItem(i6), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public d(Context context, int i6) {
        this(i6, 0);
        this.f1035b = context;
        this.f1036e = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f1043l == null) {
            this.f1043l = new a();
        }
        return this.f1043l;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void b(MenuBuilder menuBuilder, boolean z6) {
        MenuPresenter.Callback callback = this.f1042k;
        if (callback != null) {
            callback.b(menuBuilder, z6);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void c(boolean z6) {
        a aVar = this.f1043l;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean e(MenuBuilder menuBuilder, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean f(MenuBuilder menuBuilder, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void g(MenuPresenter.Callback callback) {
        this.f1042k = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f1044m;
    }

    public MenuView h(ViewGroup viewGroup) {
        if (this.f1038g == null) {
            this.f1038g = (ExpandedMenuView) this.f1036e.inflate(c.g.f5530g, viewGroup, false);
            if (this.f1043l == null) {
                this.f1043l = new a();
            }
            this.f1038g.setAdapter((ListAdapter) this.f1043l);
            this.f1038g.setOnItemClickListener(this);
        }
        return this.f1038g;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void i(Context context, MenuBuilder menuBuilder) {
        if (this.f1040i != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f1040i);
            this.f1035b = contextThemeWrapper;
            this.f1036e = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f1035b != null) {
            this.f1035b = context;
            if (this.f1036e == null) {
                this.f1036e = LayoutInflater.from(context);
            }
        }
        this.f1037f = menuBuilder;
        a aVar = this.f1043l;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void j(Parcelable parcelable) {
        k((Bundle) parcelable);
    }

    public void k(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f1038g.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean l(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        MenuPresenter.Callback callback = this.f1042k;
        if (callback != null) {
            callback.c(mVar);
            return true;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable m() {
        if (this.f1038g == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        n(bundle);
        return bundle;
    }

    public void n(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f1038g;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        this.f1037f.O(this.f1043l.getItem(i6), this, 0);
    }

    public d(int i6, int i7) {
        this.f1041j = i6;
        this.f1040i = i7;
    }
}
