package kotlinx.coroutines.scheduling;

import g5.r;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x5.v;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements Executor, Closeable {

    @NotNull
    private volatile /* synthetic */ int _isTerminated;

    /* renamed from: b, reason: collision with root package name */
    public final int f13458b;

    @NotNull
    volatile /* synthetic */ long controlState;

    /* renamed from: e, reason: collision with root package name */
    public final int f13459e;

    /* renamed from: f, reason: collision with root package name */
    public final long f13460f;

    /* renamed from: g, reason: collision with root package name */
    public final String f13461g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f13462h;

    /* renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f13463i;

    /* renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.internal.l f13464j;

    @NotNull
    private volatile /* synthetic */ long parkedWorkersStack;

    /* renamed from: k, reason: collision with root package name */
    public static final C0148a f13453k = new C0148a(null);

    /* renamed from: o, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.n f13457o = new kotlinx.coroutines.internal.n("NOT_IN_STACK");

    /* renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f13454l = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* renamed from: m, reason: collision with root package name */
    static final /* synthetic */ AtomicLongFieldUpdater f13455m = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13456n = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: kotlinx.coroutines.scheduling.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0148a {
        public /* synthetic */ C0148a(s5.f fVar) {
            this();
        }

        private C0148a() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13465a;

        static {
            int[] iArr = new int[d.values().length];
            iArr[d.PARKING.ordinal()] = 1;
            iArr[d.BLOCKING.ordinal()] = 2;
            iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            iArr[d.DORMANT.ordinal()] = 4;
            iArr[d.TERMINATED.ordinal()] = 5;
            f13465a = iArr;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public a(int i6, int i7, long j6, String str) {
        this.f13458b = i6;
        this.f13459e = i7;
        this.f13460f = j6;
        this.f13461g = str;
        if (i6 >= 1) {
            if (i7 >= i6) {
                if (i7 <= 2097150) {
                    if (j6 > 0) {
                        this.f13462h = new kotlinx.coroutines.scheduling.d();
                        this.f13463i = new kotlinx.coroutines.scheduling.d();
                        this.parkedWorkersStack = 0L;
                        this.f13464j = new kotlinx.coroutines.internal.l(i6 + 1);
                        this.controlState = i6 << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j6 + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + i7 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + i7 + " should be greater than or equals to core pool size " + i6).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + i6 + " should be at least 1").toString());
    }

    public static /* synthetic */ void R(a aVar, Runnable runnable, TaskContext taskContext, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            taskContext = k.f13498f;
        }
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        aVar.B(runnable, taskContext, z6);
    }

    private final int T(c cVar) {
        Object h6 = cVar.h();
        while (h6 != f13457o) {
            if (h6 == null) {
                return 0;
            }
            c cVar2 = (c) h6;
            int g6 = cVar2.g();
            if (g6 != 0) {
                return g6;
            }
            h6 = cVar2.h();
        }
        return -1;
    }

    private final c W() {
        while (true) {
            long j6 = this.parkedWorkersStack;
            c cVar = (c) this.f13464j.b((int) (2097151 & j6));
            if (cVar == null) {
                return null;
            }
            long j7 = (2097152 + j6) & (-2097152);
            int T = T(cVar);
            if (T >= 0 && f13454l.compareAndSet(this, j6, T | j7)) {
                cVar.p(f13457o);
                return cVar;
            }
        }
    }

    private final boolean c(h hVar) {
        if (hVar.f13490e.b() == 1) {
            return this.f13463i.a(hVar);
        }
        return this.f13462h.a(hVar);
    }

    private final int j() {
        synchronized (this.f13464j) {
            if (isTerminated()) {
                return -1;
            }
            long j6 = this.controlState;
            int i6 = (int) (j6 & 2097151);
            int b7 = v5.d.b(i6 - ((int) ((j6 & 4398044413952L) >> 21)), 0);
            if (b7 >= this.f13458b) {
                return 0;
            }
            if (i6 >= this.f13459e) {
                return 0;
            }
            int i7 = ((int) (this.controlState & 2097151)) + 1;
            if (i7 > 0 && this.f13464j.b(i7) == null) {
                c cVar = new c(this, i7);
                this.f13464j.c(i7, cVar);
                if (i7 == ((int) (2097151 & f13455m.incrementAndGet(this)))) {
                    cVar.start();
                    return b7 + 1;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    private final void t0(boolean z6) {
        long addAndGet = f13455m.addAndGet(this, 2097152L);
        if (z6 || y0() || w0(addAndGet)) {
            return;
        }
        y0();
    }

    private final h v0(c cVar, h hVar, boolean z6) {
        if (cVar == null || cVar.f13468e == d.TERMINATED) {
            return hVar;
        }
        if (hVar.f13490e.b() == 0 && cVar.f13468e == d.BLOCKING) {
            return hVar;
        }
        cVar.f13472i = true;
        return cVar.f13467b.a(hVar, z6);
    }

    private final boolean w0(long j6) {
        if (v5.d.b(((int) (2097151 & j6)) - ((int) ((j6 & 4398044413952L) >> 21)), 0) < this.f13458b) {
            int j7 = j();
            if (j7 == 1 && this.f13458b > 1) {
                j();
            }
            if (j7 > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean x0(a aVar, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j6 = aVar.controlState;
        }
        return aVar.w0(j6);
    }

    private final c y() {
        c cVar;
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof c) {
            cVar = (c) currentThread;
        } else {
            cVar = null;
        }
        if (cVar == null || !s5.h.a(a.this, this)) {
            return null;
        }
        return cVar;
    }

    private final boolean y0() {
        c W;
        do {
            W = W();
            if (W == null) {
                return false;
            }
        } while (!c.f13466k.compareAndSet(W, -1, 0));
        LockSupport.unpark(W);
        return true;
    }

    public final void B(Runnable runnable, TaskContext taskContext, boolean z6) {
        boolean z7;
        x5.c.a();
        h m6 = m(runnable, taskContext);
        c y6 = y();
        h v02 = v0(y6, m6, z6);
        if (v02 != null && !c(v02)) {
            throw new RejectedExecutionException(this.f13461g + " was terminated");
        }
        if (z6 && y6 != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (m6.f13490e.b() == 0) {
            if (z7) {
                return;
            }
            u0();
            return;
        }
        t0(z7);
    }

    public final boolean b0(c cVar) {
        long j6;
        int g6;
        if (cVar.h() != f13457o) {
            return false;
        }
        do {
            j6 = this.parkedWorkersStack;
            g6 = cVar.g();
            cVar.p(this.f13464j.b((int) (2097151 & j6)));
        } while (!f13454l.compareAndSet(this, j6, ((2097152 + j6) & (-2097152)) | g6));
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m0(10000L);
    }

    public final void d0(c cVar, int i6, int i7) {
        while (true) {
            long j6 = this.parkedWorkersStack;
            int i8 = (int) (2097151 & j6);
            long j7 = (2097152 + j6) & (-2097152);
            if (i8 == i6) {
                if (i7 == 0) {
                    i8 = T(cVar);
                } else {
                    i8 = i7;
                }
            }
            if (i8 >= 0) {
                if (f13454l.compareAndSet(this, j6, j7 | i8)) {
                    return;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        R(this, runnable, null, false, 6, null);
    }

    public final void f0(h hVar) {
        try {
            hVar.run();
        } catch (Throwable th) {
            try {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
            } finally {
                x5.c.a();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [int, boolean] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final h m(Runnable runnable, TaskContext taskContext) {
        long a7 = k.f13497e.a();
        if (runnable instanceof h) {
            h hVar = (h) runnable;
            hVar.f13489b = a7;
            hVar.f13490e = taskContext;
            return hVar;
        }
        return new j(runnable, a7, taskContext);
    }

    public final void m0(long j6) {
        int i6;
        h hVar;
        if (!f13456n.compareAndSet(this, 0, 1)) {
            return;
        }
        c y6 = y();
        synchronized (this.f13464j) {
            i6 = (int) (this.controlState & 2097151);
        }
        if (1 <= i6) {
            int i7 = 1;
            while (true) {
                Object b7 = this.f13464j.b(i7);
                s5.h.c(b7);
                c cVar = (c) b7;
                if (cVar != y6) {
                    while (cVar.isAlive()) {
                        LockSupport.unpark(cVar);
                        cVar.join(j6);
                    }
                    cVar.f13467b.g(this.f13463i);
                }
                if (i7 == i6) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.f13463i.b();
        this.f13462h.b();
        while (true) {
            if (y6 != null) {
                hVar = y6.f(true);
                if (hVar != null) {
                    continue;
                    f0(hVar);
                }
            }
            hVar = (h) this.f13462h.d();
            if (hVar == null && (hVar = (h) this.f13463i.d()) == null) {
                break;
            }
            f0(hVar);
        }
        if (y6 != null) {
            y6.s(d.TERMINATED);
        }
        this.parkedWorkersStack = 0L;
        this.controlState = 0L;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int a7 = this.f13464j.a();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 1; i11 < a7; i11++) {
            c cVar = (c) this.f13464j.b(i11);
            if (cVar != null) {
                int f6 = cVar.f13467b.f();
                int i12 = b.f13465a[cVar.f13468e.ordinal()];
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                if (i12 == 5) {
                                    i10++;
                                }
                            } else {
                                i9++;
                                if (f6 > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(f6);
                                    sb.append('d');
                                    arrayList.add(sb.toString());
                                }
                            }
                        } else {
                            i6++;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f6);
                            sb2.append('c');
                            arrayList.add(sb2.toString());
                        }
                    } else {
                        i7++;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(f6);
                        sb3.append('b');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    i8++;
                }
            }
        }
        long j6 = this.controlState;
        return this.f13461g + '@' + v.b(this) + "[Pool Size {core = " + this.f13458b + ", max = " + this.f13459e + "}, Worker States {CPU = " + i6 + ", blocking = " + i7 + ", parked = " + i8 + ", dormant = " + i9 + ", terminated = " + i10 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f13462h.c() + ", global blocking queue size = " + this.f13463i.c() + ", Control State {created workers= " + ((int) (2097151 & j6)) + ", blocking tasks = " + ((int) ((4398044413952L & j6) >> 21)) + ", CPUs acquired = " + (this.f13458b - ((int) ((9223367638808264704L & j6) >> 42))) + "}]";
    }

    public final void u0() {
        if (y0() || x0(this, 0L, 1, null)) {
            return;
        }
        y0();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class c extends Thread {

        /* renamed from: k, reason: collision with root package name */
        static final /* synthetic */ AtomicIntegerFieldUpdater f13466k = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");

        /* renamed from: b, reason: collision with root package name */
        public final n f13467b;

        /* renamed from: e, reason: collision with root package name */
        public d f13468e;

        /* renamed from: f, reason: collision with root package name */
        private long f13469f;

        /* renamed from: g, reason: collision with root package name */
        private long f13470g;

        /* renamed from: h, reason: collision with root package name */
        private int f13471h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f13472i;
        private volatile int indexInArray;

        @Nullable
        private volatile Object nextParkedWorker;

        @NotNull
        volatile /* synthetic */ int workerCtl;

        private c() {
            setDaemon(true);
            this.f13467b = new n();
            this.f13468e = d.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = a.f13457o;
            this.f13471h = t5.c.f15219b.b();
        }

        private final void b(int i6) {
            if (i6 != 0) {
                a.f13455m.addAndGet(a.this, -2097152L);
                if (this.f13468e != d.TERMINATED) {
                    this.f13468e = d.DORMANT;
                }
            }
        }

        private final void c(int i6) {
            if (i6 != 0 && s(d.BLOCKING)) {
                a.this.u0();
            }
        }

        private final void d(h hVar) {
            int b7 = hVar.f13490e.b();
            i(b7);
            c(b7);
            a.this.f0(hVar);
            b(b7);
        }

        private final h e(boolean z6) {
            boolean z7;
            h m6;
            h m7;
            if (z6) {
                if (k(a.this.f13458b * 2) == 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7 && (m7 = m()) != null) {
                    return m7;
                }
                h h6 = this.f13467b.h();
                if (h6 != null) {
                    return h6;
                }
                if (!z7 && (m6 = m()) != null) {
                    return m6;
                }
            } else {
                h m8 = m();
                if (m8 != null) {
                    return m8;
                }
            }
            return t(false);
        }

        private final void i(int i6) {
            this.f13469f = 0L;
            if (this.f13468e == d.PARKING) {
                this.f13468e = d.BLOCKING;
            }
        }

        private final boolean j() {
            if (this.nextParkedWorker != a.f13457o) {
                return true;
            }
            return false;
        }

        private final void l() {
            if (this.f13469f == 0) {
                this.f13469f = System.nanoTime() + a.this.f13460f;
            }
            LockSupport.parkNanos(a.this.f13460f);
            if (System.nanoTime() - this.f13469f >= 0) {
                this.f13469f = 0L;
                u();
            }
        }

        private final h m() {
            if (k(2) == 0) {
                h hVar = (h) a.this.f13462h.d();
                if (hVar != null) {
                    return hVar;
                }
                return (h) a.this.f13463i.d();
            }
            h hVar2 = (h) a.this.f13463i.d();
            if (hVar2 != null) {
                return hVar2;
            }
            return (h) a.this.f13462h.d();
        }

        private final void n() {
            loop0: while (true) {
                boolean z6 = false;
                while (!a.this.isTerminated() && this.f13468e != d.TERMINATED) {
                    h f6 = f(this.f13472i);
                    if (f6 != null) {
                        this.f13470g = 0L;
                        d(f6);
                    } else {
                        this.f13472i = false;
                        if (this.f13470g != 0) {
                            if (!z6) {
                                z6 = true;
                            } else {
                                s(d.PARKING);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f13470g);
                                this.f13470g = 0L;
                            }
                        } else {
                            r();
                        }
                    }
                }
            }
            s(d.TERMINATED);
        }

        private final boolean q() {
            long j6;
            if (this.f13468e == d.CPU_ACQUIRED) {
                return true;
            }
            a aVar = a.this;
            do {
                j6 = aVar.controlState;
                if (((int) ((9223367638808264704L & j6) >> 42)) == 0) {
                    return false;
                }
            } while (!a.f13455m.compareAndSet(aVar, j6, j6 - 4398046511104L));
            this.f13468e = d.CPU_ACQUIRED;
            return true;
        }

        private final void r() {
            if (!j()) {
                a.this.b0(this);
                return;
            }
            this.workerCtl = -1;
            while (j() && this.workerCtl == -1 && !a.this.isTerminated() && this.f13468e != d.TERMINATED) {
                s(d.PARKING);
                Thread.interrupted();
                l();
            }
        }

        private final h t(boolean z6) {
            long l6;
            int i6 = (int) (a.this.controlState & 2097151);
            if (i6 < 2) {
                return null;
            }
            int k6 = k(i6);
            a aVar = a.this;
            long j6 = Long.MAX_VALUE;
            for (int i7 = 0; i7 < i6; i7++) {
                k6++;
                if (k6 > i6) {
                    k6 = 1;
                }
                c cVar = (c) aVar.f13464j.b(k6);
                if (cVar != null && cVar != this) {
                    if (z6) {
                        l6 = this.f13467b.k(cVar.f13467b);
                    } else {
                        l6 = this.f13467b.l(cVar.f13467b);
                    }
                    if (l6 == -1) {
                        return this.f13467b.h();
                    }
                    if (l6 > 0) {
                        j6 = Math.min(j6, l6);
                    }
                }
            }
            if (j6 == Long.MAX_VALUE) {
                j6 = 0;
            }
            this.f13470g = j6;
            return null;
        }

        private final void u() {
            a aVar = a.this;
            synchronized (aVar.f13464j) {
                try {
                    if (aVar.isTerminated()) {
                        return;
                    }
                    if (((int) (aVar.controlState & 2097151)) <= aVar.f13458b) {
                        return;
                    }
                    if (!f13466k.compareAndSet(this, -1, 1)) {
                        return;
                    }
                    int i6 = this.indexInArray;
                    o(0);
                    aVar.d0(this, i6, 0);
                    int andDecrement = (int) (2097151 & a.f13455m.getAndDecrement(aVar));
                    if (andDecrement != i6) {
                        Object b7 = aVar.f13464j.b(andDecrement);
                        s5.h.c(b7);
                        c cVar = (c) b7;
                        aVar.f13464j.c(i6, cVar);
                        cVar.o(i6);
                        aVar.d0(cVar, andDecrement, i6);
                    }
                    aVar.f13464j.c(andDecrement, null);
                    r rVar = r.f11914a;
                    this.f13468e = d.TERMINATED;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final h f(boolean z6) {
            h hVar;
            if (q()) {
                return e(z6);
            }
            if (z6) {
                hVar = this.f13467b.h();
                if (hVar == null) {
                    hVar = (h) a.this.f13463i.d();
                }
            } else {
                hVar = (h) a.this.f13463i.d();
            }
            if (hVar == null) {
                return t(true);
            }
            return hVar;
        }

        public final int g() {
            return this.indexInArray;
        }

        public final Object h() {
            return this.nextParkedWorker;
        }

        public final int k(int i6) {
            int i7 = this.f13471h;
            int i8 = i7 ^ (i7 << 13);
            int i9 = i8 ^ (i8 >> 17);
            int i10 = i9 ^ (i9 << 5);
            this.f13471h = i10;
            int i11 = i6 - 1;
            if ((i11 & i6) == 0) {
                return i10 & i11;
            }
            return (i10 & Integer.MAX_VALUE) % i6;
        }

        public final void o(int i6) {
            String valueOf;
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.f13461g);
            sb.append("-worker-");
            if (i6 == 0) {
                valueOf = "TERMINATED";
            } else {
                valueOf = String.valueOf(i6);
            }
            sb.append(valueOf);
            setName(sb.toString());
            this.indexInArray = i6;
        }

        public final void p(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            n();
        }

        public final boolean s(d dVar) {
            boolean z6;
            d dVar2 = this.f13468e;
            if (dVar2 == d.CPU_ACQUIRED) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                a.f13455m.addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f13468e = dVar;
            }
            return z6;
        }

        public c(a aVar, int i6) {
            this();
            o(i6);
        }
    }
}
