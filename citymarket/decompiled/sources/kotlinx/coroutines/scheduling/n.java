package kotlinx.coroutines.scheduling;

import com.medallia.digital.mobilesdk.j3;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30430b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "lastScheduledTask");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30431c = AtomicIntegerFieldUpdater.newUpdater(n.class, "producerIndex");

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30432d = AtomicIntegerFieldUpdater.newUpdater(n.class, "consumerIndex");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30433e = AtomicIntegerFieldUpdater.newUpdater(n.class, "blockingTasksInBuffer");

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f30434a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ h b(n nVar, h hVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return nVar.a(hVar, z10);
    }

    private final h c(h hVar) {
        if (hVar.f30419b.b() == 1) {
            f30433e.incrementAndGet(this);
        }
        if (e() == 127) {
            return hVar;
        }
        int i10 = this.producerIndex & j3.f23712d;
        while (this.f30434a.get(i10) != null) {
            Thread.yield();
        }
        this.f30434a.lazySet(i10, hVar);
        f30431c.incrementAndGet(this);
        return null;
    }

    private final void d(h hVar) {
        if (hVar == null || hVar.f30419b.b() != 1) {
            return;
        }
        f30433e.decrementAndGet(this);
    }

    private final h i() {
        h hVar;
        while (true) {
            int i10 = this.consumerIndex;
            if (i10 - this.producerIndex == 0) {
                return null;
            }
            int i11 = i10 & j3.f23712d;
            if (f30432d.compareAndSet(this, i10, i10 + 1) && (hVar = (h) this.f30434a.getAndSet(i11, null)) != null) {
                d(hVar);
                return hVar;
            }
        }
    }

    private final boolean j(d dVar) {
        h i10 = i();
        if (i10 == null) {
            return false;
        }
        dVar.a(i10);
        return true;
    }

    private final long m(n nVar, boolean z10) {
        h hVar;
        do {
            hVar = (h) nVar.lastScheduledTask;
            if (hVar == null) {
                return -2L;
            }
            if (z10 && hVar.f30419b.b() != 1) {
                return -2L;
            }
            long a10 = l.f30426e.a() - hVar.f30418a;
            long j10 = l.f30422a;
            if (a10 < j10) {
                return j10 - a10;
            }
        } while (!androidx.work.impl.utils.futures.b.a(f30430b, nVar, hVar, null));
        b(this, hVar, false, 2, null);
        return -1L;
    }

    public final h a(h hVar, boolean z10) {
        if (z10) {
            return c(hVar);
        }
        h hVar2 = (h) f30430b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return c(hVar2);
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        return this.lastScheduledTask != null ? e() + 1 : e();
    }

    public final void g(d dVar) {
        h hVar = (h) f30430b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        while (j(dVar)) {
        }
    }

    public final h h() {
        h hVar = (h) f30430b.getAndSet(this, null);
        return hVar == null ? i() : hVar;
    }

    public final long k(n nVar) {
        int i10 = nVar.producerIndex;
        AtomicReferenceArray atomicReferenceArray = nVar.f30434a;
        for (int i11 = nVar.consumerIndex; i11 != i10; i11++) {
            int i12 = i11 & j3.f23712d;
            if (nVar.blockingTasksInBuffer == 0) {
                break;
            }
            h hVar = (h) atomicReferenceArray.get(i12);
            if (hVar != null && hVar.f30419b.b() == 1 && com.google.common.util.concurrent.c.a(atomicReferenceArray, i12, hVar, null)) {
                f30433e.decrementAndGet(nVar);
                b(this, hVar, false, 2, null);
                return -1L;
            }
        }
        return m(nVar, true);
    }

    public final long l(n nVar) {
        h i10 = nVar.i();
        if (i10 == null) {
            return m(nVar, false);
        }
        b(this, i10, false, 2, null);
        return -1L;
    }
}
