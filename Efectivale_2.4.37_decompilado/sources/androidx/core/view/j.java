package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f3035a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f3036b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Map f3037c = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final androidx.lifecycle.e f3038a;

        /* renamed from: b, reason: collision with root package name */
        private LifecycleEventObserver f3039b;

        a(androidx.lifecycle.e eVar, LifecycleEventObserver lifecycleEventObserver) {
            this.f3038a = eVar;
            this.f3039b = lifecycleEventObserver;
            eVar.a(lifecycleEventObserver);
        }

        void a() {
            this.f3038a.c(this.f3039b);
            this.f3039b = null;
        }
    }

    public j(Runnable runnable) {
        this.f3035a = runnable;
    }

    public static /* synthetic */ void a(j jVar, e.b bVar, MenuProvider menuProvider, LifecycleOwner lifecycleOwner, e.a aVar) {
        jVar.getClass();
        if (aVar == e.a.d(bVar)) {
            jVar.c(menuProvider);
            return;
        }
        if (aVar == e.a.ON_DESTROY) {
            jVar.j(menuProvider);
        } else if (aVar == e.a.b(bVar)) {
            jVar.f3036b.remove(menuProvider);
            jVar.f3035a.run();
        }
    }

    public static /* synthetic */ void b(j jVar, MenuProvider menuProvider, LifecycleOwner lifecycleOwner, e.a aVar) {
        jVar.getClass();
        if (aVar == e.a.ON_DESTROY) {
            jVar.j(menuProvider);
        }
    }

    public void c(MenuProvider menuProvider) {
        this.f3036b.add(menuProvider);
        this.f3035a.run();
    }

    public void d(final MenuProvider menuProvider, LifecycleOwner lifecycleOwner) {
        c(menuProvider);
        androidx.lifecycle.e lifecycle = lifecycleOwner.getLifecycle();
        a aVar = (a) this.f3037c.remove(menuProvider);
        if (aVar != null) {
            aVar.a();
        }
        this.f3037c.put(menuProvider, new a(lifecycle, new LifecycleEventObserver() { // from class: androidx.core.view.i
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void c(LifecycleOwner lifecycleOwner2, e.a aVar2) {
                j.b(j.this, menuProvider, lifecycleOwner2, aVar2);
            }
        }));
    }

    public void e(final MenuProvider menuProvider, LifecycleOwner lifecycleOwner, final e.b bVar) {
        androidx.lifecycle.e lifecycle = lifecycleOwner.getLifecycle();
        a aVar = (a) this.f3037c.remove(menuProvider);
        if (aVar != null) {
            aVar.a();
        }
        this.f3037c.put(menuProvider, new a(lifecycle, new LifecycleEventObserver() { // from class: androidx.core.view.h
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void c(LifecycleOwner lifecycleOwner2, e.a aVar2) {
                j.a(j.this, bVar, menuProvider, lifecycleOwner2, aVar2);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f3036b.iterator();
        while (it.hasNext()) {
            ((MenuProvider) it.next()).c(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator it = this.f3036b.iterator();
        while (it.hasNext()) {
            ((MenuProvider) it.next()).b(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator it = this.f3036b.iterator();
        while (it.hasNext()) {
            if (((MenuProvider) it.next()).a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator it = this.f3036b.iterator();
        while (it.hasNext()) {
            ((MenuProvider) it.next()).d(menu);
        }
    }

    public void j(MenuProvider menuProvider) {
        this.f3036b.remove(menuProvider);
        a aVar = (a) this.f3037c.remove(menuProvider);
        if (aVar != null) {
            aVar.a();
        }
        this.f3035a.run();
    }
}
