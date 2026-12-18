package j$.util.stream;

import j$.util.stream.IntStream;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.stream.LongStream;

/* loaded from: classes2.dex */
public final /* synthetic */ class i1 implements k1 {

    /* renamed from: a */
    public final /* synthetic */ LongStream f12649a;

    public /* synthetic */ i1(LongStream longStream) {
        this.f12649a = longStream;
    }

    public static /* synthetic */ k1 f(LongStream longStream) {
        if (longStream == null) {
            return null;
        }
        return longStream instanceof j1 ? ((j1) longStream).f12671a : new i1(longStream);
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ IntStream B() {
        return IntStream.VivifiedWrapper.convert(this.f12649a.mapToInt(null));
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ k1 a() {
        return f(this.f12649a.takeWhile(null));
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ b0 asDoubleStream() {
        return z.f(this.f12649a.asDoubleStream());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ j$.util.d0 average() {
        return j$.util.c.l(this.f12649a.average());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ k1 b() {
        return f(this.f12649a.filter(null));
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ x6 boxed() {
        return v6.f(this.f12649a.boxed());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ k1 c() {
        return f(this.f12649a.dropWhile(null));
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f12649a.close();
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        return this.f12649a.collect(supplier, objLongConsumer, biConsumer);
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ long count() {
        return this.f12649a.count();
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ k1 distinct() {
        return f(this.f12649a.distinct());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ k1 e() {
        return f(this.f12649a.map(null));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        LongStream longStream = this.f12649a;
        if (obj instanceof i1) {
            obj = ((i1) obj).f12649a;
        }
        return longStream.equals(obj);
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ j$.util.f0 findAny() {
        return j$.util.c.n(this.f12649a.findAny());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ j$.util.f0 findFirst() {
        return j$.util.c.n(this.f12649a.findFirst());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ void forEach(LongConsumer longConsumer) {
        this.f12649a.forEach(longConsumer);
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ void forEachOrdered(LongConsumer longConsumer) {
        this.f12649a.forEachOrdered(longConsumer);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12649a.hashCode();
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ boolean isParallel() {
        return this.f12649a.isParallel();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfLong] */
    @Override // j$.util.stream.k1, j$.util.stream.g
    public final /* synthetic */ j$.util.r0 iterator() {
        ?? it = this.f12649a.iterator();
        if (it == 0) {
            return null;
        }
        return it instanceof j$.util.q0 ? ((j$.util.q0) it).f12521a : new j$.util.p0(it);
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ Iterator iterator() {
        return this.f12649a.iterator();
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ b0 k() {
        return z.f(this.f12649a.mapToDouble(null));
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ k1 limit(long j6) {
        return f(this.f12649a.limit(j6));
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ x6 mapToObj(LongFunction longFunction) {
        return v6.f(this.f12649a.mapToObj(longFunction));
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ j$.util.f0 max() {
        return j$.util.c.n(this.f12649a.max());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ j$.util.f0 min() {
        return j$.util.c.n(this.f12649a.min());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ boolean n() {
        return this.f12649a.noneMatch(null);
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g onClose(Runnable runnable) {
        return e.f(this.f12649a.onClose(runnable));
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g parallel() {
        return e.f(this.f12649a.parallel());
    }

    @Override // j$.util.stream.k1, j$.util.stream.g
    public final /* synthetic */ k1 parallel() {
        return f(this.f12649a.parallel());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ k1 peek(LongConsumer longConsumer) {
        return f(this.f12649a.peek(longConsumer));
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ boolean r() {
        return this.f12649a.anyMatch(null);
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ long reduce(long j6, LongBinaryOperator longBinaryOperator) {
        return this.f12649a.reduce(j6, longBinaryOperator);
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ j$.util.f0 reduce(LongBinaryOperator longBinaryOperator) {
        return j$.util.c.n(this.f12649a.reduce(longBinaryOperator));
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g sequential() {
        return e.f(this.f12649a.sequential());
    }

    @Override // j$.util.stream.k1, j$.util.stream.g
    public final /* synthetic */ k1 sequential() {
        return f(this.f12649a.sequential());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ k1 skip(long j6) {
        return f(this.f12649a.skip(j6));
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ k1 sorted() {
        return f(this.f12649a.sorted());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfLong] */
    @Override // j$.util.stream.k1, j$.util.stream.g
    public final /* synthetic */ j$.util.c1 spliterator() {
        return j$.util.a1.a(this.f12649a.spliterator());
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ j$.util.i1 spliterator() {
        return j$.util.g1.a(this.f12649a.spliterator());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ long sum() {
        return this.f12649a.sum();
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ long[] toArray() {
        return this.f12649a.toArray();
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g unordered() {
        return e.f(this.f12649a.unordered());
    }

    @Override // j$.util.stream.k1
    public final /* synthetic */ boolean x() {
        return this.f12649a.allMatch(null);
    }

    @Override // j$.util.stream.k1
    public final j$.util.c0 summaryStatistics() {
        this.f12649a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.LongSummaryStatistics");
    }

    @Override // j$.util.stream.k1
    public final k1 d(j$.util.r rVar) {
        LongStream longStream = this.f12649a;
        j$.util.r rVar2 = new j$.util.r(6);
        rVar2.f12523b = rVar;
        return f(longStream.flatMap(rVar2));
    }
}
