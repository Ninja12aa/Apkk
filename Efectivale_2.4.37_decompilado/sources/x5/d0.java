package x5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Delay;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d0 extends e0 implements Delay {

    /* renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15482i = AtomicReferenceFieldUpdater.newUpdater(d0.class, Object.class, "_queue");

    /* renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15483j = AtomicReferenceFieldUpdater.newUpdater(d0.class, Object.class, "_delayed");

    @NotNull
    private volatile /* synthetic */ Object _queue = null;

    @NotNull
    private volatile /* synthetic */ Object _delayed = null;

    @NotNull
    private volatile /* synthetic */ int _isCompleted = 0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends kotlinx.coroutines.internal.s {
    }

    private final void G0() {
        kotlinx.coroutines.internal.n nVar;
        kotlinx.coroutines.internal.n nVar2;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15482i;
                nVar = g0.f15486b;
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, null, nVar)) {
                    return;
                }
            } else if (!(obj instanceof kotlinx.coroutines.internal.h)) {
                nVar2 = g0.f15486b;
                if (obj != nVar2) {
                    kotlinx.coroutines.internal.h hVar = new kotlinx.coroutines.internal.h(8, true);
                    hVar.a((Runnable) obj);
                    if (androidx.concurrent.futures.b.a(f15482i, this, obj, hVar)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                ((kotlinx.coroutines.internal.h) obj).d();
                return;
            }
        }
    }

    private final Runnable H0() {
        kotlinx.coroutines.internal.n nVar;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (!(obj instanceof kotlinx.coroutines.internal.h)) {
                nVar = g0.f15486b;
                if (obj == nVar) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f15482i, this, obj, null)) {
                    return (Runnable) obj;
                }
            } else {
                kotlinx.coroutines.internal.h hVar = (kotlinx.coroutines.internal.h) obj;
                Object j6 = hVar.j();
                if (j6 != kotlinx.coroutines.internal.h.f13432h) {
                    return (Runnable) j6;
                }
                androidx.concurrent.futures.b.a(f15482i, this, obj, hVar.i());
            }
        }
    }

    private final boolean J0(Runnable runnable) {
        kotlinx.coroutines.internal.n nVar;
        while (true) {
            Object obj = this._queue;
            if (K0()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f15482i, this, null, runnable)) {
                    return true;
                }
            } else if (!(obj instanceof kotlinx.coroutines.internal.h)) {
                nVar = g0.f15486b;
                if (obj == nVar) {
                    return false;
                }
                kotlinx.coroutines.internal.h hVar = new kotlinx.coroutines.internal.h(8, true);
                hVar.a((Runnable) obj);
                hVar.a(runnable);
                if (androidx.concurrent.futures.b.a(f15482i, this, obj, hVar)) {
                    return true;
                }
            } else {
                kotlinx.coroutines.internal.h hVar2 = (kotlinx.coroutines.internal.h) obj;
                int a7 = hVar2.a(runnable);
                if (a7 == 0) {
                    return true;
                }
                if (a7 != 1) {
                    if (a7 == 2) {
                        return false;
                    }
                } else {
                    androidx.concurrent.futures.b.a(f15482i, this, obj, hVar2.i());
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [int, boolean] */
    private final boolean K0() {
        return this._isCompleted;
    }

    private final void N0() {
        c.a();
        System.nanoTime();
    }

    private final void P0(boolean z6) {
        this._isCompleted = z6 ? 1 : 0;
    }

    public void I0(Runnable runnable) {
        if (J0(runnable)) {
            F0();
        } else {
            w.f15515k.I0(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean L0() {
        kotlinx.coroutines.internal.n nVar;
        if (!C0()) {
            return false;
        }
        Object obj = this._queue;
        if (obj == null) {
            return true;
        }
        if (!(obj instanceof kotlinx.coroutines.internal.h)) {
            nVar = g0.f15486b;
            if (obj != nVar) {
                return false;
            }
            return true;
        }
        return ((kotlinx.coroutines.internal.h) obj).g();
    }

    public long M0() {
        if (D0()) {
            return 0L;
        }
        Runnable H0 = H0();
        if (H0 != null) {
            H0.run();
            return 0L;
        }
        return y0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void O0() {
        this._queue = null;
        this._delayed = null;
    }

    @Override // x5.r
    public final void m0(CoroutineContext coroutineContext, Runnable runnable) {
        I0(runnable);
    }

    @Override // x5.c0
    public void shutdown() {
        q0.f15507a.b();
        P0(true);
        G0();
        do {
        } while (M0() <= 0);
        N0();
    }

    @Override // x5.c0
    protected long y0() {
        kotlinx.coroutines.internal.n nVar;
        if (super.y0() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof kotlinx.coroutines.internal.h)) {
                nVar = g0.f15486b;
                if (obj != nVar) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
            if (!((kotlinx.coroutines.internal.h) obj).g()) {
                return 0L;
            }
        }
        return Long.MAX_VALUE;
    }
}
