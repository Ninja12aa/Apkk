package j$.util.stream;

import j$.util.C1206d;
import j$.util.Spliterator;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* renamed from: j$.util.stream.v2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1328v2 extends AbstractC1231c implements InterfaceC1309r3 {
    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 sorted() {
        return new Y2(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.r3, j$.util.stream.c] */
    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 distinct() {
        return new AbstractC1231c(this, EnumC1324u3.f11288m | EnumC1324u3.f11295t);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final C1206d findAny() {
        return (C1206d) P(Q.f11022d);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final C1206d findFirst() {
        return (C1206d) P(Q.f11021c);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 sorted(Comparator comparator) {
        return new Y2(this, comparator);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(binaryOperator);
        return P(new S1(EnumC1329v3.REFERENCE, binaryOperator, biFunction, obj));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final Object reduce(Object obj, BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        return P(new S1(EnumC1329v3.REFERENCE, binaryOperator, binaryOperator, obj));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final void forEach(Consumer consumer) {
        Objects.requireNonNull(consumer);
        P(new X(consumer, false));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final void forEachOrdered(Consumer consumer) {
        Objects.requireNonNull(consumer);
        P(new X(consumer, true));
    }

    @Override // j$.util.stream.AbstractC1231c
    public final EnumC1329v3 T() {
        return EnumC1329v3.REFERENCE;
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final C1206d reduce(BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        return (C1206d) P(new Q1(EnumC1329v3.REFERENCE, binaryOperator, 2));
    }

    @Override // j$.util.stream.AbstractC1231c
    public final W0 R(AbstractC1231c abstractC1231c, Spliterator spliterator, boolean z3, IntFunction intFunction) {
        return N1.j(abstractC1231c, spliterator, z3, intFunction);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final Spliterator a0(AbstractC1231c abstractC1231c, Supplier supplier, boolean z3) {
        return new AbstractC1334w3(abstractC1231c, supplier, z3);
    }

    @Override // j$.util.stream.AbstractC1231c
    public final boolean S(Spliterator spliterator, D2 d22) {
        boolean h6;
        do {
            h6 = d22.h();
            if (h6) {
                break;
            }
        } while (spliterator.tryAdvance(d22));
        return h6;
    }

    @Override // j$.util.stream.N1
    public final O0 I(long j, IntFunction intFunction) {
        return N1.h(j, intFunction);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final Iterator iterator() {
        return new j$.util.G(spliterator());
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 filter(Predicate predicate) {
        Objects.requireNonNull(predicate);
        return new C1340y(this, EnumC1324u3.f11295t, predicate, 4);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 map(Function function) {
        Objects.requireNonNull(function);
        return new C1313s2(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, function, 0);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final IntStream mapToInt(ToIntFunction toIntFunction) {
        Objects.requireNonNull(toIntFunction);
        return new A(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, toIntFunction, 6);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(biConsumer);
        Objects.requireNonNull(biConsumer2);
        return P(new S1(EnumC1329v3.REFERENCE, biConsumer2, biConsumer, supplier, 3));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final B0 mapToLong(ToLongFunction toLongFunction) {
        Objects.requireNonNull(toLongFunction);
        return new B(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, toLongFunction, 7);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final K mapToDouble(ToDoubleFunction toDoubleFunction) {
        Objects.requireNonNull(toDoubleFunction);
        return new C1345z(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n, toDoubleFunction, 6);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final long count() {
        return ((Long) P(new U1(2))).longValue();
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 flatMap(Function function) {
        Objects.requireNonNull(function);
        return new C1313s2(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n | EnumC1324u3.f11295t, function, 1);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final IntStream flatMapToInt(Function function) {
        Objects.requireNonNull(function);
        return new A(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n | EnumC1324u3.f11295t, function, 7);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final K flatMapToDouble(Function function) {
        Objects.requireNonNull(function);
        return new C1345z(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n | EnumC1324u3.f11295t, function, 7);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final Object b(C1271k c1271k) {
        C1271k c1271k2;
        Object P6;
        if (this.f11119h.f11128r && c1271k.f11206a.characteristics().contains(EnumC1266j.CONCURRENT) && (!EnumC1324u3.ORDERED.I(this.f11123m) || c1271k.f11206a.characteristics().contains(EnumC1266j.UNORDERED))) {
            P6 = c1271k.f11206a.supplier().get();
            P(new X(new C1286n(1, c1271k.f11206a.accumulator(), P6), false));
            c1271k2 = c1271k;
        } else {
            Objects.requireNonNull(c1271k);
            Supplier supplier = c1271k.f11206a.supplier();
            c1271k2 = c1271k;
            P6 = P(new Z1(EnumC1329v3.REFERENCE, c1271k.f11206a.combiner(), c1271k.f11206a.accumulator(), supplier, c1271k2));
        }
        return c1271k2.f11206a.characteristics().contains(EnumC1266j.IDENTITY_FINISH) ? P6 : c1271k2.f11206a.finisher().apply(P6);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final B0 flatMapToLong(Function function) {
        Objects.requireNonNull(function);
        return new B(this, EnumC1324u3.f11291p | EnumC1324u3.f11289n | EnumC1324u3.f11295t, function, 6);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 peek(Consumer consumer) {
        Objects.requireNonNull(consumer);
        return new C1340y(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 limit(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(Long.toString(j));
        }
        return N1.K(this, 0L, j);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 skip(long j) {
        if (j >= 0) {
            return j == 0 ? this : N1.K(this, j, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 takeWhile(Predicate predicate) {
        int i6 = y4.f11338a;
        Objects.requireNonNull(predicate);
        return new e4(this, y4.f11338a, predicate, 0);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final InterfaceC1309r3 dropWhile(Predicate predicate) {
        int i6 = y4.f11338a;
        Objects.requireNonNull(predicate);
        return new e4(this, y4.f11339b, predicate, 1);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final InterfaceC1261i unordered() {
        return !EnumC1324u3.ORDERED.I(this.f11123m) ? this : new AbstractC1231c(this, EnumC1324u3.f11293r);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final Object[] toArray(IntFunction intFunction) {
        return N1.v(Q(intFunction), intFunction).d(intFunction);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final Object[] toArray() {
        return toArray(new C1226b(7));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final boolean anyMatch(Predicate predicate) {
        return ((Boolean) P(N1.J(I0.ANY, predicate))).booleanValue();
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final boolean allMatch(Predicate predicate) {
        return ((Boolean) P(N1.J(I0.ALL, predicate))).booleanValue();
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final boolean noneMatch(Predicate predicate) {
        return ((Boolean) P(N1.J(I0.NONE, predicate))).booleanValue();
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final C1206d max(Comparator comparator) {
        return reduce(BinaryOperator.maxBy(comparator));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final C1206d min(Comparator comparator) {
        return reduce(BinaryOperator.minBy(comparator));
    }
}
