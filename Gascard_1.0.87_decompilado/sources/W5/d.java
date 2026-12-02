package W5;

import B.AbstractC0025m0;
import P5.AbstractC0603x;
import U5.q;
import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
import s5.C1677e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements Executor, Closeable {

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4996a0 = AtomicLongFieldUpdater.newUpdater(d.class, "parkedWorkersStack$volatile");

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4997b0 = AtomicLongFieldUpdater.newUpdater(d.class, "controlState$volatile");

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4998c0 = AtomicIntegerFieldUpdater.newUpdater(d.class, "_isTerminated$volatile");

    /* renamed from: d0, reason: collision with root package name */
    public static final U3.f f4999d0 = new U3.f("NOT_IN_STACK", 2);

    /* renamed from: H, reason: collision with root package name */
    public final int f5000H;

    /* renamed from: L, reason: collision with root package name */
    public final int f5001L;

    /* renamed from: M, reason: collision with root package name */
    public final long f5002M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f5003Q;

    /* renamed from: X, reason: collision with root package name */
    public final g f5004X;

    /* renamed from: Y, reason: collision with root package name */
    public final g f5005Y;

    /* renamed from: Z, reason: collision with root package name */
    public final q f5006Z;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX WARN: Type inference failed for: r4v10, types: [U5.l, W5.g] */
    /* JADX WARN: Type inference failed for: r4v9, types: [U5.l, W5.g] */
    public d(int i6, int i7, long j, String str) {
        this.f5000H = i6;
        this.f5001L = i7;
        this.f5002M = j;
        this.f5003Q = str;
        if (i6 >= 1) {
            if (i7 >= i6) {
                if (i7 <= 2097150) {
                    if (j > 0) {
                        this.f5004X = new U5.l();
                        this.f5005Y = new U5.l();
                        this.f5006Z = new q((i6 + 1) * 2);
                        this.controlState$volatile = i6 << 42;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
                }
                throw new IllegalArgumentException(AbstractC0025m0.k("Max pool size ", i7, " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(AbstractC0025m0.h(i7, i6, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        throw new IllegalArgumentException(AbstractC0025m0.k("Core pool size ", i6, " should be at least 1").toString());
    }

    public final int a() {
        boolean z3;
        synchronized (this.f5006Z) {
            try {
                if (f4998c0.get(this) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f4997b0;
                long j = atomicLongFieldUpdater.get(this);
                int i6 = (int) (j & 2097151);
                int i7 = i6 - ((int) ((j & 4398044413952L) >> 21));
                if (i7 < 0) {
                    i7 = 0;
                }
                if (i7 >= this.f5000H) {
                    return 0;
                }
                if (i6 >= this.f5001L) {
                    return 0;
                }
                int i8 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i8 > 0 && this.f5006Z.b(i8) == null) {
                    b bVar = new b(this, i8);
                    this.f5006Z.c(i8, bVar);
                    if (i8 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                        int i9 = i7 + 1;
                        bVar.start();
                        return i9;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalArgumentException("Failed requirement.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, boolean z3) {
        j kVar;
        long j;
        b bVar;
        boolean a6;
        c cVar;
        l.f5020f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof j) {
            kVar = (j) runnable;
            kVar.f5012H = nanoTime;
            kVar.f5013L = z3;
        } else {
            kVar = new k(runnable, nanoTime, z3);
        }
        boolean z4 = kVar.f5013L;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4997b0;
        if (z4) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof b) {
            bVar = (b) currentThread;
        } else {
            bVar = null;
        }
        if (bVar == null || !G5.i.a(bVar.f4995a0, this)) {
            bVar = null;
        }
        if (bVar != null && (cVar = bVar.f4990M) != c.TERMINATED && (kVar.f5013L || cVar != c.BLOCKING)) {
            bVar.f4994Z = true;
            n nVar = bVar.f4988H;
            nVar.getClass();
            kVar = (j) n.f5022b.getAndSet(nVar, kVar);
            if (kVar == null) {
                kVar = null;
            } else {
                AtomicReferenceArray atomicReferenceArray = nVar.f5026a;
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n.f5023c;
                if (atomicIntegerFieldUpdater.get(nVar) - n.f5024d.get(nVar) != 127) {
                    if (kVar.f5013L) {
                        n.f5025e.incrementAndGet(nVar);
                    }
                    int i6 = atomicIntegerFieldUpdater.get(nVar) & 127;
                    while (atomicReferenceArray.get(i6) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(i6, kVar);
                    atomicIntegerFieldUpdater.incrementAndGet(nVar);
                    kVar = null;
                }
            }
        }
        if (kVar != null) {
            if (kVar.f5013L) {
                a6 = this.f5005Y.a(kVar);
            } else {
                a6 = this.f5004X.a(kVar);
            }
            if (!a6) {
                throw new RejectedExecutionException(AbstractC0025m0.o(new StringBuilder(), this.f5003Q, " was terminated"));
            }
        }
        if (z4) {
            if (!q() && !o(j)) {
                q();
                return;
            }
            return;
        }
        if (q() || o(atomicLongFieldUpdater.get(this))) {
            return;
        }
        q();
    }

    public final void c(b bVar, int i6, int i7) {
        while (true) {
            long j = f4996a0.get(this);
            int i8 = (int) (2097151 & j);
            long j6 = (2097152 + j) & (-2097152);
            if (i8 == i6) {
                if (i7 == 0) {
                    Object c6 = bVar.c();
                    while (true) {
                        if (c6 == f4999d0) {
                            i8 = -1;
                            break;
                        }
                        if (c6 == null) {
                            i8 = 0;
                            break;
                        }
                        b bVar2 = (b) c6;
                        int b6 = bVar2.b();
                        if (b6 != 0) {
                            i8 = b6;
                            break;
                        }
                        c6 = bVar2.c();
                    }
                } else {
                    i8 = i7;
                }
            }
            if (i8 >= 0) {
                if (f4996a0.compareAndSet(this, j, i8 | j6)) {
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
        b bVar;
        int i6;
        j jVar;
        if (!f4998c0.compareAndSet(this, 0, 1)) {
            return;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof b) {
            bVar = (b) currentThread;
        } else {
            bVar = null;
        }
        if (bVar == null || !G5.i.a(bVar.f4995a0, this)) {
            bVar = null;
        }
        synchronized (this.f5006Z) {
            i6 = (int) (f4997b0.get(this) & 2097151);
        }
        if (1 <= i6) {
            int i7 = 1;
            while (true) {
                Object b6 = this.f5006Z.b(i7);
                G5.i.c(b6);
                b bVar2 = (b) b6;
                if (bVar2 != bVar) {
                    while (bVar2.getState() != Thread.State.TERMINATED) {
                        LockSupport.unpark(bVar2);
                        bVar2.join(10000L);
                    }
                    n nVar = bVar2.f4988H;
                    g gVar = this.f5005Y;
                    nVar.getClass();
                    j jVar2 = (j) n.f5022b.getAndSet(nVar, null);
                    if (jVar2 != null) {
                        gVar.a(jVar2);
                    }
                    while (true) {
                        j a6 = nVar.a();
                        if (a6 == null) {
                            break;
                        } else {
                            gVar.a(a6);
                        }
                    }
                }
                if (i7 == i6) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.f5005Y.b();
        this.f5004X.b();
        while (true) {
            if (bVar != null) {
                jVar = bVar.a(true);
            }
            jVar = (j) this.f5004X.d();
            if (jVar == null && (jVar = (j) this.f5005Y.d()) == null) {
                break;
            }
            try {
                jVar.run();
            } catch (Throwable th) {
                Thread currentThread2 = Thread.currentThread();
                currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
            }
        }
        if (bVar != null) {
            bVar.h(c.TERMINATED);
        }
        f4996a0.set(this, 0L);
        f4997b0.set(this, 0L);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final boolean o(long j) {
        int i6 = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = this.f5000H;
        if (i6 < i7) {
            int a6 = a();
            if (a6 == 1 && i7 > 1) {
                a();
            }
            if (a6 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean q() {
        U3.f fVar;
        int i6;
        while (true) {
            long j = f4996a0.get(this);
            b bVar = (b) this.f5006Z.b((int) (2097151 & j));
            if (bVar == null) {
                bVar = null;
            } else {
                long j6 = (2097152 + j) & (-2097152);
                Object c6 = bVar.c();
                while (true) {
                    fVar = f4999d0;
                    if (c6 == fVar) {
                        i6 = -1;
                        break;
                    }
                    if (c6 == null) {
                        i6 = 0;
                        break;
                    }
                    b bVar2 = (b) c6;
                    i6 = bVar2.b();
                    if (i6 != 0) {
                        break;
                    }
                    c6 = bVar2.c();
                }
                if (i6 >= 0) {
                    if (f4996a0.compareAndSet(this, j, i6 | j6)) {
                        bVar.g(fVar);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (bVar == null) {
                return false;
            }
            if (b.f4987b0.compareAndSet(bVar, -1, 0)) {
                LockSupport.unpark(bVar);
                return true;
            }
        }
    }

    public final String toString() {
        int i6;
        ArrayList arrayList = new ArrayList();
        q qVar = this.f5006Z;
        int a6 = qVar.a();
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 1; i12 < a6; i12++) {
            b bVar = (b) qVar.b(i12);
            if (bVar != null) {
                n nVar = bVar.f4988H;
                nVar.getClass();
                if (n.f5022b.get(nVar) != null) {
                    i6 = (n.f5023c.get(nVar) - n.f5024d.get(nVar)) + 1;
                } else {
                    i6 = n.f5023c.get(nVar) - n.f5024d.get(nVar);
                }
                int i13 = a.f4986a[bVar.f4990M.ordinal()];
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 != 4) {
                                if (i13 == 5) {
                                    i11++;
                                } else {
                                    throw new C1677e();
                                }
                            } else {
                                i10++;
                                if (i6 > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(i6);
                                    sb.append('d');
                                    arrayList.add(sb.toString());
                                }
                            }
                        } else {
                            i7++;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(i6);
                            sb2.append('c');
                            arrayList.add(sb2.toString());
                        }
                    } else {
                        i8++;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i6);
                        sb3.append('b');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    i9++;
                }
            }
        }
        long j = f4997b0.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f5003Q);
        sb4.append('@');
        sb4.append(AbstractC0603x.d(this));
        sb4.append("[Pool Size {core = ");
        int i14 = this.f5000H;
        sb4.append(i14);
        sb4.append(", max = ");
        sb4.append(this.f5001L);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i7);
        sb4.append(", blocking = ");
        sb4.append(i8);
        sb4.append(", parked = ");
        sb4.append(i9);
        sb4.append(", dormant = ");
        sb4.append(i10);
        sb4.append(", terminated = ");
        sb4.append(i11);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f5004X.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f5005Y.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i14 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
