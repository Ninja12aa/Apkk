package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class d6 extends x0 implements q8 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12603s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d6(a aVar, int i6, int i7) {
        super(aVar, i6);
        this.f12603s = i7;
    }

    @Override // j$.util.stream.a
    public j$.util.i1 N0(a aVar, j$.util.i1 i1Var) {
        switch (this.f12603s) {
            case 1:
                if (z6.ORDERED.k(aVar.f12535m)) {
                    return M0(aVar, i1Var, new f2(14)).spliterator();
                }
                return new v8((j$.util.z0) aVar.G0(i1Var), 1);
            case 2:
                if (z6.ORDERED.k(aVar.f12535m)) {
                    return M0(aVar, i1Var, new f2(15)).spliterator();
                }
                return new v8((j$.util.z0) aVar.G0(i1Var), 0);
            default:
                return super.N0(aVar, i1Var);
        }
    }

    @Override // j$.util.stream.a
    public final e2 M0(u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        switch (this.f12603s) {
            case 0:
                if (z6.SORTED.k(((a) u3Var).f12535m)) {
                    return u3Var.k0(i1Var, false, intFunction);
                }
                int[] iArr = (int[]) ((a2) u3Var.k0(i1Var, true, intFunction)).b();
                Arrays.sort(iArr);
                return new a3(iArr);
            case 1:
                return (e2) new t8(this, u3Var, i1Var, intFunction).invoke();
            default:
                return (e2) new s8(this, u3Var, i1Var, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        switch (this.f12603s) {
            case 0:
                Objects.requireNonNull(k5Var);
                if (z6.SORTED.k(i6)) {
                    return k5Var;
                }
                return z6.SIZED.k(i6) ? new e5(k5Var) : new e5(k5Var);
            case 1:
                return new k8(this, k5Var);
            default:
                return new l8(this, k5Var, false);
        }
    }

    @Override // j$.util.stream.q8
    public r8 i(w1 w1Var, boolean z6) {
        return new l8(this, w1Var, z6);
    }
}
