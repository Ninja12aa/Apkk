package W5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends Thread {

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4987b0 = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl$volatile");

    /* renamed from: H, reason: collision with root package name */
    public final n f4988H;

    /* renamed from: L, reason: collision with root package name */
    public final Ref$ObjectRef f4989L;

    /* renamed from: M, reason: collision with root package name */
    public c f4990M;

    /* renamed from: Q, reason: collision with root package name */
    public long f4991Q;

    /* renamed from: X, reason: collision with root package name */
    public long f4992X;

    /* renamed from: Y, reason: collision with root package name */
    public int f4993Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f4994Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ d f4995a0;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    public b(d dVar, int i6) {
        this.f4995a0 = dVar;
        setDaemon(true);
        setContextClassLoader(d.class.getClassLoader());
        this.f4988H = new n();
        this.f4989L = new Object();
        this.f4990M = c.DORMANT;
        this.nextParkedWorker = d.f4999d0;
        int nanoTime = (int) System.nanoTime();
        this.f4993Y = nanoTime == 0 ? 42 : nanoTime;
        f(i6);
    }

    public final j a(boolean z3) {
        j e5;
        j e6;
        long j;
        c cVar = this.f4990M;
        c cVar2 = c.CPU_ACQUIRED;
        d dVar = this.f4995a0;
        j jVar = null;
        boolean z4 = true;
        n nVar = this.f4988H;
        if (cVar != cVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = d.f4997b0;
            do {
                j = atomicLongFieldUpdater.get(dVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    nVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n.f5022b;
                        j jVar2 = (j) atomicReferenceFieldUpdater.get(nVar);
                        if (jVar2 == null || !jVar2.f5013L) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(nVar, jVar2, null)) {
                            if (atomicReferenceFieldUpdater.get(nVar) != jVar2) {
                                break;
                            }
                        }
                        jVar = jVar2;
                    }
                    int i6 = n.f5024d.get(nVar);
                    int i7 = n.f5023c.get(nVar);
                    while (true) {
                        if (i6 == i7 || n.f5025e.get(nVar) == 0) {
                            break;
                        }
                        i7--;
                        j b6 = nVar.b(i7, true);
                        if (b6 != null) {
                            jVar = b6;
                            break;
                        }
                    }
                    if (jVar == null) {
                        j jVar3 = (j) dVar.f5005Y.d();
                        if (jVar3 == null) {
                            return i(1);
                        }
                        return jVar3;
                    }
                    return jVar;
                }
            } while (!d.f4997b0.compareAndSet(dVar, j, j - 4398046511104L));
            this.f4990M = c.CPU_ACQUIRED;
        }
        if (z3) {
            if (d(dVar.f5000H * 2) != 0) {
                z4 = false;
            }
            if (z4 && (e6 = e()) != null) {
                return e6;
            }
            nVar.getClass();
            j jVar4 = (j) n.f5022b.getAndSet(nVar, null);
            if (jVar4 == null) {
                jVar4 = nVar.a();
            }
            if (jVar4 != null) {
                return jVar4;
            }
            if (!z4 && (e5 = e()) != null) {
                return e5;
            }
        } else {
            j e7 = e();
            if (e7 != null) {
                return e7;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i6) {
        int i7 = this.f4993Y;
        int i8 = i7 ^ (i7 << 13);
        int i9 = i8 ^ (i8 >> 17);
        int i10 = i9 ^ (i9 << 5);
        this.f4993Y = i10;
        int i11 = i6 - 1;
        if ((i11 & i6) == 0) {
            return i10 & i11;
        }
        return (i10 & Integer.MAX_VALUE) % i6;
    }

    public final j e() {
        int d6 = d(2);
        d dVar = this.f4995a0;
        if (d6 == 0) {
            j jVar = (j) dVar.f5004X.d();
            if (jVar != null) {
                return jVar;
            }
            return (j) dVar.f5005Y.d();
        }
        j jVar2 = (j) dVar.f5005Y.d();
        if (jVar2 != null) {
            return jVar2;
        }
        return (j) dVar.f5004X.d();
    }

    public final void f(int i6) {
        String valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4995a0.f5003Q);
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

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(c cVar) {
        boolean z3;
        c cVar2 = this.f4990M;
        if (cVar2 == c.CPU_ACQUIRED) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            d.f4997b0.addAndGet(this.f4995a0, 4398046511104L);
        }
        if (cVar2 != cVar) {
            this.f4990M = cVar;
        }
        return z3;
    }

    public final j i(int i6) {
        boolean z3;
        long j;
        j jVar;
        long j6;
        long j7;
        j jVar2;
        int i7;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d.f4997b0;
        d dVar = this.f4995a0;
        int i8 = (int) (atomicLongFieldUpdater.get(dVar) & 2097151);
        j jVar3 = null;
        if (i8 < 2) {
            return null;
        }
        int d6 = d(i8);
        int i9 = 0;
        long j8 = Long.MAX_VALUE;
        while (i9 < i8) {
            d6++;
            if (d6 > i8) {
                d6 = 1;
            }
            b bVar = (b) dVar.f5006Z.b(d6);
            if (bVar != null && bVar != this) {
                n nVar = bVar.f4988H;
                if (i6 == 3) {
                    jVar = nVar.a();
                    j = 0;
                } else {
                    nVar.getClass();
                    int i10 = n.f5024d.get(nVar);
                    int i11 = n.f5023c.get(nVar);
                    if (i6 == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    while (true) {
                        if (i10 != i11) {
                            j = 0;
                            if (!z3 || n.f5025e.get(nVar) != 0) {
                                int i12 = i10 + 1;
                                jVar = nVar.b(i10, z3);
                                if (jVar != null) {
                                    break;
                                }
                                i10 = i12;
                            } else {
                                break;
                            }
                        } else {
                            j = 0;
                            break;
                        }
                    }
                    jVar = jVar3;
                }
                Ref$ObjectRef ref$ObjectRef = this.f4989L;
                if (jVar != null) {
                    ref$ObjectRef.f11428H = jVar;
                    jVar2 = jVar3;
                    j7 = -1;
                    j6 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n.f5022b;
                        j jVar4 = (j) atomicReferenceFieldUpdater.get(nVar);
                        if (jVar4 == null) {
                            j6 = -1;
                            break;
                        }
                        j6 = -1;
                        if (jVar4.f5013L) {
                            i7 = 1;
                        } else {
                            i7 = 2;
                        }
                        if ((i7 & i6) == 0) {
                            break;
                        }
                        l.f5020f.getClass();
                        n nVar2 = nVar;
                        long nanoTime = System.nanoTime() - jVar4.f5012H;
                        long j9 = l.f5016b;
                        if (nanoTime < j9) {
                            j7 = j9 - nanoTime;
                            jVar2 = null;
                            break;
                        }
                        do {
                            jVar2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(nVar2, jVar4, null)) {
                                ref$ObjectRef.f11428H = jVar4;
                                j7 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(nVar2) == jVar4);
                        nVar = nVar2;
                        jVar3 = null;
                    }
                    j7 = -2;
                    jVar2 = jVar3;
                }
                if (j7 == j6) {
                    j jVar5 = (j) ref$ObjectRef.f11428H;
                    ref$ObjectRef.f11428H = jVar2;
                    return jVar5;
                }
                if (j7 > j) {
                    j8 = Math.min(j8, j7);
                }
            }
            i9++;
            jVar3 = null;
        }
        if (j8 == Long.MAX_VALUE) {
            j8 = 0;
        }
        this.f4992X = j8;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        boolean z3;
        loop0: while (true) {
            boolean z4 = false;
            while (d.f4998c0.get(this.f4995a0) != 1) {
                c cVar = this.f4990M;
                c cVar2 = c.TERMINATED;
                if (cVar == cVar2) {
                    break loop0;
                }
                j a6 = a(this.f4994Z);
                if (a6 != null) {
                    this.f4992X = 0L;
                    d dVar = this.f4995a0;
                    this.f4991Q = 0L;
                    if (this.f4990M == c.PARKING) {
                        this.f4990M = c.BLOCKING;
                    }
                    if (a6.f5013L) {
                        if (h(c.BLOCKING) && !dVar.q() && !dVar.o(d.f4997b0.get(dVar))) {
                            dVar.q();
                        }
                        try {
                            a6.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        d.f4997b0.addAndGet(dVar, -2097152L);
                        if (this.f4990M != cVar2) {
                            this.f4990M = c.DORMANT;
                        }
                    } else {
                        try {
                            a6.run();
                        } catch (Throwable th2) {
                            Thread currentThread2 = Thread.currentThread();
                            currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th2);
                        }
                    }
                } else {
                    this.f4994Z = false;
                    if (this.f4992X != 0) {
                        if (!z4) {
                            z4 = true;
                        } else {
                            h(c.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f4992X);
                            this.f4992X = 0L;
                        }
                    } else {
                        Object obj = this.nextParkedWorker;
                        U3.f fVar = d.f4999d0;
                        if (obj != fVar) {
                            f4987b0.set(this, -1);
                            while (this.nextParkedWorker != d.f4999d0) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4987b0;
                                if (atomicIntegerFieldUpdater.get(this) == -1) {
                                    d dVar2 = this.f4995a0;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = d.f4998c0;
                                    if (atomicIntegerFieldUpdater2.get(dVar2) == 1) {
                                        break;
                                    }
                                    c cVar3 = this.f4990M;
                                    c cVar4 = c.TERMINATED;
                                    if (cVar3 == cVar4) {
                                        break;
                                    }
                                    h(c.PARKING);
                                    Thread.interrupted();
                                    if (this.f4991Q == 0) {
                                        j = 2097151;
                                        this.f4991Q = System.nanoTime() + this.f4995a0.f5002M;
                                    } else {
                                        j = 2097151;
                                    }
                                    LockSupport.parkNanos(this.f4995a0.f5002M);
                                    if (System.nanoTime() - this.f4991Q >= 0) {
                                        this.f4991Q = 0L;
                                        d dVar3 = this.f4995a0;
                                        synchronized (dVar3.f5006Z) {
                                            try {
                                                if (atomicIntegerFieldUpdater2.get(dVar3) == 1) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (!z3) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater = d.f4997b0;
                                                    if (((int) (atomicLongFieldUpdater.get(dVar3) & j)) > dVar3.f5000H) {
                                                        if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                            int i6 = this.indexInArray;
                                                            f(0);
                                                            dVar3.c(this, i6, 0);
                                                            int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(dVar3) & j);
                                                            if (andDecrement != i6) {
                                                                Object b6 = dVar3.f5006Z.b(andDecrement);
                                                                G5.i.c(b6);
                                                                b bVar = (b) b6;
                                                                dVar3.f5006Z.c(i6, bVar);
                                                                bVar.f(i6);
                                                                dVar3.c(bVar, andDecrement, i6);
                                                            }
                                                            dVar3.f5006Z.c(andDecrement, null);
                                                            this.f4990M = cVar4;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            d dVar4 = this.f4995a0;
                            if (this.nextParkedWorker == fVar) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = d.f4996a0;
                                while (true) {
                                    long j6 = atomicLongFieldUpdater2.get(dVar4);
                                    int i7 = this.indexInArray;
                                    this.nextParkedWorker = dVar4.f5006Z.b((int) (j6 & 2097151));
                                    d dVar5 = dVar4;
                                    if (d.f4996a0.compareAndSet(dVar5, j6, ((j6 + 2097152) & (-2097152)) | i7)) {
                                        break;
                                    } else {
                                        dVar4 = dVar5;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            break loop0;
        }
        h(c.TERMINATED);
    }
}
