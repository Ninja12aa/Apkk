package m;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* renamed from: m.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1568g extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final MenuC1570i f10777a;

    /* renamed from: b, reason: collision with root package name */
    public int f10778b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10779c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10780d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f10781e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10782f;

    public C1568g(MenuC1570i menuC1570i, LayoutInflater layoutInflater, boolean z2, int i5) {
        this.f10780d = z2;
        this.f10781e = layoutInflater;
        this.f10777a = menuC1570i;
        this.f10782f = i5;
        a();
    }

    public final void a() {
        MenuC1570i menuC1570i = this.f10777a;
        MenuItemC1571j menuItemC1571j = menuC1570i.f10801s;
        if (menuItemC1571j != null) {
            menuC1570i.i();
            ArrayList arrayList = menuC1570i.j;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (((MenuItemC1571j) arrayList.get(i5)) == menuItemC1571j) {
                    this.f10778b = i5;
                    return;
                }
            }
        }
        this.f10778b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final MenuItemC1571j getItem(int i5) {
        ArrayList k6;
        MenuC1570i menuC1570i = this.f10777a;
        if (this.f10780d) {
            menuC1570i.i();
            k6 = menuC1570i.j;
        } else {
            k6 = menuC1570i.k();
        }
        int i6 = this.f10778b;
        if (i6 >= 0 && i5 >= i6) {
            i5++;
        }
        return (MenuItemC1571j) k6.get(i5);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList k6;
        MenuC1570i menuC1570i = this.f10777a;
        if (this.f10780d) {
            menuC1570i.i();
            k6 = menuC1570i.j;
        } else {
            k6 = menuC1570i.k();
        }
        return this.f10778b < 0 ? k6.size() : k6.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i5) {
        return i5;
    }

    @Override // android.widget.Adapter
    public final View getView(int i5, View view, ViewGroup viewGroup) {
        boolean z2 = false;
        if (view == null) {
            view = this.f10781e.inflate(this.f10782f, viewGroup, false);
        }
        int i6 = getItem(i5).f10806b;
        int i7 = i5 - 1;
        int i8 = i7 >= 0 ? getItem(i7).f10806b : i6;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f10777a.l() && i6 != i8) {
            z2 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z2);
        InterfaceC1577p interfaceC1577p = (InterfaceC1577p) view;
        if (this.f10779c) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC1577p.a(getItem(i5));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
