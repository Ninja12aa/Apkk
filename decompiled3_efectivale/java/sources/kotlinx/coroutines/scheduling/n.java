package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13498b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "lastScheduledTask");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13499c = AtomicIntegerFieldUpdater.newUpdater(n.class, "producerIndex");

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13500d = AtomicIntegerFieldUpdater.newUpdater(n.class, "consumerIndex");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13501e = AtomicIntegerFieldUpdater.newUpdater(n.class, "blockingTasksInBuffer");

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f13502a = new AtomicReferenceArray(128);

    @NotNull
    private volatile /* synthetic */ Object lastScheduledTask = null;

    @NotNull
    private volatile /* synthetic */ int producerIndex = 0;

    @NotNull
    private volatile /* synthetic */ int consumerIndex = 0;

    @NotNull
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ h b(n nVar, h hVar, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return nVar.a(hVar, z6);
    }

    private final h c(h hVar) {
        if (hVar.f13487e.b() == 1) {
            f13501e.incrementAndGet(this);
        }
        if (e() == 127) {
            return hVar;
        }
        int i6 = this.producerIndex & 127;
        while (this.f13502a.get(i6) != null) {
            Thread.yield();
        }
        this.f13502a.lazySet(i6, hVar);
        f13499c.incrementAndGet(this);
        return null;
    }

    private final void d(h hVar) {
        if (hVar != null && hVar.f13487e.b() == 1) {
            f13501e.decrementAndGet(this);
        }
    }

    private final h i() {
        h hVar;
        while (true) {
            int i6 = this.consumerIndex;
            if (i6 - this.producerIndex == 0) {
                return null;
            }
            int i7 = i6 & 127;
            if (f13500d.compareAndSet(this, i6, i6 + 1) && (hVar = (h) this.f13502a.getAndSet(i7, null)) != null) {
                d(hVar);
                return hVar;
            }
        }
    }

    private final boolean j(d dVar) {
        h i6 = i();
        if (i6 == null) {
            return false;
        }
        dVar.a(i6);
        return true;
    }

    private final long m(n nVar, boolean z6) {
        h hVar;
        do {
            hVar = (h) nVar.lastScheduledTask;
            if (hVar == null) {
                return -2L;
            }
            if (z6 && hVar.f13487e.b() != 1) {
                return -2L;
            }
            long a7 = k.f13494e.a() - hVar.f13486b;
            long j6 = k.f13490a;
            if (a7 < j6) {
                return j6 - a7;
            }
        } while (!androidx.concurrent.futures.b.a(f13498b, nVar, hVar, null));
        b(this, hVar, false, 2, null);
        return -1L;
    }

    public final h a(h hVar, boolean z6) {
        if (z6) {
            return c(hVar);
        }
        h hVar2 = (h) f13498b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return c(hVar2);
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        if (this.lastScheduledTask != null) {
            return e() + 1;
        }
        return e();
    }

    public final void g(d dVar) {
        h hVar = (h) f13498b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        do {
        } while (j(dVar));
    }

    public final h h() {
        h hVar = (h) f13498b.getAndSet(this, null);
        if (hVar == null) {
            return i();
        }
        return hVar;
    }

    public final long k(n nVar) {
        int i6 = nVar.producerIndex;
        AtomicReferenceArray atomicReferenceArray = nVar.f13502a;
        for (int i7 = nVar.consumerIndex; i7 != i6; i7++) {
            int i8 = i7 & 127;
            if (nVar.blockingTasksInBuffer == 0) {
                break;
            }
            h hVar = (h) atomicReferenceArray.get(i8);
            if (hVar != null && hVar.f13487e.b() == 1 && m.a(atomicReferenceArray, i8, hVar, null)) {
                f13501e.decrementAndGet(nVar);
                b(this, hVar, false, 2, null);
                return -1L;
            }
        }
        return m(nVar, true);
    }

    public final long l(n nVar) {
        h i6 = nVar.i();
        if (i6 != null) {
            b(this, i6, false, 2, null);
            return -1L;
        }
        return m(nVar, false);
    }
}
