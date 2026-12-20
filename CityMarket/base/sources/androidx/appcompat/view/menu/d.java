package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: ListMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f11092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f11093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f11094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f11095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j.a f11098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f11099h;

    /* JADX INFO: compiled from: ListMenuPresenter.java */
    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11100a = -1;

        public a() {
            a();
        }

        public final void a() {
            f fVar = d.this.f11094c;
            h hVar = fVar.f11130v;
            if (hVar != null) {
                fVar.i();
                ArrayList<h> arrayList = fVar.f11118j;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayList.get(i10) == hVar) {
                        this.f11100a = i10;
                        return;
                    }
                }
            }
            this.f11100a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final h getItem(int i10) {
            d dVar = d.this;
            f fVar = dVar.f11094c;
            fVar.i();
            ArrayList<h> arrayList = fVar.f11118j;
            dVar.getClass();
            int i11 = this.f11100a;
            if (i11 >= 0 && i10 >= i11) {
                i10++;
            }
            return arrayList.get(i10);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            d dVar = d.this;
            f fVar = dVar.f11094c;
            fVar.i();
            int size = fVar.f11118j.size();
            dVar.getClass();
            return this.f11100a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                d dVar = d.this;
                view = dVar.f11093b.inflate(dVar.f11097f, viewGroup, false);
            }
            ((k.a) view).d(getItem(i10));
            return view;
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public d(int i10, int i11) {
        this.f11097f = i10;
        this.f11096e = i11;
    }

    public d(Context context, int i10) {
        this(i10, 0);
        this.f11092a = context;
        this.f11093b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void b(f fVar, boolean z10) {
        j.a aVar = this.f11098g;
        if (aVar != null) {
            aVar.b(fVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(boolean z10) {
        a aVar = this.f11099h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(j.a aVar) {
        throw null;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean f(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void g(Context context, f fVar) {
        int i10 = this.f11096e;
        if (i10 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
            this.f11092a = contextThemeWrapper;
            this.f11093b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f11092a != null) {
            this.f11092a = context;
            if (this.f11093b == null) {
                this.f11093b = LayoutInflater.from(context);
            }
        }
        this.f11094c = fVar;
        a aVar = this.f11099h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean i(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        g gVar = new g(mVar);
        f fVar = gVar.f11133a;
        androidx.appcompat.app.e.a aVar = new androidx.appcompat.app.e.a(fVar.f11109a);
        d dVar = new d(aVar.getContext(), R.layout.abc_list_menu_item_layout);
        gVar.f11135c = dVar;
        dVar.f11098g = gVar;
        fVar.b(dVar, fVar.f11109a);
        d dVar2 = gVar.f11135c;
        if (dVar2.f11099h == null) {
            dVar2.f11099h = dVar2.new a();
        }
        aVar.setAdapter(dVar2.f11099h, gVar);
        View view = fVar.f11123o;
        if (view != null) {
            aVar.setCustomTitle(view);
        } else {
            aVar.setIcon(fVar.f11122n).setTitle(fVar.f11121m);
        }
        aVar.setOnKeyListener(gVar);
        androidx.appcompat.app.e eVarCreate = aVar.create();
        gVar.f11134b = eVarCreate;
        eVarCreate.setOnDismissListener(gVar);
        WindowManager.LayoutParams attributes = gVar.f11134b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        gVar.f11134b.show();
        j.a aVar2 = this.f11098g;
        if (aVar2 == null) {
            return true;
        }
        aVar2.c(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j(h hVar) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f11094c.q(this.f11099h.getItem(i10), this, 0);
    }
}
