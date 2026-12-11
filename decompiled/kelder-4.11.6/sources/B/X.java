package B;

import D.InterfaceC0088j0;
import X2.AbstractC0329u;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class X extends T {

    /* renamed from: l0, reason: collision with root package name */
    public final Executor f169l0;
    public final Object m0 = new Object();

    /* renamed from: n0, reason: collision with root package name */
    public InterfaceC0021i0 f170n0;

    /* renamed from: o0, reason: collision with root package name */
    public W f171o0;

    public X(Executor executor) {
        this.f169l0 = executor;
    }

    @Override // B.T
    public final InterfaceC0021i0 a(InterfaceC0088j0 interfaceC0088j0) {
        return interfaceC0088j0.acquireLatestImage();
    }

    @Override // B.T
    public final void d() {
        synchronized (this.m0) {
            try {
                InterfaceC0021i0 interfaceC0021i0 = this.f170n0;
                if (interfaceC0021i0 != null) {
                    interfaceC0021i0.close();
                    this.f170n0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B.T
    public final void f(InterfaceC0021i0 interfaceC0021i0) {
        synchronized (this.m0) {
            try {
                if (!this.f164k0) {
                    interfaceC0021i0.close();
                    return;
                }
                if (this.f171o0 == null) {
                    W w3 = new W(interfaceC0021i0, this);
                    this.f171o0 = w3;
                    H.l.a(c(w3), new J3.c(5, w3), AbstractC0329u.a());
                } else {
                    if (interfaceC0021i0.g().c() <= this.f171o0.f115T.g().c()) {
                        interfaceC0021i0.close();
                    } else {
                        InterfaceC0021i0 interfaceC0021i02 = this.f170n0;
                        if (interfaceC0021i02 != null) {
                            interfaceC0021i02.close();
                        }
                        this.f170n0 = interfaceC0021i0;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
