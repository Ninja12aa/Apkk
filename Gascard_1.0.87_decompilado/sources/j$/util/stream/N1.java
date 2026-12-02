package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.DoublePredicate;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public abstract class N1 implements b4 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1303q1 f10997a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final C1293o1 f10998b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final C1298p1 f10999c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final C1288n1 f11000d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f11001e = new int[0];

    /* renamed from: f, reason: collision with root package name */
    public static final long[] f11002f = new long[0];

    /* renamed from: g, reason: collision with root package name */
    public static final double[] f11003g = new double[0];

    public abstract O0 I(long j, IntFunction intFunction);

    public abstract InterfaceC1264i2 L();

    public abstract D2 M(Spliterator spliterator, D2 d22);

    public abstract D2 N(D2 d22);

    public abstract Spliterator O(Spliterator spliterator);

    public abstract void o(Spliterator spliterator, D2 d22);

    public abstract boolean p(Spliterator spliterator, D2 d22);

    public abstract W0 s(Spliterator spliterator, boolean z3, IntFunction intFunction);

    public abstract long t(Spliterator spliterator);

    public static long f(long j, long j6, long j7) {
        if (j >= 0) {
            return Math.max(-1L, Math.min(j - j6, j7));
        }
        return -1L;
    }

    public static long i(long j, long j6) {
        long j7 = j6 >= 0 ? j + j6 : Long.MAX_VALUE;
        if (j7 >= 0) {
            return j7;
        }
        return Long.MAX_VALUE;
    }

    public static Spliterator g(EnumC1329v3 enumC1329v3, Spliterator spliterator, long j, long j6) {
        long i6 = i(j, j6);
        int i7 = M2.f10994a[enumC1329v3.ordinal()];
        if (i7 == 1) {
            return new P3(spliterator, j, i6);
        }
        if (i7 == 2) {
            return new O3((j$.util.y) spliterator, j, i6);
        }
        if (i7 == 3) {
            return new O3((j$.util.B) spliterator, j, i6);
        }
        if (i7 != 4) {
            throw new IllegalStateException("Unknown shape " + enumC1329v3);
        }
        return new O3((InterfaceC1352v) spliterator, j, i6);
    }

    public static j$.time.format.u J(I0 i02, Predicate predicate) {
        Objects.requireNonNull(predicate);
        Objects.requireNonNull(i02);
        return new j$.time.format.u(EnumC1329v3.REFERENCE, i02, new C0(i02, predicate, 3));
    }

    public static AbstractC1307r1 r(EnumC1329v3 enumC1329v3) {
        int i6 = X0.f11065a[enumC1329v3.ordinal()];
        if (i6 == 1) {
            return f10997a;
        }
        if (i6 == 2) {
            return f10998b;
        }
        if (i6 == 3) {
            return f10999c;
        }
        if (i6 == 4) {
            return f11000d;
        }
        throw new IllegalStateException("Unknown shape " + enumC1329v3);
    }

    public static j$.time.format.u E(I0 i02, IntPredicate intPredicate) {
        Objects.requireNonNull(intPredicate);
        Objects.requireNonNull(i02);
        return new j$.time.format.u(EnumC1329v3.INT_VALUE, i02, new C0(i02, intPredicate, 1));
    }

    public static F2 K(AbstractC1328v2 abstractC1328v2, long j, long j6) {
        if (j < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j);
        }
        return new F2(abstractC1328v2, u(j6), j, j6);
    }

    public static Y0 n(EnumC1329v3 enumC1329v3, W0 w02, W0 w03) {
        int i6 = X0.f11065a[enumC1329v3.ordinal()];
        if (i6 == 1) {
            return new Y0(w02, w03);
        }
        if (i6 == 2) {
            return new Y0((S0) w02, (S0) w03);
        }
        if (i6 == 3) {
            return new Y0((U0) w02, (U0) w03);
        }
        if (i6 != 4) {
            throw new IllegalStateException("Unknown shape " + enumC1329v3);
        }
        return new Y0((Q0) w02, (Q0) w03);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.j0, j$.util.stream.c] */
    public static C1267j0 A(j$.util.y yVar, boolean z3) {
        return new AbstractC1231c(yVar, EnumC1324u3.F(yVar), z3);
    }

    public static j$.time.format.u G(I0 i02, LongPredicate longPredicate) {
        Objects.requireNonNull(longPredicate);
        Objects.requireNonNull(i02);
        return new j$.time.format.u(EnumC1329v3.LONG_VALUE, i02, new C0(i02, longPredicate, 0));
    }

    public static j$.time.format.u C(I0 i02, DoublePredicate doublePredicate) {
        Objects.requireNonNull(doublePredicate);
        Objects.requireNonNull(i02);
        return new j$.time.format.u(EnumC1329v3.DOUBLE_VALUE, i02, new C0(i02, doublePredicate, 2));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.Z0, j$.util.stream.O0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j$.util.stream.o3, j$.util.stream.O0] */
    public static O0 h(long j, IntFunction intFunction) {
        if (j >= 0 && j < 2147483639) {
            return new Z0(j, intFunction);
        }
        return new C1295o3();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.M0, j$.util.stream.t1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j$.util.stream.M0, j$.util.stream.n3] */
    public static M0 z(long j) {
        if (j < 0 || j >= 2147483639) {
            return new AbstractC1290n3();
        }
        return new C1317t1(j);
    }

    public static H2 F(AbstractC1282m0 abstractC1282m0, long j, long j6) {
        if (j < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j);
        }
        return new H2(abstractC1282m0, u(j6), j, j6);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.N0, j$.util.stream.C1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j$.util.stream.N0, j$.util.stream.n3] */
    public static N0 B(long j) {
        if (j < 0 || j >= 2147483639) {
            return new AbstractC1290n3();
        }
        return new C1(j);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.k1, j$.util.stream.L0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [j$.util.stream.L0, j$.util.stream.n3] */
    public static L0 q(long j) {
        if (j < 0 || j >= 2147483639) {
            return new AbstractC1290n3();
        }
        return new C1273k1(j);
    }

    public static W0 j(N1 n12, Spliterator spliterator, boolean z3, final IntFunction intFunction) {
        long t6 = n12.t(spliterator);
        if (t6 < 0 || !spliterator.hasCharacteristics(16384)) {
            W0 w02 = (W0) new C1243e1(n12, spliterator, new LongFunction() { // from class: j$.util.stream.d1
                @Override // java.util.function.LongFunction
                public final Object apply(long j) {
                    return N1.h(j, intFunction);
                }
            }, new C1228b1(3)).invoke();
            return z3 ? v(w02, intFunction) : w02;
        }
        if (t6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) t6);
        new I1(spliterator, n12, objArr).invoke();
        return new Z0(objArr);
    }

    public static J2 H(AbstractC1341y0 abstractC1341y0, long j, long j6) {
        if (j < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j);
        }
        return new J2(abstractC1341y0, u(j6), j, j6);
    }

    public static S0 l(N1 n12, Spliterator spliterator, boolean z3) {
        long t6 = n12.t(spliterator);
        if (t6 < 0 || !spliterator.hasCharacteristics(16384)) {
            S0 s02 = (S0) new C1243e1(n12, spliterator, new C1306r0(2), new C1228b1(1)).invoke();
            return z3 ? x(s02) : s02;
        }
        if (t6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        int[] iArr = new int[(int) t6];
        new G1(spliterator, n12, iArr).invoke();
        return new C1317t1(iArr);
    }

    public static U0 m(N1 n12, Spliterator spliterator, boolean z3) {
        long t6 = n12.t(spliterator);
        if (t6 < 0 || !spliterator.hasCharacteristics(16384)) {
            U0 u02 = (U0) new C1243e1(n12, spliterator, new C1306r0(3), new C1228b1(2)).invoke();
            return z3 ? y(u02) : u02;
        }
        if (t6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        long[] jArr = new long[(int) t6];
        new H1(spliterator, n12, jArr).invoke();
        return new C1(jArr);
    }

    public static Q0 k(N1 n12, Spliterator spliterator, boolean z3) {
        long t6 = n12.t(spliterator);
        if (t6 < 0 || !spliterator.hasCharacteristics(16384)) {
            Q0 q02 = (Q0) new C1243e1(n12, spliterator, new C1306r0(1), new C1228b1(0)).invoke();
            return z3 ? w(q02) : q02;
        }
        if (t6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        double[] dArr = new double[(int) t6];
        new F1(spliterator, n12, dArr).invoke();
        return new C1273k1(dArr);
    }

    public static L2 D(H h6, long j, long j6) {
        if (j < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j);
        }
        return new L2(h6, u(j6), j, j6);
    }

    public static W0 v(W0 w02, IntFunction intFunction) {
        if (w02.o() <= 0) {
            return w02;
        }
        long count = w02.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) count);
        new M1(w02, objArr, 1).invoke();
        return new Z0(objArr);
    }

    public static S0 x(S0 s02) {
        if (s02.o() <= 0) {
            return s02;
        }
        long count = s02.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        int[] iArr = new int[(int) count];
        new M1(s02, iArr, 0).invoke();
        return new C1317t1(iArr);
    }

    public static U0 y(U0 u02) {
        if (u02.o() <= 0) {
            return u02;
        }
        long count = u02.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        long[] jArr = new long[(int) count];
        new M1(u02, jArr, 0).invoke();
        return new C1(jArr);
    }

    public static int u(long j) {
        return (j != -1 ? EnumC1324u3.f11296u : 0) | EnumC1324u3.f11295t;
    }

    public static Q0 w(Q0 q02) {
        if (q02.o() <= 0) {
            return q02;
        }
        long count = q02.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        double[] dArr = new double[(int) count];
        new M1(q02, dArr, 0).invoke();
        return new C1273k1(dArr);
    }

    @Override // j$.util.stream.b4
    public Object a(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        InterfaceC1264i2 L3 = L();
        abstractC1231c.M(spliterator, L3);
        return L3.get();
    }

    @Override // j$.util.stream.b4
    public Object d(N1 n12, Spliterator spliterator) {
        return ((InterfaceC1264i2) new C1299p2(this, n12, spliterator).invoke()).get();
    }
}
