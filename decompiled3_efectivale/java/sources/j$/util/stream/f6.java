package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class f6 extends a5 {

    /* renamed from: s, reason: collision with root package name */
    public final boolean f12620s;

    /* renamed from: t, reason: collision with root package name */
    public final Comparator f12621t;

    public f6(c5 c5Var) {
        super(c5Var, z6.f12913q | z6.f12911o);
        this.f12620s = true;
        this.f12621t = j$.util.g.INSTANCE;
    }

    public f6(c5 c5Var, Comparator comparator) {
        super(c5Var, z6.f12913q | z6.f12912p);
        this.f12620s = false;
        this.f12621t = (Comparator) Objects.requireNonNull(comparator);
    }

    @Override // j$.util.stream.a
    public final k5 P0(int i6, k5 k5Var) {
        Objects.requireNonNull(k5Var);
        if (z6.SORTED.k(i6) && this.f12620s) {
            return k5Var;
        }
        if (z6.SIZED.k(i6)) {
            return new y5(k5Var, this.f12621t);
        }
        return new y5(k5Var, this.f12621t);
    }

    @Override // j$.util.stream.a
    public final e2 M0(u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        if (z6.SORTED.k(((a) u3Var).f12532m) && this.f12620s) {
            return u3Var.k0(i1Var, false, intFunction);
        }
        Object[] m6 = u3Var.k0(i1Var, true, intFunction).m(intFunction);
        Arrays.sort(m6, this.f12621t);
        return new i2(m6);
    }
}
