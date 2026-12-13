package Q7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import z7.InterfaceC1572f;

/* renamed from: Q7.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0236o extends AbstractC0230i0 {

    /* renamed from: e, reason: collision with root package name */
    public final C0234m f5590e;

    public C0236o(C0234m c0234m) {
        this.f5590e = c0234m;
    }

    @Override // Q7.InterfaceC0222e0
    public final void b(Throwable th) {
        u0 j9 = j();
        C0234m c0234m = this.f5590e;
        Throwable p9 = c0234m.p(j9);
        if (c0234m.u()) {
            InterfaceC1572f interfaceC1572f = c0234m.f5582d;
            kotlin.jvm.internal.k.d(interfaceC1572f, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            V7.h hVar = (V7.h) interfaceC1572f;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V7.h.f7125u;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                V7.v vVar = V7.a.f7115d;
                if (!kotlin.jvm.internal.k.a(obj, vVar)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, vVar, p9)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != vVar) {
                        break;
                    }
                }
                return;
            }
        }
        c0234m.m(p9);
        if (c0234m.u()) {
            return;
        }
        c0234m.n();
    }
}
