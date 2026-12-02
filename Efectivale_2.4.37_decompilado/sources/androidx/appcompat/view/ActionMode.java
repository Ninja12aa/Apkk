package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class ActionMode {

    /* renamed from: b, reason: collision with root package name */
    private Object f845b;

    /* renamed from: e, reason: collision with root package name */
    private boolean f846e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Callback {
        void a(ActionMode actionMode);

        boolean b(ActionMode actionMode, Menu menu);

        boolean c(ActionMode actionMode, Menu menu);

        boolean d(ActionMode actionMode, MenuItem menuItem);
    }

    public abstract void c();

    public abstract View d();

    public abstract Menu e();

    public abstract MenuInflater f();

    public abstract CharSequence g();

    public Object h() {
        return this.f845b;
    }

    public abstract CharSequence i();

    public boolean j() {
        return this.f846e;
    }

    public abstract void k();

    public abstract boolean l();

    public abstract void m(View view);

    public abstract void n(int i6);

    public abstract void o(CharSequence charSequence);

    public void p(Object obj) {
        this.f845b = obj;
    }

    public abstract void q(int i6);

    public abstract void r(CharSequence charSequence);

    public void s(boolean z6) {
        this.f846e = z6;
    }
}
