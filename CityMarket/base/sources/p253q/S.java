package p253q;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MenuPopupWindow.java */
/* JADX INFO: loaded from: classes.dex */
public class S extends P implements Q {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Method f34679D;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public androidx.appcompat.view.menu.b.c f34680C;

    /* JADX INFO: compiled from: MenuPopupWindow.java */
    public static class a {
        private a() {
        }

        public static void a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        public static void b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: compiled from: MenuPopupWindow.java */
    public static class b {
        private b() {
        }

        public static void a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setTouchModal(z10);
        }
    }

    /* JADX INFO: compiled from: MenuPopupWindow.java */
    public static class c extends K {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f34681m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f34682n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Q f34683o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public h f34684p;

        public c(Context context, boolean z10) {
            super(context, z10);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f34681m = 21;
                this.f34682n = 22;
            } else {
                this.f34681m = 22;
                this.f34682n = 21;
            }
        }

        @Override // p253q.K, android.view.View
        public final boolean onHoverEvent(MotionEvent motionEvent) {
            e eVar;
            int headersCount;
            int iPointToPosition;
            int i10;
            if (this.f34683o != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    eVar = (e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eVar = (e) adapter;
                    headersCount = 0;
                }
                h item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = iPointToPosition - headersCount) < 0 || i10 >= eVar.getCount()) ? null : eVar.getItem(i10);
                h hVar = this.f34684p;
                if (hVar != item) {
                    f fVar = eVar.f11102a;
                    if (hVar != null) {
                        this.f34683o.n(fVar, hVar);
                    }
                    this.f34684p = item;
                    if (item != null) {
                        this.f34683o.c(fVar, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i10 == this.f34681m) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i10 != this.f34682n) {
                return super.onKeyDown(i10, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (e) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (e) adapter).f11102a.c(false);
            return true;
        }

        public void setHoverListener(Q q10) {
            this.f34683o = q10;
        }

        @Override // p253q.K, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f34679D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public S(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // p253q.Q
    public final void c(@NonNull f fVar, @NonNull h hVar) {
        androidx.appcompat.view.menu.b.c cVar = this.f34680C;
        if (cVar != null) {
            cVar.c(fVar, hVar);
        }
    }

    @Override // p253q.Q
    public final void n(@NonNull f fVar, @NonNull h hVar) {
        androidx.appcompat.view.menu.b.c cVar = this.f34680C;
        if (cVar != null) {
            cVar.n(fVar, hVar);
        }
    }

    @Override // p253q.P
    @NonNull
    public final K p(Context context, boolean z10) {
        c cVar = new c(context, z10);
        cVar.setHoverListener(this);
        return cVar;
    }
}
