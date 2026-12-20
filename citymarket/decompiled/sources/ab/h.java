package ab;

import ab.e;
import fb.m;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import n9.u;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: f, reason: collision with root package name */
    public static final a f632f = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final long f633a;

    /* renamed from: b, reason: collision with root package name */
    private final za.d f634b;

    /* renamed from: c, reason: collision with root package name */
    private final b f635c;

    /* renamed from: d, reason: collision with root package name */
    private final ConcurrentLinkedQueue f636d;

    /* renamed from: e, reason: collision with root package name */
    private final int f637e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public static final class b extends za.a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // za.a
        public long f() {
            return h.this.b(System.nanoTime());
        }
    }

    public h(za.e eVar, int i10, long j10, TimeUnit timeUnit) {
        aa.k.f(eVar, "taskRunner");
        aa.k.f(timeUnit, "timeUnit");
        this.f637e = i10;
        this.f633a = timeUnit.toNanos(j10);
        this.f634b = eVar.i();
        this.f635c = new b(wa.c.f35468i + " ConnectionPool");
        this.f636d = new ConcurrentLinkedQueue();
        if (j10 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j10).toString());
    }

    private final int d(f fVar, long j10) {
        if (wa.c.f35467h && !Thread.holdsLock(fVar)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(fVar);
            throw new AssertionError(sb2.toString());
        }
        List n10 = fVar.n();
        int i10 = 0;
        while (i10 < n10.size()) {
            Reference reference = (Reference) n10.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                m.f27882c.g().m("A connection to " + fVar.A().a().l() + " was leaked. Did you forget to close a response body?", ((e.b) reference).a());
                n10.remove(i10);
                fVar.D(true);
                if (n10.isEmpty()) {
                    fVar.C(j10 - this.f633a);
                    return 0;
                }
            }
        }
        return n10.size();
    }

    public final boolean a(va.a aVar, e eVar, List list, boolean z10) {
        aa.k.f(aVar, "address");
        aa.k.f(eVar, "call");
        Iterator it = this.f636d.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            aa.k.e(fVar, "connection");
            synchronized (fVar) {
                if (z10) {
                    try {
                        if (!fVar.v()) {
                            u uVar = u.f31761a;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (fVar.t(aVar, list)) {
                    eVar.c(fVar);
                    return true;
                }
                u uVar2 = u.f31761a;
            }
        }
        return false;
    }

    public final long b(long j10) {
        Iterator it = this.f636d.iterator();
        int i10 = 0;
        long j11 = Long.MIN_VALUE;
        f fVar = null;
        int i11 = 0;
        while (it.hasNext()) {
            f fVar2 = (f) it.next();
            aa.k.e(fVar2, "connection");
            synchronized (fVar2) {
                try {
                    if (d(fVar2, j10) > 0) {
                        i11++;
                    } else {
                        i10++;
                        long o10 = j10 - fVar2.o();
                        if (o10 > j11) {
                            u uVar = u.f31761a;
                            fVar = fVar2;
                            j11 = o10;
                        } else {
                            u uVar2 = u.f31761a;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        long j12 = this.f633a;
        if (j11 < j12 && i10 <= this.f637e) {
            if (i10 > 0) {
                return j12 - j11;
            }
            if (i11 > 0) {
                return j12;
            }
            return -1L;
        }
        aa.k.c(fVar);
        synchronized (fVar) {
            if (!fVar.n().isEmpty()) {
                return 0L;
            }
            if (fVar.o() + j11 != j10) {
                return 0L;
            }
            fVar.D(true);
            this.f636d.remove(fVar);
            wa.c.k(fVar.E());
            if (this.f636d.isEmpty()) {
                this.f634b.a();
            }
            return 0L;
        }
    }

    public final boolean c(f fVar) {
        aa.k.f(fVar, "connection");
        if (wa.c.f35467h && !Thread.holdsLock(fVar)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(fVar);
            throw new AssertionError(sb2.toString());
        }
        if (!fVar.p() && this.f637e != 0) {
            za.d.j(this.f634b, this.f635c, 0L, 2, null);
            return false;
        }
        fVar.D(true);
        this.f636d.remove(fVar);
        if (this.f636d.isEmpty()) {
            this.f634b.a();
        }
        return true;
    }

    public final void e(f fVar) {
        aa.k.f(fVar, "connection");
        if (!wa.c.f35467h || Thread.holdsLock(fVar)) {
            this.f636d.add(fVar);
            za.d.j(this.f634b, this.f635c, 0L, 2, null);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread currentThread = Thread.currentThread();
        aa.k.e(currentThread, "Thread.currentThread()");
        sb2.append(currentThread.getName());
        sb2.append(" MUST hold lock on ");
        sb2.append(fVar);
        throw new AssertionError(sb2.toString());
    }
}
