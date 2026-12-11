package B;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class W extends I {

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ int f167V = 1;

    /* renamed from: W, reason: collision with root package name */
    public final Object f168W;

    public W(InterfaceC0021i0 interfaceC0021i0) {
        super(interfaceC0021i0);
        this.f168W = new AtomicBoolean(false);
    }

    @Override // B.I, java.lang.AutoCloseable
    public void close() {
        switch (this.f167V) {
            case 1:
                if (!((AtomicBoolean) this.f168W).getAndSet(true)) {
                    super.close();
                    break;
                }
                break;
            default:
                super.close();
                break;
        }
    }

    public W(InterfaceC0021i0 interfaceC0021i0, X x6) {
        super(interfaceC0021i0);
        this.f168W = new WeakReference(x6);
        a(new V(0, this));
    }
}
