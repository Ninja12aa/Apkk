package Q7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public abstract class W extends X implements J {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5541t = AtomicReferenceFieldUpdater.newUpdater(W.class, Object.class, "_queue$volatile");

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5542u = AtomicReferenceFieldUpdater.newUpdater(W.class, Object.class, "_delayed$volatile");

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5543v = AtomicIntegerFieldUpdater.newUpdater(W.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // Q7.J
    public final void a(long j9, C0234m c0234m) {
        long j10 = j9 > 0 ? j9 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j9 : 0L;
        if (j10 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            S s5 = new S(this, j10 + nanoTime, c0234m);
            n(nanoTime, s5);
            c0234m.t(new C0231j(s5, 2));
        }
    }

    public O b(long j9, E0 e02, z7.k kVar) {
        return G.f5524a.b(j9, e02, kVar);
    }

    @Override // Q7.A
    public final void c(z7.k kVar, Runnable runnable) {
        k(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d1, code lost:
    
        if ((((int) (1073741823 & r7)) == ((int) ((r7 & 1152921503533105152L) >> 30))) == false) goto L93;
     */
    @Override // Q7.X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h() {
        Runnable runnable;
        U u6;
        U b9;
        if (!i()) {
            V v9 = (V) f5542u.get(this);
            if (v9 != null && V7.y.f7161b.get(v9) != 0) {
                long nanoTime = System.nanoTime();
                do {
                    synchronized (v9) {
                        try {
                            U[] uArr = v9.f7162a;
                            U u9 = uArr != null ? uArr[0] : null;
                            if (u9 == null) {
                                b9 = null;
                            } else {
                                b9 = ((nanoTime - u9.f5538a) > 0L ? 1 : ((nanoTime - u9.f5538a) == 0L ? 0 : -1)) >= 0 ? l(u9) : false ? v9.b(0) : null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (b9 != null);
            }
            loop1: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5541t;
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj == null) {
                    break;
                }
                if (!(obj instanceof V7.n)) {
                    if (obj != E.f5512c) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        runnable = (Runnable) obj;
                        break loop1;
                    }
                    break;
                }
                V7.n nVar = (V7.n) obj;
                Object d4 = nVar.d();
                if (d4 != V7.n.f7143g) {
                    runnable = (Runnable) d4;
                    break;
                }
                V7.n c3 = nVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            }
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            y7.e eVar = this.f5547e;
            if (((eVar == null || eVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = f5541t.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof V7.n) {
                        long j9 = V7.n.f7142f.get((V7.n) obj2);
                    } else if (obj2 == E.f5512c) {
                        return Long.MAX_VALUE;
                    }
                }
                V v10 = (V) f5542u.get(this);
                if (v10 != null) {
                    synchronized (v10) {
                        U[] uArr2 = v10.f7162a;
                        u6 = uArr2 != null ? uArr2[0] : null;
                    }
                    if (u6 != null) {
                        long nanoTime2 = u6.f5538a - System.nanoTime();
                        if (nanoTime2 >= 0) {
                            return nanoTime2;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void k(Runnable runnable) {
        if (!l(runnable)) {
            F.f5521w.k(runnable);
            return;
        }
        Thread f9 = f();
        if (Thread.currentThread() != f9) {
            LockSupport.unpark(f9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5541t;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(f5543v.get(this) != 0)) {
                if (obj != null) {
                    if (!(obj instanceof V7.n)) {
                        if (obj != E.f5512c) {
                            V7.n nVar = new V7.n(8, true);
                            nVar.a((Runnable) obj);
                            nVar.a(runnable);
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                                if (atomicReferenceFieldUpdater.get(this) != obj) {
                                    break;
                                }
                            }
                            break loop0;
                        }
                        break;
                    }
                    V7.n nVar2 = (V7.n) obj;
                    int a2 = nVar2.a(runnable);
                    if (a2 == 0) {
                        break;
                    }
                    if (a2 == 1) {
                        V7.n c3 = nVar2.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (a2 == 2) {
                        break;
                    }
                } else {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                        if (atomicReferenceFieldUpdater.get(this) != null) {
                            break;
                        }
                    }
                    break loop0;
                }
            } else {
                break;
            }
        }
        return false;
    }

    public final boolean m() {
        V v9;
        y7.e eVar = this.f5547e;
        if (!(eVar != null ? eVar.isEmpty() : true) || ((v9 = (V) f5542u.get(this)) != null && V7.y.f7161b.get(v9) != 0)) {
            return false;
        }
        Object obj = f5541t.get(this);
        if (obj != null) {
            if (obj instanceof V7.n) {
                long j9 = V7.n.f7142f.get((V7.n) obj);
                return ((int) (1073741823 & j9)) == ((int) ((j9 & 1152921503533105152L) >> 30));
            }
            if (obj != E.f5512c) {
                return false;
            }
        }
        return true;
    }

    public final void n(long j9, U u6) {
        int b9;
        Thread f9;
        boolean z8 = f5543v.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5542u;
        if (z8) {
            b9 = 1;
        } else {
            V v9 = (V) atomicReferenceFieldUpdater.get(this);
            if (v9 == null) {
                V v10 = new V();
                v10.f5540c = j9;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, v10) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.k.c(obj);
                v9 = (V) obj;
            }
            b9 = u6.b(j9, v9, this);
        }
        if (b9 != 0) {
            if (b9 == 1) {
                j(j9, u6);
                return;
            } else {
                if (b9 != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        V v11 = (V) atomicReferenceFieldUpdater.get(this);
        if (v11 != null) {
            synchronized (v11) {
                U[] uArr = v11.f7162a;
                r4 = uArr != null ? uArr[0] : null;
            }
        }
        if (r4 != u6 || Thread.currentThread() == (f9 = f())) {
            return;
        }
        LockSupport.unpark(f9);
    }

    @Override // Q7.X
    public void shutdown() {
        U b9;
        C0.f5505a.set(null);
        f5543v.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5541t;
            Object obj = atomicReferenceFieldUpdater.get(this);
            V7.v vVar = E.f5512c;
            if (obj != null) {
                if (!(obj instanceof V7.n)) {
                    if (obj != vVar) {
                        V7.n nVar = new V7.n(8, true);
                        nVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((V7.n) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, vVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            V v9 = (V) f5542u.get(this);
            if (v9 == null) {
                return;
            }
            synchronized (v9) {
                b9 = V7.y.f7161b.get(v9) > 0 ? v9.b(0) : null;
            }
            if (b9 == null) {
                return;
            } else {
                j(nanoTime, b9);
            }
        }
    }
}
