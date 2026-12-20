package za;

import aa.g;
import aa.k;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import n9.u;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: i, reason: collision with root package name */
    private static final Logger f36981i;

    /* renamed from: a, reason: collision with root package name */
    private int f36983a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f36984b;

    /* renamed from: c, reason: collision with root package name */
    private long f36985c;

    /* renamed from: d, reason: collision with root package name */
    private final List f36986d;

    /* renamed from: e, reason: collision with root package name */
    private final List f36987e;

    /* renamed from: f, reason: collision with root package name */
    private final Runnable f36988f;

    /* renamed from: g, reason: collision with root package name */
    private final a f36989g;

    /* renamed from: j, reason: collision with root package name */
    public static final b f36982j = new b(null);

    /* renamed from: h, reason: collision with root package name */
    public static final e f36980h = new e(new c(wa.c.J(wa.c.f35468i + " TaskRunner", true)));

    public interface a {
        void a(e eVar);

        void b(e eVar, long j10);

        void execute(Runnable runnable);

        long nanoTime();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }

        public final Logger a() {
            return e.f36981i;
        }
    }

    public static final class c implements a {

        /* renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f36990a;

        public c(ThreadFactory threadFactory) {
            k.f(threadFactory, "threadFactory");
            this.f36990a = new ThreadPoolExecutor(0, Api.BaseClientBuilder.API_PRIORITY_OTHER, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // za.e.a
        public void a(e eVar) {
            k.f(eVar, "taskRunner");
            eVar.notify();
        }

        @Override // za.e.a
        public void b(e eVar, long j10) {
            k.f(eVar, "taskRunner");
            long j11 = j10 / 1000000;
            long j12 = j10 - (1000000 * j11);
            if (j11 > 0 || j10 > 0) {
                eVar.wait(j11, (int) j12);
            }
        }

        @Override // za.e.a
        public void execute(Runnable runnable) {
            k.f(runnable, "runnable");
            this.f36990a.execute(runnable);
        }

        @Override // za.e.a
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            za.a d10;
            long j10;
            while (true) {
                synchronized (e.this) {
                    d10 = e.this.d();
                }
                if (d10 == null) {
                    return;
                }
                za.d d11 = d10.d();
                k.c(d11);
                boolean isLoggable = e.f36982j.a().isLoggable(Level.FINE);
                if (isLoggable) {
                    j10 = d11.h().g().nanoTime();
                    za.b.c(d10, d11, "starting");
                } else {
                    j10 = -1;
                }
                try {
                    try {
                        e.this.j(d10);
                        u uVar = u.f31761a;
                        if (isLoggable) {
                            za.b.c(d10, d11, "finished run in " + za.b.b(d11.h().g().nanoTime() - j10));
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (isLoggable) {
                        za.b.c(d10, d11, "failed a run in " + za.b.b(d11.h().g().nanoTime() - j10));
                    }
                    throw th;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        k.e(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        f36981i = logger;
    }

    public e(a aVar) {
        k.f(aVar, "backend");
        this.f36989g = aVar;
        this.f36983a = ModuleDescriptor.MODULE_VERSION;
        this.f36986d = new ArrayList();
        this.f36987e = new ArrayList();
        this.f36988f = new d();
    }

    private final void c(za.a aVar, long j10) {
        if (wa.c.f35467h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        za.d d10 = aVar.d();
        k.c(d10);
        if (!(d10.c() == aVar)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean d11 = d10.d();
        d10.m(false);
        d10.l(null);
        this.f36986d.remove(d10);
        if (j10 != -1 && !d11 && !d10.g()) {
            d10.k(aVar, j10, true);
        }
        if (!d10.e().isEmpty()) {
            this.f36987e.add(d10);
        }
    }

    private final void e(za.a aVar) {
        if (!wa.c.f35467h || Thread.holdsLock(this)) {
            aVar.g(-1L);
            za.d d10 = aVar.d();
            k.c(d10);
            d10.e().remove(aVar);
            this.f36987e.remove(d10);
            d10.l(aVar);
            this.f36986d.add(d10);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread currentThread = Thread.currentThread();
        k.e(currentThread, "Thread.currentThread()");
        sb2.append(currentThread.getName());
        sb2.append(" MUST hold lock on ");
        sb2.append(this);
        throw new AssertionError(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(za.a aVar) {
        if (wa.c.f35467h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        Thread currentThread2 = Thread.currentThread();
        k.e(currentThread2, "currentThread");
        String name = currentThread2.getName();
        currentThread2.setName(aVar.b());
        try {
            long f10 = aVar.f();
            synchronized (this) {
                c(aVar, f10);
                u uVar = u.f31761a;
            }
            currentThread2.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                c(aVar, -1L);
                u uVar2 = u.f31761a;
                currentThread2.setName(name);
                throw th;
            }
        }
    }

    public final za.a d() {
        boolean z10;
        if (wa.c.f35467h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        while (!this.f36987e.isEmpty()) {
            long nanoTime = this.f36989g.nanoTime();
            Iterator it = this.f36987e.iterator();
            long j10 = Long.MAX_VALUE;
            za.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                za.a aVar2 = (za.a) ((za.d) it.next()).e().get(0);
                long max = Math.max(0L, aVar2.c() - nanoTime);
                if (max > 0) {
                    j10 = Math.min(max, j10);
                } else {
                    if (aVar != null) {
                        z10 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                e(aVar);
                if (z10 || (!this.f36984b && (!this.f36987e.isEmpty()))) {
                    this.f36989g.execute(this.f36988f);
                }
                return aVar;
            }
            if (this.f36984b) {
                if (j10 < this.f36985c - nanoTime) {
                    this.f36989g.a(this);
                }
                return null;
            }
            this.f36984b = true;
            this.f36985c = nanoTime + j10;
            try {
                try {
                    this.f36989g.b(this, j10);
                } catch (InterruptedException unused) {
                    f();
                }
            } finally {
                this.f36984b = false;
            }
        }
        return null;
    }

    public final void f() {
        for (int size = this.f36986d.size() - 1; size >= 0; size--) {
            ((za.d) this.f36986d.get(size)).b();
        }
        for (int size2 = this.f36987e.size() - 1; size2 >= 0; size2--) {
            za.d dVar = (za.d) this.f36987e.get(size2);
            dVar.b();
            if (dVar.e().isEmpty()) {
                this.f36987e.remove(size2);
            }
        }
    }

    public final a g() {
        return this.f36989g;
    }

    public final void h(za.d dVar) {
        k.f(dVar, "taskQueue");
        if (wa.c.f35467h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        if (dVar.c() == null) {
            if (!dVar.e().isEmpty()) {
                wa.c.a(this.f36987e, dVar);
            } else {
                this.f36987e.remove(dVar);
            }
        }
        if (this.f36984b) {
            this.f36989g.a(this);
        } else {
            this.f36989g.execute(this.f36988f);
        }
    }

    public final za.d i() {
        int i10;
        synchronized (this) {
            i10 = this.f36983a;
            this.f36983a = i10 + 1;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('Q');
        sb2.append(i10);
        return new za.d(this, sb2.toString());
    }
}
