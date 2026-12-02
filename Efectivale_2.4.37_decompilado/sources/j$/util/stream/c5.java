package j$.util.stream;

import j$.util.Objects;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
import java.util.stream.Collector;

/* loaded from: classes2.dex */
public abstract class c5 extends a implements x6 {
    @Override // j$.util.stream.x6
    public final x6 sorted() {
        return new f6(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.x6, j$.util.stream.a] */
    @Override // j$.util.stream.x6
    public final x6 distinct() {
        return new a(this, z6.f12912m | z6.f12919t);
    }

    @Override // j$.util.stream.x6
    public final Optional min(Comparator comparator) {
        Objects.requireNonNull(comparator);
        return reduce(new j$.util.function.a(comparator, 1));
    }

    @Override // j$.util.stream.x6
    public final Optional findAny() {
        return (Optional) H0(h0.f12638d);
    }

    @Override // j$.util.stream.x6
    public final Optional findFirst() {
        return (Optional) H0(h0.f12637c);
    }

    @Override // j$.util.stream.x6
    public final x6 sorted(Comparator comparator) {
        return new f6(this, comparator);
    }

    @Override // j$.util.stream.x6
    public final Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(binaryOperator);
        return H0(new z3(a7.REFERENCE, binaryOperator, biFunction, obj, 2));
    }

    @Override // j$.util.stream.x6
    public final Object reduce(Object obj, BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        Objects.requireNonNull(binaryOperator);
        return H0(new z3(a7.REFERENCE, binaryOperator, binaryOperator, obj, 2));
    }

    @Override // j$.util.stream.x6
    public void forEach(Consumer consumer) {
        Objects.requireNonNull(consumer);
        H0(new o0(consumer, false));
    }

    @Override // j$.util.stream.x6
    public void forEachOrdered(Consumer consumer) {
        Objects.requireNonNull(consumer);
        H0(new o0(consumer, true));
    }

    @Override // j$.util.stream.x6
    public final Optional max(Comparator comparator) {
        Objects.requireNonNull(comparator);
        return reduce(new j$.util.function.a(comparator, 0));
    }

    @Override // j$.util.stream.a
    public final a7 L0() {
        return a7.REFERENCE;
    }

    @Override // j$.util.stream.x6
    public final Optional reduce(BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        return (Optional) H0(new x3(a7.REFERENCE, binaryOperator, 2));
    }

    @Override // j$.util.stream.a
    public final e2 J0(a aVar, j$.util.i1 i1Var, boolean z6, IntFunction intFunction) {
        return u3.b0(aVar, i1Var, z6, intFunction);
    }

    @Override // j$.util.stream.a
    public final j$.util.i1 S0(a aVar, Supplier supplier, boolean z6) {
        return new b7(aVar, supplier, z6);
    }

    @Override // j$.util.stream.a
    public final boolean K0(j$.util.i1 i1Var, k5 k5Var) {
        boolean e6;
        do {
            e6 = k5Var.e();
            if (e6) {
                break;
            }
        } while (i1Var.tryAdvance(k5Var));
        return e6;
    }

    @Override // j$.util.stream.u3
    public final w1 A0(long j6, IntFunction intFunction) {
        return u3.Z(j6, intFunction);
    }

    @Override // j$.util.stream.g
    public final Iterator iterator() {
        j$.util.i1 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.j1(spliterator);
    }

    @Override // j$.util.stream.x6
    public final x6 filter(Predicate predicate) {
        Objects.requireNonNull(predicate);
        return new p(this, z6.f12919t, predicate, 4);
    }

    @Override // j$.util.stream.x6
    public final x6 map(Function function) {
        Objects.requireNonNull(function);
        return new p(this, z6.f12915p | z6.f12913n, function, 5);
    }

    @Override // j$.util.stream.x6
    public final IntStream mapToInt(ToIntFunction toIntFunction) {
        Objects.requireNonNull(toIntFunction);
        return new t0(this, z6.f12915p | z6.f12913n, toIntFunction, 2);
    }

    @Override // j$.util.stream.x6
    public final Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(biConsumer);
        Objects.requireNonNull(biConsumer2);
        return H0(new z3(a7.REFERENCE, biConsumer2, biConsumer, supplier, 3));
    }

    @Override // j$.util.stream.x6
    public final k1 mapToLong(ToLongFunction toLongFunction) {
        Objects.requireNonNull(toLongFunction);
        return new d1(this, z6.f12915p | z6.f12913n, toLongFunction, 3);
    }

    @Override // j$.util.stream.x6
    public final b0 mapToDouble(ToDoubleFunction toDoubleFunction) {
        Objects.requireNonNull(toDoubleFunction);
        return new u(this, z6.f12915p | z6.f12913n, toDoubleFunction, 2);
    }

    @Override // j$.util.stream.x6
    public final long count() {
        return ((Long) H0(new b4(2))).longValue();
    }

    @Override // j$.util.stream.x6
    public final x6 d(j$.util.r rVar) {
        Objects.requireNonNull(rVar);
        return new p(this, z6.f12915p | z6.f12913n | z6.f12919t, rVar, 6);
    }

    @Override // j$.util.stream.x6
    public final IntStream o(j$.util.r rVar) {
        Objects.requireNonNull(rVar);
        return new t0(this, z6.f12915p | z6.f12913n | z6.f12919t, rVar, 3);
    }

    @Override // j$.util.stream.x6
    public final b0 z(j$.util.r rVar) {
        Objects.requireNonNull(rVar);
        return new u(this, z6.f12915p | z6.f12913n | z6.f12919t, rVar, 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0137, code lost:
    
        if (r0.contains(j$.util.stream.h.UNORDERED) != false) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x020b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x020c  */
    @Override // j$.util.stream.x6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(i iVar) {
        i iVar2;
        Object H0;
        Set<Collector.Characteristics> characteristics;
        Collector.Characteristics next;
        if (this.f12530h.f12540r) {
            Set<Collector.Characteristics> characteristics2 = iVar.f12649a.characteristics();
            if (characteristics2 != null && !characteristics2.isEmpty()) {
                HashSet hashSet = new HashSet();
                Collector.Characteristics next2 = characteristics2.iterator().next();
                if (next2 instanceof h) {
                    Iterator<Collector.Characteristics> it = characteristics2.iterator();
                    while (it.hasNext()) {
                        try {
                            h hVar = (h) it.next();
                            hashSet.add(hVar == null ? null : hVar == h.CONCURRENT ? Collector.Characteristics.CONCURRENT : hVar == h.UNORDERED ? Collector.Characteristics.UNORDERED : Collector.Characteristics.IDENTITY_FINISH);
                        } catch (ClassCastException e6) {
                            j$.util.h.a(e6, "java.util.stream.Collector.Characteristics");
                            throw null;
                        }
                    }
                } else {
                    if (!(next2 instanceof Collector.Characteristics)) {
                        j$.util.h.a(next2.getClass(), "java.util.stream.Collector.Characteristics");
                        throw null;
                    }
                    Iterator<Collector.Characteristics> it2 = characteristics2.iterator();
                    while (it2.hasNext()) {
                        try {
                            Collector.Characteristics next3 = it2.next();
                            hashSet.add(next3 == null ? null : next3 == Collector.Characteristics.CONCURRENT ? h.CONCURRENT : next3 == Collector.Characteristics.UNORDERED ? h.UNORDERED : h.IDENTITY_FINISH);
                        } catch (ClassCastException e7) {
                            j$.util.h.a(e7, "java.util.stream.Collector.Characteristics");
                            throw null;
                        }
                    }
                }
                characteristics2 = hashSet;
            }
            if (characteristics2.contains(h.CONCURRENT)) {
                if (z6.ORDERED.k(this.f12535m)) {
                    Set<Collector.Characteristics> characteristics3 = iVar.f12649a.characteristics();
                    if (characteristics3 != null && !characteristics3.isEmpty()) {
                        HashSet hashSet2 = new HashSet();
                        Collector.Characteristics next4 = characteristics3.iterator().next();
                        if (next4 instanceof h) {
                            Iterator<Collector.Characteristics> it3 = characteristics3.iterator();
                            while (it3.hasNext()) {
                                try {
                                    h hVar2 = (h) it3.next();
                                    hashSet2.add(hVar2 == null ? null : hVar2 == h.CONCURRENT ? Collector.Characteristics.CONCURRENT : hVar2 == h.UNORDERED ? Collector.Characteristics.UNORDERED : Collector.Characteristics.IDENTITY_FINISH);
                                } catch (ClassCastException e8) {
                                    j$.util.h.a(e8, "java.util.stream.Collector.Characteristics");
                                    throw null;
                                }
                            }
                        } else {
                            if (!(next4 instanceof Collector.Characteristics)) {
                                j$.util.h.a(next4.getClass(), "java.util.stream.Collector.Characteristics");
                                throw null;
                            }
                            Iterator<Collector.Characteristics> it4 = characteristics3.iterator();
                            while (it4.hasNext()) {
                                try {
                                    Collector.Characteristics next5 = it4.next();
                                    hashSet2.add(next5 == null ? null : next5 == Collector.Characteristics.CONCURRENT ? h.CONCURRENT : next5 == Collector.Characteristics.UNORDERED ? h.UNORDERED : h.IDENTITY_FINISH);
                                } catch (ClassCastException e9) {
                                    j$.util.h.a(e9, "java.util.stream.Collector.Characteristics");
                                    throw null;
                                }
                            }
                        }
                        characteristics3 = hashSet2;
                    }
                }
                H0 = iVar.f12649a.supplier().get();
                forEach(new j$.util.concurrent.t(7, iVar.f12649a.accumulator(), H0));
                iVar2 = iVar;
                characteristics = iVar2.f12649a.characteristics();
                if (characteristics != null && !characteristics.isEmpty()) {
                    HashSet hashSet3 = new HashSet();
                    next = characteristics.iterator().next();
                    if (!(next instanceof h)) {
                        Iterator<Collector.Characteristics> it5 = characteristics.iterator();
                        while (it5.hasNext()) {
                            try {
                                h hVar3 = (h) it5.next();
                                hashSet3.add(hVar3 == null ? null : hVar3 == h.CONCURRENT ? Collector.Characteristics.CONCURRENT : hVar3 == h.UNORDERED ? Collector.Characteristics.UNORDERED : Collector.Characteristics.IDENTITY_FINISH);
                            } catch (ClassCastException e10) {
                                j$.util.h.a(e10, "java.util.stream.Collector.Characteristics");
                                throw null;
                            }
                        }
                    } else {
                        if (!(next instanceof Collector.Characteristics)) {
                            j$.util.h.a(next.getClass(), "java.util.stream.Collector.Characteristics");
                            throw null;
                        }
                        Iterator<Collector.Characteristics> it6 = characteristics.iterator();
                        while (it6.hasNext()) {
                            try {
                                Collector.Characteristics next6 = it6.next();
                                hashSet3.add(next6 == null ? null : next6 == Collector.Characteristics.CONCURRENT ? h.CONCURRENT : next6 == Collector.Characteristics.UNORDERED ? h.UNORDERED : h.IDENTITY_FINISH);
                            } catch (ClassCastException e11) {
                                j$.util.h.a(e11, "java.util.stream.Collector.Characteristics");
                                throw null;
                            }
                        }
                    }
                    characteristics = hashSet3;
                }
                return !characteristics.contains(h.IDENTITY_FINISH) ? H0 : iVar2.f12649a.finisher().apply(H0);
            }
        }
        iVar2 = iVar;
        H0 = H0(new g4(a7.REFERENCE, iVar.f12649a.combiner(), iVar.f12649a.accumulator(), ((i) Objects.requireNonNull(iVar)).f12649a.supplier(), iVar2));
        characteristics = iVar2.f12649a.characteristics();
        if (characteristics != null) {
            HashSet hashSet32 = new HashSet();
            next = characteristics.iterator().next();
            if (!(next instanceof h)) {
            }
            characteristics = hashSet32;
        }
        if (!characteristics.contains(h.IDENTITY_FINISH)) {
        }
    }

    @Override // j$.util.stream.x6
    public final k1 m(j$.util.r rVar) {
        Objects.requireNonNull(rVar);
        return new d1(this, z6.f12915p | z6.f12913n | z6.f12919t, rVar, 2);
    }

    @Override // j$.util.stream.x6
    public final x6 peek(Consumer consumer) {
        Objects.requireNonNull(consumer);
        return new p(this, consumer);
    }

    @Override // j$.util.stream.x6
    public final x6 limit(long j6) {
        if (j6 < 0) {
            throw new IllegalArgumentException(Long.toString(j6));
        }
        return u3.C0(this, 0L, j6);
    }

    @Override // j$.util.stream.x6
    public final x6 skip(long j6) {
        if (j6 >= 0) {
            return j6 == 0 ? this : u3.C0(this, j6, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j6));
    }

    @Override // j$.util.stream.x6
    public final x6 takeWhile(Predicate predicate) {
        int i6 = z8.f12928a;
        Objects.requireNonNull(predicate);
        return new i8(this, z8.f12928a, predicate, 0);
    }

    @Override // j$.util.stream.x6
    public final x6 dropWhile(Predicate predicate) {
        int i6 = z8.f12928a;
        Objects.requireNonNull(predicate);
        return new i8(this, z8.f12929b, predicate, 1);
    }

    @Override // j$.util.stream.x6
    public final Object[] toArray(IntFunction intFunction) {
        return u3.n0(I0(intFunction), intFunction).m(intFunction);
    }

    @Override // j$.util.stream.x6
    public final Object[] toArray() {
        return toArray(new f2(8));
    }

    @Override // j$.util.stream.x6
    public final boolean anyMatch(Predicate predicate) {
        return ((Boolean) H0(u3.B0(r1.ANY, predicate))).booleanValue();
    }

    @Override // j$.util.stream.x6
    public final boolean allMatch(Predicate predicate) {
        return ((Boolean) H0(u3.B0(r1.ALL, predicate))).booleanValue();
    }

    @Override // j$.util.stream.x6
    public final boolean noneMatch(Predicate predicate) {
        return ((Boolean) H0(u3.B0(r1.NONE, predicate))).booleanValue();
    }

    @Override // j$.util.stream.x6
    public final List toList() {
        return Collections.unmodifiableList(new ArrayList(Arrays.asList(toArray())));
    }
}
