package a1;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.l;
import androidx.work.u;
import com.google.common.util.concurrent.ListenableFuture;
import h1.p;
import h1.q;
import h1.t;
import i1.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public class k implements Runnable {

    /* renamed from: t, reason: collision with root package name */
    static final String f394t = l.f("WorkerWrapper");

    /* renamed from: a, reason: collision with root package name */
    Context f395a;

    /* renamed from: b, reason: collision with root package name */
    private String f396b;

    /* renamed from: c, reason: collision with root package name */
    private List f397c;

    /* renamed from: d, reason: collision with root package name */
    private WorkerParameters.a f398d;

    /* renamed from: e, reason: collision with root package name */
    p f399e;

    /* renamed from: f, reason: collision with root package name */
    ListenableWorker f400f;

    /* renamed from: g, reason: collision with root package name */
    j1.a f401g;

    /* renamed from: i, reason: collision with root package name */
    private androidx.work.b f403i;

    /* renamed from: j, reason: collision with root package name */
    private g1.a f404j;

    /* renamed from: k, reason: collision with root package name */
    private WorkDatabase f405k;

    /* renamed from: l, reason: collision with root package name */
    private q f406l;

    /* renamed from: m, reason: collision with root package name */
    private h1.b f407m;

    /* renamed from: n, reason: collision with root package name */
    private t f408n;

    /* renamed from: o, reason: collision with root package name */
    private List f409o;

    /* renamed from: p, reason: collision with root package name */
    private String f410p;

    /* renamed from: s, reason: collision with root package name */
    private volatile boolean f413s;

    /* renamed from: h, reason: collision with root package name */
    ListenableWorker.a f402h = ListenableWorker.a.a();

    /* renamed from: q, reason: collision with root package name */
    androidx.work.impl.utils.futures.d f411q = androidx.work.impl.utils.futures.d.s();

    /* renamed from: r, reason: collision with root package name */
    ListenableFuture f412r = null;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ListenableFuture f414a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.d f415b;

        a(ListenableFuture listenableFuture, androidx.work.impl.utils.futures.d dVar) {
            this.f414a = listenableFuture;
            this.f415b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f414a.get();
                l.c().a(k.f394t, String.format("Starting work for %s", k.this.f399e.f28361c), new Throwable[0]);
                k kVar = k.this;
                kVar.f412r = kVar.f400f.startWork();
                this.f415b.q(k.this.f412r);
            } catch (Throwable th) {
                this.f415b.p(th);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.d f417a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f418b;

        b(androidx.work.impl.utils.futures.d dVar, String str) {
            this.f417a = dVar;
            this.f418b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    ListenableWorker.a aVar = (ListenableWorker.a) this.f417a.get();
                    if (aVar == null) {
                        l.c().b(k.f394t, String.format("%s returned a null result. Treating it as a failure.", k.this.f399e.f28361c), new Throwable[0]);
                    } else {
                        l.c().a(k.f394t, String.format("%s returned a %s result.", k.this.f399e.f28361c, aVar), new Throwable[0]);
                        k.this.f402h = aVar;
                    }
                } catch (InterruptedException e10) {
                    e = e10;
                    l.c().b(k.f394t, String.format("%s failed because it threw an exception/error", this.f418b), e);
                } catch (CancellationException e11) {
                    l.c().d(k.f394t, String.format("%s was cancelled", this.f418b), e11);
                } catch (ExecutionException e12) {
                    e = e12;
                    l.c().b(k.f394t, String.format("%s failed because it threw an exception/error", this.f418b), e);
                }
                k.this.f();
            } catch (Throwable th) {
                k.this.f();
                throw th;
            }
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        Context f420a;

        /* renamed from: b, reason: collision with root package name */
        ListenableWorker f421b;

        /* renamed from: c, reason: collision with root package name */
        g1.a f422c;

        /* renamed from: d, reason: collision with root package name */
        j1.a f423d;

        /* renamed from: e, reason: collision with root package name */
        androidx.work.b f424e;

        /* renamed from: f, reason: collision with root package name */
        WorkDatabase f425f;

        /* renamed from: g, reason: collision with root package name */
        String f426g;

        /* renamed from: h, reason: collision with root package name */
        List f427h;

        /* renamed from: i, reason: collision with root package name */
        WorkerParameters.a f428i = new WorkerParameters.a();

        public c(Context context, androidx.work.b bVar, j1.a aVar, g1.a aVar2, WorkDatabase workDatabase, String str) {
            this.f420a = context.getApplicationContext();
            this.f423d = aVar;
            this.f422c = aVar2;
            this.f424e = bVar;
            this.f425f = workDatabase;
            this.f426g = str;
        }

        public k a() {
            return new k(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f428i = aVar;
            }
            return this;
        }

        public c c(List list) {
            this.f427h = list;
            return this;
        }
    }

    k(c cVar) {
        this.f395a = cVar.f420a;
        this.f401g = cVar.f423d;
        this.f404j = cVar.f422c;
        this.f396b = cVar.f426g;
        this.f397c = cVar.f427h;
        this.f398d = cVar.f428i;
        this.f400f = cVar.f421b;
        this.f403i = cVar.f424e;
        WorkDatabase workDatabase = cVar.f425f;
        this.f405k = workDatabase;
        this.f406l = workDatabase.B();
        this.f407m = this.f405k.t();
        this.f408n = this.f405k.C();
    }

    private String a(List list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f396b);
        sb2.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    private void c(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            l.c().d(f394t, String.format("Worker result SUCCESS for %s", this.f410p), new Throwable[0]);
            if (!this.f399e.d()) {
                m();
                return;
            }
        } else if (aVar instanceof ListenableWorker.a.b) {
            l.c().d(f394t, String.format("Worker result RETRY for %s", this.f410p), new Throwable[0]);
            g();
            return;
        } else {
            l.c().d(f394t, String.format("Worker result FAILURE for %s", this.f410p), new Throwable[0]);
            if (!this.f399e.d()) {
                l();
                return;
            }
        }
        h();
    }

    private void e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f406l.l(str2) != u.CANCELLED) {
                this.f406l.a(u.FAILED, str2);
            }
            linkedList.addAll(this.f407m.a(str2));
        }
    }

    private void g() {
        this.f405k.c();
        try {
            this.f406l.a(u.ENQUEUED, this.f396b);
            this.f406l.r(this.f396b, System.currentTimeMillis());
            this.f406l.b(this.f396b, -1L);
            this.f405k.r();
        } finally {
            this.f405k.g();
            i(true);
        }
    }

    private void h() {
        this.f405k.c();
        try {
            this.f406l.r(this.f396b, System.currentTimeMillis());
            this.f406l.a(u.ENQUEUED, this.f396b);
            this.f406l.n(this.f396b);
            this.f406l.b(this.f396b, -1L);
            this.f405k.r();
        } finally {
            this.f405k.g();
            i(false);
        }
    }

    private void i(boolean z10) {
        ListenableWorker listenableWorker;
        this.f405k.c();
        try {
            if (!this.f405k.B().j()) {
                i1.g.a(this.f395a, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f406l.a(u.ENQUEUED, this.f396b);
                this.f406l.b(this.f396b, -1L);
            }
            if (this.f399e != null && (listenableWorker = this.f400f) != null && listenableWorker.isRunInForeground()) {
                this.f404j.b(this.f396b);
            }
            this.f405k.r();
            this.f405k.g();
            this.f411q.o(Boolean.valueOf(z10));
        } catch (Throwable th) {
            this.f405k.g();
            throw th;
        }
    }

    private void j() {
        u l10 = this.f406l.l(this.f396b);
        if (l10 == u.RUNNING) {
            l.c().a(f394t, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f396b), new Throwable[0]);
            i(true);
        } else {
            l.c().a(f394t, String.format("Status for %s is %s; not doing any work", this.f396b, l10), new Throwable[0]);
            i(false);
        }
    }

    private void k() {
        androidx.work.e b10;
        if (n()) {
            return;
        }
        this.f405k.c();
        try {
            p m10 = this.f406l.m(this.f396b);
            this.f399e = m10;
            if (m10 == null) {
                l.c().b(f394t, String.format("Didn't find WorkSpec for id %s", this.f396b), new Throwable[0]);
                i(false);
                this.f405k.r();
                return;
            }
            if (m10.f28360b != u.ENQUEUED) {
                j();
                this.f405k.r();
                l.c().a(f394t, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f399e.f28361c), new Throwable[0]);
                return;
            }
            if (m10.d() || this.f399e.c()) {
                long currentTimeMillis = System.currentTimeMillis();
                p pVar = this.f399e;
                if (pVar.f28372n != 0 && currentTimeMillis < pVar.a()) {
                    l.c().a(f394t, String.format("Delaying execution for %s because it is being executed before schedule.", this.f399e.f28361c), new Throwable[0]);
                    i(true);
                    this.f405k.r();
                    return;
                }
            }
            this.f405k.r();
            this.f405k.g();
            if (this.f399e.d()) {
                b10 = this.f399e.f28363e;
            } else {
                androidx.work.j b11 = this.f403i.f().b(this.f399e.f28362d);
                if (b11 == null) {
                    l.c().b(f394t, String.format("Could not create Input Merger %s", this.f399e.f28362d), new Throwable[0]);
                    l();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f399e.f28363e);
                    arrayList.addAll(this.f406l.p(this.f396b));
                    b10 = b11.b(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f396b), b10, this.f409o, this.f398d, this.f399e.f28369k, this.f403i.e(), this.f401g, this.f403i.m(), new i1.q(this.f405k, this.f401g), new i1.p(this.f405k, this.f404j, this.f401g));
            if (this.f400f == null) {
                this.f400f = this.f403i.m().b(this.f395a, this.f399e.f28361c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f400f;
            if (listenableWorker == null) {
                l.c().b(f394t, String.format("Could not create Worker %s", this.f399e.f28361c), new Throwable[0]);
                l();
                return;
            }
            if (listenableWorker.isUsed()) {
                l.c().b(f394t, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f399e.f28361c), new Throwable[0]);
                l();
                return;
            }
            this.f400f.setUsed();
            if (!o()) {
                j();
                return;
            }
            if (n()) {
                return;
            }
            androidx.work.impl.utils.futures.d s10 = androidx.work.impl.utils.futures.d.s();
            o oVar = new o(this.f395a, this.f399e, this.f400f, workerParameters.b(), this.f401g);
            this.f401g.a().execute(oVar);
            ListenableFuture a10 = oVar.a();
            a10.addListener(new a(a10, s10), this.f401g.a());
            s10.addListener(new b(s10, this.f410p), this.f401g.c());
        } finally {
            this.f405k.g();
        }
    }

    private void m() {
        this.f405k.c();
        try {
            this.f406l.a(u.SUCCEEDED, this.f396b);
            this.f406l.g(this.f396b, ((ListenableWorker.a.c) this.f402h).e());
            long currentTimeMillis = System.currentTimeMillis();
            for (String str : this.f407m.a(this.f396b)) {
                if (this.f406l.l(str) == u.BLOCKED && this.f407m.b(str)) {
                    l.c().d(f394t, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f406l.a(u.ENQUEUED, str);
                    this.f406l.r(str, currentTimeMillis);
                }
            }
            this.f405k.r();
            this.f405k.g();
            i(false);
        } catch (Throwable th) {
            this.f405k.g();
            i(false);
            throw th;
        }
    }

    private boolean n() {
        if (!this.f413s) {
            return false;
        }
        l.c().a(f394t, String.format("Work interrupted for %s", this.f410p), new Throwable[0]);
        if (this.f406l.l(this.f396b) == null) {
            i(false);
        } else {
            i(!r0.a());
        }
        return true;
    }

    private boolean o() {
        this.f405k.c();
        try {
            boolean z10 = false;
            if (this.f406l.l(this.f396b) == u.ENQUEUED) {
                this.f406l.a(u.RUNNING, this.f396b);
                this.f406l.q(this.f396b);
                z10 = true;
            }
            this.f405k.r();
            this.f405k.g();
            return z10;
        } catch (Throwable th) {
            this.f405k.g();
            throw th;
        }
    }

    public ListenableFuture b() {
        return this.f411q;
    }

    public void d() {
        boolean z10;
        this.f413s = true;
        n();
        ListenableFuture listenableFuture = this.f412r;
        if (listenableFuture != null) {
            z10 = listenableFuture.isDone();
            this.f412r.cancel(true);
        } else {
            z10 = false;
        }
        ListenableWorker listenableWorker = this.f400f;
        if (listenableWorker == null || z10) {
            l.c().a(f394t, String.format("WorkSpec %s is already done. Not interrupting.", this.f399e), new Throwable[0]);
        } else {
            listenableWorker.stop();
        }
    }

    void f() {
        if (!n()) {
            this.f405k.c();
            try {
                u l10 = this.f406l.l(this.f396b);
                this.f405k.A().delete(this.f396b);
                if (l10 == null) {
                    i(false);
                } else if (l10 == u.RUNNING) {
                    c(this.f402h);
                } else if (!l10.a()) {
                    g();
                }
                this.f405k.r();
                this.f405k.g();
            } catch (Throwable th) {
                this.f405k.g();
                throw th;
            }
        }
        List list = this.f397c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((e) it.next()).d(this.f396b);
            }
            f.b(this.f403i, this.f405k, this.f397c);
        }
    }

    void l() {
        this.f405k.c();
        try {
            e(this.f396b);
            this.f406l.g(this.f396b, ((ListenableWorker.a.C0084a) this.f402h).e());
            this.f405k.r();
        } finally {
            this.f405k.g();
            i(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List a10 = this.f408n.a(this.f396b);
        this.f409o = a10;
        this.f410p = a(a10);
        k();
    }
}
