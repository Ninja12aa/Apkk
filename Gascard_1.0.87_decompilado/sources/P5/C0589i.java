package P5;

import O2.J7;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0589i extends W {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3797e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f3798f;

    public /* synthetic */ C0589i(int i6, Object obj) {
        this.f3797e = i6;
        this.f3798f = obj;
    }

    @Override // P5.W
    public final boolean k() {
        switch (this.f3797e) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return false;
        }
    }

    @Override // P5.W
    public final void l(Throwable th) {
        switch (this.f3797e) {
            case 0:
                C0587g c0587g = (C0587g) this.f3798f;
                Throwable q6 = c0587g.q(j());
                if (c0587g.v()) {
                    U5.g gVar = (U5.g) c0587g.f3794Q;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U5.g.f4503a0;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(gVar);
                        U3.f fVar = U5.b.f4493c;
                        if (G5.i.a(obj, fVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, q6)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != fVar) {
                                    break;
                                }
                            }
                            return;
                        } else {
                            if (obj instanceof Throwable) {
                                return;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                                    break;
                                }
                            }
                        }
                    }
                }
                c0587g.n(q6);
                if (!c0587g.v()) {
                    c0587g.o();
                    return;
                }
                return;
            case 1:
                ((Function1) this.f3798f).invoke(th);
                return;
            default:
                X x6 = (X) this.f3798f;
                Object obj2 = a0.f3780H.get(j());
                if (obj2 instanceof C0594n) {
                    x6.resumeWith(J7.a(((C0594n) obj2).f3809a));
                    return;
                } else {
                    x6.resumeWith(AbstractC0603x.m(obj2));
                    return;
                }
        }
    }
}
