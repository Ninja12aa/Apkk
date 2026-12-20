package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: MenuAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f11102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11103b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f11106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11107f;

    public e(f fVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f11105d = z10;
        this.f11106e = layoutInflater;
        this.f11102a = fVar;
        this.f11107f = i10;
        a();
    }

    public final void a() {
        f fVar = this.f11102a;
        h hVar = fVar.f11130v;
        if (hVar != null) {
            fVar.i();
            ArrayList<h> arrayList = fVar.f11118j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10) == hVar) {
                    this.f11103b = i10;
                    return;
                }
            }
        }
        this.f11103b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final h getItem(int i10) {
        ArrayList<h> arrayListL;
        boolean z10 = this.f11105d;
        f fVar = this.f11102a;
        if (z10) {
            fVar.i();
            arrayListL = fVar.f11118j;
        } else {
            arrayListL = fVar.l();
        }
        int i11 = this.f11103b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListL.get(i10);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList<h> arrayListL;
        boolean z10 = this.f11105d;
        f fVar = this.f11102a;
        if (z10) {
            fVar.i();
            arrayListL = fVar.f11118j;
        } else {
            arrayListL = fVar.l();
        }
        return this.f11103b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        boolean z10 = false;
        if (view == null) {
            view = this.f11106e.inflate(this.f11107f, viewGroup, false);
        }
        int i11 = getItem(i10).f11140b;
        int i12 = i10 - 1;
        int i13 = i12 >= 0 ? getItem(i12).f11140b : i11;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f11102a.m() && i11 != i13) {
            z10 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z10);
        k.a aVar = (k.a) view;
        if (this.f11104c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i10));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
