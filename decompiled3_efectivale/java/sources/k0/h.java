package k0;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.i;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import androidx.work.impl.model.k;
import androidx.work.impl.utils.l;
import androidx.work.impl.utils.m;
import androidx.work.impl.utils.n;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import androidx.work.o;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class h implements Runnable {

    /* renamed from: w, reason: collision with root package name */
    static final String f13161w = i.f("WorkerWrapper");

    /* renamed from: b, reason: collision with root package name */
    Context f13162b;

    /* renamed from: e, reason: collision with root package name */
    private String f13163e;

    /* renamed from: f, reason: collision with root package name */
    private List f13164f;

    /* renamed from: g, reason: collision with root package name */
    private WorkerParameters.a f13165g;

    /* renamed from: h, reason: collision with root package name */
    k f13166h;

    /* renamed from: i, reason: collision with root package name */
    ListenableWorker f13167i;

    /* renamed from: j, reason: collision with root package name */
    TaskExecutor f13168j;

    /* renamed from: l, reason: collision with root package name */
    private Configuration f13170l;

    /* renamed from: m, reason: collision with root package name */
    private ForegroundProcessor f13171m;

    /* renamed from: n, reason: collision with root package name */
    private WorkDatabase f13172n;

    /* renamed from: o, reason: collision with root package name */
    private WorkSpecDao f13173o;

    /* renamed from: p, reason: collision with root package name */
    private DependencyDao f13174p;

    /* renamed from: q, reason: collision with root package name */
    private WorkTagDao f13175q;

    /* renamed from: r, reason: collision with root package name */
    private List f13176r;

    /* renamed from: s, reason: collision with root package name */
    private String f13177s;

    /* renamed from: v, reason: collision with root package name */
    private volatile boolean f13180v;

    /* renamed from: k, reason: collision with root package name */
    ListenableWorker.a f13169k = ListenableWorker.a.a();

    /* renamed from: t, reason: collision with root package name */
    androidx.work.impl.utils.futures.c f13178t = androidx.work.impl.utils.futures.c.t();

    /* renamed from: u, reason: collision with root package name */
    ListenableFuture f13179u = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ListenableFuture f13181b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f13182e;

        a(ListenableFuture listenableFuture, androidx.work.impl.utils.futures.c cVar) {
            this.f13181b = listenableFuture;
            this.f13182e = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f13181b.get();
                i.c().a(h.f13161w, String.format("Starting work for %s", h.this.f13166h.f5172c), new Throwable[0]);
                h hVar = h.this;
                hVar.f13179u = hVar.f13167i.startWork();
                this.f13182e.r(h.this.f13179u);
            } catch (Throwable th) {
                this.f13182e.q(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f13184b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f13185e;

        b(androidx.work.impl.utils.futures.c cVar, String str) {
            this.f13184b = cVar;
            this.f13185e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    ListenableWorker.a aVar = (ListenableWorker.a) this.f13184b.get();
                    if (aVar == null) {
                        i.c().b(h.f13161w, String.format("%s returned a null result. Treating it as a failure.", h.this.f13166h.f5172c), new Throwable[0]);
                    } else {
                        i.c().a(h.f13161w, String.format("%s returned a %s result.", h.this.f13166h.f5172c, aVar), new Throwable[0]);
                        h.this.f13169k = aVar;
                    }
                    h.this.f();
                } catch (InterruptedException e6) {
                    e = e6;
                    i.c().b(h.f13161w, String.format("%s failed because it threw an exception/error", this.f13185e), e);
                    h.this.f();
                } catch (CancellationException e7) {
                    i.c().d(h.f13161w, String.format("%s was cancelled", this.f13185e), e7);
                    h.this.f();
                } catch (ExecutionException e8) {
                    e = e8;
                    i.c().b(h.f13161w, String.format("%s failed because it threw an exception/error", this.f13185e), e);
                    h.this.f();
                }
            } catch (Throwable th) {
                h.this.f();
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        Context f13187a;

        /* renamed from: b, reason: collision with root package name */
        ListenableWorker f13188b;

        /* renamed from: c, reason: collision with root package name */
        ForegroundProcessor f13189c;

        /* renamed from: d, reason: collision with root package name */
        TaskExecutor f13190d;

        /* renamed from: e, reason: collision with root package name */
        Configuration f13191e;

        /* renamed from: f, reason: collision with root package name */
        WorkDatabase f13192f;

        /* renamed from: g, reason: collision with root package name */
        String f13193g;

        /* renamed from: h, reason: collision with root package name */
        List f13194h;

        /* renamed from: i, reason: collision with root package name */
        WorkerParameters.a f13195i = new WorkerParameters.a();

        public c(Context context, Configuration configuration, TaskExecutor taskExecutor, ForegroundProcessor foregroundProcessor, WorkDatabase workDatabase, String str) {
            this.f13187a = context.getApplicationContext();
            this.f13190d = taskExecutor;
            this.f13189c = foregroundProcessor;
            this.f13191e = configuration;
            this.f13192f = workDatabase;
            this.f13193g = str;
        }

        public h a() {
            return new h(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f13195i = aVar;
            }
            return this;
        }

        public c c(List list) {
            this.f13194h = list;
            return this;
        }
    }

    h(c cVar) {
        this.f13162b = cVar.f13187a;
        this.f13168j = cVar.f13190d;
        this.f13171m = cVar.f13189c;
        this.f13163e = cVar.f13193g;
        this.f13164f = cVar.f13194h;
        this.f13165g = cVar.f13195i;
        this.f13167i = cVar.f13188b;
        this.f13170l = cVar.f13191e;
        WorkDatabase workDatabase = cVar.f13192f;
        this.f13172n = workDatabase;
        this.f13173o = workDatabase.B();
        this.f13174p = this.f13172n.t();
        this.f13175q = this.f13172n.C();
    }

    private String a(List list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f13163e);
        sb.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z6 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z6) {
                z6 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }

    private void c(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            i.c().d(f13161w, String.format("Worker result SUCCESS for %s", this.f13177s), new Throwable[0]);
            if (this.f13166h.d()) {
                h();
                return;
            } else {
                m();
                return;
            }
        }
        if (aVar instanceof ListenableWorker.a.b) {
            i.c().d(f13161w, String.format("Worker result RETRY for %s", this.f13177s), new Throwable[0]);
            g();
            return;
        }
        i.c().d(f13161w, String.format("Worker result FAILURE for %s", this.f13177s), new Throwable[0]);
        if (this.f13166h.d()) {
            h();
        } else {
            l();
        }
    }

    private void e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f13173o.m(str2) != o.CANCELLED) {
                this.f13173o.b(o.FAILED, str2);
            }
            linkedList.addAll(this.f13174p.b(str2));
        }
    }

    private void g() {
        this.f13172n.c();
        try {
            this.f13173o.b(o.ENQUEUED, this.f13163e);
            this.f13173o.s(this.f13163e, System.currentTimeMillis());
            this.f13173o.c(this.f13163e, -1L);
            this.f13172n.r();
        } finally {
            this.f13172n.g();
            i(true);
        }
    }

    private void h() {
        this.f13172n.c();
        try {
            this.f13173o.s(this.f13163e, System.currentTimeMillis());
            this.f13173o.b(o.ENQUEUED, this.f13163e);
            this.f13173o.o(this.f13163e);
            this.f13173o.c(this.f13163e, -1L);
            this.f13172n.r();
        } finally {
            this.f13172n.g();
            i(false);
        }
    }

    private void i(boolean z6) {
        ListenableWorker listenableWorker;
        this.f13172n.c();
        try {
            if (!this.f13172n.B().k()) {
                androidx.work.impl.utils.e.a(this.f13162b, RescheduleReceiver.class, false);
            }
            if (z6) {
                this.f13173o.b(o.ENQUEUED, this.f13163e);
                this.f13173o.c(this.f13163e, -1L);
            }
            if (this.f13166h != null && (listenableWorker = this.f13167i) != null && listenableWorker.isRunInForeground()) {
                this.f13171m.b(this.f13163e);
            }
            this.f13172n.r();
            this.f13172n.g();
            this.f13178t.p(Boolean.valueOf(z6));
        } catch (Throwable th) {
            this.f13172n.g();
            throw th;
        }
    }

    private void j() {
        o m6 = this.f13173o.m(this.f13163e);
        if (m6 == o.RUNNING) {
            i.c().a(f13161w, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f13163e), new Throwable[0]);
            i(true);
        } else {
            i.c().a(f13161w, String.format("Status for %s is %s; not doing any work", this.f13163e, m6), new Throwable[0]);
            i(false);
        }
    }

    private void k() {
        androidx.work.d b7;
        if (!n()) {
            this.f13172n.c();
            try {
                k n6 = this.f13173o.n(this.f13163e);
                this.f13166h = n6;
                if (n6 == null) {
                    i.c().b(f13161w, String.format("Didn't find WorkSpec for id %s", this.f13163e), new Throwable[0]);
                    i(false);
                    this.f13172n.r();
                    return;
                }
                if (n6.f5171b != o.ENQUEUED) {
                    j();
                    this.f13172n.r();
                    i.c().a(f13161w, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f13166h.f5172c), new Throwable[0]);
                    return;
                }
                if (n6.d() || this.f13166h.c()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k kVar = this.f13166h;
                    if (kVar.f5183n != 0 && currentTimeMillis < kVar.a()) {
                        i.c().a(f13161w, String.format("Delaying execution for %s because it is being executed before schedule.", this.f13166h.f5172c), new Throwable[0]);
                        i(true);
                        this.f13172n.r();
                        return;
                    }
                }
                this.f13172n.r();
                this.f13172n.g();
                if (this.f13166h.d()) {
                    b7 = this.f13166h.f5174e;
                } else {
                    androidx.work.g b8 = this.f13170l.f().b(this.f13166h.f5173d);
                    if (b8 == null) {
                        i.c().b(f13161w, String.format("Could not create Input Merger %s", this.f13166h.f5173d), new Throwable[0]);
                        l();
                        return;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.f13166h.f5174e);
                        arrayList.addAll(this.f13173o.q(this.f13163e));
                        b7 = b8.b(arrayList);
                    }
                }
                WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f13163e), b7, this.f13176r, this.f13165g, this.f13166h.f5180k, this.f13170l.e(), this.f13168j, this.f13170l.m(), new n(this.f13172n, this.f13168j), new m(this.f13172n, this.f13171m, this.f13168j));
                if (this.f13167i == null) {
                    this.f13167i = this.f13170l.m().b(this.f13162b, this.f13166h.f5172c, workerParameters);
                }
                ListenableWorker listenableWorker = this.f13167i;
                if (listenableWorker == null) {
                    i.c().b(f13161w, String.format("Could not create Worker %s", this.f13166h.f5172c), new Throwable[0]);
                    l();
                    return;
                }
                if (listenableWorker.isUsed()) {
                    i.c().b(f13161w, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f13166h.f5172c), new Throwable[0]);
                    l();
                    return;
                }
                this.f13167i.setUsed();
                if (o()) {
                    if (n()) {
                        return;
                    }
                    androidx.work.impl.utils.futures.c t6 = androidx.work.impl.utils.futures.c.t();
                    l lVar = new l(this.f13162b, this.f13166h, this.f13167i, workerParameters.b(), this.f13168j);
                    this.f13168j.a().execute(lVar);
                    ListenableFuture a7 = lVar.a();
                    a7.a(new a(a7, t6), this.f13168j.a());
                    t6.a(new b(t6, this.f13177s), this.f13168j.c());
                    return;
                }
                j();
            } finally {
                this.f13172n.g();
            }
        }
    }

    private void m() {
        this.f13172n.c();
        try {
            this.f13173o.b(o.SUCCEEDED, this.f13163e);
            this.f13173o.i(this.f13163e, ((ListenableWorker.a.c) this.f13169k).e());
            long currentTimeMillis = System.currentTimeMillis();
            for (String str : this.f13174p.b(this.f13163e)) {
                if (this.f13173o.m(str) == o.BLOCKED && this.f13174p.c(str)) {
                    i.c().d(f13161w, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f13173o.b(o.ENQUEUED, str);
                    this.f13173o.s(str, currentTimeMillis);
                }
            }
            this.f13172n.r();
            this.f13172n.g();
            i(false);
        } catch (Throwable th) {
            this.f13172n.g();
            i(false);
            throw th;
        }
    }

    private boolean n() {
        if (!this.f13180v) {
            return false;
        }
        i.c().a(f13161w, String.format("Work interrupted for %s", this.f13177s), new Throwable[0]);
        if (this.f13173o.m(this.f13163e) == null) {
            i(false);
        } else {
            i(!r0.a());
        }
        return true;
    }

    private boolean o() {
        boolean z6;
        this.f13172n.c();
        try {
            if (this.f13173o.m(this.f13163e) == o.ENQUEUED) {
                this.f13173o.b(o.RUNNING, this.f13163e);
                this.f13173o.r(this.f13163e);
                z6 = true;
            } else {
                z6 = false;
            }
            this.f13172n.r();
            this.f13172n.g();
            return z6;
        } catch (Throwable th) {
            this.f13172n.g();
            throw th;
        }
    }

    public ListenableFuture b() {
        return this.f13178t;
    }

    public void d() {
        boolean z6;
        this.f13180v = true;
        n();
        ListenableFuture listenableFuture = this.f13179u;
        if (listenableFuture != null) {
            z6 = listenableFuture.isDone();
            this.f13179u.cancel(true);
        } else {
            z6 = false;
        }
        ListenableWorker listenableWorker = this.f13167i;
        if (listenableWorker != null && !z6) {
            listenableWorker.stop();
        } else {
            i.c().a(f13161w, String.format("WorkSpec %s is already done. Not interrupting.", this.f13166h), new Throwable[0]);
        }
    }

    void f() {
        if (!n()) {
            this.f13172n.c();
            try {
                o m6 = this.f13173o.m(this.f13163e);
                this.f13172n.A().a(this.f13163e);
                if (m6 == null) {
                    i(false);
                } else if (m6 == o.RUNNING) {
                    c(this.f13169k);
                } else if (!m6.a()) {
                    g();
                }
                this.f13172n.r();
                this.f13172n.g();
            } catch (Throwable th) {
                this.f13172n.g();
                throw th;
            }
        }
        List list = this.f13164f;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Scheduler) it.next()).e(this.f13163e);
            }
            d.b(this.f13170l, this.f13172n, this.f13164f);
        }
    }

    void l() {
        this.f13172n.c();
        try {
            e(this.f13163e);
            this.f13173o.i(this.f13163e, ((ListenableWorker.a.C0065a) this.f13169k).e());
            this.f13172n.r();
        } finally {
            this.f13172n.g();
            i(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List b7 = this.f13175q.b(this.f13163e);
        this.f13176r = b7;
        this.f13177s = a(b7);
        k();
    }
}
