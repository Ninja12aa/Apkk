package X7;

import J2.D;
import Q7.E;
import V7.r;
import V7.v;
import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class c implements Executor, Closeable {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f7610u = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f7611v = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7612w = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");

    /* renamed from: x, reason: collision with root package name */
    public static final v f7613x = new v("NOT_IN_STACK", 0);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f7614a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7615b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7616c;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final String f7617d;

    /* renamed from: e, reason: collision with root package name */
    public final f f7618e;

    /* renamed from: f, reason: collision with root package name */
    public final f f7619f;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* renamed from: t, reason: collision with root package name */
    public final r f7620t;

    public c(int i9, int i10, long j9, String str) {
        this.f7614a = i9;
        this.f7615b = i10;
        this.f7616c = j9;
        this.f7617d = str;
        if (i9 < 1) {
            throw new IllegalArgumentException(U4.e.g("Core pool size ", i9, " should be at least 1").toString());
        }
        if (i10 < i9) {
            throw new IllegalArgumentException(U4.e.f("Max pool size ", i10, i9, " should be greater than or equals to core pool size ").toString());
        }
        if (i10 > 2097150) {
            throw new IllegalArgumentException(U4.e.g("Max pool size ", i10, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j9 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j9 + " must be positive").toString());
        }
        this.f7618e = new f();
        this.f7619f = new f();
        this.f7620t = new r((i9 + 1) * 2);
        this.controlState$volatile = i9 << 42;
        this._isTerminated$volatile = 0;
    }

    public final int a() {
        synchronized (this.f7620t) {
            try {
                if (f7612w.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f7611v;
                long j9 = atomicLongFieldUpdater.get(this);
                int i9 = (int) (j9 & 2097151);
                int i10 = i9 - ((int) ((j9 & 4398044413952L) >> 21));
                if (i10 < 0) {
                    i10 = 0;
                }
                if (i10 >= this.f7614a) {
                    return 0;
                }
                if (i9 >= this.f7615b) {
                    return 0;
                }
                int i11 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f7620t.b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                a aVar = new a(this, i11);
                this.f7620t.c(i11, aVar);
                if (i11 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = i10 + 1;
                aVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, D d4) {
        i jVar;
        b bVar;
        AtomicReferenceArray atomicReferenceArray;
        k.f7634f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f7626a = nanoTime;
            jVar.f7627b = d4;
        } else {
            jVar = new j(runnable, nanoTime, d4);
        }
        boolean z8 = jVar.f7627b.f3478a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7611v;
        long addAndGet = z8 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        a aVar = currentThread instanceof a ? (a) currentThread : null;
        if (aVar == null || !kotlin.jvm.internal.k.a(aVar.f7603u, this)) {
            aVar = null;
        }
        if (aVar != null && (bVar = aVar.f7598c) != b.f7608e && (jVar.f7627b.f3478a != 0 || bVar != b.f7605b)) {
            aVar.f7602t = true;
            m mVar = aVar.f7596a;
            mVar.getClass();
            jVar = (i) m.f7638b.getAndSet(mVar, jVar);
            if (jVar == null) {
                jVar = null;
            } else {
                mVar.getClass();
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = m.f7639c;
                if (atomicIntegerFieldUpdater.get(mVar) - m.f7640d.get(mVar) != 127) {
                    if (jVar.f7627b.f3478a == 1) {
                        m.f7641e.incrementAndGet(mVar);
                    }
                    int i9 = atomicIntegerFieldUpdater.get(mVar) & 127;
                    while (true) {
                        atomicReferenceArray = mVar.f7642a;
                        if (atomicReferenceArray.get(i9) == null) {
                            break;
                        } else {
                            Thread.yield();
                        }
                    }
                    atomicReferenceArray.lazySet(i9, jVar);
                    atomicIntegerFieldUpdater.incrementAndGet(mVar);
                    jVar = null;
                }
            }
        }
        if (jVar != null) {
            if (!(jVar.f7627b.f3478a == 1 ? this.f7619f.a(jVar) : this.f7618e.a(jVar))) {
                throw new RejectedExecutionException(B2.v.n(new StringBuilder(), this.f7617d, " was terminated"));
            }
        }
        if (z8) {
            if (e() || d(addAndGet)) {
                return;
            }
            e();
            return;
        }
        if (e() || d(atomicLongFieldUpdater.get(this))) {
            return;
        }
        e();
    }

    public final void c(a aVar, int i9, int i10) {
        while (true) {
            long j9 = f7610u.get(this);
            int i11 = (int) (2097151 & j9);
            long j10 = (2097152 + j9) & (-2097152);
            if (i11 == i9) {
                if (i10 == 0) {
                    Object c3 = aVar.c();
                    while (true) {
                        if (c3 == f7613x) {
                            i11 = -1;
                            break;
                        }
                        if (c3 == null) {
                            i11 = 0;
                            break;
                        }
                        a aVar2 = (a) c3;
                        int b9 = aVar2.b();
                        if (b9 != 0) {
                            i11 = b9;
                            break;
                        }
                        c3 = aVar2.c();
                    }
                } else {
                    i11 = i10;
                }
            }
            if (i11 >= 0) {
                if (f7610u.compareAndSet(this, j9, i11 | j10)) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i9;
        i iVar;
        if (f7612w.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            a aVar = currentThread instanceof a ? (a) currentThread : null;
            if (aVar == null || !kotlin.jvm.internal.k.a(aVar.f7603u, this)) {
                aVar = null;
            }
            synchronized (this.f7620t) {
                i9 = (int) (f7611v.get(this) & 2097151);
            }
            if (1 <= i9) {
                int i10 = 1;
                while (true) {
                    Object b9 = this.f7620t.b(i10);
                    kotlin.jvm.internal.k.c(b9);
                    a aVar2 = (a) b9;
                    if (aVar2 != aVar) {
                        while (aVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(aVar2);
                            aVar2.join(10000L);
                        }
                        m mVar = aVar2.f7596a;
                        f fVar = this.f7619f;
                        mVar.getClass();
                        i iVar2 = (i) m.f7638b.getAndSet(mVar, null);
                        if (iVar2 != null) {
                            fVar.a(iVar2);
                        }
                        while (true) {
                            i a2 = mVar.a();
                            if (a2 == null) {
                                break;
                            } else {
                                fVar.a(a2);
                            }
                        }
                    }
                    if (i10 == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f7619f.b();
            this.f7618e.b();
            while (true) {
                if (aVar != null) {
                    iVar = aVar.a(true);
                }
                iVar = (i) this.f7618e.d();
                if (iVar == null && (iVar = (i) this.f7619f.d()) == null) {
                    break;
                }
                try {
                    iVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (aVar != null) {
                aVar.h(b.f7608e);
            }
            f7610u.set(this, 0L);
            f7611v.set(this, 0L);
        }
    }

    public final boolean d(long j9) {
        int i9 = ((int) (2097151 & j9)) - ((int) ((j9 & 4398044413952L) >> 21));
        if (i9 < 0) {
            i9 = 0;
        }
        int i10 = this.f7614a;
        if (i9 < i10) {
            int a2 = a();
            if (a2 == 1 && i10 > 1) {
                a();
            }
            if (a2 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        v vVar;
        int i9;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f7610u;
            long j9 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f7620t.b((int) (2097151 & j9));
            if (aVar == null) {
                aVar = null;
            } else {
                long j10 = (2097152 + j9) & (-2097152);
                Object c3 = aVar.c();
                while (true) {
                    vVar = f7613x;
                    if (c3 == vVar) {
                        i9 = -1;
                        break;
                    }
                    if (c3 == null) {
                        i9 = 0;
                        break;
                    }
                    a aVar2 = (a) c3;
                    i9 = aVar2.b();
                    if (i9 != 0) {
                        break;
                    }
                    c3 = aVar2.c();
                }
                if (i9 >= 0 && atomicLongFieldUpdater.compareAndSet(this, j9, j10 | i9)) {
                    aVar.g(vVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f7595v.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, k.f7635g);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        r rVar = this.f7620t;
        int a2 = rVar.a();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < a2; i14++) {
            a aVar = (a) rVar.b(i14);
            if (aVar != null) {
                m mVar = aVar.f7596a;
                mVar.getClass();
                int i15 = m.f7638b.get(mVar) != null ? (m.f7639c.get(mVar) - m.f7640d.get(mVar)) + 1 : m.f7639c.get(mVar) - m.f7640d.get(mVar);
                int ordinal = aVar.f7598c.ordinal();
                if (ordinal == 0) {
                    i9++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i15);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i10++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i15);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i11++;
                } else if (ordinal == 3) {
                    i12++;
                    if (i15 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i15);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (ordinal == 4) {
                    i13++;
                }
            }
        }
        long j9 = f7611v.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f7617d);
        sb4.append('@');
        sb4.append(E.j(this));
        sb4.append("[Pool Size {core = ");
        int i16 = this.f7614a;
        sb4.append(i16);
        sb4.append(", max = ");
        sb4.append(this.f7615b);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i9);
        sb4.append(", blocking = ");
        sb4.append(i10);
        sb4.append(", parked = ");
        sb4.append(i11);
        sb4.append(", dormant = ");
        sb4.append(i12);
        sb4.append(", terminated = ");
        sb4.append(i13);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f7618e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f7619f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j9));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j9) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i16 - ((int) ((j9 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
