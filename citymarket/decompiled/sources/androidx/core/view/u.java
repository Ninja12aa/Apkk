package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f3105a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f3106b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Map f3107c = new HashMap();

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        final androidx.lifecycle.i f3108a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.lifecycle.m f3109b;

        a(androidx.lifecycle.i iVar, androidx.lifecycle.m mVar) {
            this.f3108a = iVar;
            this.f3109b = mVar;
            iVar.a(mVar);
        }

        void a() {
            this.f3108a.c(this.f3109b);
            this.f3109b = null;
        }
    }

    public u(Runnable runnable) {
        this.f3105a = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(w wVar, androidx.lifecycle.o oVar, i.a aVar) {
        if (aVar == i.a.ON_DESTROY) {
            l(wVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(i.b bVar, w wVar, androidx.lifecycle.o oVar, i.a aVar) {
        if (aVar == i.a.d(bVar)) {
            c(wVar);
            return;
        }
        if (aVar == i.a.ON_DESTROY) {
            l(wVar);
        } else if (aVar == i.a.b(bVar)) {
            this.f3106b.remove(wVar);
            this.f3105a.run();
        }
    }

    public void c(w wVar) {
        this.f3106b.add(wVar);
        this.f3105a.run();
    }

    public void d(final w wVar, androidx.lifecycle.o oVar) {
        c(wVar);
        androidx.lifecycle.i lifecycle = oVar.getLifecycle();
        a aVar = (a) this.f3107c.remove(wVar);
        if (aVar != null) {
            aVar.a();
        }
        this.f3107c.put(wVar, new a(lifecycle, new androidx.lifecycle.m(wVar) { // from class: androidx.core.view.s
            @Override // androidx.lifecycle.m
            public final void c(androidx.lifecycle.o oVar2, i.a aVar2) {
                u.this.f(null, oVar2, aVar2);
            }
        }));
    }

    public void e(final w wVar, androidx.lifecycle.o oVar, final i.b bVar) {
        androidx.lifecycle.i lifecycle = oVar.getLifecycle();
        a aVar = (a) this.f3107c.remove(wVar);
        if (aVar != null) {
            aVar.a();
        }
        this.f3107c.put(wVar, new a(lifecycle, new androidx.lifecycle.m(bVar, wVar) { // from class: androidx.core.view.t

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i.b f3104b;

            @Override // androidx.lifecycle.m
            public final void c(androidx.lifecycle.o oVar2, i.a aVar2) {
                u.this.g(this.f3104b, null, oVar2, aVar2);
            }
        }));
    }

    public void h(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f3106b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public void i(Menu menu) {
        Iterator it = this.f3106b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public boolean j(MenuItem menuItem) {
        Iterator it = this.f3106b.iterator();
        if (!it.hasNext()) {
            return false;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    public void k(Menu menu) {
        Iterator it = this.f3106b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public void l(w wVar) {
        this.f3106b.remove(wVar);
        a aVar = (a) this.f3107c.remove(wVar);
        if (aVar != null) {
            aVar.a();
        }
        this.f3105a.run();
    }
}
