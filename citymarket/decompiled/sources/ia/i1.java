package ia;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes3.dex */
final class i1 extends m1 {

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f29396f = AtomicIntegerFieldUpdater.newUpdater(i1.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;

    /* renamed from: e, reason: collision with root package name */
    private final z9.l f29397e;

    public i1(z9.l lVar) {
        this.f29397e = lVar;
    }

    @Override // z9.l
    public /* bridge */ /* synthetic */ Object j(Object obj) {
        v((Throwable) obj);
        return n9.u.f31761a;
    }

    @Override // ia.z
    public void v(Throwable th) {
        if (f29396f.compareAndSet(this, 0, 1)) {
            this.f29397e.j(th);
        }
    }
}
