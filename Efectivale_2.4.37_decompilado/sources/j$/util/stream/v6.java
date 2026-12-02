package j$.util.stream;

import j$.util.Optional;
import j$.util.stream.IntStream;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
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
import java.util.stream.Stream;

/* loaded from: classes2.dex */
public final /* synthetic */ class v6 implements x6 {

    /* renamed from: a */
    public final /* synthetic */ Stream f12863a;

    public /* synthetic */ v6(Stream stream) {
        this.f12863a = stream;
    }

    public static /* synthetic */ x6 f(Stream stream) {
        if (stream == null) {
            return null;
        }
        return stream instanceof w6 ? ((w6) stream).f12872a : new v6(stream);
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ boolean allMatch(Predicate predicate) {
        return this.f12863a.allMatch(predicate);
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ boolean anyMatch(Predicate predicate) {
        return this.f12863a.anyMatch(predicate);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f12863a.close();
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        return this.f12863a.collect(supplier, biConsumer, biConsumer2);
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ long count() {
        return this.f12863a.count();
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 d(j$.util.r rVar) {
        return f(this.f12863a.flatMap(u3.r0(rVar)));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 distinct() {
        return f(this.f12863a.distinct());
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 dropWhile(Predicate predicate) {
        return f(this.f12863a.dropWhile(predicate));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Stream stream = this.f12863a;
        if (obj instanceof v6) {
            obj = ((v6) obj).f12863a;
        }
        return stream.equals(obj);
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 filter(Predicate predicate) {
        return f(this.f12863a.filter(predicate));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Optional findAny() {
        return j$.util.c.k(this.f12863a.findAny());
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Optional findFirst() {
        return j$.util.c.k(this.f12863a.findFirst());
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ void forEach(Consumer consumer) {
        this.f12863a.forEach(consumer);
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ void forEachOrdered(Consumer consumer) {
        this.f12863a.forEachOrdered(consumer);
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Object h(i iVar) {
        return this.f12863a.collect(iVar == null ? null : iVar.f12649a);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12863a.hashCode();
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ boolean isParallel() {
        return this.f12863a.isParallel();
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ Iterator iterator() {
        return this.f12863a.iterator();
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 limit(long j6) {
        return f(this.f12863a.limit(j6));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ k1 m(j$.util.r rVar) {
        return i1.f(this.f12863a.flatMapToLong(u3.r0(rVar)));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 map(Function function) {
        return f(this.f12863a.map(function));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ b0 mapToDouble(ToDoubleFunction toDoubleFunction) {
        return z.f(this.f12863a.mapToDouble(toDoubleFunction));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ IntStream mapToInt(ToIntFunction toIntFunction) {
        return IntStream.VivifiedWrapper.convert(this.f12863a.mapToInt(toIntFunction));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ k1 mapToLong(ToLongFunction toLongFunction) {
        return i1.f(this.f12863a.mapToLong(toLongFunction));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Optional max(Comparator comparator) {
        return j$.util.c.k(this.f12863a.max(comparator));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Optional min(Comparator comparator) {
        return j$.util.c.k(this.f12863a.min(comparator));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ boolean noneMatch(Predicate predicate) {
        return this.f12863a.noneMatch(predicate);
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ IntStream o(j$.util.r rVar) {
        return IntStream.VivifiedWrapper.convert(this.f12863a.flatMapToInt(u3.r0(rVar)));
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g onClose(Runnable runnable) {
        return e.f(this.f12863a.onClose(runnable));
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g parallel() {
        return e.f(this.f12863a.parallel());
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 peek(Consumer consumer) {
        return f(this.f12863a.peek(consumer));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Optional reduce(BinaryOperator binaryOperator) {
        return j$.util.c.k(this.f12863a.reduce(binaryOperator));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        return this.f12863a.reduce(obj, biFunction, binaryOperator);
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Object reduce(Object obj, BinaryOperator binaryOperator) {
        return this.f12863a.reduce(obj, binaryOperator);
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g sequential() {
        return e.f(this.f12863a.sequential());
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 skip(long j6) {
        return f(this.f12863a.skip(j6));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 sorted() {
        return f(this.f12863a.sorted());
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 sorted(Comparator comparator) {
        return f(this.f12863a.sorted(comparator));
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ j$.util.i1 spliterator() {
        return j$.util.g1.a(this.f12863a.spliterator());
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ x6 takeWhile(Predicate predicate) {
        return f(this.f12863a.takeWhile(predicate));
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Object[] toArray() {
        return this.f12863a.toArray();
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
        return this.f12863a.toArray(intFunction);
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ List toList() {
        return this.f12863a.toList();
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g unordered() {
        return e.f(this.f12863a.unordered());
    }

    @Override // j$.util.stream.x6
    public final /* synthetic */ b0 z(j$.util.r rVar) {
        return z.f(this.f12863a.flatMapToDouble(u3.r0(rVar)));
    }
}
