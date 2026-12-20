package x2;

import android.content.Intent;

/* loaded from: classes.dex */
class s extends z {
    s(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
    }

    @Override // x2.z
    protected boolean S() {
        return T(u3.g0.f34456a.get().A().b(this.f36032k));
    }

    @Override // x2.b
    public boolean d() {
        if (!b0()) {
            return false;
        }
        this.f36032k = j0();
        return V();
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        return (i) Q(i10, i11, intent).first;
    }
}
