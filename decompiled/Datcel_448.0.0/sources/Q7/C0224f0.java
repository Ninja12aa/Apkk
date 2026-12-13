package Q7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: Q7.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0224f0 extends AbstractC0230i0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5566f = AtomicIntegerFieldUpdater.newUpdater(C0224f0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0222e0 f5567e;

    public C0224f0(InterfaceC0222e0 interfaceC0222e0) {
        this.f5567e = interfaceC0222e0;
    }

    @Override // Q7.InterfaceC0222e0
    public final void b(Throwable th) {
        if (f5566f.compareAndSet(this, 0, 1)) {
            this.f5567e.b(th);
        }
    }
}
