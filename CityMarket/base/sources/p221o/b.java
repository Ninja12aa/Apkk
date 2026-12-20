package p221o;

import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.f;

/* JADX INFO: compiled from: ActionMode.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f33759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33760b;

    /* JADX INFO: compiled from: ActionMode.java */
    public interface a {
        boolean a(b bVar, MenuItem menuItem);

        boolean b(b bVar, f fVar);

        boolean c(b bVar, f fVar);

        void d(b bVar);
    }

    public abstract void c();

    public abstract View d();

    public abstract f e();

    public abstract MenuInflater f();

    public abstract CharSequence g();

    public abstract CharSequence h();

    public abstract void i();

    public boolean j() {
        return false;
    }

    public abstract void k(View view);

    public abstract void l(int i10);

    public abstract void m(CharSequence charSequence);

    public abstract void n(int i10);

    public abstract void o(CharSequence charSequence);

    public void p(boolean z10) {
        this.f33760b = z10;
    }
}
