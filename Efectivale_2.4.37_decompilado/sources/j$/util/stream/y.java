package j$.util.stream;

import j$.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public abstract class y extends a implements b0 {
    @Override // j$.util.stream.b0
    public final j$.util.d0 findAny() {
        return (j$.util.d0) H0(d0.f12597d);
    }

    @Override // j$.util.stream.b0
    public final j$.util.d0 findFirst() {
        return (j$.util.d0) H0(d0.f12596c);
    }

    @Override // j$.util.stream.b0
    public final b0 sorted() {
        return new c6(this, z6.f12916q | z6.f12914o, 0);
    }

    public static j$.util.w0 T0(j$.util.i1 i1Var) {
        if (i1Var instanceof j$.util.w0) {
            return (j$.util.w0) i1Var;
        }
        if (h8.f12648a) {
            h8.a(a.class, "using DoubleStream.adapt(Spliterator<Double> s)");
            throw null;
        }
        throw new UnsupportedOperationException("DoubleStream.adapt(Spliterator<Double> s)");
    }

    public void forEach(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        H0(new l0(doubleConsumer, false));
    }

    public void forEachOrdered(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        H0(new l0(doubleConsumer, true));
    }

    @Override // j$.util.stream.a
    public final a7 L0() {
        return a7.DOUBLE_VALUE;
    }

    @Override // j$.util.stream.a
    public final e2 J0(a aVar, j$.util.i1 i1Var, boolean z6, IntFunction intFunction) {
        return u3.c0(aVar, i1Var, z6);
    }

    @Override // j$.util.stream.a
    public final j$.util.i1 S0(a aVar, Supplier supplier, boolean z6) {
        return new b7(aVar, supplier, z6);
    }

    @Override // j$.util.stream.a
    public final boolean K0(j$.util.i1 i1Var, k5 k5Var) {
        DoubleConsumer g0Var;
        boolean e6;
        j$.util.w0 T0 = T0(i1Var);
        if (k5Var instanceof DoubleConsumer) {
            g0Var = (DoubleConsumer) k5Var;
        } else {
            if (h8.f12648a) {
                h8.a(a.class, "using DoubleStream.adapt(Sink<Double> s)");
                throw null;
            }
            Objects.requireNonNull(k5Var);
            g0Var = new j$.util.g0(k5Var, 1);
        }
        do {
            e6 = k5Var.e();
            if (e6) {
                break;
            }
        } while (T0.tryAdvance(g0Var));
        return e6;
    }

    @Override // j$.util.stream.u3
    public final w1 A0(long j6, IntFunction intFunction) {
        return u3.i0(j6);
    }

    @Override // j$.util.stream.g
    public final j$.util.j0 iterator() {
        j$.util.w0 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.m1(spliterator);
    }

    @Override // j$.util.stream.a, j$.util.stream.g
    public final j$.util.w0 spliterator() {
        return T0(super.spliterator());
    }

    @Override // j$.util.stream.b0
    public final x6 boxed() {
        return new p(this, 0, new j$.time.format.a(22), 0);
    }

    @Override // j$.util.stream.b0
    public final b0 e() {
        Objects.requireNonNull(null);
        return new q(this, z6.f12915p | z6.f12913n, 0);
    }

    @Override // j$.util.stream.b0
    public final x6 mapToObj(DoubleFunction doubleFunction) {
        Objects.requireNonNull(doubleFunction);
        return new p(this, z6.f12915p | z6.f12913n, doubleFunction, 0);
    }

    @Override // j$.util.stream.b0
    public final IntStream A() {
        Objects.requireNonNull(null);
        return new r(this, z6.f12915p | z6.f12913n, 0);
    }

    @Override // j$.util.stream.b0
    public final k1 v() {
        Objects.requireNonNull(null);
        return new s(this, z6.f12915p | z6.f12913n, 0);
    }

    @Override // j$.util.stream.b0
    public final b0 d(j$.util.r rVar) {
        Objects.requireNonNull(rVar);
        return new u(this, z6.f12915p | z6.f12913n | z6.f12919t, rVar, 0);
    }

    @Override // j$.util.stream.b0
    public final b0 b() {
        Objects.requireNonNull(null);
        return new q(this, z6.f12919t, 2);
    }

    @Override // j$.util.stream.b0
    public final b0 peek(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        return new u(this, doubleConsumer);
    }

    @Override // j$.util.stream.b0
    public final b0 limit(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException(Long.toString(j6));
        }
        return u3.v0(this, 0L, j6);
    }

    @Override // j$.util.stream.b0
    public final b0 skip(long j6) {
        if (j6 >= 0) {
            return j6 == 0 ? this : u3.v0(this, j6, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j6));
    }

    @Override // j$.util.stream.b0
    public final b0 a() {
        int i6 = z8.f12928a;
        Objects.requireNonNull(null);
        return new c6(this, z8.f12928a, 1);
    }

    @Override // j$.util.stream.b0
    public final b0 c() {
        int i6 = z8.f12928a;
        Objects.requireNonNull(null);
        return new c6(this, z8.f12929b, 2);
    }

    @Override // j$.util.stream.b0
    public final b0 distinct() {
        return ((c5) boxed()).distinct().mapToDouble(new j$.time.format.a(23));
    }

    @Override // j$.util.stream.b0
    public final double sum() {
        double[] dArr = (double[]) collect(new j$.time.format.a(26), new j$.time.format.a(27), new j$.time.format.a(15));
        int i6 = j.f12671a;
        double d6 = dArr[0] + dArr[1];
        double d7 = dArr[dArr.length - 1];
        return (Double.isNaN(d6) && Double.isInfinite(d7)) ? d7 : d6;
    }

    @Override // j$.util.stream.b0
    public final j$.util.d0 min() {
        return reduce(new j$.time.format.a(16));
    }

    @Override // j$.util.stream.b0
    public final j$.util.d0 max() {
        return reduce(new j$.time.format.a(25));
    }

    @Override // j$.util.stream.b0
    public final j$.util.d0 average() {
        double[] dArr = (double[]) collect(new j$.time.format.a(17), new j$.time.format.a(18), new j$.time.format.a(19));
        if (dArr[2] <= 0.0d) {
            return j$.util.d0.f12447c;
        }
        int i6 = j.f12671a;
        double d6 = dArr[0] + dArr[1];
        double d7 = dArr[dArr.length - 1];
        if (Double.isNaN(d6) && Double.isInfinite(d7)) {
            d6 = d7;
        }
        return new j$.util.d0(d6 / dArr[2]);
    }

    @Override // j$.util.stream.b0
    public final j$.util.y summaryStatistics() {
        return (j$.util.y) collect(new j$.time.format.a(9), new j$.time.format.a(20), new j$.time.format.a(21));
    }

    @Override // j$.util.stream.b0
    public final Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        n nVar = new n(biConsumer, 0);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objDoubleConsumer);
        Objects.requireNonNull(nVar);
        return H0(new z3(a7.DOUBLE_VALUE, nVar, objDoubleConsumer, supplier, 1));
    }

    @Override // j$.util.stream.b0
    public final boolean p() {
        return ((Boolean) H0(u3.u0(r1.ANY))).booleanValue();
    }

    @Override // j$.util.stream.b0
    public final boolean u() {
        return ((Boolean) H0(u3.u0(r1.ALL))).booleanValue();
    }

    @Override // j$.util.stream.b0
    public final boolean C() {
        return ((Boolean) H0(u3.u0(r1.NONE))).booleanValue();
    }

    @Override // j$.util.stream.b0
    public final double[] toArray() {
        return (double[]) u3.o0((y1) I0(new j$.time.format.a(24))).b();
    }

    @Override // j$.util.stream.b0
    public final double reduce(double d6, DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return ((Double) H0(new d4(a7.DOUBLE_VALUE, doubleBinaryOperator, d6))).doubleValue();
    }

    @Override // j$.util.stream.b0
    public final j$.util.d0 reduce(DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return (j$.util.d0) H0(new x3(a7.DOUBLE_VALUE, doubleBinaryOperator, 1));
    }

    @Override // j$.util.stream.b0
    public final long count() {
        return ((Long) H0(new b4(1))).longValue();
    }
}
