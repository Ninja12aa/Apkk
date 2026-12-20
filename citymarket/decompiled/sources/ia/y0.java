package ia;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes3.dex */
public abstract class y0 extends z0 implements p0 {

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f29458f = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_queue");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f29459g = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    public static final class a extends kotlinx.coroutines.internal.b0 {
    }

    private final void B0() {
        kotlinx.coroutines.internal.w wVar;
        kotlinx.coroutines.internal.w wVar2;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29458f;
                wVar = b1.f29372b;
                if (androidx.work.impl.utils.futures.b.a(atomicReferenceFieldUpdater, this, null, wVar)) {
                    return;
                }
            } else {
                if (obj instanceof kotlinx.coroutines.internal.n) {
                    ((kotlinx.coroutines.internal.n) obj).d();
                    return;
                }
                wVar2 = b1.f29372b;
                if (obj == wVar2) {
                    return;
                }
                kotlinx.coroutines.internal.n nVar = new kotlinx.coroutines.internal.n(8, true);
                nVar.a((Runnable) obj);
                if (androidx.work.impl.utils.futures.b.a(f29458f, this, obj, nVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable C0() {
        kotlinx.coroutines.internal.w wVar;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof kotlinx.coroutines.internal.n) {
                kotlinx.coroutines.internal.n nVar = (kotlinx.coroutines.internal.n) obj;
                Object j10 = nVar.j();
                if (j10 != kotlinx.coroutines.internal.n.f30366h) {
                    return (Runnable) j10;
                }
                androidx.work.impl.utils.futures.b.a(f29458f, this, obj, nVar.i());
            } else {
                wVar = b1.f29372b;
                if (obj == wVar) {
                    return null;
                }
                if (androidx.work.impl.utils.futures.b.a(f29458f, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean F0(Runnable runnable) {
        kotlinx.coroutines.internal.w wVar;
        while (true) {
            Object obj = this._queue;
            if (O()) {
                return false;
            }
            if (obj == null) {
                if (androidx.work.impl.utils.futures.b.a(f29458f, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.n) {
                kotlinx.coroutines.internal.n nVar = (kotlinx.coroutines.internal.n) obj;
                int a10 = nVar.a(runnable);
                if (a10 == 0) {
                    return true;
                }
                if (a10 == 1) {
                    androidx.work.impl.utils.futures.b.a(f29458f, this, obj, nVar.i());
                } else if (a10 == 2) {
                    return false;
                }
            } else {
                wVar = b1.f29372b;
                if (obj == wVar) {
                    return false;
                }
                kotlinx.coroutines.internal.n nVar2 = new kotlinx.coroutines.internal.n(8, true);
                nVar2.a((Runnable) obj);
                nVar2.a(runnable);
                if (androidx.work.impl.utils.futures.b.a(f29458f, this, obj, nVar2)) {
                    return true;
                }
            }
        }
    }

    private final void K0() {
        c.a();
        System.nanoTime();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    private final boolean O() {
        return this._isCompleted;
    }

    private final void O0(boolean z10) {
        this._isCompleted = z10 ? 1 : 0;
    }

    public void E0(Runnable runnable) {
        if (F0(runnable)) {
            z0();
        } else {
            m0.f29412h.E0(runnable);
        }
    }

    protected boolean I0() {
        kotlinx.coroutines.internal.w wVar;
        if (!l0()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.n) {
                return ((kotlinx.coroutines.internal.n) obj).g();
            }
            wVar = b1.f29372b;
            if (obj != wVar) {
                return false;
            }
        }
        return true;
    }

    protected final void L0() {
        this._queue = null;
        this._delayed = null;
    }

    @Override // ia.x0
    protected long Y() {
        kotlinx.coroutines.internal.w wVar;
        if (super.Y() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof kotlinx.coroutines.internal.n)) {
                wVar = b1.f29372b;
                return obj == wVar ? Long.MAX_VALUE : 0L;
            }
            if (!((kotlinx.coroutines.internal.n) obj).g()) {
                return 0L;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // ia.d0
    public final void g(r9.g gVar, Runnable runnable) {
        E0(runnable);
    }

    @Override // ia.x0
    public long r0() {
        if (u0()) {
            return 0L;
        }
        Runnable C0 = C0();
        if (C0 == null) {
            return Y();
        }
        C0.run();
        return 0L;
    }

    @Override // ia.x0
    public void shutdown() {
        b2.f29373a.c();
        O0(true);
        B0();
        while (r0() <= 0) {
        }
        K0();
    }
}
