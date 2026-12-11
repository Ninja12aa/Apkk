package m;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* renamed from: m.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1572k implements InterfaceC1578q, InterfaceC1576o, AdapterView.OnItemClickListener {

    /* renamed from: S, reason: collision with root package name */
    public Rect f10830S;

    public static int l(ListAdapter listAdapter, Context context, int i5) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i6 = 0;
        int i7 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i8 = 0; i8 < count; i8++) {
            int itemViewType = listAdapter.getItemViewType(i8);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i8, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i5) {
                return i5;
            }
            if (measuredWidth > i6) {
                i6 = measuredWidth;
            }
        }
        return i6;
    }

    public static boolean t(MenuC1570i menuC1570i) {
        int size = menuC1570i.f10789f.size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = menuC1570i.getItem(i5);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // m.InterfaceC1576o
    public final boolean d(MenuItemC1571j menuItemC1571j) {
        return false;
    }

    @Override // m.InterfaceC1576o
    public final boolean j(MenuItemC1571j menuItemC1571j) {
        return false;
    }

    public abstract void k(MenuC1570i menuC1570i);

    public abstract void m(View view);

    public abstract void n(boolean z2);

    public abstract void o(int i5);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i5, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C1568g) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C1568g) listAdapter).f10777a.p((MenuItem) listAdapter.getItem(i5), this, !(this instanceof ViewOnKeyListenerC1567f) ? 0 : 4);
    }

    public abstract void p(int i5);

    public abstract void q(PopupWindow.OnDismissListener onDismissListener);

    public abstract void r(boolean z2);

    public abstract void s(int i5);

    @Override // m.InterfaceC1576o
    public final void e(Context context, MenuC1570i menuC1570i) {
    }
}
