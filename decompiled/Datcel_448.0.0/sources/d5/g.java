package d5;

/* loaded from: classes.dex */
public final class g extends k {

    /* renamed from: e, reason: collision with root package name */
    public int f11451e;

    public g(Object obj, Object obj2, i iVar, i iVar2) {
        super(obj, obj2, iVar, iVar2);
        this.f11451e = -1;
    }

    @Override // d5.i
    public final boolean d() {
        return false;
    }

    @Override // d5.k
    public final k l(Object obj, Object obj2, i iVar, i iVar2) {
        if (obj == null) {
            obj = this.f11453a;
        }
        if (obj2 == null) {
            obj2 = this.f11454b;
        }
        if (iVar == null) {
            iVar = this.f11455c;
        }
        if (iVar2 == null) {
            iVar2 = this.f11456d;
        }
        return new g(obj, obj2, iVar, iVar2);
    }

    @Override // d5.k
    public final int n() {
        return 2;
    }

    @Override // d5.k
    public final void r(k kVar) {
        if (this.f11451e != -1) {
            throw new IllegalStateException("Can't set left after using size");
        }
        this.f11455c = kVar;
    }

    @Override // d5.i
    public final int size() {
        if (this.f11451e == -1) {
            this.f11451e = this.f11456d.size() + this.f11455c.size() + 1;
        }
        return this.f11451e;
    }
}
