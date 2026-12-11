package w0;

import android.view.MenuItem;
import androidx.fragment.app.C0644a0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: w0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1826k {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f12355a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f12356b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f12357c = new HashMap();

    public C1826k(Runnable runnable) {
        this.f12355a = runnable;
    }

    public final boolean a(MenuItem menuItem) {
        Iterator it = this.f12356b.iterator();
        while (it.hasNext()) {
            if (((C0644a0) ((InterfaceC1827l) it.next())).f5912a.p(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void b(InterfaceC1827l interfaceC1827l) {
        this.f12356b.remove(interfaceC1827l);
        C1825j c1825j = (C1825j) this.f12357c.remove(interfaceC1827l);
        if (c1825j != null) {
            c1825j.f12351a.b(c1825j.f12352b);
            c1825j.f12352b = null;
        }
        this.f12355a.run();
    }
}
