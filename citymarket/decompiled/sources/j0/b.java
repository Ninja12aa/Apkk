package j0;

import aa.k;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;

/* loaded from: classes.dex */
public final class b implements j0.b {

    /* renamed from: a, reason: collision with root package name */
    private final f[] f29489a;

    public b(f... fVarArr) {
        k.f(fVarArr, "initializers");
        this.f29489a = fVarArr;
    }

    @Override // androidx.lifecycle.j0.b
    public /* synthetic */ i0 create(Class cls) {
        return k0.a(this, cls);
    }

    @Override // androidx.lifecycle.j0.b
    public i0 create(Class cls, a aVar) {
        k.f(cls, "modelClass");
        k.f(aVar, "extras");
        i0 i0Var = null;
        for (f fVar : this.f29489a) {
            if (k.a(fVar.a(), cls)) {
                Object j10 = fVar.b().j(aVar);
                i0Var = j10 instanceof i0 ? (i0) j10 : null;
            }
        }
        if (i0Var != null) {
            return i0Var;
        }
        throw new IllegalArgumentException("No initializer set for given class " + cls.getName());
    }
}
