package x5;

import G5.i;
import P5.C0587g;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import v5.h;
import v5.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1903c extends AbstractC1901a {

    /* renamed from: L, reason: collision with root package name */
    public final j f14082L;

    /* renamed from: M, reason: collision with root package name */
    public transient v5.e f14083M;

    public AbstractC1903c(v5.e eVar, j jVar) {
        super(eVar);
        this.f14082L = jVar;
    }

    @Override // v5.e
    public j getContext() {
        j jVar = this.f14082L;
        i.c(jVar);
        return jVar;
    }

    @Override // x5.AbstractC1901a
    public void j() {
        C0587g c0587g;
        v5.e eVar = this.f14083M;
        if (eVar != null && eVar != this) {
            h c6 = getContext().c(v5.f.f13849H);
            i.c(c6);
            U5.g gVar = (U5.g) eVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U5.g.f4503a0;
            do {
            } while (atomicReferenceFieldUpdater.get(gVar) == U5.b.f4493c);
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            if (obj instanceof C0587g) {
                c0587g = (C0587g) obj;
            } else {
                c0587g = null;
            }
            if (c0587g != null) {
                c0587g.o();
            }
        }
        this.f14083M = C1902b.f14081H;
    }

    public AbstractC1903c(v5.e eVar) {
        this(eVar, eVar != null ? eVar.getContext() : null);
    }
}
