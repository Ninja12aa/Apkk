package h5;

import X2.B2;
import c5.AbstractC0747a;
import c5.AbstractC0767v;

/* loaded from: classes.dex */
public class r extends AbstractC0747a implements K4.d {

    /* renamed from: V, reason: collision with root package name */
    public final I4.f f9949V;

    public r(I4.f fVar, I4.k kVar) {
        super(kVar, true);
        this.f9949V = fVar;
    }

    @Override // c5.c0
    public final boolean G() {
        return true;
    }

    @Override // K4.d
    public final K4.d getCallerFrame() {
        I4.f fVar = this.f9949V;
        if (fVar instanceof K4.d) {
            return (K4.d) fVar;
        }
        return null;
    }

    @Override // c5.c0
    public void j(Object obj) {
        b.h(B2.b(this.f9949V), AbstractC0767v.m(obj));
    }

    @Override // c5.c0
    public void l(Object obj) {
        this.f9949V.resumeWith(AbstractC0767v.m(obj));
    }

    public void W() {
    }
}
