package c5;

import X2.AbstractC0323t;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: c5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0756j extends Y {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f6615W;

    /* renamed from: X, reason: collision with root package name */
    public final Object f6616X;

    public /* synthetic */ C0756j(int i5, Object obj) {
        this.f6615W = i5;
        this.f6616X = obj;
    }

    @Override // c5.Y
    public final boolean j() {
        switch (this.f6615W) {
        }
        return false;
    }

    @Override // c5.Y
    public final void k(Throwable th) {
        switch (this.f6615W) {
            case 0:
                c0 i5 = i();
                C0754h c0754h = (C0754h) this.f6616X;
                Throwable p6 = c0754h.p(i5);
                if (c0754h.u()) {
                    h5.g gVar = (h5.g) c0754h.f6612V;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h5.g.f9923Z;
                        Object obj = atomicReferenceFieldUpdater.get(gVar);
                        H0.o oVar = h5.b.f9913c;
                        if (kotlin.jvm.internal.l.a(obj, oVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, oVar, p6)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != oVar) {
                                    break;
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                                    break;
                                }
                            }
                        }
                    }
                }
                c0754h.m(p6);
                if (!c0754h.u()) {
                    c0754h.n();
                    break;
                }
                break;
            case 1:
                ((R4.l) this.f6616X).invoke(th);
                break;
            default:
                Object obj2 = c0.f6600S.get(i());
                boolean z2 = obj2 instanceof C0762p;
                Z z6 = (Z) this.f6616X;
                if (!z2) {
                    z6.resumeWith(AbstractC0767v.q(obj2));
                    break;
                } else {
                    z6.resumeWith(AbstractC0323t.a(((C0762p) obj2).f6631a));
                    break;
                }
        }
    }
}
