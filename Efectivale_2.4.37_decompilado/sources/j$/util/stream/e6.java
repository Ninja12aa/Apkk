package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class e6 extends f1 implements q8 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12611s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e6(a aVar, int i6, int i7) {
        super(aVar, i6);
        this.f12611s = i7;
    }

    @Override // j$.util.stream.a
    public j$.util.i1 N0(a aVar, j$.util.i1 i1Var) {
        switch (this.f12611s) {
            case 1:
                if (z6.ORDERED.k(aVar.f12535m)) {
                    return M0(aVar, i1Var, new f2(16)).spliterator();
                }
                return new w8((j$.util.c1) aVar.G0(i1Var), 1);
            case 2:
                if (z6.ORDERED.k(aVar.f12535m)) {
                    return M0(aVar, i1Var, new f2(17)).spliterator();
                }
                return new w8((j$.util.c1) aVar.G0(i1Var), 0);
            default:
                return super.N0(aVar, i1Var);
        }
    }

    @Override // j$.util.stream.a
    public final e2 M0(u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        switch (this.f12611s) {
            case 0:
                if (z6.SORTED.k(((a) u3Var).f12535m)) {
                    return u3Var.k0(i1Var, false, intFunction);
                }
                long[] jArr = (long[]) ((c2) u3Var.k0(i1Var, true, intFunction)).b();
                Arrays.sort(jArr);
                return new j3(jArr);
            case 1:
                return (e2) new t8(this, u3Var, i1Var, intFunction).invoke();
            default:
                return (e2) new s8(this, u3Var, i1Var, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        switch (this.f12611s) {
            case 0:
                Objects.requireNonNull(k5Var);
                if (z6.SORTED.k(i6)) {
                    return k5Var;
                }
                return z6.SIZED.k(i6) ? new f5(k5Var) : new f5(k5Var);
            case 1:
                return new m8(this, k5Var);
            default:
                return new n8(this, k5Var, false);
        }
    }

    @Override // j$.util.stream.q8
    public r8 i(w1 w1Var, boolean z6) {
        return new n8(this, w1Var, z6);
    }
}
