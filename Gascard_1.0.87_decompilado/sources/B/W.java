package B;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W extends I {

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ int f207Q = 1;

    /* renamed from: X, reason: collision with root package name */
    public final Object f208X;

    public W(InterfaceC0019j0 interfaceC0019j0) {
        super(interfaceC0019j0);
        this.f208X = new AtomicBoolean(false);
    }

    @Override // B.I, java.lang.AutoCloseable
    public void close() {
        switch (this.f207Q) {
            case 1:
                if (!((AtomicBoolean) this.f208X).getAndSet(true)) {
                    super.close();
                    return;
                }
                return;
            default:
                super.close();
                return;
        }
    }

    public W(InterfaceC0019j0 interfaceC0019j0, X x6) {
        super(interfaceC0019j0);
        this.f208X = new WeakReference(x6);
        a(new V(0, this));
    }
}
