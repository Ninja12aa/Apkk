package j$.util.stream;

import j$.util.C1205c;
import j$.util.C1207e;
import j$.util.C1209g;
import j$.util.C1218p;
import j$.util.InterfaceC1220s;
import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.y0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1341y0 extends AbstractC1231c implements B0 {
    @Override // j$.util.stream.B0
    public final C1209g findAny() {
        return (C1209g) P(P.f11015d);
    }

    @Override // j$.util.stream.B0
    public final C1209g findFirst() {
        return (C1209g) P(P.f11014c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.B0, j$.util.stream.c] */
    @Override // j$.util.stream.B0
    public final B0 sorted() {
        return new AbstractC1231c(this, EnumC1324u3.f11292q | EnumC1324u3.f11290o);
    }

    public void forEach(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        P(new W(longConsumer, false));
    }

    public void forEachOrdered(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        P(new W(longConsumer, true));
    }

    public static j$.util.B b0(Spliterator spliterator) {
        if (spliterator instanceof j$.util.B) {
            return (j$.util.B) spliterator;
        }
        if (d4.f11143a) {
            d4.a(AbstractC1231c.class, "using LongStream.adapt(Spliterator<Long> s)");
            throw null;
        }
        throw new UnsupportedOperationException("LongStream.adapt(Spliterator<Long> s)");
    }

    @Override // j$.util.stream.AbstractC1231c
    public final EnumC1329v3 T() {
        return EnumC1329v3.LONG_VALUE;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 R(AbstractC1231c abstractC1231c, Spliterator spliterator, boolean z3, IntFunction intFunction) {
        return N1.m(abstractC1231c, spliterator, z3);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final Spliterator a0(AbstractC1231c abstractC1231c, Supplier supplier, boolean z3) {
        return new AbstractC1334w3(abstractC1231c, supplier, z3);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final boolean S(Spliterator spliterator, D2 d22) {
        LongConsumer c1218p;
        boolean h6;
        j$.util.B b02 = b0(spliterator);
        if (d22 instanceof LongConsumer) {
            c1218p = (LongConsumer) d22;
        } else {
            if (d4.f11143a) {
                d4.a(AbstractC1231c.class, "using LongStream.adapt(Sink<Long> s)");
                throw null;
            }
            Objects.requireNonNull(d22);
            c1218p = new C1218p(d22);
        }
        do {
            h6 = d22.h();
            if (h6) {
                break;
            }
        } while (b02.tryAdvance(c1218p));
        return h6;
    }

    @Override // j$.util.stream.N1
    public final O0 I(long j, IntFunction intFunction) {
        return N1.B(j);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final InterfaceC1220s iterator() {
        return new j$.util.I(spliterator());
    }

    @Override // j$.util.stream.AbstractC1231c, j$.util.stream.InterfaceC1261i
    public final j$.util.B spliterator() {
        return b0(super.spliterator());
    }

    @Override // j$.util.stream.B0
    public final K asDoubleStream() {
        return new D(this, EnumC1324u3.f11289n, 2);
    }

    @Override // j$.util.stream.B0
    public final InterfaceC1309r3 boxed() {
        return new C1340y(this, 0, new C1306r0(0), 2);
    }

    @Override // j$.util.stream.B0
    public final B0 map(LongUnaryOperator longUnaryOperator) {
        Objects.requireNonNull(longUnaryOperator);
        return new B(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, longUnaryOperator, 2);
    }

    @Override // j$.util.stream.B0
    public final InterfaceC1309r3 mapToObj(LongFunction longFunction) {
        Objects.requireNonNull(longFunction);
        return new C1340y(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, longFunction, 2);
    }

    @Override // j$.util.stream.B0
    public final IntStream mapToInt(LongToIntFunction longToIntFunction) {
        Objects.requireNonNull(longToIntFunction);
        return new A(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, longToIntFunction, 5);
    }

    @Override // j$.util.stream.B0
    public final K mapToDouble(LongToDoubleFunction longToDoubleFunction) {
        Objects.requireNonNull(longToDoubleFunction);
        return new C1345z(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, longToDoubleFunction, 5);
    }

    @Override // j$.util.stream.B0
    public final B0 flatMap(LongFunction longFunction) {
        Objects.requireNonNull(longFunction);
        return new B(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n | EnumC1324u3.f11295t, longFunction, 3);
    }

    @Override // j$.util.stream.B0
    public final B0 filter(LongPredicate longPredicate) {
        Objects.requireNonNull(longPredicate);
        return new B(this, EnumC1324u3.f11295t, longPredicate, 4);
    }

    @Override // j$.util.stream.B0
    public final B0 peek(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        return new B(this, longConsumer);
    }

    @Override // j$.util.stream.B0
    public final B0 limit(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(Long.toString(j));
        }
        return N1.H(this, 0L, j);
    }

    @Override // j$.util.stream.B0
    public final B0 skip(long j) {
        if (j >= 0) {
            return j == 0 ? this : N1.H(this, j, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.B0
    public final B0 takeWhile(LongPredicate longPredicate) {
        int i6 = y4.f11338a;
        Objects.requireNonNull(longPredicate);
        return new k4(this, y4.f11338a, longPredicate, 0);
    }

    @Override // j$.util.stream.B0
    public final B0 dropWhile(LongPredicate longPredicate) {
        int i6 = y4.f11338a;
        Objects.requireNonNull(longPredicate);
        return new k4(this, y4.f11339b, longPredicate, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.function.ToLongFunction] */
    @Override // j$.util.stream.B0
    public final B0 distinct() {
        return ((AbstractC1328v2) boxed()).distinct().mapToLong(new Object());
    }

    @Override // j$.util.stream.B0
    public final long sum() {
        return reduce(0L, new C1297p0(2));
    }

    @Override // j$.util.stream.B0
    public final C1209g min() {
        return reduce(new C1297p0(0));
    }

    @Override // j$.util.stream.B0
    public final C1209g max() {
        return reduce(new C1297p0(1));
    }

    @Override // j$.util.stream.B0
    public final C1207e average() {
        long j = ((long[]) collect(new C1276l(11), new C1292o0(1), new C1291o(8)))[0];
        return j > 0 ? new C1207e(r0[1] / j) : C1207e.f10881c;
    }

    @Override // j$.util.stream.B0
    public final long reduce(long j, LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return ((Long) P(new O1(EnumC1329v3.LONG_VALUE, longBinaryOperator, j))).longValue();
    }

    @Override // j$.util.stream.B0
    public final C1205c summaryStatistics() {
        return (C1205c) collect(new C1276l(2), new C1292o0(0), new C1291o(7));
    }

    @Override // j$.util.stream.B0
    public final Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C1330w c1330w = new C1330w(biConsumer, 2);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objLongConsumer);
        return P(new S1(EnumC1329v3.LONG_VALUE, c1330w, objLongConsumer, supplier, 0));
    }

    @Override // j$.util.stream.B0
    public final boolean anyMatch(LongPredicate longPredicate) {
        return ((Boolean) P(N1.G(I0.ANY, longPredicate))).booleanValue();
    }

    @Override // j$.util.stream.B0
    public final boolean allMatch(LongPredicate longPredicate) {
        return ((Boolean) P(N1.G(I0.ALL, longPredicate))).booleanValue();
    }

    @Override // j$.util.stream.B0
    public final C1209g reduce(LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return (C1209g) P(new Q1(EnumC1329v3.LONG_VALUE, longBinaryOperator, 0));
    }

    @Override // j$.util.stream.B0
    public final boolean noneMatch(LongPredicate longPredicate) {
        return ((Boolean) P(N1.G(I0.NONE, longPredicate))).booleanValue();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final InterfaceC1261i unordered() {
        return !EnumC1324u3.ORDERED.I(this.f11123m) ? this : new C1252g0(this, EnumC1324u3.f11293r, 1);
    }

    @Override // j$.util.stream.B0
    public final long[] toArray() {
        return (long[]) N1.y((U0) Q(new C1226b(5))).e();
    }

    @Override // j$.util.stream.B0
    public final long count() {
        return ((Long) P(new U1(0))).longValue();
    }
}
