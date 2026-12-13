package q;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* loaded from: classes.dex */
public final class J0 extends C1136s0 {

    /* renamed from: A, reason: collision with root package name */
    public final int f15161A;

    /* renamed from: B, reason: collision with root package name */
    public G0 f15162B;

    /* renamed from: C, reason: collision with root package name */
    public p.n f15163C;

    /* renamed from: z, reason: collision with root package name */
    public final int f15164z;

    public J0(Context context, boolean z8) {
        super(context, z8);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f15164z = 21;
            this.f15161A = 22;
        } else {
            this.f15164z = 22;
            this.f15161A = 21;
        }
    }

    @Override // q.C1136s0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        p.i iVar;
        int i9;
        int pointToPosition;
        int i10;
        if (this.f15162B != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i9 = headerViewListAdapter.getHeadersCount();
                iVar = (p.i) headerViewListAdapter.getWrappedAdapter();
            } else {
                iVar = (p.i) adapter;
                i9 = 0;
            }
            p.n item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = pointToPosition - i9) < 0 || i10 >= iVar.getCount()) ? null : iVar.getItem(i10);
            p.n nVar = this.f15163C;
            if (nVar != item) {
                p.l lVar = iVar.f14807a;
                if (nVar != null) {
                    this.f15162B.d(lVar, nVar);
                }
                this.f15163C = item;
                if (item != null) {
                    this.f15162B.o(lVar, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i9 == this.f15164z) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i9 != this.f15161A) {
            return super.onKeyDown(i9, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (p.i) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (p.i) adapter).f14807a.c(false);
        return true;
    }

    public void setHoverListener(G0 g02) {
        this.f15162B = g02;
    }

    @Override // q.C1136s0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
