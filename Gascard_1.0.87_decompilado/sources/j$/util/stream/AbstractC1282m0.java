package j$.util.stream;

import j$.util.C1204b;
import j$.util.C1207e;
import j$.util.C1208f;
import j$.util.C1214l;
import j$.util.InterfaceC1217o;
import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.m0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1282m0 extends AbstractC1231c implements IntStream {
    @Override // j$.util.stream.IntStream
    public final C1208f findAny() {
        return (C1208f) P(O.f11010d);
    }

    @Override // j$.util.stream.IntStream
    public final C1208f findFirst() {
        return (C1208f) P(O.f11009c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.IntStream, j$.util.stream.c] */
    @Override // j$.util.stream.IntStream
    public final IntStream sorted() {
        return new AbstractC1231c(this, EnumC1324u3.f11292q | EnumC1324u3.f11290o);
    }

    public void forEach(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        P(new V(intConsumer, false));
    }

    public void forEachOrdered(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        P(new V(intConsumer, true));
    }

    public static j$.util.y b0(Spliterator spliterator) {
        if (spliterator instanceof j$.util.y) {
            return (j$.util.y) spliterator;
        }
        if (d4.f11143a) {
            d4.a(AbstractC1231c.class, "using IntStream.adapt(Spliterator<Integer> s)");
            throw null;
        }
        throw new UnsupportedOperationException("IntStream.adapt(Spliterator<Integer> s)");
    }

    @Override // j$.util.stream.AbstractC1231c
    public final EnumC1329v3 T() {
        return EnumC1329v3.INT_VALUE;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 R(AbstractC1231c abstractC1231c, Spliterator spliterator, boolean z3, IntFunction intFunction) {
        return N1.l(abstractC1231c, spliterator, z3);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final Spliterator a0(AbstractC1231c abstractC1231c, Supplier supplier, boolean z3) {
        return new AbstractC1334w3(abstractC1231c, supplier, z3);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final boolean S(Spliterator spliterator, D2 d22) {
        IntConsumer c1214l;
        boolean h6;
        j$.util.y b02 = b0(spliterator);
        if (d22 instanceof IntConsumer) {
            c1214l = (IntConsumer) d22;
        } else {
            if (d4.f11143a) {
                d4.a(AbstractC1231c.class, "using IntStream.adapt(Sink<Integer> s)");
                throw null;
            }
            Objects.requireNonNull(d22);
            c1214l = new C1214l(d22);
        }
        do {
            h6 = d22.h();
            if (h6) {
                break;
            }
        } while (b02.tryAdvance(c1214l));
        return h6;
    }

    @Override // j$.util.stream.N1
    public final O0 I(long j, IntFunction intFunction) {
        return N1.z(j);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final InterfaceC1217o iterator() {
        return new j$.util.H(spliterator());
    }

    @Override // j$.util.stream.AbstractC1231c, j$.util.stream.InterfaceC1261i
    public final j$.util.y spliterator() {
        return b0(super.spliterator());
    }

    @Override // j$.util.stream.IntStream
    public final B0 asLongStream() {
        return new C1252g0(this, 0, 0);
    }

    @Override // j$.util.stream.IntStream
    public final K asDoubleStream() {
        return new D(this, 0, 1);
    }

    @Override // j$.util.stream.IntStream
    public final InterfaceC1309r3 boxed() {
        return new C1340y(this, 0, new C1226b(4), 1);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream map(IntUnaryOperator intUnaryOperator) {
        Objects.requireNonNull(intUnaryOperator);
        return new A(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, intUnaryOperator, 2);
    }

    @Override // j$.util.stream.IntStream
    public final InterfaceC1309r3 mapToObj(IntFunction intFunction) {
        Objects.requireNonNull(intFunction);
        return new C1340y(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, intFunction, 1);
    }

    @Override // j$.util.stream.IntStream
    public final B0 mapToLong(IntToLongFunction intToLongFunction) {
        Objects.requireNonNull(intToLongFunction);
        return new B(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, intToLongFunction, 1);
    }

    @Override // j$.util.stream.IntStream
    public final K mapToDouble(IntToDoubleFunction intToDoubleFunction) {
        Objects.requireNonNull(intToDoubleFunction);
        return new C1345z(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, intToDoubleFunction, 4);
    }

    @Override // j$.util.stream.IntStream
    public final int reduce(int i6, IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return ((Integer) P(new C1239d2(EnumC1329v3.INT_VALUE, intBinaryOperator, i6))).intValue();
    }

    @Override // j$.util.stream.IntStream
    public final IntStream flatMap(IntFunction intFunction) {
        Objects.requireNonNull(intFunction);
        return new A(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n | EnumC1324u3.f11295t, intFunction, 3);
    }

    @Override // j$.util.stream.IntStream
    public final C1208f reduce(IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return (C1208f) P(new Q1(EnumC1329v3.INT_VALUE, intBinaryOperator, 3));
    }

    @Override // j$.util.stream.IntStream
    public final IntStream filter(IntPredicate intPredicate) {
        Objects.requireNonNull(intPredicate);
        return new A(this, EnumC1324u3.f11295t, intPredicate, 4);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream peek(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        return new A(this, intConsumer);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream limit(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(Long.toString(j));
        }
        return N1.F(this, 0L, j);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream skip(long j) {
        if (j >= 0) {
            return j == 0 ? this : N1.F(this, j, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.IntStream
    public final IntStream takeWhile(IntPredicate intPredicate) {
        int i6 = y4.f11338a;
        Objects.requireNonNull(intPredicate);
        return new h4(this, y4.f11338a, intPredicate, 0);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream dropWhile(IntPredicate intPredicate) {
        int i6 = y4.f11338a;
        Objects.requireNonNull(intPredicate);
        return new h4(this, y4.f11339b, intPredicate, 1);
    }

    @Override // j$.util.stream.IntStream
    public final long count() {
        return ((Long) P(new U1(3))).longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.function.ToIntFunction, java.lang.Object] */
    @Override // j$.util.stream.IntStream
    public final IntStream distinct() {
        return ((AbstractC1328v2) boxed()).distinct().mapToInt(new Object());
    }

    @Override // j$.util.stream.IntStream
    public final int sum() {
        return reduce(0, new C1232c0(1));
    }

    @Override // j$.util.stream.IntStream
    public final C1208f min() {
        return reduce(new C1232c0(0));
    }

    @Override // j$.util.stream.IntStream
    public final C1208f max() {
        return reduce(new C1232c0(2));
    }

    @Override // j$.util.stream.IntStream
    public final C1207e average() {
        long j = ((long[]) collect(new C1276l(10), new C1237d0(1), new C1291o(6)))[0];
        return j > 0 ? new C1207e(r0[1] / j) : C1207e.f10881c;
    }

    @Override // j$.util.stream.IntStream
    public final C1204b summaryStatistics() {
        return (C1204b) collect(new C1276l(1), new C1237d0(0), new C1291o(5));
    }

    @Override // j$.util.stream.IntStream
    public final Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C1330w c1330w = new C1330w(biConsumer, 1);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objIntConsumer);
        return P(new S1(EnumC1329v3.INT_VALUE, c1330w, objIntConsumer, supplier, 4));
    }

    @Override // j$.util.stream.IntStream
    public final boolean anyMatch(IntPredicate intPredicate) {
        return ((Boolean) P(N1.E(I0.ANY, intPredicate))).booleanValue();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final InterfaceC1261i unordered() {
        return !EnumC1324u3.ORDERED.I(this.f11123m) ? this : new AbstractC1231c(this, EnumC1324u3.f11293r);
    }

    @Override // j$.util.stream.IntStream
    public final boolean allMatch(IntPredicate intPredicate) {
        return ((Boolean) P(N1.E(I0.ALL, intPredicate))).booleanValue();
    }

    @Override // j$.util.stream.IntStream
    public final boolean noneMatch(IntPredicate intPredicate) {
        return ((Boolean) P(N1.E(I0.NONE, intPredicate))).booleanValue();
    }

    @Override // j$.util.stream.IntStream
    public final int[] toArray() {
        return (int[]) N1.x((S0) Q(new C1226b(3))).e();
    }
}
