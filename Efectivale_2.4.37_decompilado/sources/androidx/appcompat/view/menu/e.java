package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends BaseAdapter {

    /* renamed from: b, reason: collision with root package name */
    MenuBuilder f1047b;

    /* renamed from: e, reason: collision with root package name */
    private int f1048e = -1;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1049f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f1050g;

    /* renamed from: h, reason: collision with root package name */
    private final LayoutInflater f1051h;

    /* renamed from: i, reason: collision with root package name */
    private final int f1052i;

    public e(MenuBuilder menuBuilder, LayoutInflater layoutInflater, boolean z6, int i6) {
        this.f1050g = z6;
        this.f1051h = layoutInflater;
        this.f1047b = menuBuilder;
        this.f1052i = i6;
        a();
    }

    void a() {
        g x6 = this.f1047b.x();
        if (x6 != null) {
            ArrayList B = this.f1047b.B();
            int size = B.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((g) B.get(i6)) == x6) {
                    this.f1048e = i6;
                    return;
                }
            }
        }
        this.f1048e = -1;
    }

    public MenuBuilder b() {
        return this.f1047b;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public g getItem(int i6) {
        ArrayList G;
        if (this.f1050g) {
            G = this.f1047b.B();
        } else {
            G = this.f1047b.G();
        }
        int i7 = this.f1048e;
        if (i7 >= 0 && i6 >= i7) {
            i6++;
        }
        return (g) G.get(i6);
    }

    public void d(boolean z6) {
        this.f1049f = z6;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList G;
        if (this.f1050g) {
            G = this.f1047b.B();
        } else {
            G = this.f1047b.G();
        }
        if (this.f1048e < 0) {
            return G.size();
        }
        return G.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        int i7;
        boolean z6;
        if (view == null) {
            view = this.f1051h.inflate(this.f1052i, viewGroup, false);
        }
        int groupId = getItem(i6).getGroupId();
        int i8 = i6 - 1;
        if (i8 >= 0) {
            i7 = getItem(i8).getGroupId();
        } else {
            i7 = groupId;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f1047b.H() && groupId != i7) {
            z6 = true;
        } else {
            z6 = false;
        }
        listMenuItemView.setGroupDividerEnabled(z6);
        MenuView.ItemView itemView = (MenuView.ItemView) view;
        if (this.f1049f) {
            listMenuItemView.setForceShowIcon(true);
        }
        itemView.d(getItem(i6), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
