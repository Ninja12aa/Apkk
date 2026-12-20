package p158k;

import E0.L;
import E0.V;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ToolbarActionBar.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends p158k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.d f30942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window.Callback f30943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f30944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<k.a.b> f30948g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f30949h = new a();

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            q qVar = q.this;
            Window.Callback callback = qVar.f30943b;
            Menu menuU = qVar.u();
            f fVar = menuU instanceof f ? (f) menuU : null;
            if (fVar != null) {
                fVar.w();
            }
            try {
                menuU.clear();
                if (!callback.onCreatePanelMenu(0, menuU) || !callback.onPreparePanel(0, null, menuU)) {
                    menuU.clear();
                }
            } finally {
                if (fVar != null) {
                    fVar.v();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public class b implements Toolbar.h {
        public b() {
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public final class c implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f30952a;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void b(@NonNull f fVar, boolean z10) {
            if (this.f30952a) {
                return;
            }
            this.f30952a = true;
            q qVar = q.this;
            qVar.f30942a.h();
            qVar.f30943b.onPanelClosed(108, fVar);
            this.f30952a = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean c(@NonNull f fVar) {
            q.this.f30943b.onMenuOpened(108, fVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public final class d implements f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(@NonNull f fVar) {
            androidx.appcompat.widget.a aVar;
            q qVar = q.this;
            ActionMenuView actionMenuView = qVar.f30942a.f11519a.f11425a;
            boolean z10 = (actionMenuView == null || (aVar = actionMenuView.f11265t) == null || !aVar.n()) ? false : true;
            Window.Callback callback = qVar.f30943b;
            if (z10) {
                callback.onPanelClosed(108, fVar);
            } else if (callback.onPreparePanel(0, null, fVar)) {
                callback.onMenuOpened(108, fVar);
            }
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    public class e {
        public e() {
        }
    }

    public q(@NonNull Toolbar toolbar, CharSequence charSequence, @NonNull Window.Callback callback) {
        b bVar = new b();
        toolbar.getClass();
        androidx.appcompat.widget.d dVar = new androidx.appcompat.widget.d(toolbar, false);
        this.f30942a = dVar;
        callback.getClass();
        this.f30943b = callback;
        dVar.f11529k = callback;
        toolbar.setOnMenuItemClickListener(bVar);
        dVar.setWindowTitle(charSequence);
        this.f30944c = new e();
    }

    @Override // p158k.a
    public final boolean a() {
        return this.f30942a.f();
    }

    @Override // p158k.a
    public final boolean b() {
        androidx.appcompat.widget.d dVar = this.f30942a;
        Toolbar.f fVar = dVar.f11519a.f11417M;
        if (fVar == null || fVar.f11456b == null) {
            return false;
        }
        dVar.collapseActionView();
        return true;
    }

    @Override // p158k.a
    public final void c(boolean z10) {
        if (z10 == this.f30947f) {
            return;
        }
        this.f30947f = z10;
        ArrayList<k.a.b> arrayList = this.f30948g;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
    }

    @Override // p158k.a
    public final int d() {
        return this.f30942a.f11520b;
    }

    @Override // p158k.a
    public final Context e() {
        return this.f30942a.f11519a.getContext();
    }

    @Override // p158k.a
    public final boolean f() {
        androidx.appcompat.widget.d dVar = this.f30942a;
        Toolbar toolbar = dVar.f11519a;
        a aVar = this.f30949h;
        toolbar.removeCallbacks(aVar);
        Toolbar toolbar2 = dVar.f11519a;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        toolbar2.postOnAnimation(aVar);
        return true;
    }

    @Override // p158k.a
    public final void g() {
    }

    @Override // p158k.a
    public final void h() {
        this.f30942a.f11519a.removeCallbacks(this.f30949h);
    }

    @Override // p158k.a
    public final boolean i(int i10, KeyEvent keyEvent) {
        Menu menuU = u();
        if (menuU == null) {
            return false;
        }
        menuU.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuU.performShortcut(i10, keyEvent, 0);
    }

    @Override // p158k.a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // p158k.a
    public final boolean k() {
        return this.f30942a.f11519a.t();
    }

    @Override // p158k.a
    public final void l(ColorDrawable colorDrawable) {
        this.f30942a.f11519a.setBackground(colorDrawable);
    }

    @Override // p158k.a
    public final void m(boolean z10) {
    }

    @Override // p158k.a
    public final void n(boolean z10) {
        androidx.appcompat.widget.d dVar = this.f30942a;
        dVar.j((dVar.f11520b & (-5)) | 4);
    }

    @Override // p158k.a
    public final void o() {
        androidx.appcompat.widget.d dVar = this.f30942a;
        dVar.j(dVar.f11520b & (-9));
    }

    @Override // p158k.a
    public final void p(String str) {
        this.f30942a.q(str);
    }

    @Override // p158k.a
    public final void q(boolean z10) {
    }

    @Override // p158k.a
    public final void r() {
        androidx.appcompat.widget.d dVar = this.f30942a;
        dVar.setTitle(dVar.f11519a.getContext().getText(R.string.app_name));
    }

    @Override // p158k.a
    public final void s(CharSequence charSequence) {
        this.f30942a.setWindowTitle(charSequence);
    }

    public final Menu u() {
        boolean z10 = this.f30946e;
        androidx.appcompat.widget.d dVar = this.f30942a;
        if (!z10) {
            c cVar = new c();
            d dVar2 = new d();
            Toolbar toolbar = dVar.f11519a;
            toolbar.f11418N = cVar;
            toolbar.f11419O = dVar2;
            ActionMenuView actionMenuView = toolbar.f11425a;
            if (actionMenuView != null) {
                actionMenuView.f11266u = cVar;
                actionMenuView.f11267v = dVar2;
            }
            this.f30946e = true;
        }
        return dVar.f11519a.getMenu();
    }
}
