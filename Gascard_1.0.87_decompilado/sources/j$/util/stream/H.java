package j$.util.stream;

import j$.util.C1203a;
import j$.util.C1207e;
import j$.util.C1210h;
import j$.util.InterfaceC1213k;
import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;
import java.util.function.DoubleUnaryOperator;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public abstract class H extends AbstractC1231c implements K {
    @Override // j$.util.stream.K
    public final C1207e findAny() {
        return (C1207e) P(N.f10996d);
    }

    @Override // j$.util.stream.K
    public final C1207e findFirst() {
        return (C1207e) P(N.f10995c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.K, j$.util.stream.c] */
    @Override // j$.util.stream.K
    public final K sorted() {
        return new AbstractC1231c(this, EnumC1324u3.f11292q | EnumC1324u3.f11290o);
    }

    public static InterfaceC1352v b0(Spliterator spliterator) {
        if (spliterator instanceof InterfaceC1352v) {
            return (InterfaceC1352v) spliterator;
        }
        if (d4.f11143a) {
            d4.a(AbstractC1231c.class, "using DoubleStream.adapt(Spliterator<Double> s)");
            throw null;
        }
        throw new UnsupportedOperationException("DoubleStream.adapt(Spliterator<Double> s)");
    }

    public void forEach(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        P(new U(doubleConsumer, false));
    }

    public void forEachOrdered(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        P(new U(doubleConsumer, true));
    }

    @Override // j$.util.stream.AbstractC1231c
    public final EnumC1329v3 T() {
        return EnumC1329v3.DOUBLE_VALUE;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 R(AbstractC1231c abstractC1231c, Spliterator spliterator, boolean z3, IntFunction intFunction) {
        return N1.k(abstractC1231c, spliterator, z3);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final Spliterator a0(AbstractC1231c abstractC1231c, Supplier supplier, boolean z3) {
        return new AbstractC1334w3(abstractC1231c, supplier, z3);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final boolean S(Spliterator spliterator, D2 d22) {
        DoubleConsumer c1210h;
        boolean h6;
        InterfaceC1352v b02 = b0(spliterator);
        if (d22 instanceof DoubleConsumer) {
            c1210h = (DoubleConsumer) d22;
        } else {
            if (d4.f11143a) {
                d4.a(AbstractC1231c.class, "using DoubleStream.adapt(Sink<Double> s)");
                throw null;
            }
            Objects.requireNonNull(d22);
            c1210h = new C1210h(d22);
        }
        do {
            h6 = d22.h();
            if (h6) {
                break;
            }
        } while (b02.tryAdvance(c1210h));
        return h6;
    }

    @Override // j$.util.stream.N1
    public final O0 I(long j, IntFunction intFunction) {
        return N1.q(j);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final InterfaceC1213k iterator() {
        return new j$.util.J(spliterator());
    }

    @Override // j$.util.stream.AbstractC1231c, j$.util.stream.InterfaceC1261i
    public final InterfaceC1352v spliterator() {
        return b0(super.spliterator());
    }

    @Override // j$.util.stream.K
    public final InterfaceC1309r3 boxed() {
        return new C1340y(this, 0, new Object(), 0);
    }

    @Override // j$.util.stream.K
    public final K map(DoubleUnaryOperator doubleUnaryOperator) {
        Objects.requireNonNull(doubleUnaryOperator);
        return new C1345z(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, doubleUnaryOperator, 0);
    }

    @Override // j$.util.stream.K
    public final InterfaceC1309r3 mapToObj(DoubleFunction doubleFunction) {
        Objects.requireNonNull(doubleFunction);
        return new C1340y(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, doubleFunction, 0);
    }

    @Override // j$.util.stream.K
    public final IntStream mapToInt(DoubleToIntFunction doubleToIntFunction) {
        Objects.requireNonNull(doubleToIntFunction);
        return new A(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, doubleToIntFunction, 0);
    }

    @Override // j$.util.stream.K
    public final B0 mapToLong(DoubleToLongFunction doubleToLongFunction) {
        Objects.requireNonNull(doubleToLongFunction);
        return new B(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, doubleToLongFunction, 0);
    }

    @Override // j$.util.stream.K
    public final K flatMap(DoubleFunction doubleFunction) {
        Objects.requireNonNull(doubleFunction);
        return new C1345z(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n | EnumC1324u3.f11295t, doubleFunction, 1);
    }

    @Override // j$.util.stream.K
    public final K filter(DoublePredicate doublePredicate) {
        Objects.requireNonNull(doublePredicate);
        return new C1345z(this, EnumC1324u3.f11295t, doublePredicate, 2);
    }

    @Override // j$.util.stream.K
    public final K peek(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        return new C1345z(this, doubleConsumer);
    }

    @Override // j$.util.stream.K
    public final K limit(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(Long.toString(j));
        }
        return N1.D(this, 0L, j);
    }

    @Override // j$.util.stream.K
    public final K skip(long j) {
        if (j >= 0) {
            return j == 0 ? this : N1.D(this, j, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.K
    public final K takeWhile(DoublePredicate doublePredicate) {
        int i6 = y4.f11338a;
        Objects.requireNonNull(doublePredicate);
        return new n4(this, y4.f11338a, doublePredicate, 0);
    }

    @Override // j$.util.stream.K
    public final K dropWhile(DoublePredicate doublePredicate) {
        int i6 = y4.f11338a;
        Objects.requireNonNull(doublePredicate);
        return new n4(this, y4.f11339b, doublePredicate, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.function.ToDoubleFunction, java.lang.Object] */
    @Override // j$.util.stream.K
    public final K distinct() {
        return ((AbstractC1328v2) boxed()).distinct().mapToDouble(new Object());
    }

    @Override // j$.util.stream.K
    public final double sum() {
        double[] dArr = (double[]) collect(new C1276l(5), new C1315t(2), new C1291o(2));
        int i6 = AbstractC1281m.f11217a;
        double d6 = dArr[0] + dArr[1];
        double d7 = dArr[dArr.length - 1];
        return (Double.isNaN(d6) && Double.isInfinite(d7)) ? d7 : d6;
    }

    @Override // j$.util.stream.K
    public final C1207e min() {
        return reduce(new C1310s(0));
    }

    @Override // j$.util.stream.K
    public final C1207e max() {
        return reduce(new C1310s(1));
    }

    @Override // j$.util.stream.K
    public final C1207e average() {
        double[] dArr = (double[]) collect(new C1276l(4), new C1315t(0), new C1291o(3));
        if (dArr[2] <= 0.0d) {
            return C1207e.f10881c;
        }
        int i6 = AbstractC1281m.f11217a;
        double d6 = dArr[0] + dArr[1];
        double d7 = dArr[dArr.length - 1];
        if (Double.isNaN(d6) && Double.isInfinite(d7)) {
            d6 = d7;
        }
        return new C1207e(d6 / dArr[2]);
    }

    @Override // j$.util.stream.K
    public final C1203a summaryStatistics() {
        return (C1203a) collect(new C1276l(0), new C1315t(1), new C1291o(4));
    }

    @Override // j$.util.stream.K
    public final Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C1330w c1330w = new C1330w(biConsumer, 0);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objDoubleConsumer);
        return P(new S1(EnumC1329v3.DOUBLE_VALUE, c1330w, objDoubleConsumer, supplier));
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final InterfaceC1261i unordered() {
        return !EnumC1324u3.ORDERED.I(this.f11123m) ? this : new D(this, EnumC1324u3.f11293r, 0);
    }

    @Override // j$.util.stream.K
    public final boolean anyMatch(DoublePredicate doublePredicate) {
        return ((Boolean) P(N1.C(I0.ANY, doublePredicate))).booleanValue();
    }

    @Override // j$.util.stream.K
    public final boolean allMatch(DoublePredicate doublePredicate) {
        return ((Boolean) P(N1.C(I0.ALL, doublePredicate))).booleanValue();
    }

    @Override // j$.util.stream.K
    public final boolean noneMatch(DoublePredicate doublePredicate) {
        return ((Boolean) P(N1.C(I0.NONE, doublePredicate))).booleanValue();
    }

    @Override // j$.util.stream.K
    public final double[] toArray() {
        return (double[]) N1.w((Q0) Q(new C1226b(1))).e();
    }

    @Override // j$.util.stream.K
    public final double reduce(double d6, DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return ((Double) P(new W1(EnumC1329v3.DOUBLE_VALUE, doubleBinaryOperator, d6))).doubleValue();
    }

    @Override // j$.util.stream.K
    public final C1207e reduce(DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return (C1207e) P(new Q1(EnumC1329v3.DOUBLE_VALUE, doubleBinaryOperator, 1));
    }

    @Override // j$.util.stream.K
    public final long count() {
        return ((Long) P(new U1(1))).longValue();
    }
}
