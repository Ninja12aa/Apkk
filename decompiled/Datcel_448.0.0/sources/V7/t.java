package V7;

import Q7.x0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public abstract class t extends d implements x0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7151d = AtomicIntegerFieldUpdater.newUpdater(t.class, "cleanedAndPointers$volatile");

    /* renamed from: c, reason: collision with root package name */
    public final long f7152c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public t(long j9, t tVar, int i9) {
        super(tVar);
        this.f7152c = j9;
        this.cleanedAndPointers$volatile = i9 << 16;
    }

    @Override // V7.d
    public final boolean d() {
        return f7151d.get(this) == g() && c() != null;
    }

    public final boolean f() {
        return f7151d.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i9, z7.k kVar);

    public final void i() {
        if (f7151d.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        do {
            atomicIntegerFieldUpdater = f7151d;
            i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 == g() && c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 65536 + i9));
        return true;
    }
}
