package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.n;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
class m {

    /* renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f3620a = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final n f3621b;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        final n.l f3622a;

        /* renamed from: b, reason: collision with root package name */
        final boolean f3623b;

        a(n.l lVar, boolean z10) {
            this.f3622a = lVar;
            this.f3623b = z10;
        }
    }

    m(n nVar) {
        this.f3621b = nVar;
    }

    void a(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().a(fragment, bundle, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.a(this.f3621b, fragment, bundle);
            }
        }
    }

    void b(Fragment fragment, boolean z10) {
        Context f10 = this.f3621b.t0().f();
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().b(fragment, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.b(this.f3621b, fragment, f10);
            }
        }
    }

    void c(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().c(fragment, bundle, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.c(this.f3621b, fragment, bundle);
            }
        }
    }

    void d(Fragment fragment, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().d(fragment, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.d(this.f3621b, fragment);
            }
        }
    }

    void e(Fragment fragment, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().e(fragment, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.e(this.f3621b, fragment);
            }
        }
    }

    void f(Fragment fragment, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().f(fragment, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.f(this.f3621b, fragment);
            }
        }
    }

    void g(Fragment fragment, boolean z10) {
        Context f10 = this.f3621b.t0().f();
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().g(fragment, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.g(this.f3621b, fragment, f10);
            }
        }
    }

    void h(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().h(fragment, bundle, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.h(this.f3621b, fragment, bundle);
            }
        }
    }

    void i(Fragment fragment, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().i(fragment, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.i(this.f3621b, fragment);
            }
        }
    }

    void j(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().j(fragment, bundle, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.j(this.f3621b, fragment, bundle);
            }
        }
    }

    void k(Fragment fragment, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().k(fragment, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.k(this.f3621b, fragment);
            }
        }
    }

    void l(Fragment fragment, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().l(fragment, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.l(this.f3621b, fragment);
            }
        }
    }

    void m(Fragment fragment, View view, Bundle bundle, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().m(fragment, view, bundle, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.m(this.f3621b, fragment, view, bundle);
            }
        }
    }

    void n(Fragment fragment, boolean z10) {
        Fragment w02 = this.f3621b.w0();
        if (w02 != null) {
            w02.getParentFragmentManager().v0().n(fragment, true);
        }
        Iterator it = this.f3620a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z10 || aVar.f3623b) {
                aVar.f3622a.n(this.f3621b, fragment);
            }
        }
    }

    public void o(n.l lVar, boolean z10) {
        this.f3620a.add(new a(lVar, z10));
    }

    public void p(n.l lVar) {
        synchronized (this.f3620a) {
            try {
                int size = this.f3620a.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        break;
                    }
                    if (((a) this.f3620a.get(i10)).f3622a == lVar) {
                        this.f3620a.remove(i10);
                        break;
                    }
                    i10++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
