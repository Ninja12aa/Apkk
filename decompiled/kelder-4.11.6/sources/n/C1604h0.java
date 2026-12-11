package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import m.C1568g;
import m.MenuC1570i;
import m.MenuItemC1571j;

/* renamed from: n.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1604h0 extends Q {

    /* renamed from: h0, reason: collision with root package name */
    public final int f11137h0;

    /* renamed from: i0, reason: collision with root package name */
    public final int f11138i0;

    /* renamed from: j0, reason: collision with root package name */
    public InterfaceC1598e0 f11139j0;

    /* renamed from: k0, reason: collision with root package name */
    public MenuItemC1571j f11140k0;

    public C1604h0(Context context, boolean z2) {
        super(context, z2);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f11137h0 = 21;
            this.f11138i0 = 22;
        } else {
            this.f11137h0 = 22;
            this.f11138i0 = 21;
        }
    }

    @Override // n.Q, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C1568g c1568g;
        int i5;
        int pointToPosition;
        int i6;
        if (this.f11139j0 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i5 = headerViewListAdapter.getHeadersCount();
                c1568g = (C1568g) headerViewListAdapter.getWrappedAdapter();
            } else {
                c1568g = (C1568g) adapter;
                i5 = 0;
            }
            MenuItemC1571j item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i6 = pointToPosition - i5) < 0 || i6 >= c1568g.getCount()) ? null : c1568g.getItem(i6);
            MenuItemC1571j menuItemC1571j = this.f11140k0;
            if (menuItemC1571j != item) {
                MenuC1570i menuC1570i = c1568g.f10777a;
                if (menuItemC1571j != null) {
                    this.f11139j0.d(menuC1570i, menuItemC1571j);
                }
                this.f11140k0 = item;
                if (item != null) {
                    this.f11139j0.b(menuC1570i, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i5, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i5 == this.f11137h0) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i5 != this.f11138i0) {
            return super.onKeyDown(i5, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (C1568g) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C1568g) adapter).f10777a.c(false);
        return true;
    }

    public void setHoverListener(InterfaceC1598e0 interfaceC1598e0) {
        this.f11139j0 = interfaceC1598e0;
    }

    @Override // n.Q, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
