package nc;

/* loaded from: classes3.dex */
public abstract class h extends s {

    /* renamed from: a, reason: collision with root package name */
    protected n f31984a;

    /* renamed from: b, reason: collision with root package name */
    protected k f31985b;

    /* renamed from: c, reason: collision with root package name */
    protected s f31986c;

    /* renamed from: d, reason: collision with root package name */
    protected int f31987d;

    /* renamed from: e, reason: collision with root package name */
    protected s f31988e;

    public h(e eVar) {
        int i10 = 0;
        s C = C(eVar, 0);
        if (C instanceof n) {
            this.f31984a = (n) C;
            C = C(eVar, 1);
            i10 = 1;
        }
        if (C instanceof k) {
            this.f31985b = (k) C;
            i10++;
            C = C(eVar, i10);
        }
        if (!(C instanceof y)) {
            this.f31986c = C;
            i10++;
            C = C(eVar, i10);
        }
        if (eVar.f() != i10 + 1) {
            throw new IllegalArgumentException("input vector too large");
        }
        if (!(C instanceof y)) {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
        y yVar = (y) C;
        H(yVar.E());
        this.f31988e = yVar.D();
    }

    private s C(e eVar, int i10) {
        if (eVar.f() > i10) {
            return eVar.d(i10).m();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }

    private void D(s sVar) {
        this.f31986c = sVar;
    }

    private void E(n nVar) {
        this.f31984a = nVar;
    }

    private void H(int i10) {
        if (i10 >= 0 && i10 <= 2) {
            this.f31987d = i10;
            return;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i10);
    }

    private void I(s sVar) {
        this.f31988e = sVar;
    }

    private void J(k kVar) {
        this.f31985b = kVar;
    }

    @Override // nc.s
    s A() {
        return new o0(this.f31984a, this.f31985b, this.f31986c, this.f31987d, this.f31988e);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        n nVar = this.f31984a;
        int hashCode = nVar != null ? nVar.hashCode() : 0;
        k kVar = this.f31985b;
        if (kVar != null) {
            hashCode ^= kVar.hashCode();
        }
        s sVar = this.f31986c;
        if (sVar != null) {
            hashCode ^= sVar.hashCode();
        }
        return hashCode ^ this.f31988e.hashCode();
    }

    @Override // nc.s
    boolean u(s sVar) {
        s sVar2;
        k kVar;
        n nVar;
        if (!(sVar instanceof h)) {
            return false;
        }
        if (this == sVar) {
            return true;
        }
        h hVar = (h) sVar;
        n nVar2 = this.f31984a;
        if (nVar2 != null && ((nVar = hVar.f31984a) == null || !nVar.x(nVar2))) {
            return false;
        }
        k kVar2 = this.f31985b;
        if (kVar2 != null && ((kVar = hVar.f31985b) == null || !kVar.x(kVar2))) {
            return false;
        }
        s sVar3 = this.f31986c;
        if (sVar3 == null || ((sVar2 = hVar.f31986c) != null && sVar2.x(sVar3))) {
            return this.f31988e.x(hVar.f31988e);
        }
        return false;
    }

    @Override // nc.s
    boolean z() {
        return true;
    }

    public h(n nVar, k kVar, s sVar, int i10, s sVar2) {
        E(nVar);
        J(kVar);
        D(sVar);
        H(i10);
        I(sVar2.m());
    }
}
