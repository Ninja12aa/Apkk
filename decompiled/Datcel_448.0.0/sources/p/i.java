package p;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final l f14807a;

    /* renamed from: b, reason: collision with root package name */
    public int f14808b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14809c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14810d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f14811e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14812f;

    public i(l lVar, LayoutInflater layoutInflater, boolean z8, int i9) {
        this.f14810d = z8;
        this.f14811e = layoutInflater;
        this.f14807a = lVar;
        this.f14812f = i9;
        a();
    }

    public final void a() {
        l lVar = this.f14807a;
        n nVar = lVar.f14822I;
        if (nVar != null) {
            lVar.i();
            ArrayList arrayList = lVar.f14834w;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (((n) arrayList.get(i9)) == nVar) {
                    this.f14808b = i9;
                    return;
                }
            }
        }
        this.f14808b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final n getItem(int i9) {
        ArrayList l;
        l lVar = this.f14807a;
        if (this.f14810d) {
            lVar.i();
            l = lVar.f14834w;
        } else {
            l = lVar.l();
        }
        int i10 = this.f14808b;
        if (i10 >= 0 && i9 >= i10) {
            i9++;
        }
        return (n) l.get(i9);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        l lVar = this.f14807a;
        if (this.f14810d) {
            lVar.i();
            l = lVar.f14834w;
        } else {
            l = lVar.l();
        }
        return this.f14808b < 0 ? l.size() : l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        boolean z8 = false;
        if (view == null) {
            view = this.f14811e.inflate(this.f14812f, viewGroup, false);
        }
        int i10 = getItem(i9).f14857b;
        int i11 = i9 - 1;
        int i12 = i11 >= 0 ? getItem(i11).f14857b : i10;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f14807a.m() && i10 != i12) {
            z8 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z8);
        y yVar = (y) view;
        if (this.f14809c) {
            listMenuItemView.setForceShowIcon(true);
        }
        yVar.b(getItem(i9));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
