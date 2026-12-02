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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h implements Runnable {

    /* renamed from: w, reason: collision with root package name */
    static final String f13164w = i.f("WorkerWrapper");

    /* renamed from: b, reason: collision with root package name */
    Context f13165b;

    /* renamed from: e, reason: collision with root package name */
    private String f13166e;

    /* renamed from: f, reason: collision with root package name */
    private List f13167f;

    /* renamed from: g, reason: collision with root package name */
    private WorkerParameters.a f13168g;

    /* renamed from: h, reason: collision with root package name */
    k f13169h;

    /* renamed from: i, reason: collision with root package name */
    ListenableWorker f13170i;

    /* renamed from: j, reason: collision with root package name */
    TaskExecutor f13171j;

    /* renamed from: l, reason: collision with root package name */
    private Configuration f13173l;

    /* renamed from: m, reason: collision with root package name */
    private ForegroundProcessor f13174m;

    /* renamed from: n, reason: collision with root package name */
    private WorkDatabase f13175n;

    /* renamed from: o, reason: collision with root package name */
    private WorkSpecDao f13176o;

    /* renamed from: p, reason: collision with root package name */
    private DependencyDao f13177p;

    /* renamed from: q, reason: collision with root package name */
    private WorkTagDao f13178q;

    /* renamed from: r, reason: collision with root package name */
    private List f13179r;

    /* renamed from: s, reason: collision with root package name */
    private String f13180s;

    /* renamed from: v, reason: collision with root package name */
    private volatile boolean f13183v;

    /* renamed from: k, reason: collision with root package name */
    ListenableWorker.a f13172k = ListenableWorker.a.a();

    /* renamed from: t, reason: collision with root package name */
    androidx.work.impl.utils.futures.c f13181t = androidx.work.impl.utils.futures.c.t();

    /* renamed from: u, reason: collision with root package name */
    ListenableFuture f13182u = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ListenableFuture f13184b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f13185e;

        a(ListenableFuture listenableFuture, androidx.work.impl.utils.futures.c cVar) {
            this.f13184b = listenableFuture;
            this.f13185e = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f13184b.get();
                i.c().a(h.f13164w, String.format("Starting work for %s", h.this.f13169h.f5172c), new Throwable[0]);
                h hVar = h.this;
                hVar.f13182u = hVar.f13170i.startWork();
                this.f13185e.r(h.this.f13182u);
            } catch (Throwable th) {
                this.f13185e.q(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f13187b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f13188e;

        b(androidx.work.impl.utils.futures.c cVar, String str) {
            this.f13187b = cVar;
            this.f13188e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    ListenableWorker.a aVar = (ListenableWorker.a) this.f13187b.get();
                    if (aVar == null) {
                        i.c().b(h.f13164w, String.format("%s returned a null result. Treating it as a failure.", h.this.f13169h.f5172c), new Throwable[0]);
                    } else {
                        i.c().a(h.f13164w, String.format("%s returned a %s result.", h.this.f13169h.f5172c, aVar), new Throwable[0]);
                        h.this.f13172k = aVar;
                    }
                    h.this.f();
                } catch (InterruptedException e6) {
                    e = e6;
                    i.c().b(h.f13164w, String.format("%s failed because it threw an exception/error", this.f13188e), e);
                    h.this.f();
                } catch (CancellationException e7) {
                    i.c().d(h.f13164w, String.format("%s was cancelled", this.f13188e), e7);
                    h.this.f();
                } catch (ExecutionException e8) {
                    e = e8;
                    i.c().b(h.f13164w, String.format("%s failed because it threw an exception/error", this.f13188e), e);
                    h.this.f();
                }
            } catch (Throwable th) {
                h.this.f();
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        Context f13190a;

        /* renamed from: b, reason: collision with root package name */
        ListenableWorker f13191b;

        /* renamed from: c, reason: collision with root package name */
        ForegroundProcessor f13192c;

        /* renamed from: d, reason: collision with root package name */
        TaskExecutor f13193d;

        /* renamed from: e, reason: collision with root package name */
        Configuration f13194e;

        /* renamed from: f, reason: collision with root package name */
        WorkDatabase f13195f;

        /* renamed from: g, reason: collision with root package name */
        String f13196g;

        /* renamed from: h, reason: collision with root package name */
        List f13197h;

        /* renamed from: i, reason: collision with root package name */
        WorkerParameters.a f13198i = new WorkerParameters.a();

        public c(Context context, Configuration configuration, TaskExecutor taskExecutor, ForegroundProcessor foregroundProcessor, WorkDatabase workDatabase, String str) {
            this.f13190a = context.getApplicationContext();
            this.f13193d = taskExecutor;
            this.f13192c = foregroundProcessor;
            this.f13194e = configuration;
            this.f13195f = workDatabase;
            this.f13196g = str;
        }

        public h a() {
            return new h(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f13198i = aVar;
            }
            return this;
        }

        public c c(List list) {
            this.f13197h = list;
            return this;
        }
    }

    h(c cVar) {
        this.f13165b = cVar.f13190a;
        this.f13171j = cVar.f13193d;
        this.f13174m = cVar.f13192c;
        this.f13166e = cVar.f13196g;
        this.f13167f = cVar.f13197h;
        this.f13168g = cVar.f13198i;
        this.f13170i = cVar.f13191b;
        this.f13173l = cVar.f13194e;
        WorkDatabase workDatabase = cVar.f13195f;
        this.f13175n = workDatabase;
        this.f13176o = workDatabase.B();
        this.f13177p = this.f13175n.t();
        this.f13178q = this.f13175n.C();
    }

    private String a(List list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f13166e);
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
            i.c().d(f13164w, String.format("Worker result SUCCESS for %s", this.f13180s), new Throwable[0]);
            if (this.f13169h.d()) {
                h();
                return;
            } else {
                m();
                return;
            }
        }
        if (aVar instanceof ListenableWorker.a.b) {
            i.c().d(f13164w, String.format("Worker result RETRY for %s", this.f13180s), new Throwable[0]);
            g();
            return;
        }
        i.c().d(f13164w, String.format("Worker result FAILURE for %s", this.f13180s), new Throwable[0]);
        if (this.f13169h.d()) {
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
            if (this.f13176o.m(str2) != o.CANCELLED) {
                this.f13176o.b(o.FAILED, str2);
            }
            linkedList.addAll(this.f13177p.b(str2));
        }
    }

    private void g() {
        this.f13175n.c();
        try {
            this.f13176o.b(o.ENQUEUED, this.f13166e);
            this.f13176o.s(this.f13166e, System.currentTimeMillis());
            this.f13176o.c(this.f13166e, -1L);
            this.f13175n.r();
        } finally {
            this.f13175n.g();
            i(true);
        }
    }

    private void h() {
        this.f13175n.c();
        try {
            this.f13176o.s(this.f13166e, System.currentTimeMillis());
            this.f13176o.b(o.ENQUEUED, this.f13166e);
            this.f13176o.o(this.f13166e);
            this.f13176o.c(this.f13166e, -1L);
            this.f13175n.r();
        } finally {
            this.f13175n.g();
            i(false);
        }
    }

    private void i(boolean z6) {
        ListenableWorker listenableWorker;
        this.f13175n.c();
        try {
            if (!this.f13175n.B().k()) {
                androidx.work.impl.utils.e.a(this.f13165b, RescheduleReceiver.class, false);
            }
            if (z6) {
                this.f13176o.b(o.ENQUEUED, this.f13166e);
                this.f13176o.c(this.f13166e, -1L);
            }
            if (this.f13169h != null && (listenableWorker = this.f13170i) != null && listenableWorker.isRunInForeground()) {
                this.f13174m.b(this.f13166e);
            }
            this.f13175n.r();
            this.f13175n.g();
            this.f13181t.p(Boolean.valueOf(z6));
        } catch (Throwable th) {
            this.f13175n.g();
            throw th;
        }
    }

    private void j() {
        o m6 = this.f13176o.m(this.f13166e);
        if (m6 == o.RUNNING) {
            i.c().a(f13164w, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f13166e), new Throwable[0]);
            i(true);
        } else {
            i.c().a(f13164w, String.format("Status for %s is %s; not doing any work", this.f13166e, m6), new Throwable[0]);
            i(false);
        }
    }

    private void k() {
        androidx.work.d b7;
        if (!n()) {
            this.f13175n.c();
            try {
                k n6 = this.f13176o.n(this.f13166e);
                this.f13169h = n6;
                if (n6 == null) {
                    i.c().b(f13164w, String.format("Didn't find WorkSpec for id %s", this.f13166e), new Throwable[0]);
                    i(false);
                    this.f13175n.r();
                    return;
                }
                if (n6.f5171b != o.ENQUEUED) {
                    j();
                    this.f13175n.r();
                    i.c().a(f13164w, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f13169h.f5172c), new Throwable[0]);
                    return;
                }
                if (n6.d() || this.f13169h.c()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k kVar = this.f13169h;
                    if (kVar.f5183n != 0 && currentTimeMillis < kVar.a()) {
                        i.c().a(f13164w, String.format("Delaying execution for %s because it is being executed before schedule.", this.f13169h.f5172c), new Throwable[0]);
                        i(true);
                        this.f13175n.r();
                        return;
                    }
                }
                this.f13175n.r();
                this.f13175n.g();
                if (this.f13169h.d()) {
                    b7 = this.f13169h.f5174e;
                } else {
                    androidx.work.g b8 = this.f13173l.f().b(this.f13169h.f5173d);
                    if (b8 == null) {
                        i.c().b(f13164w, String.format("Could not create Input Merger %s", this.f13169h.f5173d), new Throwable[0]);
                        l();
                        return;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.f13169h.f5174e);
                        arrayList.addAll(this.f13176o.q(this.f13166e));
                        b7 = b8.b(arrayList);
                    }
                }
                WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f13166e), b7, this.f13179r, this.f13168g, this.f13169h.f5180k, this.f13173l.e(), this.f13171j, this.f13173l.m(), new n(this.f13175n, this.f13171j), new m(this.f13175n, this.f13174m, this.f13171j));
                if (this.f13170i == null) {
                    this.f13170i = this.f13173l.m().b(this.f13165b, this.f13169h.f5172c, workerParameters);
                }
                ListenableWorker listenableWorker = this.f13170i;
                if (listenableWorker == null) {
                    i.c().b(f13164w, String.format("Could not create Worker %s", this.f13169h.f5172c), new Throwable[0]);
                    l();
                    return;
                }
                if (listenableWorker.isUsed()) {
                    i.c().b(f13164w, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f13169h.f5172c), new Throwable[0]);
                    l();
                    return;
                }
                this.f13170i.setUsed();
                if (o()) {
                    if (n()) {
                        return;
                    }
                    androidx.work.impl.utils.futures.c t6 = androidx.work.impl.utils.futures.c.t();
                    l lVar = new l(this.f13165b, this.f13169h, this.f13170i, workerParameters.b(), this.f13171j);
                    this.f13171j.a().execute(lVar);
                    ListenableFuture a7 = lVar.a();
                    a7.a(new a(a7, t6), this.f13171j.a());
                    t6.a(new b(t6, this.f13180s), this.f13171j.c());
                    return;
                }
                j();
            } finally {
                this.f13175n.g();
            }
        }
    }

    private void m() {
        this.f13175n.c();
        try {
            this.f13176o.b(o.SUCCEEDED, this.f13166e);
            this.f13176o.i(this.f13166e, ((ListenableWorker.a.c) this.f13172k).e());
            long currentTimeMillis = System.currentTimeMillis();
            for (String str : this.f13177p.b(this.f13166e)) {
                if (this.f13176o.m(str) == o.BLOCKED && this.f13177p.c(str)) {
                    i.c().d(f13164w, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f13176o.b(o.ENQUEUED, str);
                    this.f13176o.s(str, currentTimeMillis);
                }
            }
            this.f13175n.r();
            this.f13175n.g();
            i(false);
        } catch (Throwable th) {
            this.f13175n.g();
            i(false);
            throw th;
        }
    }

    private boolean n() {
        if (!this.f13183v) {
            return false;
        }
        i.c().a(f13164w, String.format("Work interrupted for %s", this.f13180s), new Throwable[0]);
        if (this.f13176o.m(this.f13166e) == null) {
            i(false);
        } else {
            i(!r0.a());
        }
        return true;
    }

    private boolean o() {
        boolean z6;
        this.f13175n.c();
        try {
            if (this.f13176o.m(this.f13166e) == o.ENQUEUED) {
                this.f13176o.b(o.RUNNING, this.f13166e);
                this.f13176o.r(this.f13166e);
                z6 = true;
            } else {
                z6 = false;
            }
            this.f13175n.r();
            this.f13175n.g();
            return z6;
        } catch (Throwable th) {
            this.f13175n.g();
            throw th;
        }
    }

    public ListenableFuture b() {
        return this.f13181t;
    }

    public void d() {
        boolean z6;
        this.f13183v = true;
        n();
        ListenableFuture listenableFuture = this.f13182u;
        if (listenableFuture != null) {
            z6 = listenableFuture.isDone();
            this.f13182u.cancel(true);
        } else {
            z6 = false;
        }
        ListenableWorker listenableWorker = this.f13170i;
        if (listenableWorker != null && !z6) {
            listenableWorker.stop();
        } else {
            i.c().a(f13164w, String.format("WorkSpec %s is already done. Not interrupting.", this.f13169h), new Throwable[0]);
        }
    }

    void f() {
        if (!n()) {
            this.f13175n.c();
            try {
                o m6 = this.f13176o.m(this.f13166e);
                this.f13175n.A().a(this.f13166e);
                if (m6 == null) {
                    i(false);
                } else if (m6 == o.RUNNING) {
                    c(this.f13172k);
                } else if (!m6.a()) {
                    g();
                }
                this.f13175n.r();
                this.f13175n.g();
            } catch (Throwable th) {
                this.f13175n.g();
                throw th;
            }
        }
        List list = this.f13167f;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Scheduler) it.next()).e(this.f13166e);
            }
            d.b(this.f13173l, this.f13175n, this.f13167f);
        }
    }

    void l() {
        this.f13175n.c();
        try {
            e(this.f13166e);
            this.f13176o.i(this.f13166e, ((ListenableWorker.a.C0065a) this.f13172k).e());
            this.f13175n.r();
        } finally {
            this.f13175n.g();
            i(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List b7 = this.f13178q.b(this.f13166e);
        this.f13179r = b7;
        this.f13180s = a(b7);
        k();
    }
}
