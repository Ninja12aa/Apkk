package l0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.Configuration;
import androidx.work.i;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Scheduler;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.model.k;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import androidx.work.o;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k0.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements Scheduler, WorkConstraintsCallback, ExecutionListener {

    /* renamed from: l, reason: collision with root package name */
    private static final String f13515l = i.f("GreedyScheduler");

    /* renamed from: b, reason: collision with root package name */
    private final Context f13516b;

    /* renamed from: e, reason: collision with root package name */
    private final g f13517e;

    /* renamed from: f, reason: collision with root package name */
    private final androidx.work.impl.constraints.b f13518f;

    /* renamed from: h, reason: collision with root package name */
    private a f13520h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13521i;

    /* renamed from: k, reason: collision with root package name */
    Boolean f13523k;

    /* renamed from: g, reason: collision with root package name */
    private final Set f13519g = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    private final Object f13522j = new Object();

    public b(Context context, Configuration configuration, TaskExecutor taskExecutor, g gVar) {
        this.f13516b = context;
        this.f13517e = gVar;
        this.f13518f = new androidx.work.impl.constraints.b(context, taskExecutor, this);
        this.f13520h = new a(this, configuration.k());
    }

    private void g() {
        this.f13523k = Boolean.valueOf(androidx.work.impl.utils.g.b(this.f13516b, this.f13517e.k()));
    }

    private void h() {
        if (!this.f13521i) {
            this.f13517e.o().c(this);
            this.f13521i = true;
        }
    }

    private void i(String str) {
        synchronized (this.f13522j) {
            try {
                Iterator it = this.f13519g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    k kVar = (k) it.next();
                    if (kVar.f5170a.equals(str)) {
                        i.c().a(f13515l, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f13519g.remove(kVar);
                        this.f13518f.d(this.f13519g);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.Scheduler
    public void a(k... kVarArr) {
        if (this.f13523k == null) {
            g();
        }
        if (!this.f13523k.booleanValue()) {
            i.c().d(f13515l, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (k kVar : kVarArr) {
            long a7 = kVar.a();
            long currentTimeMillis = System.currentTimeMillis();
            if (kVar.f5171b == o.ENQUEUED) {
                if (currentTimeMillis < a7) {
                    a aVar = this.f13520h;
                    if (aVar != null) {
                        aVar.a(kVar);
                    }
                } else if (kVar.b()) {
                    int i6 = Build.VERSION.SDK_INT;
                    if (kVar.f5179j.h()) {
                        i.c().a(f13515l, String.format("Ignoring WorkSpec %s, Requires device idle.", kVar), new Throwable[0]);
                    } else if (i6 >= 24 && kVar.f5179j.e()) {
                        i.c().a(f13515l, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", kVar), new Throwable[0]);
                    } else {
                        hashSet.add(kVar);
                        hashSet2.add(kVar.f5170a);
                    }
                } else {
                    i.c().a(f13515l, String.format("Starting work for %s", kVar.f5170a), new Throwable[0]);
                    this.f13517e.w(kVar.f5170a);
                }
            }
        }
        synchronized (this.f13522j) {
            try {
                if (!hashSet.isEmpty()) {
                    i.c().a(f13515l, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f13519g.addAll(hashSet);
                    this.f13518f.d(this.f13519g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            i.c().a(f13515l, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f13517e.z(str);
        }
    }

    @Override // androidx.work.impl.Scheduler
    public boolean c() {
        return false;
    }

    @Override // androidx.work.impl.ExecutionListener
    public void d(String str, boolean z6) {
        i(str);
    }

    @Override // androidx.work.impl.Scheduler
    public void e(String str) {
        if (this.f13523k == null) {
            g();
        }
        if (!this.f13523k.booleanValue()) {
            i.c().d(f13515l, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        i.c().a(f13515l, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.f13520h;
        if (aVar != null) {
            aVar.b(str);
        }
        this.f13517e.z(str);
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            i.c().a(f13515l, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f13517e.w(str);
        }
    }
}
