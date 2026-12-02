package U5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4517a = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new n(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4517a;
            n nVar = (n) atomicReferenceFieldUpdater.get(this);
            int a6 = nVar.a(runnable);
            if (a6 == 0) {
                return true;
            }
            if (a6 != 1) {
                if (a6 == 2) {
                    return false;
                }
            } else {
                n c6 = nVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, nVar, c6) && atomicReferenceFieldUpdater.get(this) == nVar) {
                }
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4517a;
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
        n nVar = (n) f4517a.get(this);
        nVar.getClass();
        long j = n.f4520f.get(nVar);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4517a;
            n nVar = (n) atomicReferenceFieldUpdater.get(this);
            Object d6 = nVar.d();
            if (d6 != n.f4521g) {
                return d6;
            }
            n c6 = nVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, nVar, c6) && atomicReferenceFieldUpdater.get(this) == nVar) {
            }
        }
    }
}
