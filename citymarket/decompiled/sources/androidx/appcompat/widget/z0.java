package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.g;

/* loaded from: classes.dex */
public class z0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f2038a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.view.menu.g f2039b;

    /* renamed from: c, reason: collision with root package name */
    private final View f2040c;

    /* renamed from: d, reason: collision with root package name */
    final androidx.appcompat.view.menu.l f2041d;

    /* renamed from: e, reason: collision with root package name */
    c f2042e;

    class a implements g.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean onMenuItemSelected(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            c cVar = z0.this.f2042e;
            if (cVar != null) {
                return cVar.onMenuItemClick(menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void onMenuModeChange(androidx.appcompat.view.menu.g gVar) {
        }
    }

    class b implements PopupWindow.OnDismissListener {
        b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            z0.this.getClass();
        }
    }

    public interface c {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public z0(Context context, View view) {
        this(context, view, 0);
    }

    public Menu a() {
        return this.f2039b;
    }

    public void b(c cVar) {
        this.f2042e = cVar;
    }

    public void c() {
        this.f2041d.k();
    }

    public z0(Context context, View view, int i10) {
        this(context, view, i10, f.a.H, 0);
    }

    public z0(Context context, View view, int i10, int i11, int i12) {
        this.f2038a = context;
        this.f2040c = view;
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        this.f2039b = gVar;
        gVar.setCallback(new a());
        androidx.appcompat.view.menu.l lVar = new androidx.appcompat.view.menu.l(context, gVar, view, false, i11, i12);
        this.f2041d = lVar;
        lVar.h(i10);
        lVar.i(new b());
    }
}
