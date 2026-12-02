package j$.util.stream;

import j$.util.stream.IntStream;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;

/* loaded from: classes2.dex */
public final /* synthetic */ class z implements b0 {

    /* renamed from: a */
    public final /* synthetic */ DoubleStream f12898a;

    public /* synthetic */ z(DoubleStream doubleStream) {
        this.f12898a = doubleStream;
    }

    public static /* synthetic */ b0 f(DoubleStream doubleStream) {
        if (doubleStream == null) {
            return null;
        }
        return doubleStream instanceof a0 ? ((a0) doubleStream).f12541a : new z(doubleStream);
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ IntStream A() {
        return IntStream.VivifiedWrapper.convert(this.f12898a.mapToInt(null));
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ boolean C() {
        return this.f12898a.noneMatch(null);
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ b0 a() {
        return f(this.f12898a.takeWhile(null));
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ j$.util.d0 average() {
        return j$.util.c.l(this.f12898a.average());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ b0 b() {
        return f(this.f12898a.filter(null));
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ x6 boxed() {
        return v6.f(this.f12898a.boxed());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ b0 c() {
        return f(this.f12898a.dropWhile(null));
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f12898a.close();
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        return this.f12898a.collect(supplier, objDoubleConsumer, biConsumer);
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ long count() {
        return this.f12898a.count();
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ b0 distinct() {
        return f(this.f12898a.distinct());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ b0 e() {
        return f(this.f12898a.map(null));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        DoubleStream doubleStream = this.f12898a;
        if (obj instanceof z) {
            obj = ((z) obj).f12898a;
        }
        return doubleStream.equals(obj);
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ j$.util.d0 findAny() {
        return j$.util.c.l(this.f12898a.findAny());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ j$.util.d0 findFirst() {
        return j$.util.c.l(this.f12898a.findFirst());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ void forEach(DoubleConsumer doubleConsumer) {
        this.f12898a.forEach(doubleConsumer);
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ void forEachOrdered(DoubleConsumer doubleConsumer) {
        this.f12898a.forEachOrdered(doubleConsumer);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12898a.hashCode();
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ boolean isParallel() {
        return this.f12898a.isParallel();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfDouble] */
    @Override // j$.util.stream.b0, j$.util.stream.g
    public final /* synthetic */ j$.util.j0 iterator() {
        ?? it = this.f12898a.iterator();
        if (it == 0) {
            return null;
        }
        return it instanceof j$.util.i0 ? ((j$.util.i0) it).f12485a : new j$.util.h0(it);
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ Iterator iterator() {
        return this.f12898a.iterator();
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ b0 limit(long j6) {
        return f(this.f12898a.limit(j6));
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ x6 mapToObj(DoubleFunction doubleFunction) {
        return v6.f(this.f12898a.mapToObj(doubleFunction));
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ j$.util.d0 max() {
        return j$.util.c.l(this.f12898a.max());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ j$.util.d0 min() {
        return j$.util.c.l(this.f12898a.min());
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g onClose(Runnable runnable) {
        return e.f(this.f12898a.onClose(runnable));
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ boolean p() {
        return this.f12898a.anyMatch(null);
    }

    @Override // j$.util.stream.b0, j$.util.stream.g
    public final /* synthetic */ b0 parallel() {
        return f(this.f12898a.parallel());
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g parallel() {
        return e.f(this.f12898a.parallel());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ b0 peek(DoubleConsumer doubleConsumer) {
        return f(this.f12898a.peek(doubleConsumer));
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ double reduce(double d6, DoubleBinaryOperator doubleBinaryOperator) {
        return this.f12898a.reduce(d6, doubleBinaryOperator);
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ j$.util.d0 reduce(DoubleBinaryOperator doubleBinaryOperator) {
        return j$.util.c.l(this.f12898a.reduce(doubleBinaryOperator));
    }

    @Override // j$.util.stream.b0, j$.util.stream.g
    public final /* synthetic */ b0 sequential() {
        return f(this.f12898a.sequential());
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g sequential() {
        return e.f(this.f12898a.sequential());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ b0 skip(long j6) {
        return f(this.f12898a.skip(j6));
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ b0 sorted() {
        return f(this.f12898a.sorted());
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ j$.util.i1 spliterator() {
        return j$.util.g1.a(this.f12898a.spliterator());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfDouble] */
    @Override // j$.util.stream.b0, j$.util.stream.g
    public final /* synthetic */ j$.util.w0 spliterator() {
        return j$.util.u0.a(this.f12898a.spliterator());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ double sum() {
        return this.f12898a.sum();
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ double[] toArray() {
        return this.f12898a.toArray();
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ boolean u() {
        return this.f12898a.allMatch(null);
    }

    @Override // j$.util.stream.g
    public final /* synthetic */ g unordered() {
        return e.f(this.f12898a.unordered());
    }

    @Override // j$.util.stream.b0
    public final /* synthetic */ k1 v() {
        return i1.f(this.f12898a.mapToLong(null));
    }

    @Override // j$.util.stream.b0
    public final j$.util.y summaryStatistics() {
        this.f12898a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.DoubleSummaryStatistics");
    }

    @Override // j$.util.stream.b0
    public final b0 d(j$.util.r rVar) {
        DoubleStream doubleStream = this.f12898a;
        j$.util.r rVar2 = new j$.util.r(4);
        rVar2.f12526b = rVar;
        return f(doubleStream.flatMap(rVar2));
    }
}
