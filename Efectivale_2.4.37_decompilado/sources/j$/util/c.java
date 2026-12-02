package j$.util;

import j$.util.Comparator;
import j$.util.Map;
import j$.util.stream.x6;
import j$.util.stream.z4;
import j$.util.stream.z6;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class c {
    public static /* synthetic */ x6 A(Collection collection) {
        return collection instanceof d ? ((d) collection).stream() : g(collection);
    }

    public static /* synthetic */ java.util.Comparator B(java.util.Comparator comparator, java.util.Comparator comparator2) {
        return comparator instanceof Comparator ? ((Comparator) comparator).thenComparing(comparator2) : Comparator.CC.$default$thenComparing(comparator, comparator2);
    }

    public static /* synthetic */ void t(java.util.Map map, BiConsumer biConsumer) {
        if (map instanceof Map) {
            ((Map) map).forEach(biConsumer);
        } else if (map instanceof ConcurrentMap) {
            j$.com.android.tools.r8.a.l((ConcurrentMap) map, biConsumer);
        } else {
            Map.CC.$default$forEach(map, biConsumer);
        }
    }

    public static /* synthetic */ x6 w(Collection collection) {
        return collection instanceof d ? ((d) collection).parallelStream() : f(collection);
    }

    public static /* synthetic */ Object x(java.util.Map map, Object obj, Object obj2) {
        return map instanceof Map ? ((Map) map).putIfAbsent(obj, obj2) : Map.CC.$default$putIfAbsent(map, obj, obj2);
    }

    public static Optional k(java.util.Optional optional) {
        if (optional == null) {
            return null;
        }
        if (!optional.isPresent()) {
            return Optional.f12365b;
        }
        return new Optional(optional.get());
    }

    public static d0 l(OptionalDouble optionalDouble) {
        if (optionalDouble == null) {
            return null;
        }
        if (!optionalDouble.isPresent()) {
            return d0.f12447c;
        }
        return new d0(optionalDouble.getAsDouble());
    }

    public static f0 n(OptionalLong optionalLong) {
        if (optionalLong == null) {
            return null;
        }
        if (!optionalLong.isPresent()) {
            return f0.f12460c;
        }
        return new f0(optionalLong.getAsLong());
    }

    public static e0 m(OptionalInt optionalInt) {
        if (optionalInt == null) {
            return null;
        }
        if (!optionalInt.isPresent()) {
            return e0.f12453c;
        }
        return new e0(optionalInt.getAsInt());
    }

    public static Object v(java.util.Map map, Object obj, Object obj2) {
        if (map instanceof Map) {
            return ((Map) map).getOrDefault(obj, obj2);
        }
        if (!(map instanceof ConcurrentMap)) {
            return Map.CC.$default$getOrDefault(map, obj, obj2);
        }
        Object obj3 = ((ConcurrentMap) map).get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    public static void u(Iterator it, Consumer consumer) {
        if (it instanceof a0) {
            ((a0) it).forEachRemaining(consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }

    public static OptionalDouble p(d0 d0Var) {
        if (d0Var == null) {
            return null;
        }
        boolean z6 = d0Var.f12448a;
        if (!z6) {
            return OptionalDouble.empty();
        }
        if (z6) {
            return OptionalDouble.of(d0Var.f12449b);
        }
        throw new NoSuchElementException("No value present");
    }

    public static OptionalInt q(e0 e0Var) {
        if (e0Var == null) {
            return null;
        }
        boolean z6 = e0Var.f12454a;
        if (!z6) {
            return OptionalInt.empty();
        }
        if (z6) {
            return OptionalInt.of(e0Var.f12455b);
        }
        throw new NoSuchElementException("No value present");
    }

    public static OptionalLong r(f0 f0Var) {
        if (f0Var == null) {
            return null;
        }
        boolean z6 = f0Var.f12461a;
        if (!z6) {
            return OptionalLong.empty();
        }
        if (z6) {
            return OptionalLong.of(f0Var.f12462b);
        }
        throw new NoSuchElementException("No value present");
    }

    public static java.util.Optional o(Optional optional) {
        if (optional == null) {
            return null;
        }
        Object obj = optional.f12366a;
        if (obj == null) {
            return java.util.Optional.empty();
        }
        if (obj != null) {
            return java.util.Optional.of(obj);
        }
        throw new NoSuchElementException("No value present");
    }

    public static long d(i1 i1Var) {
        if ((i1Var.characteristics() & 64) == 0) {
            return -1L;
        }
        return i1Var.estimateSize();
    }

    public static i1 z(Collection collection) {
        if (collection instanceof d) {
            return ((d) collection).spliterator();
        }
        if (collection instanceof LinkedHashSet) {
            return new u1(17, (Collection) Objects.requireNonNull((LinkedHashSet) collection));
        }
        if (collection instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) collection;
            return new t0(sortedSet, sortedSet);
        }
        if (collection instanceof Set) {
            return new u1(1, (Collection) Objects.requireNonNull((Set) collection));
        }
        if (!(collection instanceof List)) {
            return new u1(0, (Collection) Objects.requireNonNull(collection));
        }
        List list = (List) collection;
        return list instanceof RandomAccess ? new a(list) : new u1(16, (Collection) Objects.requireNonNull(list));
    }

    public static boolean e(i1 i1Var, int i6) {
        return (i1Var.characteristics() & i6) == i6;
    }

    public static void y(List list, java.util.Comparator comparator) {
        if (list instanceof b0) {
            ((b0) list).sort(comparator);
            return;
        }
        Object[] array = list.toArray();
        Arrays.sort(array, comparator);
        ListIterator listIterator = list.listIterator();
        for (Object obj : array) {
            listIterator.next();
            listIterator.set(obj);
        }
    }

    public static void s(Collection collection, Consumer consumer) {
        if (collection instanceof d) {
            ((d) collection).forEach(consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }

    public static boolean i(z0 z0Var, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            return z0Var.tryAdvance((IntConsumer) consumer);
        }
        if (y1.f12960a) {
            y1.a(z0Var.getClass(), "{0} calling Spliterator.OfInt.tryAdvance((IntConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return z0Var.tryAdvance((IntConsumer) new k0(consumer, 0));
    }

    public static void b(z0 z0Var, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            z0Var.forEachRemaining((IntConsumer) consumer);
        } else {
            if (y1.f12960a) {
                y1.a(z0Var.getClass(), "{0} calling Spliterator.OfInt.forEachRemaining((IntConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            z0Var.forEachRemaining((IntConsumer) new k0(consumer, 0));
        }
    }

    public static boolean j(c1 c1Var, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            return c1Var.tryAdvance((LongConsumer) consumer);
        }
        if (y1.f12960a) {
            y1.a(c1Var.getClass(), "{0} calling Spliterator.OfLong.tryAdvance((LongConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return c1Var.tryAdvance((LongConsumer) new o0(consumer, 0));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.a, j$.util.stream.z4] */
    public static z4 g(Collection collection) {
        i1 z6 = z(collection);
        Objects.requireNonNull(z6);
        return new j$.util.stream.a(z6, z6.j(z6), false);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.a, j$.util.stream.z4] */
    public static z4 f(Collection collection) {
        i1 z6 = z(collection);
        Objects.requireNonNull(z6);
        return new j$.util.stream.a(z6, z6.j(z6), true);
    }

    public static void c(c1 c1Var, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            c1Var.forEachRemaining((LongConsumer) consumer);
        } else {
            if (y1.f12960a) {
                y1.a(c1Var.getClass(), "{0} calling Spliterator.OfLong.forEachRemaining((LongConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            c1Var.forEachRemaining((LongConsumer) new o0(consumer, 0));
        }
    }

    public static boolean h(w0 w0Var, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            return w0Var.tryAdvance((DoubleConsumer) consumer);
        }
        if (y1.f12960a) {
            y1.a(w0Var.getClass(), "{0} calling Spliterator.OfDouble.tryAdvance((DoubleConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return w0Var.tryAdvance((DoubleConsumer) new g0(consumer, 0));
    }

    public static void a(w0 w0Var, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            w0Var.forEachRemaining((DoubleConsumer) consumer);
        } else {
            if (y1.f12960a) {
                y1.a(w0Var.getClass(), "{0} calling Spliterator.OfDouble.forEachRemaining((DoubleConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            w0Var.forEachRemaining((DoubleConsumer) new g0(consumer, 0));
        }
    }

    public i1 trySplit() {
        return null;
    }

    public boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        return false;
    }

    public void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
    }

    public long estimateSize() {
        return 0L;
    }

    public int characteristics() {
        return 16448;
    }
}
