package j5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.u;

/* loaded from: classes.dex */
public final class a extends Thread {

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f10355a0 = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");

    /* renamed from: S, reason: collision with root package name */
    public final m f10356S;

    /* renamed from: T, reason: collision with root package name */
    public final u f10357T;

    /* renamed from: U, reason: collision with root package name */
    public b f10358U;

    /* renamed from: V, reason: collision with root package name */
    public long f10359V;

    /* renamed from: W, reason: collision with root package name */
    public long f10360W;

    /* renamed from: X, reason: collision with root package name */
    public int f10361X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f10362Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ c f10363Z;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public a(c cVar, int i5) {
        this.f10363Z = cVar;
        setDaemon(true);
        setContextClassLoader(cVar.getClass().getClassLoader());
        this.f10356S = new m();
        this.f10357T = new u();
        this.f10358U = b.f10367V;
        this.nextParkedWorker = c.f10373c0;
        int nanoTime = (int) System.nanoTime();
        this.f10361X = nanoTime == 0 ? 42 : nanoTime;
        f(i5);
    }

    public final i a(boolean z2) {
        i e6;
        i e7;
        c cVar;
        long j;
        b bVar = this.f10358U;
        b bVar2 = b.f10364S;
        i iVar = null;
        m mVar = this.f10356S;
        c cVar2 = this.f10363Z;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f10371a0;
            do {
                cVar = this.f10363Z;
                j = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f10396b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 != null && iVar2.f10387T) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                                if (atomicReferenceFieldUpdater.get(mVar) != iVar2) {
                                    break;
                                }
                            }
                            iVar = iVar2;
                            break loop1;
                        }
                    }
                    int i5 = m.f10398d.get(mVar);
                    int i6 = m.f10397c.get(mVar);
                    while (true) {
                        if (i5 == i6 || m.f10399e.get(mVar) == 0) {
                            break;
                        }
                        i6--;
                        i b2 = mVar.b(i6, true);
                        if (b2 != null) {
                            iVar = b2;
                            break;
                        }
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar2.f10379X.d();
                    return iVar3 == null ? i(1) : iVar3;
                }
            } while (!c.f10371a0.compareAndSet(cVar, j, j - 4398046511104L));
            this.f10358U = b.f10364S;
        }
        if (z2) {
            boolean z6 = d(cVar2.f10374S * 2) == 0;
            if (z6 && (e7 = e()) != null) {
                return e7;
            }
            mVar.getClass();
            i iVar4 = (i) m.f10396b.getAndSet(mVar, null);
            if (iVar4 == null) {
                iVar4 = mVar.a();
            }
            if (iVar4 != null) {
                return iVar4;
            }
            if (!z6 && (e6 = e()) != null) {
                return e6;
            }
        } else {
            i e8 = e();
            if (e8 != null) {
                return e8;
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

    public final int d(int i5) {
        int i6 = this.f10361X;
        int i7 = i6 ^ (i6 << 13);
        int i8 = i7 ^ (i7 >> 17);
        int i9 = i8 ^ (i8 << 5);
        this.f10361X = i9;
        int i10 = i5 - 1;
        return (i10 & i5) == 0 ? i9 & i10 : (i9 & Integer.MAX_VALUE) % i5;
    }

    public final i e() {
        int d4 = d(2);
        c cVar = this.f10363Z;
        if (d4 == 0) {
            i iVar = (i) cVar.f10378W.d();
            return iVar != null ? iVar : (i) cVar.f10379X.d();
        }
        i iVar2 = (i) cVar.f10379X.d();
        return iVar2 != null ? iVar2 : (i) cVar.f10378W.d();
    }

    public final void f(int i5) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10363Z.f10377V);
        sb.append("-worker-");
        sb.append(i5 == 0 ? "TERMINATED" : String.valueOf(i5));
        setName(sb.toString());
        this.indexInArray = i5;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        b bVar2 = this.f10358U;
        boolean z2 = bVar2 == b.f10364S;
        if (z2) {
            c.f10371a0.addAndGet(this.f10363Z, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f10358U = bVar;
        }
        return z2;
    }

    public final i i(int i5) {
        int i6;
        long j;
        i iVar;
        long j6;
        long j7;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f10371a0;
        c cVar = this.f10363Z;
        int i7 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        i iVar2 = null;
        if (i7 < 2) {
            return null;
        }
        int d4 = d(i7);
        int i8 = 0;
        long j8 = Long.MAX_VALUE;
        while (i8 < i7) {
            int i9 = d4 + 1;
            if (i9 > i7) {
                i9 = 1;
            }
            a aVar = (a) cVar.f10380Y.b(i9);
            if (aVar == null || aVar == this) {
                i6 = i9;
            } else {
                m mVar = aVar.f10356S;
                if (i5 == 3) {
                    iVar = mVar.a();
                    j = 0;
                } else {
                    mVar.getClass();
                    int i10 = m.f10398d.get(mVar);
                    int i11 = m.f10397c.get(mVar);
                    boolean z2 = i5 == 1;
                    while (true) {
                        if (i10 == i11) {
                            j = 0;
                            break;
                        }
                        j = 0;
                        if (!z2 || m.f10399e.get(mVar) != 0) {
                            int i12 = i10 + 1;
                            iVar = mVar.b(i10, z2);
                            if (iVar != null) {
                                break;
                            }
                            i10 = i12;
                        } else {
                            break;
                        }
                    }
                    iVar = iVar2;
                }
                u uVar = this.f10357T;
                if (iVar != null) {
                    uVar.f10558S = iVar;
                    i6 = i9;
                    j7 = -1;
                    j6 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f10396b;
                        i iVar3 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar3 == null) {
                            j6 = -1;
                            break;
                        }
                        j6 = -1;
                        if (((iVar3.f10387T ? 1 : 2) & i5) == 0) {
                            break;
                        }
                        k.f10394f.getClass();
                        i6 = i9;
                        long nanoTime = System.nanoTime() - iVar3.f10386S;
                        long j9 = k.f10390b;
                        if (nanoTime < j9) {
                            j7 = j9 - nanoTime;
                            iVar2 = null;
                            break;
                        }
                        do {
                            iVar2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar3, null)) {
                                uVar.f10558S = iVar3;
                                j7 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == iVar3);
                        i9 = i6;
                        iVar2 = null;
                    }
                    j7 = -2;
                    i6 = i9;
                }
                if (j7 == j6) {
                    i iVar4 = (i) uVar.f10558S;
                    uVar.f10558S = iVar2;
                    return iVar4;
                }
                if (j7 > j) {
                    j8 = Math.min(j8, j7);
                }
            }
            i8++;
            d4 = i6;
            iVar2 = null;
        }
        if (j8 == Long.MAX_VALUE) {
            j8 = 0;
        }
        this.f10360W = j8;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.a.run():void");
    }
}
