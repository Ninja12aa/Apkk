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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b implements Scheduler, WorkConstraintsCallback, ExecutionListener {

    /* renamed from: l, reason: collision with root package name */
    private static final String f13512l = i.f("GreedyScheduler");

    /* renamed from: b, reason: collision with root package name */
    private final Context f13513b;

    /* renamed from: e, reason: collision with root package name */
    private final g f13514e;

    /* renamed from: f, reason: collision with root package name */
    private final androidx.work.impl.constraints.b f13515f;

    /* renamed from: h, reason: collision with root package name */
    private a f13517h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13518i;

    /* renamed from: k, reason: collision with root package name */
    Boolean f13520k;

    /* renamed from: g, reason: collision with root package name */
    private final Set f13516g = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    private final Object f13519j = new Object();

    public b(Context context, Configuration configuration, TaskExecutor taskExecutor, g gVar) {
        this.f13513b = context;
        this.f13514e = gVar;
        this.f13515f = new androidx.work.impl.constraints.b(context, taskExecutor, this);
        this.f13517h = new a(this, configuration.k());
    }

    private void g() {
        this.f13520k = Boolean.valueOf(androidx.work.impl.utils.g.b(this.f13513b, this.f13514e.k()));
    }

    private void h() {
        if (!this.f13518i) {
            this.f13514e.o().c(this);
            this.f13518i = true;
        }
    }

    private void i(String str) {
        synchronized (this.f13519j) {
            try {
                Iterator it = this.f13516g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    k kVar = (k) it.next();
                    if (kVar.f5170a.equals(str)) {
                        i.c().a(f13512l, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f13516g.remove(kVar);
                        this.f13515f.d(this.f13516g);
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
        if (this.f13520k == null) {
            g();
        }
        if (!this.f13520k.booleanValue()) {
            i.c().d(f13512l, "Ignoring schedule request in a secondary process", new Throwable[0]);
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
                    a aVar = this.f13517h;
                    if (aVar != null) {
                        aVar.a(kVar);
                    }
                } else if (kVar.b()) {
                    int i6 = Build.VERSION.SDK_INT;
                    if (kVar.f5179j.h()) {
                        i.c().a(f13512l, String.format("Ignoring WorkSpec %s, Requires device idle.", kVar), new Throwable[0]);
                    } else if (i6 >= 24 && kVar.f5179j.e()) {
                        i.c().a(f13512l, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", kVar), new Throwable[0]);
                    } else {
                        hashSet.add(kVar);
                        hashSet2.add(kVar.f5170a);
                    }
                } else {
                    i.c().a(f13512l, String.format("Starting work for %s", kVar.f5170a), new Throwable[0]);
                    this.f13514e.w(kVar.f5170a);
                }
            }
        }
        synchronized (this.f13519j) {
            try {
                if (!hashSet.isEmpty()) {
                    i.c().a(f13512l, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f13516g.addAll(hashSet);
                    this.f13515f.d(this.f13516g);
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
            i.c().a(f13512l, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f13514e.z(str);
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
        if (this.f13520k == null) {
            g();
        }
        if (!this.f13520k.booleanValue()) {
            i.c().d(f13512l, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        i.c().a(f13512l, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.f13517h;
        if (aVar != null) {
            aVar.b(str);
        }
        this.f13514e.z(str);
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            i.c().a(f13512l, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f13514e.w(str);
        }
    }
}
