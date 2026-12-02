package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1424h0 extends Q {

    /* renamed from: i0, reason: collision with root package name */
    public final int f11935i0;

    /* renamed from: j0, reason: collision with root package name */
    public final int f11936j0;

    /* renamed from: k0, reason: collision with root package name */
    public InterfaceC1418e0 f11937k0;

    /* renamed from: l0, reason: collision with root package name */
    public m.i f11938l0;

    public C1424h0(Context context, boolean z3) {
        super(context, z3);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f11935i0 = 21;
            this.f11936j0 = 22;
        } else {
            this.f11935i0 = 22;
            this.f11936j0 = 21;
        }
    }

    @Override // n.Q, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        m.f fVar;
        int i6;
        m.i iVar;
        int pointToPosition;
        int i7;
        if (this.f11937k0 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i6 = headerViewListAdapter.getHeadersCount();
                fVar = (m.f) headerViewListAdapter.getWrappedAdapter();
            } else {
                fVar = (m.f) adapter;
                i6 = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i7 = pointToPosition - i6) >= 0 && i7 < fVar.getCount()) {
                iVar = fVar.getItem(i7);
            } else {
                iVar = null;
            }
            m.i iVar2 = this.f11938l0;
            if (iVar2 != iVar) {
                m.h hVar = fVar.f11617a;
                if (iVar2 != null) {
                    this.f11937k0.n(hVar, iVar2);
                }
                this.f11938l0 = iVar;
                if (iVar != null) {
                    this.f11937k0.f(hVar, iVar);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        m.f fVar;
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i6 == this.f11935i0) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView != null && i6 == this.f11936j0) {
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                fVar = (m.f) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            } else {
                fVar = (m.f) adapter;
            }
            fVar.f11617a.c(false);
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    public void setHoverListener(InterfaceC1418e0 interfaceC1418e0) {
        this.f11937k0 = interfaceC1418e0;
    }

    @Override // n.Q, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
