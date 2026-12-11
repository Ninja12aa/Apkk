package g5;

/* loaded from: classes.dex */
public final class m implements I4.f, K4.d {

    /* renamed from: S, reason: collision with root package name */
    public final I4.f f9857S;

    /* renamed from: T, reason: collision with root package name */
    public final I4.k f9858T;

    public m(I4.f fVar, I4.k kVar) {
        this.f9857S = fVar;
        this.f9858T = kVar;
    }

    @Override // K4.d
    public final K4.d getCallerFrame() {
        I4.f fVar = this.f9857S;
        if (fVar instanceof K4.d) {
            return (K4.d) fVar;
        }
        return null;
    }

    @Override // I4.f
    public final I4.k getContext() {
        return this.f9858T;
    }

    @Override // I4.f
    public final void resumeWith(Object obj) {
        this.f9857S.resumeWith(obj);
    }
}
