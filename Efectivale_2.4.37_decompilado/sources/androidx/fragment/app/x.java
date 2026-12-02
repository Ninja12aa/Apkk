package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f3715a = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final FragmentManager f3716b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final FragmentManager.k f3717a;

        /* renamed from: b, reason: collision with root package name */
        final boolean f3718b;

        a(FragmentManager.k kVar, boolean z6) {
            this.f3717a = kVar;
            this.f3718b = z6;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(FragmentManager fragmentManager) {
        this.f3716b = fragmentManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Fragment fragment, Bundle bundle, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().a(fragment, bundle, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentActivityCreated(this.f3716b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Fragment fragment, boolean z6) {
        Context f6 = this.f3716b.x0().f();
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().b(fragment, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentAttached(this.f3716b, fragment, f6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(Fragment fragment, Bundle bundle, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().c(fragment, bundle, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentCreated(this.f3716b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Fragment fragment, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().d(fragment, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentDestroyed(this.f3716b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Fragment fragment, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().e(fragment, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentDetached(this.f3716b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Fragment fragment, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().f(fragment, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentPaused(this.f3716b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Fragment fragment, boolean z6) {
        Context f6 = this.f3716b.x0().f();
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().g(fragment, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentPreAttached(this.f3716b, fragment, f6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Fragment fragment, Bundle bundle, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().h(fragment, bundle, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentPreCreated(this.f3716b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(Fragment fragment, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().i(fragment, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentResumed(this.f3716b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(Fragment fragment, Bundle bundle, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().j(fragment, bundle, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentSaveInstanceState(this.f3716b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(Fragment fragment, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().k(fragment, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentStarted(this.f3716b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(Fragment fragment, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().l(fragment, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentStopped(this.f3716b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Fragment fragment, View view, Bundle bundle, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().m(fragment, view, bundle, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentViewCreated(this.f3716b, fragment, view, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(Fragment fragment, boolean z6) {
        Fragment A0 = this.f3716b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().n(fragment, true);
        }
        Iterator it = this.f3715a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z6 || aVar.f3718b) {
                aVar.f3717a.onFragmentViewDestroyed(this.f3716b, fragment);
            }
        }
    }

    public void o(FragmentManager.k kVar, boolean z6) {
        this.f3715a.add(new a(kVar, z6));
    }

    public void p(FragmentManager.k kVar) {
        synchronized (this.f3715a) {
            try {
                int size = this.f3715a.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    if (((a) this.f3715a.get(i6)).f3717a == kVar) {
                        this.f3715a.remove(i6);
                        break;
                    }
                    i6++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
