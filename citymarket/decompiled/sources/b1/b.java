package b1;

import a1.e;
import a1.j;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.l;
import androidx.work.u;
import d1.c;
import d1.d;
import h1.p;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class b implements e, c, a1.b {

    /* renamed from: i, reason: collision with root package name */
    private static final String f5224i = l.f("GreedyScheduler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f5225a;

    /* renamed from: b, reason: collision with root package name */
    private final j f5226b;

    /* renamed from: c, reason: collision with root package name */
    private final d f5227c;

    /* renamed from: e, reason: collision with root package name */
    private a f5229e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f5230f;

    /* renamed from: h, reason: collision with root package name */
    Boolean f5232h;

    /* renamed from: d, reason: collision with root package name */
    private final Set f5228d = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    private final Object f5231g = new Object();

    public b(Context context, androidx.work.b bVar, j1.a aVar, j jVar) {
        this.f5225a = context;
        this.f5226b = jVar;
        this.f5227c = new d(context, aVar, this);
        this.f5229e = new a(this, bVar.k());
    }

    private void g() {
        this.f5232h = Boolean.valueOf(i1.j.b(this.f5225a, this.f5226b.k()));
    }

    private void h() {
        if (this.f5230f) {
            return;
        }
        this.f5226b.o().d(this);
        this.f5230f = true;
    }

    private void i(String str) {
        synchronized (this.f5231g) {
            try {
                Iterator it = this.f5228d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    p pVar = (p) it.next();
                    if (pVar.f28359a.equals(str)) {
                        l.c().a(f5224i, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f5228d.remove(pVar);
                        this.f5227c.d(this.f5228d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a1.e
    public boolean a() {
        return false;
    }

    @Override // d1.c
    public void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            l.c().a(f5224i, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f5226b.z(str);
        }
    }

    @Override // a1.b
    public void c(String str, boolean z10) {
        i(str);
    }

    @Override // a1.e
    public void d(String str) {
        if (this.f5232h == null) {
            g();
        }
        if (!this.f5232h.booleanValue()) {
            l.c().d(f5224i, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        l.c().a(f5224i, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.f5229e;
        if (aVar != null) {
            aVar.b(str);
        }
        this.f5226b.z(str);
    }

    @Override // a1.e
    public void e(p... pVarArr) {
        if (this.f5232h == null) {
            g();
        }
        if (!this.f5232h.booleanValue()) {
            l.c().d(f5224i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (p pVar : pVarArr) {
            long a10 = pVar.a();
            long currentTimeMillis = System.currentTimeMillis();
            if (pVar.f28360b == u.ENQUEUED) {
                if (currentTimeMillis < a10) {
                    a aVar = this.f5229e;
                    if (aVar != null) {
                        aVar.a(pVar);
                    }
                } else if (pVar.b()) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 23 && pVar.f28368j.h()) {
                        l.c().a(f5224i, String.format("Ignoring WorkSpec %s, Requires device idle.", pVar), new Throwable[0]);
                    } else if (i10 < 24 || !pVar.f28368j.e()) {
                        hashSet.add(pVar);
                        hashSet2.add(pVar.f28359a);
                    } else {
                        l.c().a(f5224i, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", pVar), new Throwable[0]);
                    }
                } else {
                    l.c().a(f5224i, String.format("Starting work for %s", pVar.f28359a), new Throwable[0]);
                    this.f5226b.w(pVar.f28359a);
                }
            }
        }
        synchronized (this.f5231g) {
            try {
                if (!hashSet.isEmpty()) {
                    l.c().a(f5224i, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f5228d.addAll(hashSet);
                    this.f5227c.d(this.f5228d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // d1.c
    public void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            l.c().a(f5224i, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f5226b.w(str);
        }
    }
}
