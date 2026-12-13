package d5;

/* loaded from: classes.dex */
public final class j extends k {
    @Override // d5.i
    public final boolean d() {
        return true;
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
        return new j(obj, obj2, iVar, iVar2);
    }

    @Override // d5.k
    public final int n() {
        return 1;
    }

    @Override // d5.i
    public final int size() {
        return this.f11456d.size() + this.f11455c.size() + 1;
    }
}
