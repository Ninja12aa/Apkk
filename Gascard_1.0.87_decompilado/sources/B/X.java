package B;

import H.InterfaceC0080i0;
import O2.O0;
import d3.InterfaceFutureC0908a;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X extends T {

    /* renamed from: o0, reason: collision with root package name */
    public final Executor f209o0;

    /* renamed from: p0, reason: collision with root package name */
    public final Object f210p0 = new Object();

    /* renamed from: q0, reason: collision with root package name */
    public InterfaceC0019j0 f211q0;

    /* renamed from: r0, reason: collision with root package name */
    public W f212r0;

    public X(Executor executor) {
        this.f209o0 = executor;
    }

    @Override // B.T
    public final InterfaceC0019j0 a(InterfaceC0080i0 interfaceC0080i0) {
        return interfaceC0080i0.acquireLatestImage();
    }

    @Override // B.T
    public final void d() {
        synchronized (this.f210p0) {
            try {
                InterfaceC0019j0 interfaceC0019j0 = this.f211q0;
                if (interfaceC0019j0 != null) {
                    interfaceC0019j0.close();
                    this.f211q0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B.T
    public final void f(InterfaceC0019j0 interfaceC0019j0) {
        synchronized (this.f210p0) {
            try {
                if (!this.f204n0) {
                    interfaceC0019j0.close();
                    return;
                }
                if (this.f212r0 != null) {
                    if (interfaceC0019j0.k().d() <= this.f212r0.f139L.k().d()) {
                        interfaceC0019j0.close();
                    } else {
                        InterfaceC0019j0 interfaceC0019j02 = this.f211q0;
                        if (interfaceC0019j02 != null) {
                            interfaceC0019j02.close();
                        }
                        this.f211q0 = interfaceC0019j0;
                    }
                    return;
                }
                W w6 = new W(interfaceC0019j0, this);
                this.f212r0 = w6;
                InterfaceFutureC0908a c6 = c(w6);
                A.j jVar = new A.j(2, w6);
                c6.a(new K.h(c6, 0, jVar), O0.a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
