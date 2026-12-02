package m;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final h f11617a;

    /* renamed from: b, reason: collision with root package name */
    public int f11618b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11619c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11620d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f11621e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11622f;

    public f(h hVar, LayoutInflater layoutInflater, boolean z3, int i6) {
        this.f11620d = z3;
        this.f11621e = layoutInflater;
        this.f11617a = hVar;
        this.f11622f = i6;
        a();
    }

    public final void a() {
        h hVar = this.f11617a;
        i iVar = hVar.f11641s;
        if (iVar != null) {
            hVar.i();
            ArrayList arrayList = hVar.j;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((i) arrayList.get(i6)) == iVar) {
                    this.f11618b = i6;
                    return;
                }
            }
        }
        this.f11618b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i getItem(int i6) {
        ArrayList k6;
        boolean z3 = this.f11620d;
        h hVar = this.f11617a;
        if (z3) {
            hVar.i();
            k6 = hVar.j;
        } else {
            k6 = hVar.k();
        }
        int i7 = this.f11618b;
        if (i7 >= 0 && i6 >= i7) {
            i6++;
        }
        return (i) k6.get(i6);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList k6;
        boolean z3 = this.f11620d;
        h hVar = this.f11617a;
        if (z3) {
            hVar.i();
            k6 = hVar.j;
        } else {
            k6 = hVar.k();
        }
        if (this.f11618b < 0) {
            return k6.size();
        }
        return k6.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public final View getView(int i6, View view, ViewGroup viewGroup) {
        int i7;
        boolean z3 = false;
        if (view == null) {
            view = this.f11621e.inflate(this.f11622f, viewGroup, false);
        }
        int i8 = getItem(i6).f11646b;
        int i9 = i6 - 1;
        if (i9 >= 0) {
            i7 = getItem(i9).f11646b;
        } else {
            i7 = i8;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f11617a.l() && i8 != i7) {
            z3 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z3);
        o oVar = (o) view;
        if (this.f11619c) {
            listMenuItemView.setForceShowIcon(true);
        }
        oVar.a(getItem(i6));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
