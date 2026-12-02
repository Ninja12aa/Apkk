package j$.util.stream;

import j$.util.C1203a;
import j$.util.C1207e;
import j$.util.C1211i;
import j$.util.C1212j;
import j$.util.C1350t;
import j$.util.InterfaceC1213k;
import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import j$.util.stream.IntStream;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;
import java.util.function.DoubleUnaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;

/* loaded from: classes2.dex */
public final /* synthetic */ class I implements K {

    /* renamed from: a */
    public final /* synthetic */ DoubleStream f10957a;

    public /* synthetic */ I(DoubleStream doubleStream) {
        this.f10957a = doubleStream;
    }

    public static /* synthetic */ K a(DoubleStream doubleStream) {
        if (doubleStream == null) {
            return null;
        }
        return doubleStream instanceof J ? ((J) doubleStream).f10967a : new I(doubleStream);
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ boolean allMatch(DoublePredicate doublePredicate) {
        return this.f10957a.allMatch(doublePredicate);
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ boolean anyMatch(DoublePredicate doublePredicate) {
        return this.f10957a.anyMatch(doublePredicate);
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ C1207e average() {
        return j$.com.android.tools.r8.a.d(this.f10957a.average());
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ InterfaceC1309r3 boxed() {
        return C1300p3.a(this.f10957a.boxed());
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f10957a.close();
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        return this.f10957a.collect(supplier, objDoubleConsumer, biConsumer);
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ long count() {
        return this.f10957a.count();
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K distinct() {
        return a(this.f10957a.distinct());
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K dropWhile(DoublePredicate doublePredicate) {
        return a(this.f10957a.dropWhile(doublePredicate));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        DoubleStream doubleStream = this.f10957a;
        if (obj instanceof I) {
            obj = ((I) obj).f10957a;
        }
        return doubleStream.equals(obj);
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K filter(DoublePredicate doublePredicate) {
        return a(this.f10957a.filter(doublePredicate));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ C1207e findAny() {
        return j$.com.android.tools.r8.a.d(this.f10957a.findAny());
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ C1207e findFirst() {
        return j$.com.android.tools.r8.a.d(this.f10957a.findFirst());
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K flatMap(DoubleFunction doubleFunction) {
        return a(this.f10957a.flatMap(doubleFunction));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ void forEach(DoubleConsumer doubleConsumer) {
        this.f10957a.forEach(doubleConsumer);
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ void forEachOrdered(DoubleConsumer doubleConsumer) {
        this.f10957a.forEachOrdered(doubleConsumer);
    }

    public final /* synthetic */ int hashCode() {
        return this.f10957a.hashCode();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ boolean isParallel() {
        return this.f10957a.isParallel();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfDouble] */
    @Override // j$.util.stream.K, j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1213k iterator() {
        ?? it = this.f10957a.iterator();
        if (it == 0) {
            return null;
        }
        return it instanceof C1212j ? ((C1212j) it).f10893a : new C1211i(it);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ Iterator iterator() {
        return this.f10957a.iterator();
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K limit(long j) {
        return a(this.f10957a.limit(j));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K map(DoubleUnaryOperator doubleUnaryOperator) {
        return a(this.f10957a.map(doubleUnaryOperator));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ IntStream mapToInt(DoubleToIntFunction doubleToIntFunction) {
        return IntStream.VivifiedWrapper.convert(this.f10957a.mapToInt(doubleToIntFunction));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ B0 mapToLong(DoubleToLongFunction doubleToLongFunction) {
        return C1346z0.a(this.f10957a.mapToLong(doubleToLongFunction));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ InterfaceC1309r3 mapToObj(DoubleFunction doubleFunction) {
        return C1300p3.a(this.f10957a.mapToObj(doubleFunction));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ C1207e max() {
        return j$.com.android.tools.r8.a.d(this.f10957a.max());
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ C1207e min() {
        return j$.com.android.tools.r8.a.d(this.f10957a.min());
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ boolean noneMatch(DoublePredicate doublePredicate) {
        return this.f10957a.noneMatch(doublePredicate);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i onClose(Runnable runnable) {
        return C1251g.a(this.f10957a.onClose(runnable));
    }

    @Override // j$.util.stream.K, j$.util.stream.InterfaceC1261i
    public final /* synthetic */ K parallel() {
        return a(this.f10957a.parallel());
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i parallel() {
        return C1251g.a(this.f10957a.parallel());
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K peek(DoubleConsumer doubleConsumer) {
        return a(this.f10957a.peek(doubleConsumer));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ double reduce(double d6, DoubleBinaryOperator doubleBinaryOperator) {
        return this.f10957a.reduce(d6, doubleBinaryOperator);
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ C1207e reduce(DoubleBinaryOperator doubleBinaryOperator) {
        return j$.com.android.tools.r8.a.d(this.f10957a.reduce(doubleBinaryOperator));
    }

    @Override // j$.util.stream.K, j$.util.stream.InterfaceC1261i
    public final /* synthetic */ K sequential() {
        return a(this.f10957a.sequential());
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i sequential() {
        return C1251g.a(this.f10957a.sequential());
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K skip(long j) {
        return a(this.f10957a.skip(j));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K sorted() {
        return a(this.f10957a.sorted());
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ Spliterator spliterator() {
        return j$.util.F.a(this.f10957a.spliterator());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfDouble] */
    @Override // j$.util.stream.K, j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1352v spliterator() {
        return C1350t.a(this.f10957a.spliterator());
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ double sum() {
        return this.f10957a.sum();
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ K takeWhile(DoublePredicate doublePredicate) {
        return a(this.f10957a.takeWhile(doublePredicate));
    }

    @Override // j$.util.stream.K
    public final /* synthetic */ double[] toArray() {
        return this.f10957a.toArray();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i unordered() {
        return C1251g.a(this.f10957a.unordered());
    }

    @Override // j$.util.stream.K
    public final C1203a summaryStatistics() {
        this.f10957a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.DoubleSummaryStatistics");
    }
}
