package d4;

import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import u3.g0;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final com.genexus.android.core.activities.b f26080a;

    /* renamed from: b, reason: collision with root package name */
    private final LinkedHashMap f26081b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Handler f26082c = new Handler(Looper.myLooper());

    private class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final d4.b f26083a;

        private b(d4.b bVar) {
            this.f26083a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f26081b.put(this.f26083a, null);
            if (a.this.f26080a.y()) {
                g0.f34465j.h("AutoRefresh", "Automatic Refresh for " + this.f26083a.getName());
                this.f26083a.e(n.f26144d);
                a.this.c(this.f26083a);
            }
        }
    }

    public a(com.genexus.android.core.activities.b bVar) {
        this.f26080a = bVar;
    }

    private void g(k kVar) {
        b bVar = (b) this.f26081b.get(kVar);
        if (bVar != null) {
            this.f26082c.removeCallbacks(bVar);
        }
        this.f26081b.remove(kVar);
    }

    public void c(k kVar) {
        d4.b bVar;
        if (this.f26081b.get(kVar) == null && (bVar = (d4.b) n5.d.a(d4.b.class, kVar)) != null) {
            if (bVar.getDefinition().j() != 0) {
                b bVar2 = new b(bVar);
                this.f26081b.put(kVar, bVar2);
                this.f26082c.postDelayed(bVar2, r1.j() * 1000);
            }
        }
    }

    public void d() {
        e();
        this.f26081b.clear();
    }

    public void e() {
        Iterator it = this.f26081b.values().iterator();
        while (it.hasNext()) {
            this.f26082c.removeCallbacks((b) it.next());
        }
        Iterator it2 = this.f26081b.keySet().iterator();
        while (it2.hasNext()) {
            this.f26081b.put((k) it2.next(), null);
        }
    }

    public void f() {
        Iterator it = this.f26081b.keySet().iterator();
        while (it.hasNext()) {
            c((k) it.next());
        }
    }

    public void h(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            g((k) it.next());
        }
    }
}
