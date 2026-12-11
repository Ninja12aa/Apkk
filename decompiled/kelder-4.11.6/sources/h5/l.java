package h5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9938a = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new n(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9938a;
            n nVar = (n) atomicReferenceFieldUpdater.get(this);
            int a3 = nVar.a(runnable);
            if (a3 == 0) {
                return true;
            }
            if (a3 == 1) {
                n c6 = nVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, nVar, c6) && atomicReferenceFieldUpdater.get(this) == nVar) {
                }
            } else if (a3 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9938a;
            n nVar = (n) atomicReferenceFieldUpdater.get(this);
            if (nVar.b()) {
                return;
            }
            n c6 = nVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, nVar, c6) && atomicReferenceFieldUpdater.get(this) == nVar) {
            }
        }
    }

    public final int c() {
        n nVar = (n) f9938a.get(this);
        nVar.getClass();
        long j = n.f9941f.get(nVar);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9938a;
            n nVar = (n) atomicReferenceFieldUpdater.get(this);
            Object d4 = nVar.d();
            if (d4 != n.f9942g) {
                return d4;
            }
            n c6 = nVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, nVar, c6) && atomicReferenceFieldUpdater.get(this) == nVar) {
            }
        }
    }
}
