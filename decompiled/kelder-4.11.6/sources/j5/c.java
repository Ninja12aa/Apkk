package j5;

import B.AbstractC0020i;
import H0.o;
import c5.AbstractC0767v;
import h5.q;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class c implements Executor, Closeable {

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f10370Z = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f10371a0 = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f10372b0 = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");

    /* renamed from: c0, reason: collision with root package name */
    public static final o f10373c0 = new o("NOT_IN_STACK", 1);

    /* renamed from: S, reason: collision with root package name */
    public final int f10374S;

    /* renamed from: T, reason: collision with root package name */
    public final int f10375T;

    /* renamed from: U, reason: collision with root package name */
    public final long f10376U;

    /* renamed from: V, reason: collision with root package name */
    public final String f10377V;

    /* renamed from: W, reason: collision with root package name */
    public final f f10378W;

    /* renamed from: X, reason: collision with root package name */
    public final f f10379X;

    /* renamed from: Y, reason: collision with root package name */
    public final q f10380Y;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public c(int i5, int i6, long j, String str) {
        this.f10374S = i5;
        this.f10375T = i6;
        this.f10376U = j;
        this.f10377V = str;
        if (i5 < 1) {
            throw new IllegalArgumentException(AbstractC1781v.c(i5, "Core pool size ", " should be at least 1").toString());
        }
        if (i6 < i5) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.k(i6, i5, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i6 > 2097150) {
            throw new IllegalArgumentException(AbstractC1781v.c(i6, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.f10378W = new f();
        this.f10379X = new f();
        this.f10380Y = new q((i5 + 1) * 2);
        this.controlState$volatile = i5 << 42;
    }

    public final int a() {
        synchronized (this.f10380Y) {
            try {
                if (f10372b0.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f10371a0;
                long j = atomicLongFieldUpdater.get(this);
                int i5 = (int) (j & 2097151);
                int i6 = i5 - ((int) ((j & 4398044413952L) >> 21));
                if (i6 < 0) {
                    i6 = 0;
                }
                if (i6 >= this.f10374S) {
                    return 0;
                }
                if (i5 >= this.f10375T) {
                    return 0;
                }
                int i7 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i7 <= 0 || this.f10380Y.b(i7) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                a aVar = new a(this, i7);
                this.f10380Y.c(i7, aVar);
                if (i7 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i8 = i6 + 1;
                aVar.start();
                return i8;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Runnable runnable, boolean z2) {
        i jVar;
        b bVar;
        AtomicReferenceArray atomicReferenceArray;
        k.f10394f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f10386S = nanoTime;
            jVar.f10387T = z2;
        } else {
            jVar = new j(runnable, nanoTime, z2);
        }
        boolean z6 = jVar.f10387T;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f10371a0;
        long addAndGet = z6 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        a aVar = currentThread instanceof a ? (a) currentThread : null;
        if (aVar == null || !kotlin.jvm.internal.l.a(aVar.f10363Z, this)) {
            aVar = null;
        }
        if (aVar != null && (bVar = aVar.f10358U) != b.f10368W && (jVar.f10387T || bVar != b.f10365T)) {
            aVar.f10362Y = true;
            m mVar = aVar.f10356S;
            mVar.getClass();
            jVar = (i) m.f10396b.getAndSet(mVar, jVar);
            if (jVar == null) {
                jVar = null;
            } else {
                mVar.getClass();
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = m.f10397c;
                if (atomicIntegerFieldUpdater.get(mVar) - m.f10398d.get(mVar) != 127) {
                    if (jVar.f10387T) {
                        m.f10399e.incrementAndGet(mVar);
                    }
                    int i5 = atomicIntegerFieldUpdater.get(mVar) & 127;
                    while (true) {
                        atomicReferenceArray = mVar.f10400a;
                        if (atomicReferenceArray.get(i5) == null) {
                            break;
                        } else {
                            Thread.yield();
                        }
                    }
                    atomicReferenceArray.lazySet(i5, jVar);
                    atomicIntegerFieldUpdater.incrementAndGet(mVar);
                    jVar = null;
                }
            }
        }
        if (jVar != null) {
            if (!(jVar.f10387T ? this.f10379X.a(jVar) : this.f10378W.a(jVar))) {
                throw new RejectedExecutionException(AbstractC0020i.m(new StringBuilder(), this.f10377V, " was terminated"));
            }
        }
        if (z6) {
            if (i() || f(addAndGet)) {
                return;
            }
            i();
            return;
        }
        if (i() || f(atomicLongFieldUpdater.get(this))) {
            return;
        }
        i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = j5.c.f10372b0
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof j5.a
            r3 = 0
            if (r1 == 0) goto L17
            j5.a r0 = (j5.a) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L23
            j5.c r1 = r0.f10363Z
            boolean r1 = kotlin.jvm.internal.l.a(r1, r8)
            if (r1 == 0) goto L23
            goto L24
        L23:
            r0 = r3
        L24:
            h5.q r1 = r8.f10380Y
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = j5.c.f10371a0     // Catch: java.lang.Throwable -> Lc3
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc3
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L78
            r1 = r2
        L36:
            h5.q r5 = r8.f10380Y
            java.lang.Object r5 = r5.b(r1)
            kotlin.jvm.internal.l.c(r5)
            j5.a r5 = (j5.a) r5
            if (r5 == r0) goto L73
        L43:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L54
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L43
        L54:
            j5.m r5 = r5.f10356S
            j5.f r6 = r8.f10379X
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = j5.m.f10396b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            j5.i r7 = (j5.i) r7
            if (r7 == 0) goto L68
            r6.a(r7)
        L68:
            j5.i r7 = r5.a()
            if (r7 != 0) goto L6f
            goto L73
        L6f:
            r6.a(r7)
            goto L68
        L73:
            if (r1 == r4) goto L78
            int r1 = r1 + 1
            goto L36
        L78:
            j5.f r1 = r8.f10379X
            r1.b()
            j5.f r1 = r8.f10378W
            r1.b()
        L82:
            if (r0 == 0) goto L8a
            j5.i r1 = r0.a(r2)
            if (r1 != 0) goto Lb2
        L8a:
            j5.f r1 = r8.f10378W
            java.lang.Object r1 = r1.d()
            j5.i r1 = (j5.i) r1
            if (r1 != 0) goto Lb2
            j5.f r1 = r8.f10379X
            java.lang.Object r1 = r1.d()
            j5.i r1 = (j5.i) r1
            if (r1 != 0) goto Lb2
            if (r0 == 0) goto La5
            j5.b r1 = j5.b.f10368W
            r0.h(r1)
        La5:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = j5.c.f10370Z
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = j5.c.f10371a0
            r0.set(r8, r1)
            return
        Lb2:
            r1.run()     // Catch: java.lang.Throwable -> Lb6
            goto L82
        Lb6:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L82
        Lc3:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.c.close():void");
    }

    public final void d(a aVar, int i5, int i6) {
        while (true) {
            long j = f10370Z.get(this);
            int i7 = (int) (2097151 & j);
            long j6 = (2097152 + j) & (-2097152);
            if (i7 == i5) {
                if (i6 == 0) {
                    Object c6 = aVar.c();
                    while (true) {
                        if (c6 == f10373c0) {
                            i7 = -1;
                            break;
                        }
                        if (c6 == null) {
                            i7 = 0;
                            break;
                        }
                        a aVar2 = (a) c6;
                        int b2 = aVar2.b();
                        if (b2 != 0) {
                            i7 = b2;
                            break;
                        }
                        c6 = aVar2.c();
                    }
                } else {
                    i7 = i6;
                }
            }
            if (i7 >= 0) {
                if (f10370Z.compareAndSet(this, j, i7 | j6)) {
                    return;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(runnable, false);
    }

    public final boolean f(long j) {
        int i5 = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = this.f10374S;
        if (i5 < i6) {
            int a3 = a();
            if (a3 == 1 && i6 > 1) {
                a();
            }
            if (a3 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean i() {
        o oVar;
        int i5;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f10370Z;
            long j = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f10380Y.b((int) (2097151 & j));
            if (aVar == null) {
                aVar = null;
            } else {
                long j6 = (2097152 + j) & (-2097152);
                Object c6 = aVar.c();
                while (true) {
                    oVar = f10373c0;
                    if (c6 == oVar) {
                        i5 = -1;
                        break;
                    }
                    if (c6 == null) {
                        i5 = 0;
                        break;
                    }
                    a aVar2 = (a) c6;
                    i5 = aVar2.b();
                    if (i5 != 0) {
                        break;
                    }
                    c6 = aVar2.c();
                }
                if (i5 >= 0 && atomicLongFieldUpdater.compareAndSet(this, j, j6 | i5)) {
                    aVar.g(oVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f10355a0.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        q qVar = this.f10380Y;
        int a3 = qVar.a();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 1; i10 < a3; i10++) {
            a aVar = (a) qVar.b(i10);
            if (aVar != null) {
                m mVar = aVar.f10356S;
                mVar.getClass();
                int i11 = m.f10396b.get(mVar) != null ? (m.f10397c.get(mVar) - m.f10398d.get(mVar)) + 1 : m.f10397c.get(mVar) - m.f10398d.get(mVar);
                int ordinal = aVar.f10358U.ordinal();
                if (ordinal == 0) {
                    i5++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i11);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i6++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i7++;
                } else if (ordinal == 3) {
                    i8++;
                    if (i11 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i11);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        throw new F4.f();
                    }
                    i9++;
                }
            }
        }
        long j = f10371a0.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f10377V);
        sb4.append('@');
        sb4.append(AbstractC0767v.g(this));
        sb4.append("[Pool Size {core = ");
        int i12 = this.f10374S;
        sb4.append(i12);
        sb4.append(", max = ");
        sb4.append(this.f10375T);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i5);
        sb4.append(", blocking = ");
        sb4.append(i6);
        sb4.append(", parked = ");
        sb4.append(i7);
        sb4.append(", dormant = ");
        sb4.append(i8);
        sb4.append(", terminated = ");
        sb4.append(i9);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f10378W.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f10379X.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i12 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
