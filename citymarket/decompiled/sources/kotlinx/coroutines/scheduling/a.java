package kotlinx.coroutines.scheduling;

import com.google.android.gms.common.api.Api;
import ia.l0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.internal.w;

/* loaded from: classes3.dex */
public final class a implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;

    /* renamed from: a, reason: collision with root package name */
    public final int f30387a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30388b;

    /* renamed from: c, reason: collision with root package name */
    public final long f30389c;
    volatile /* synthetic */ long controlState;

    /* renamed from: d, reason: collision with root package name */
    public final String f30390d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f30391e;

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f30392f;

    /* renamed from: g, reason: collision with root package name */
    public final u f30393g;
    private volatile /* synthetic */ long parkedWorkersStack;

    /* renamed from: h, reason: collision with root package name */
    public static final C0249a f30382h = new C0249a(null);

    /* renamed from: l, reason: collision with root package name */
    public static final w f30386l = new w("NOT_IN_STACK");

    /* renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f30383i = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* renamed from: j, reason: collision with root package name */
    static final /* synthetic */ AtomicLongFieldUpdater f30384j = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30385k = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* renamed from: kotlinx.coroutines.scheduling.a$a, reason: collision with other inner class name */
    public static final class C0249a {
        private C0249a() {
        }

        public /* synthetic */ C0249a(aa.g gVar) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30394a;

        static {
            int[] iArr = new int[d.values().length];
            iArr[d.PARKING.ordinal()] = 1;
            iArr[d.BLOCKING.ordinal()] = 2;
            iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            iArr[d.DORMANT.ordinal()] = 4;
            iArr[d.TERMINATED.ordinal()] = 5;
            f30394a = iArr;
        }
    }

    public final class c extends Thread {

        /* renamed from: h, reason: collision with root package name */
        static final /* synthetic */ AtomicIntegerFieldUpdater f30395h = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");

        /* renamed from: a, reason: collision with root package name */
        public final n f30396a;

        /* renamed from: b, reason: collision with root package name */
        public d f30397b;

        /* renamed from: c, reason: collision with root package name */
        private long f30398c;

        /* renamed from: d, reason: collision with root package name */
        private long f30399d;

        /* renamed from: e, reason: collision with root package name */
        private int f30400e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f30401f;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        private c() {
            setDaemon(true);
            this.f30396a = new n();
            this.f30397b = d.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = a.f30386l;
            this.f30400e = ca.c.f5887a.c();
        }

        private final void b(int i10) {
            if (i10 == 0) {
                return;
            }
            a.f30384j.addAndGet(a.this, -2097152L);
            if (this.f30397b != d.TERMINATED) {
                this.f30397b = d.DORMANT;
            }
        }

        private final void c(int i10) {
            if (i10 != 0 && s(d.BLOCKING)) {
                a.this.r();
            }
        }

        private final void d(h hVar) {
            int b10 = hVar.f30419b.b();
            i(b10);
            c(b10);
            a.this.k(hVar);
            b(b10);
        }

        private final h e(boolean z10) {
            h m10;
            h m11;
            if (z10) {
                boolean z11 = k(a.this.f30387a * 2) == 0;
                if (z11 && (m11 = m()) != null) {
                    return m11;
                }
                h h10 = this.f30396a.h();
                if (h10 != null) {
                    return h10;
                }
                if (!z11 && (m10 = m()) != null) {
                    return m10;
                }
            } else {
                h m12 = m();
                if (m12 != null) {
                    return m12;
                }
            }
            return t(false);
        }

        private final void i(int i10) {
            this.f30398c = 0L;
            if (this.f30397b == d.PARKING) {
                this.f30397b = d.BLOCKING;
            }
        }

        private final boolean j() {
            return this.nextParkedWorker != a.f30386l;
        }

        private final void l() {
            if (this.f30398c == 0) {
                this.f30398c = System.nanoTime() + a.this.f30389c;
            }
            LockSupport.parkNanos(a.this.f30389c);
            if (System.nanoTime() - this.f30398c >= 0) {
                this.f30398c = 0L;
                u();
            }
        }

        private final h m() {
            kotlinx.coroutines.scheduling.d dVar;
            if (k(2) == 0) {
                h hVar = (h) a.this.f30391e.d();
                if (hVar != null) {
                    return hVar;
                }
                dVar = a.this.f30392f;
            } else {
                h hVar2 = (h) a.this.f30392f.d();
                if (hVar2 != null) {
                    return hVar2;
                }
                dVar = a.this.f30391e;
            }
            return (h) dVar.d();
        }

        private final void n() {
            loop0: while (true) {
                boolean z10 = false;
                while (!a.this.isTerminated() && this.f30397b != d.TERMINATED) {
                    h f10 = f(this.f30401f);
                    if (f10 != null) {
                        this.f30399d = 0L;
                        d(f10);
                    } else {
                        this.f30401f = false;
                        if (this.f30399d == 0) {
                            r();
                        } else if (z10) {
                            s(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f30399d);
                            this.f30399d = 0L;
                        } else {
                            z10 = true;
                        }
                    }
                }
            }
            s(d.TERMINATED);
        }

        private final boolean q() {
            long j10;
            if (this.f30397b == d.CPU_ACQUIRED) {
                return true;
            }
            a aVar = a.this;
            do {
                j10 = aVar.controlState;
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!a.f30384j.compareAndSet(aVar, j10, j10 - 4398046511104L));
            this.f30397b = d.CPU_ACQUIRED;
            return true;
        }

        private final void r() {
            if (!j()) {
                a.this.i(this);
                return;
            }
            this.workerCtl = -1;
            while (j() && this.workerCtl == -1 && !a.this.isTerminated() && this.f30397b != d.TERMINATED) {
                s(d.PARKING);
                Thread.interrupted();
                l();
            }
        }

        private final h t(boolean z10) {
            int i10 = (int) (a.this.controlState & 2097151);
            if (i10 < 2) {
                return null;
            }
            int k10 = k(i10);
            a aVar = a.this;
            long j10 = Long.MAX_VALUE;
            for (int i11 = 0; i11 < i10; i11++) {
                k10++;
                if (k10 > i10) {
                    k10 = 1;
                }
                c cVar = (c) aVar.f30393g.b(k10);
                if (cVar != null && cVar != this) {
                    n nVar = this.f30396a;
                    n nVar2 = cVar.f30396a;
                    long k11 = z10 ? nVar.k(nVar2) : nVar.l(nVar2);
                    if (k11 == -1) {
                        return this.f30396a.h();
                    }
                    if (k11 > 0) {
                        j10 = Math.min(j10, k11);
                    }
                }
            }
            if (j10 == Long.MAX_VALUE) {
                j10 = 0;
            }
            this.f30399d = j10;
            return null;
        }

        private final void u() {
            a aVar = a.this;
            synchronized (aVar.f30393g) {
                try {
                    if (aVar.isTerminated()) {
                        return;
                    }
                    if (((int) (aVar.controlState & 2097151)) <= aVar.f30387a) {
                        return;
                    }
                    if (f30395h.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        o(0);
                        aVar.j(this, i10, 0);
                        int andDecrement = (int) (a.f30384j.getAndDecrement(aVar) & 2097151);
                        if (andDecrement != i10) {
                            Object b10 = aVar.f30393g.b(andDecrement);
                            aa.k.c(b10);
                            c cVar = (c) b10;
                            aVar.f30393g.c(i10, cVar);
                            cVar.o(i10);
                            aVar.j(cVar, andDecrement, i10);
                        }
                        aVar.f30393g.c(andDecrement, null);
                        n9.u uVar = n9.u.f31761a;
                        this.f30397b = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final h f(boolean z10) {
            h hVar;
            if (q()) {
                return e(z10);
            }
            if (!z10 || (hVar = this.f30396a.h()) == null) {
                hVar = (h) a.this.f30392f.d();
            }
            return hVar == null ? t(true) : hVar;
        }

        public final int g() {
            return this.indexInArray;
        }

        public final Object h() {
            return this.nextParkedWorker;
        }

        public final int k(int i10) {
            int i11 = this.f30400e;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f30400e = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & Api.BaseClientBuilder.API_PRIORITY_OTHER) % i10;
        }

        public final void o(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.this.f30390d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void p(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            n();
        }

        public final boolean s(d dVar) {
            d dVar2 = this.f30397b;
            boolean z10 = dVar2 == d.CPU_ACQUIRED;
            if (z10) {
                a.f30384j.addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f30397b = dVar;
            }
            return z10;
        }

        public c(a aVar, int i10) {
            this();
            o(i10);
        }
    }

    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public a(int i10, int i11, long j10, String str) {
        this.f30387a = i10;
        this.f30388b = i11;
        this.f30389c = j10;
        this.f30390d = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.f30391e = new kotlinx.coroutines.scheduling.d();
        this.f30392f = new kotlinx.coroutines.scheduling.d();
        this.parkedWorkersStack = 0L;
        this.f30393g = new u(i10 + 1);
        this.controlState = i10 << 42;
        this._isTerminated = 0;
    }

    private final boolean C() {
        c h10;
        do {
            h10 = h();
            if (h10 == null) {
                return false;
            }
        } while (!c.f30395h.compareAndSet(h10, -1, 0));
        LockSupport.unpark(h10);
        return true;
    }

    private final boolean a(h hVar) {
        return (hVar.f30419b.b() == 1 ? this.f30392f : this.f30391e).a(hVar);
    }

    private final int b() {
        int b10;
        synchronized (this.f30393g) {
            if (isTerminated()) {
                return -1;
            }
            long j10 = this.controlState;
            int i10 = (int) (j10 & 2097151);
            b10 = ea.g.b(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
            if (b10 >= this.f30387a) {
                return 0;
            }
            if (i10 >= this.f30388b) {
                return 0;
            }
            int i11 = ((int) (this.controlState & 2097151)) + 1;
            if (i11 <= 0 || this.f30393g.b(i11) != null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            c cVar = new c(this, i11);
            this.f30393g.c(i11, cVar);
            if (i11 != ((int) (2097151 & f30384j.incrementAndGet(this)))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            cVar.start();
            return b10 + 1;
        }
    }

    private final c d() {
        Thread currentThread = Thread.currentThread();
        c cVar = currentThread instanceof c ? (c) currentThread : null;
        if (cVar == null || !aa.k.a(a.this, this)) {
            return null;
        }
        return cVar;
    }

    public static /* synthetic */ void f(a aVar, Runnable runnable, i iVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = l.f30427f;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aVar.e(runnable, iVar, z10);
    }

    private final int g(c cVar) {
        int g10;
        do {
            Object h10 = cVar.h();
            if (h10 == f30386l) {
                return -1;
            }
            if (h10 == null) {
                return 0;
            }
            cVar = (c) h10;
            g10 = cVar.g();
        } while (g10 == 0);
        return g10;
    }

    private final c h() {
        while (true) {
            long j10 = this.parkedWorkersStack;
            c cVar = (c) this.f30393g.b((int) (2097151 & j10));
            if (cVar == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int g10 = g(cVar);
            if (g10 >= 0 && f30383i.compareAndSet(this, j10, g10 | j11)) {
                cVar.p(f30386l);
                return cVar;
            }
        }
    }

    private final void p(boolean z10) {
        long addAndGet = f30384j.addAndGet(this, 2097152L);
        if (z10 || C() || v(addAndGet)) {
            return;
        }
        C();
    }

    private final h u(c cVar, h hVar, boolean z10) {
        if (cVar == null || cVar.f30397b == d.TERMINATED) {
            return hVar;
        }
        if (hVar.f30419b.b() == 0 && cVar.f30397b == d.BLOCKING) {
            return hVar;
        }
        cVar.f30401f = true;
        return cVar.f30396a.a(hVar, z10);
    }

    private final boolean v(long j10) {
        int b10;
        b10 = ea.g.b(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0);
        if (b10 < this.f30387a) {
            int b11 = b();
            if (b11 == 1 && this.f30387a > 1) {
                b();
            }
            if (b11 > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean w(a aVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = aVar.controlState;
        }
        return aVar.v(j10);
    }

    public final h c(Runnable runnable, i iVar) {
        long a10 = l.f30426e.a();
        if (!(runnable instanceof h)) {
            return new k(runnable, a10, iVar);
        }
        h hVar = (h) runnable;
        hVar.f30418a = a10;
        hVar.f30419b = iVar;
        return hVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        n(10000L);
    }

    public final void e(Runnable runnable, i iVar, boolean z10) {
        ia.c.a();
        h c10 = c(runnable, iVar);
        c d10 = d();
        h u10 = u(d10, c10, z10);
        if (u10 != null && !a(u10)) {
            throw new RejectedExecutionException(this.f30390d + " was terminated");
        }
        boolean z11 = z10 && d10 != null;
        if (c10.f30419b.b() != 0) {
            p(z11);
        } else {
            if (z11) {
                return;
            }
            r();
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        f(this, runnable, null, false, 6, null);
    }

    public final boolean i(c cVar) {
        long j10;
        int g10;
        if (cVar.h() != f30386l) {
            return false;
        }
        do {
            j10 = this.parkedWorkersStack;
            g10 = cVar.g();
            cVar.p(this.f30393g.b((int) (2097151 & j10)));
        } while (!f30383i.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | g10));
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final void j(c cVar, int i10, int i11) {
        while (true) {
            long j10 = this.parkedWorkersStack;
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                i12 = i11 == 0 ? g(cVar) : i11;
            }
            if (i12 >= 0 && f30383i.compareAndSet(this, j10, j11 | i12)) {
                return;
            }
        }
    }

    public final void k(h hVar) {
        try {
            hVar.run();
        } finally {
            try {
            } finally {
            }
        }
    }

    public final void n(long j10) {
        int i10;
        h hVar;
        if (f30385k.compareAndSet(this, 0, 1)) {
            c d10 = d();
            synchronized (this.f30393g) {
                i10 = (int) (this.controlState & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    Object b10 = this.f30393g.b(i11);
                    aa.k.c(b10);
                    c cVar = (c) b10;
                    if (cVar != d10) {
                        while (cVar.isAlive()) {
                            LockSupport.unpark(cVar);
                            cVar.join(j10);
                        }
                        cVar.f30396a.g(this.f30392f);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f30392f.b();
            this.f30391e.b();
            while (true) {
                if (d10 != null) {
                    hVar = d10.f(true);
                    if (hVar != null) {
                        continue;
                        k(hVar);
                    }
                }
                hVar = (h) this.f30391e.d();
                if (hVar == null && (hVar = (h) this.f30392f.d()) == null) {
                    break;
                }
                k(hVar);
            }
            if (d10 != null) {
                d10.s(d.TERMINATED);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    public final void r() {
        if (C() || w(this, 0L, 1, null)) {
            return;
        }
        C();
    }

    public String toString() {
        StringBuilder sb2;
        char c10;
        ArrayList arrayList = new ArrayList();
        int a10 = this.f30393g.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < a10; i15++) {
            c cVar = (c) this.f30393g.b(i15);
            if (cVar != null) {
                int f10 = cVar.f30396a.f();
                int i16 = b.f30394a[cVar.f30397b.ordinal()];
                if (i16 != 1) {
                    if (i16 == 2) {
                        i11++;
                        sb2 = new StringBuilder();
                        sb2.append(f10);
                        c10 = 'b';
                    } else if (i16 == 3) {
                        i10++;
                        sb2 = new StringBuilder();
                        sb2.append(f10);
                        c10 = 'c';
                    } else if (i16 == 4) {
                        i13++;
                        if (f10 > 0) {
                            sb2 = new StringBuilder();
                            sb2.append(f10);
                            c10 = 'd';
                        }
                    } else if (i16 == 5) {
                        i14++;
                    }
                    sb2.append(c10);
                    arrayList.add(sb2.toString());
                } else {
                    i12++;
                }
            }
        }
        long j10 = this.controlState;
        return this.f30390d + '@' + l0.b(this) + "[Pool Size {core = " + this.f30387a + ", max = " + this.f30388b + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f30391e.c() + ", global blocking queue size = " + this.f30392f.c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f30387a - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }
}
