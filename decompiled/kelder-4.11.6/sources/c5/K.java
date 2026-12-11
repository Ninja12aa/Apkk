package c5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public abstract class K extends L implements InterfaceC0771z {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6570Y = AtomicReferenceFieldUpdater.newUpdater(K.class, Object.class, "_queue$volatile");

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6571Z = AtomicReferenceFieldUpdater.newUpdater(K.class, Object.class, "_delayed$volatile");

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6572a0 = AtomicIntegerFieldUpdater.newUpdater(K.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // c5.L
    public final long C() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        H0.o oVar;
        Runnable runnable;
        I i5;
        if (!D()) {
            G();
            loop0: while (true) {
                atomicReferenceFieldUpdater = f6570Y;
                Object obj = atomicReferenceFieldUpdater.get(this);
                oVar = AbstractC0767v.f6642c;
                if (obj == null) {
                    break;
                }
                if (!(obj instanceof h5.n)) {
                    if (obj != oVar) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        runnable = (Runnable) obj;
                        break loop0;
                    }
                    break;
                }
                h5.n nVar = (h5.n) obj;
                Object d4 = nVar.d();
                if (d4 != h5.n.f9942g) {
                    runnable = (Runnable) d4;
                    break;
                }
                h5.n c6 = nVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c6) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            }
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            G4.i iVar = this.f6576W;
            if (((iVar == null || iVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof h5.n) {
                        long j = h5.n.f9941f.get((h5.n) obj2);
                        if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == oVar) {
                        return Long.MAX_VALUE;
                    }
                }
                J j6 = (J) f6571Z.get(this);
                if (j6 != null) {
                    synchronized (j6) {
                        I[] iArr = j6.f9955a;
                        i5 = iArr != null ? iArr[0] : null;
                    }
                    if (i5 != null) {
                        long nanoTime = i5.f6567S - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void F(Runnable runnable) {
        G();
        if (!H(runnable)) {
            RunnableC0768w.f6649b0.F(runnable);
            return;
        }
        Thread A6 = A();
        if (Thread.currentThread() != A6) {
            LockSupport.unpark(A6);
        }
    }

    public final void G() {
        I i5;
        J j = (J) f6571Z.get(this);
        if (j == null || h5.v.f9954b.get(j) == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (j) {
                try {
                    I[] iArr = j.f9955a;
                    I i6 = iArr != null ? iArr[0] : null;
                    if (i6 != null) {
                        i5 = ((nanoTime - i6.f6567S) > 0L ? 1 : ((nanoTime - i6.f6567S) == 0L ? 0 : -1)) >= 0 ? H(i6) : false ? j.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (i5 != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean H(java.lang.Runnable r7) {
        /*
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = c5.K.f6570Y
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = c5.K.f6572a0
            int r2 = r2.get(r6)
            r3 = 0
            r4 = 1
            if (r2 != r4) goto L12
            r2 = r4
            goto L13
        L12:
            r2 = r3
        L13:
            if (r2 == 0) goto L16
            goto L50
        L16:
            if (r1 != 0) goto L27
        L18:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L20
            goto L67
        L20:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L18
            goto L0
        L27:
            boolean r2 = r1 instanceof h5.n
            if (r2 == 0) goto L4c
            r2 = r1
            h5.n r2 = (h5.n) r2
            int r5 = r2.a(r7)
            if (r5 == 0) goto L67
            if (r5 == r4) goto L3a
            r0 = 2
            if (r5 == r0) goto L50
            goto L0
        L3a:
            h5.n r2 = r2.c()
        L3e:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L45
            goto L0
        L45:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L3e
            goto L0
        L4c:
            H0.o r2 = c5.AbstractC0767v.f6642c
            if (r1 != r2) goto L51
        L50:
            return r3
        L51:
            h5.n r2 = new h5.n
            r3 = 8
            r2.<init>(r3, r4)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.a(r3)
            r2.a(r7)
        L61:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L68
        L67:
            return r4
        L68:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L61
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.K.H(java.lang.Runnable):boolean");
    }

    public final boolean I() {
        J j;
        G4.i iVar = this.f6576W;
        if (!(iVar != null ? iVar.isEmpty() : true) || ((j = (J) f6571Z.get(this)) != null && h5.v.f9954b.get(j) != 0)) {
            return false;
        }
        Object obj = f6570Y.get(this);
        if (obj != null) {
            if (obj instanceof h5.n) {
                long j6 = h5.n.f9941f.get((h5.n) obj);
                return ((int) (1073741823 & j6)) == ((int) ((j6 & 1152921503533105152L) >> 30));
            }
            if (obj != AbstractC0767v.f6642c) {
                return false;
            }
        }
        return true;
    }

    public final void J(long j, I i5) {
        int a3;
        Thread A6;
        boolean z2 = f6572a0.get(this) == 1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6571Z;
        if (z2) {
            a3 = 1;
        } else {
            J j6 = (J) atomicReferenceFieldUpdater.get(this);
            if (j6 == null) {
                J j7 = new J();
                j7.f6569c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, j7) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.l.c(obj);
                j6 = (J) obj;
            }
            a3 = i5.a(j, j6, this);
        }
        if (a3 != 0) {
            if (a3 == 1) {
                E(j, i5);
                return;
            } else {
                if (a3 != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        J j8 = (J) atomicReferenceFieldUpdater.get(this);
        if (j8 != null) {
            synchronized (j8) {
                I[] iArr = j8.f9955a;
                r4 = iArr != null ? iArr[0] : null;
            }
        }
        if (r4 != i5 || Thread.currentThread() == (A6 = A())) {
            return;
        }
        LockSupport.unpark(A6);
    }

    @Override // c5.InterfaceC0771z
    public final void d(long j, C0754h c0754h) {
        long j6 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j6 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            H h6 = new H(this, j6 + nanoTime, c0754h);
            J(nanoTime, h6);
            c0754h.t(new C0751e(2, h6));
        }
    }

    @Override // c5.L
    public void shutdown() {
        I b2;
        k0.f6617a.set(null);
        f6572a0.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6570Y;
            Object obj = atomicReferenceFieldUpdater.get(this);
            H0.o oVar = AbstractC0767v.f6642c;
            if (obj != null) {
                if (!(obj instanceof h5.n)) {
                    if (obj != oVar) {
                        h5.n nVar = new h5.n(8, true);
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
                ((h5.n) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, oVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (C() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            J j = (J) f6571Z.get(this);
            if (j == null) {
                return;
            }
            synchronized (j) {
                b2 = h5.v.f9954b.get(j) > 0 ? j.b(0) : null;
            }
            if (b2 == null) {
                return;
            } else {
                E(nanoTime, b2);
            }
        }
    }

    @Override // c5.r
    public final void w(I4.k kVar, Runnable runnable) {
        F(runnable);
    }
}
