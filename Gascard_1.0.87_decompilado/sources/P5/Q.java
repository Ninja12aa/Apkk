package P5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q extends W {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3764f = AtomicIntegerFieldUpdater.newUpdater(Q.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: e, reason: collision with root package name */
    public final V f3765e;

    public Q(V v6) {
        this.f3765e = v6;
    }

    @Override // P5.W
    public final boolean k() {
        return true;
    }

    @Override // P5.W
    public final void l(Throwable th) {
        if (f3764f.compareAndSet(this, 0, 1)) {
            this.f3765e.invoke(th);
        }
    }
}
