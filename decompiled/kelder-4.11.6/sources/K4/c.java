package K4;

import I4.i;
import I4.k;
import c5.C0754h;
import c5.r;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class c extends a {
    private final k _context;
    private transient I4.f intercepted;

    public c(I4.f fVar, k kVar) {
        super(fVar);
        this._context = kVar;
    }

    @Override // I4.f
    public k getContext() {
        k kVar = this._context;
        l.c(kVar);
        return kVar;
    }

    public final I4.f intercepted() {
        I4.f fVar = this.intercepted;
        if (fVar != null) {
            return fVar;
        }
        I4.h hVar = (I4.h) getContext().f(I4.g.f2129S);
        I4.f gVar = hVar != null ? new h5.g((r) hVar, this) : this;
        this.intercepted = gVar;
        return gVar;
    }

    @Override // K4.a
    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        I4.f fVar = this.intercepted;
        if (fVar != null && fVar != this) {
            i f6 = getContext().f(I4.g.f2129S);
            l.c(f6);
            h5.g gVar = (h5.g) fVar;
            do {
                atomicReferenceFieldUpdater = h5.g.f9923Z;
            } while (atomicReferenceFieldUpdater.get(gVar) == h5.b.f9913c);
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            C0754h c0754h = obj instanceof C0754h ? (C0754h) obj : null;
            if (c0754h != null) {
                c0754h.n();
            }
        }
        this.intercepted = b.f2319S;
    }

    public c(I4.f fVar) {
        this(fVar, fVar != null ? fVar.getContext() : null);
    }
}
