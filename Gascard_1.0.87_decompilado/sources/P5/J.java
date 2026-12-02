package P5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import t5.C1727f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class J extends K implements A {

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3754Z = AtomicReferenceFieldUpdater.newUpdater(J.class, Object.class, "_queue$volatile");

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3755a0 = AtomicReferenceFieldUpdater.newUpdater(J.class, Object.class, "_delayed$volatile");

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3756b0 = AtomicIntegerFieldUpdater.newUpdater(J.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // P5.r
    public final void N(v5.j jVar, Runnable runnable) {
        W(runnable);
    }

    @Override // P5.K
    public final long U() {
        Runnable runnable;
        long j;
        if (!V()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3754Z;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                runnable = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof U5.n) {
                    U5.n nVar = (U5.n) obj;
                    Object d6 = nVar.d();
                    if (d6 != U5.n.f4521g) {
                        runnable = (Runnable) d6;
                        break;
                    }
                    U5.n c6 = nVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c6) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else {
                    if (obj == AbstractC0603x.f3819b) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    runnable = (Runnable) obj;
                    break loop0;
                }
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            C1727f c1727f = this.f3760X;
            if (c1727f == null || c1727f.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object obj2 = f3754Z.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof U5.n) {
                        long j6 = U5.n.f4520f.get((U5.n) obj2);
                        if (((int) (1073741823 & j6)) != ((int) ((j6 & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == AbstractC0603x.f3819b) {
                        return Long.MAX_VALUE;
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        r6 = S();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (java.lang.Thread.currentThread() == r6) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        java.util.concurrent.locks.LockSupport.unpark(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void W(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3754Z;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f3756b0.get(this) == 1) {
                break;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                break loop0;
            }
            if (obj instanceof U5.n) {
                U5.n nVar = (U5.n) obj;
                int a6 = nVar.a(runnable);
                if (a6 == 0) {
                    break;
                }
                if (a6 != 1) {
                    if (a6 == 2) {
                        break;
                    }
                } else {
                    U5.n c6 = nVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c6) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                }
            } else {
                if (obj != AbstractC0603x.f3819b) {
                    U5.n nVar2 = new U5.n(8, true);
                    nVar2.a((Runnable) obj);
                    nVar2.a(runnable);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar2)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                break;
            }
        }
        RunnableC0604y.f3827c0.W(runnable);
    }

    public final boolean X() {
        boolean z3;
        C1727f c1727f = this.f3760X;
        if (c1727f != null) {
            z3 = c1727f.isEmpty();
        } else {
            z3 = true;
        }
        if (z3) {
            Object obj = f3754Z.get(this);
            if (obj != null) {
                if (obj instanceof U5.n) {
                    long j = U5.n.f4520f.get((U5.n) obj);
                    if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                }
                if (obj == AbstractC0603x.f3819b) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // P5.K
    public void shutdown() {
        k0.f3800a.set(null);
        f3756b0.set(this, 1);
        U3.f fVar = AbstractC0603x.f3819b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3754Z;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, fVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                break loop0;
            } else {
                if (obj instanceof U5.n) {
                    ((U5.n) obj).b();
                    break;
                }
                if (obj != fVar) {
                    U5.n nVar = new U5.n(8, true);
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
        }
        do {
        } while (U() <= 0);
        System.nanoTime();
    }
}
