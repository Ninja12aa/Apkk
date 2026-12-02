package j$.util.stream;

import java.util.function.IntFunction;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public final class i8 extends a5 implements q8 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12669s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Predicate f12670t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i8(c5 c5Var, int i6, Predicate predicate, int i7) {
        super(c5Var, i6);
        this.f12669s = i7;
        this.f12670t = predicate;
    }

    @Override // j$.util.stream.a
    public final j$.util.i1 N0(a aVar, j$.util.i1 i1Var) {
        switch (this.f12669s) {
            case 0:
                if (z6.ORDERED.k(aVar.f12535m)) {
                    return M0(aVar, i1Var, new f2(0)).spliterator();
                }
                return new x8(aVar.G0(i1Var), this.f12670t, 1);
            default:
                if (z6.ORDERED.k(aVar.f12535m)) {
                    return M0(aVar, i1Var, new f2(0)).spliterator();
                }
                return new x8(aVar.G0(i1Var), this.f12670t, 0);
        }
    }

    @Override // j$.util.stream.a
    public final e2 M0(u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        switch (this.f12669s) {
            case 0:
                return (e2) new t8(this, u3Var, i1Var, intFunction).invoke();
            default:
                return (e2) new s8(this, u3Var, i1Var, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        switch (this.f12669s) {
            case 0:
                return new k(this, k5Var);
            default:
                return new j8(this, k5Var, false);
        }
    }

    @Override // j$.util.stream.q8
    public r8 i(w1 w1Var, boolean z6) {
        return new j8(this, w1Var, z6);
    }
}
