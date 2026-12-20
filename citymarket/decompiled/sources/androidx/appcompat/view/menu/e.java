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
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    Context f1382a;

    /* renamed from: b, reason: collision with root package name */
    LayoutInflater f1383b;

    /* renamed from: c, reason: collision with root package name */
    g f1384c;

    /* renamed from: d, reason: collision with root package name */
    ExpandedMenuView f1385d;

    /* renamed from: e, reason: collision with root package name */
    int f1386e;

    /* renamed from: f, reason: collision with root package name */
    int f1387f;

    /* renamed from: g, reason: collision with root package name */
    int f1388g;

    /* renamed from: h, reason: collision with root package name */
    private m.a f1389h;

    /* renamed from: i, reason: collision with root package name */
    a f1390i;

    /* renamed from: j, reason: collision with root package name */
    private int f1391j;

    private class a extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        private int f1392a = -1;

        public a() {
            a();
        }

        void a() {
            i expandedItem = e.this.f1384c.getExpandedItem();
            if (expandedItem != null) {
                ArrayList<i> nonActionItems = e.this.f1384c.getNonActionItems();
                int size = nonActionItems.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (nonActionItems.get(i10) == expandedItem) {
                        this.f1392a = i10;
                        return;
                    }
                }
            }
            this.f1392a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public i getItem(int i10) {
            ArrayList<i> nonActionItems = e.this.f1384c.getNonActionItems();
            int i11 = i10 + e.this.f1386e;
            int i12 = this.f1392a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return nonActionItems.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = e.this.f1384c.getNonActionItems().size() - e.this.f1386e;
            return this.f1392a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f1383b.inflate(eVar.f1388g, viewGroup, false);
            }
            ((n.a) view).initialize(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(int i10, int i11) {
        this.f1388g = i10;
        this.f1387f = i11;
    }

    public ListAdapter a() {
        if (this.f1390i == null) {
            this.f1390i = new a();
        }
        return this.f1390i;
    }

    public n b(ViewGroup viewGroup) {
        if (this.f1385d == null) {
            this.f1385d = (ExpandedMenuView) this.f1383b.inflate(f.g.f27560i, viewGroup, false);
            if (this.f1390i == null) {
                this.f1390i = new a();
            }
            this.f1385d.setAdapter((ListAdapter) this.f1390i);
            this.f1385d.setOnItemClickListener(this);
        }
        return this.f1385d;
    }

    public void c(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f1385d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean collapseItemActionView(g gVar, i iVar) {
        return false;
    }

    public void d(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f1385d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean expandItemActionView(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public int getId() {
        return this.f1391j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @Override // androidx.appcompat.view.menu.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initForMenu(Context context, g gVar) {
        LayoutInflater from;
        a aVar;
        if (this.f1387f == 0) {
            if (this.f1382a != null) {
                this.f1382a = context;
                if (this.f1383b == null) {
                    from = LayoutInflater.from(context);
                }
            }
            this.f1384c = gVar;
            aVar = this.f1390i;
            if (aVar == null) {
                aVar.notifyDataSetChanged();
                return;
            }
            return;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f1387f);
        this.f1382a = contextThemeWrapper;
        from = LayoutInflater.from(contextThemeWrapper);
        this.f1383b = from;
        this.f1384c = gVar;
        aVar = this.f1390i;
        if (aVar == null) {
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void onCloseMenu(g gVar, boolean z10) {
        m.a aVar = this.f1389h;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f1384c.performItemAction(this.f1390i.getItem(i10), this, 0);
    }

    @Override // androidx.appcompat.view.menu.m
    public void onRestoreInstanceState(Parcelable parcelable) {
        c((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable onSaveInstanceState() {
        if (this.f1385d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        d(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean onSubMenuSelected(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new h(rVar).c(null);
        m.a aVar = this.f1389h;
        if (aVar == null) {
            return true;
        }
        aVar.a(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void setCallback(m.a aVar) {
        this.f1389h = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void updateMenuView(boolean z10) {
        a aVar = this.f1390i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public e(Context context, int i10) {
        this(i10, 0);
        this.f1382a = context;
        this.f1383b = LayoutInflater.from(context);
    }
}
