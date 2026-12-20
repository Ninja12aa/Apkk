package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3043a;

    /* renamed from: b, reason: collision with root package name */
    private a f3044b;

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0040b f3045c;

    public interface a {
        void a(boolean z10);
    }

    /* renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0040b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public b(Context context) {
        this.f3043a = context;
    }

    public abstract boolean a();

    public boolean b() {
        return true;
    }

    public abstract View c();

    public View d(MenuItem menuItem) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public abstract void f(SubMenu subMenu);

    public boolean g() {
        return false;
    }

    public void h() {
        this.f3045c = null;
        this.f3044b = null;
    }

    public void i(a aVar) {
        this.f3044b = aVar;
    }

    public void j(InterfaceC0040b interfaceC0040b) {
        if (this.f3045c != null && interfaceC0040b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f3045c = interfaceC0040b;
    }

    public void k(boolean z10) {
        a aVar = this.f3044b;
        if (aVar != null) {
            aVar.a(z10);
        }
    }
}
