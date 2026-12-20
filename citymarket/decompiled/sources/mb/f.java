package mb;

/* loaded from: classes3.dex */
public abstract class f extends n0 {

    /* renamed from: c, reason: collision with root package name */
    protected f f31307c;

    /* renamed from: d, reason: collision with root package name */
    protected f f31308d;

    protected f(i iVar) {
        super(iVar);
    }

    @Override // mb.n0
    final n0 X0() {
        if (M0()) {
            return this.f31384a;
        }
        return null;
    }

    final f a1() {
        if (F0()) {
            return null;
        }
        return this.f31307c;
    }

    @Override // mb.n0, he.n
    public he.n g0() {
        if (F0()) {
            return null;
        }
        return this.f31307c;
    }

    @Override // mb.n0, he.n
    public he.n j(boolean z10) {
        f fVar = (f) super.j(z10);
        fVar.f31307c = null;
        fVar.f31308d = null;
        fVar.E0(false);
        return fVar;
    }

    @Override // mb.n0, he.n
    public he.n m() {
        return this.f31308d;
    }

    @Override // mb.n0, he.n
    public he.n z() {
        if (M0()) {
            return this.f31384a;
        }
        return null;
    }
}
