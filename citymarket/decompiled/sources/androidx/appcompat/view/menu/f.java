package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    g f1394a;

    /* renamed from: b, reason: collision with root package name */
    private int f1395b = -1;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1396c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f1397d;

    /* renamed from: e, reason: collision with root package name */
    private final LayoutInflater f1398e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1399f;

    public f(g gVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f1397d = z10;
        this.f1398e = layoutInflater;
        this.f1394a = gVar;
        this.f1399f = i10;
        a();
    }

    void a() {
        i expandedItem = this.f1394a.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<i> nonActionItems = this.f1394a.getNonActionItems();
            int size = nonActionItems.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (nonActionItems.get(i10) == expandedItem) {
                    this.f1395b = i10;
                    return;
                }
            }
        }
        this.f1395b = -1;
    }

    public g b() {
        return this.f1394a;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public i getItem(int i10) {
        ArrayList<i> nonActionItems = this.f1397d ? this.f1394a.getNonActionItems() : this.f1394a.getVisibleItems();
        int i11 = this.f1395b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return nonActionItems.get(i10);
    }

    public void d(boolean z10) {
        this.f1396c = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> nonActionItems = this.f1397d ? this.f1394a.getNonActionItems() : this.f1394a.getVisibleItems();
        int i10 = this.f1395b;
        int size = nonActionItems.size();
        return i10 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f1398e.inflate(this.f1399f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f1394a.isGroupDividerEnabled() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.f1396c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.initialize(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
