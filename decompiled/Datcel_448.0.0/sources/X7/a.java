package X7;

import V7.v;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.r;

/* loaded from: classes.dex */
public final class a extends Thread {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7595v = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");

    /* renamed from: a, reason: collision with root package name */
    public final m f7596a;

    /* renamed from: b, reason: collision with root package name */
    public final r f7597b;

    /* renamed from: c, reason: collision with root package name */
    public b f7598c;

    /* renamed from: d, reason: collision with root package name */
    public long f7599d;

    /* renamed from: e, reason: collision with root package name */
    public long f7600e;

    /* renamed from: f, reason: collision with root package name */
    public int f7601f;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7602t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c f7603u;
    private volatile /* synthetic */ int workerCtl$volatile;

    public a(c cVar, int i9) {
        this.f7603u = cVar;
        setDaemon(true);
        setContextClassLoader(cVar.getClass().getClassLoader());
        this.f7596a = new m();
        this.f7597b = new r();
        this.f7598c = b.f7607d;
        this.nextParkedWorker = c.f7613x;
        int nanoTime = (int) System.nanoTime();
        this.f7601f = nanoTime == 0 ? 42 : nanoTime;
        f(i9);
    }

    public final i a(boolean z8) {
        i e9;
        i e10;
        c cVar;
        long j9;
        b bVar = this.f7598c;
        b bVar2 = b.f7604a;
        i iVar = null;
        m mVar = this.f7596a;
        c cVar2 = this.f7603u;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f7611v;
            do {
                cVar = this.f7603u;
                j9 = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j9) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f7638b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 != null && iVar2.f7627b.f3478a == 1) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                                if (atomicReferenceFieldUpdater.get(mVar) != iVar2) {
                                    break;
                                }
                            }
                            iVar = iVar2;
                            break loop1;
                        }
                    }
                    int i9 = m.f7640d.get(mVar);
                    int i10 = m.f7639c.get(mVar);
                    while (true) {
                        if (i9 == i10 || m.f7641e.get(mVar) == 0) {
                            break;
                        }
                        i10--;
                        i b9 = mVar.b(i10, true);
                        if (b9 != null) {
                            iVar = b9;
                            break;
                        }
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar2.f7619f.d();
                    return iVar3 == null ? i(1) : iVar3;
                }
            } while (!c.f7611v.compareAndSet(cVar, j9, j9 - 4398046511104L));
            this.f7598c = b.f7604a;
        }
        if (z8) {
            boolean z9 = d(cVar2.f7614a * 2) == 0;
            if (z9 && (e10 = e()) != null) {
                return e10;
            }
            mVar.getClass();
            i iVar4 = (i) m.f7638b.getAndSet(mVar, null);
            if (iVar4 == null) {
                iVar4 = mVar.a();
            }
            if (iVar4 != null) {
                return iVar4;
            }
            if (!z9 && (e9 = e()) != null) {
                return e9;
            }
        } else {
            i e11 = e();
            if (e11 != null) {
                return e11;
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

    public final int d(int i9) {
        int i10 = this.f7601f;
        int i11 = i10 ^ (i10 << 13);
        int i12 = i11 ^ (i11 >> 17);
        int i13 = i12 ^ (i12 << 5);
        this.f7601f = i13;
        int i14 = i9 - 1;
        return (i14 & i9) == 0 ? i13 & i14 : (i13 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) % i9;
    }

    public final i e() {
        int d4 = d(2);
        c cVar = this.f7603u;
        if (d4 == 0) {
            i iVar = (i) cVar.f7618e.d();
            return iVar != null ? iVar : (i) cVar.f7619f.d();
        }
        i iVar2 = (i) cVar.f7619f.d();
        return iVar2 != null ? iVar2 : (i) cVar.f7618e.d();
    }

    public final void f(int i9) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7603u.f7617d);
        sb.append("-worker-");
        sb.append(i9 == 0 ? "TERMINATED" : String.valueOf(i9));
        setName(sb.toString());
        this.indexInArray = i9;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        b bVar2 = this.f7598c;
        boolean z8 = bVar2 == b.f7604a;
        if (z8) {
            c.f7611v.addAndGet(this.f7603u, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f7598c = bVar;
        }
        return z8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
    
        r7 = -2;
        r23 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i i(int i9) {
        int i10;
        long j9;
        i iVar;
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f7611v;
        c cVar = this.f7603u;
        int i11 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        i iVar2 = null;
        if (i11 < 2) {
            return null;
        }
        int d4 = d(i11);
        int i12 = 0;
        long j12 = Long.MAX_VALUE;
        while (i12 < i11) {
            int i13 = d4 + 1;
            if (i13 > i11) {
                i13 = 1;
            }
            a aVar = (a) cVar.f7620t.b(i13);
            if (aVar == null || aVar == this) {
                i10 = i13;
            } else {
                m mVar = aVar.f7596a;
                if (i9 == 3) {
                    iVar = mVar.a();
                    j9 = 0;
                } else {
                    mVar.getClass();
                    int i14 = m.f7640d.get(mVar);
                    int i15 = m.f7639c.get(mVar);
                    boolean z8 = i9 == 1;
                    while (true) {
                        if (i14 == i15) {
                            j9 = 0;
                            break;
                        }
                        j9 = 0;
                        if (!z8 || m.f7641e.get(mVar) != 0) {
                            int i16 = i14 + 1;
                            iVar = mVar.b(i14, z8);
                            if (iVar != null) {
                                break;
                            }
                            i14 = i16;
                        } else {
                            break;
                        }
                    }
                    iVar = iVar2;
                }
                r rVar = this.f7597b;
                if (iVar != null) {
                    rVar.f13730a = iVar;
                    i10 = i13;
                    j11 = -1;
                    j10 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f7638b;
                        i iVar3 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar3 == null) {
                            j10 = -1;
                            break;
                        }
                        j10 = -1;
                        if (((iVar3.f7627b.f3478a == 1 ? 1 : 2) & i9) == 0) {
                            break;
                        }
                        k.f7634f.getClass();
                        i10 = i13;
                        long nanoTime = System.nanoTime() - iVar3.f7626a;
                        long j13 = k.f7630b;
                        if (nanoTime < j13) {
                            j11 = j13 - nanoTime;
                            iVar2 = null;
                            break;
                        }
                        do {
                            iVar2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar3, null)) {
                                rVar.f13730a = iVar3;
                                j11 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == iVar3);
                        i13 = i10;
                        iVar2 = null;
                    }
                }
                if (j11 == j10) {
                    i iVar4 = (i) rVar.f13730a;
                    rVar.f13730a = iVar2;
                    return iVar4;
                }
                if (j11 > j9) {
                    j12 = Math.min(j12, j11);
                }
            }
            i12++;
            d4 = i10;
            iVar2 = null;
        }
        if (j12 == Long.MAX_VALUE) {
            j12 = 0;
        }
        this.f7600e = j12;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j9;
        int i9;
        long j10;
        loop0: while (true) {
            boolean z8 = false;
            while (true) {
                c cVar = this.f7603u;
                cVar.getClass();
                if (c.f7612w.get(cVar) == 0) {
                    b bVar = this.f7598c;
                    b bVar2 = b.f7608e;
                    if (bVar == bVar2) {
                        break loop0;
                    }
                    i a2 = a(this.f7602t);
                    if (a2 != null) {
                        this.f7600e = 0L;
                        int i10 = a2.f7627b.f3478a;
                        this.f7599d = 0L;
                        if (this.f7598c == b.f7606c) {
                            this.f7598c = b.f7605b;
                        }
                        c cVar2 = this.f7603u;
                        if (i10 != 0 && h(b.f7605b) && !cVar2.e() && !cVar2.d(c.f7611v.get(cVar2))) {
                            cVar2.e();
                        }
                        cVar2.getClass();
                        try {
                            a2.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        if (i10 != 0) {
                            c.f7611v.addAndGet(cVar2, -2097152L);
                            if (this.f7598c != bVar2) {
                                this.f7598c = b.f7607d;
                            }
                        }
                    } else {
                        this.f7602t = false;
                        if (this.f7600e == 0) {
                            Object obj = this.nextParkedWorker;
                            v vVar = c.f7613x;
                            long j11 = 2097151;
                            if (obj != vVar) {
                                f7595v.set(this, -1);
                                while (this.nextParkedWorker != c.f7613x) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7595v;
                                    if (atomicIntegerFieldUpdater.get(this) == -1) {
                                        c cVar3 = this.f7603u;
                                        cVar3.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c.f7612w;
                                        if (atomicIntegerFieldUpdater2.get(cVar3) != 0) {
                                            break;
                                        }
                                        b bVar3 = this.f7598c;
                                        b bVar4 = b.f7608e;
                                        if (bVar3 == bVar4) {
                                            break;
                                        }
                                        h(b.f7606c);
                                        Thread.interrupted();
                                        if (this.f7599d == 0) {
                                            j10 = j11;
                                            this.f7599d = System.nanoTime() + this.f7603u.f7616c;
                                        } else {
                                            j10 = j11;
                                        }
                                        LockSupport.parkNanos(this.f7603u.f7616c);
                                        if (System.nanoTime() - this.f7599d >= 0) {
                                            this.f7599d = 0L;
                                            c cVar4 = this.f7603u;
                                            synchronized (cVar4.f7620t) {
                                                try {
                                                    if (!(atomicIntegerFieldUpdater2.get(cVar4) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f7611v;
                                                        if (((int) (atomicLongFieldUpdater2.get(cVar4) & j10)) > cVar4.f7614a) {
                                                            if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                int i11 = this.indexInArray;
                                                                f(0);
                                                                cVar4.c(this, i11, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(cVar4) & j10);
                                                                if (andDecrement != i11) {
                                                                    Object b9 = cVar4.f7620t.b(andDecrement);
                                                                    kotlin.jvm.internal.k.c(b9);
                                                                    a aVar = (a) b9;
                                                                    cVar4.f7620t.c(i11, aVar);
                                                                    aVar.f(i11);
                                                                    cVar4.c(aVar, andDecrement, i11);
                                                                }
                                                                cVar4.f7620t.c(andDecrement, null);
                                                                this.f7598c = bVar4;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                        }
                                        j11 = j10;
                                    }
                                }
                            } else {
                                c cVar5 = this.f7603u;
                                cVar5.getClass();
                                if (this.nextParkedWorker == vVar) {
                                    do {
                                        atomicLongFieldUpdater = c.f7610u;
                                        j9 = atomicLongFieldUpdater.get(cVar5);
                                        i9 = this.indexInArray;
                                        this.nextParkedWorker = cVar5.f7620t.b((int) (j9 & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(cVar5, j9, ((2097152 + j9) & (-2097152)) | i9));
                                }
                            }
                        } else {
                            if (z8) {
                                h(b.f7606c);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f7600e);
                                this.f7600e = 0L;
                                break;
                            }
                            z8 = true;
                        }
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(b.f7608e);
    }
}
