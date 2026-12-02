package j$.util.stream;

import j$.util.C1205c;
import j$.util.C1207e;
import j$.util.C1209g;
import j$.util.C1219q;
import j$.util.InterfaceC1220s;
import j$.util.Spliterator;
import j$.util.stream.IntStream;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.stream.LongStream;

/* renamed from: j$.util.stream.z0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1346z0 implements B0 {

    /* renamed from: a */
    public final /* synthetic */ LongStream f11342a;

    public /* synthetic */ C1346z0(LongStream longStream) {
        this.f11342a = longStream;
    }

    public static /* synthetic */ B0 a(LongStream longStream) {
        if (longStream == null) {
            return null;
        }
        return longStream instanceof A0 ? ((A0) longStream).f10904a : new C1346z0(longStream);
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ boolean allMatch(LongPredicate longPredicate) {
        return this.f11342a.allMatch(longPredicate);
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ boolean anyMatch(LongPredicate longPredicate) {
        return this.f11342a.anyMatch(longPredicate);
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ K asDoubleStream() {
        return I.a(this.f11342a.asDoubleStream());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ C1207e average() {
        return j$.com.android.tools.r8.a.d(this.f11342a.average());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ InterfaceC1309r3 boxed() {
        return C1300p3.a(this.f11342a.boxed());
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f11342a.close();
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        return this.f11342a.collect(supplier, objLongConsumer, biConsumer);
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ long count() {
        return this.f11342a.count();
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 distinct() {
        return a(this.f11342a.distinct());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 dropWhile(LongPredicate longPredicate) {
        return a(this.f11342a.dropWhile(longPredicate));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        LongStream longStream = this.f11342a;
        if (obj instanceof C1346z0) {
            obj = ((C1346z0) obj).f11342a;
        }
        return longStream.equals(obj);
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 filter(LongPredicate longPredicate) {
        return a(this.f11342a.filter(longPredicate));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ C1209g findAny() {
        return j$.com.android.tools.r8.a.f(this.f11342a.findAny());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ C1209g findFirst() {
        return j$.com.android.tools.r8.a.f(this.f11342a.findFirst());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 flatMap(LongFunction longFunction) {
        return a(this.f11342a.flatMap(longFunction));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ void forEach(LongConsumer longConsumer) {
        this.f11342a.forEach(longConsumer);
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ void forEachOrdered(LongConsumer longConsumer) {
        this.f11342a.forEachOrdered(longConsumer);
    }

    public final /* synthetic */ int hashCode() {
        return this.f11342a.hashCode();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ boolean isParallel() {
        return this.f11342a.isParallel();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfLong] */
    @Override // j$.util.stream.B0, j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1220s iterator() {
        ?? it = this.f11342a.iterator();
        if (it == 0) {
            return null;
        }
        return it instanceof j$.util.r ? ((j$.util.r) it).f10901a : new C1219q(it);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ Iterator iterator() {
        return this.f11342a.iterator();
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 limit(long j) {
        return a(this.f11342a.limit(j));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 map(LongUnaryOperator longUnaryOperator) {
        return a(this.f11342a.map(longUnaryOperator));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ K mapToDouble(LongToDoubleFunction longToDoubleFunction) {
        return I.a(this.f11342a.mapToDouble(longToDoubleFunction));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ IntStream mapToInt(LongToIntFunction longToIntFunction) {
        return IntStream.VivifiedWrapper.convert(this.f11342a.mapToInt(longToIntFunction));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ InterfaceC1309r3 mapToObj(LongFunction longFunction) {
        return C1300p3.a(this.f11342a.mapToObj(longFunction));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ C1209g max() {
        return j$.com.android.tools.r8.a.f(this.f11342a.max());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ C1209g min() {
        return j$.com.android.tools.r8.a.f(this.f11342a.min());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ boolean noneMatch(LongPredicate longPredicate) {
        return this.f11342a.noneMatch(longPredicate);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i onClose(Runnable runnable) {
        return C1251g.a(this.f11342a.onClose(runnable));
    }

    @Override // j$.util.stream.B0, j$.util.stream.InterfaceC1261i
    public final /* synthetic */ B0 parallel() {
        return a(this.f11342a.parallel());
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i parallel() {
        return C1251g.a(this.f11342a.parallel());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 peek(LongConsumer longConsumer) {
        return a(this.f11342a.peek(longConsumer));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ long reduce(long j, LongBinaryOperator longBinaryOperator) {
        return this.f11342a.reduce(j, longBinaryOperator);
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ C1209g reduce(LongBinaryOperator longBinaryOperator) {
        return j$.com.android.tools.r8.a.f(this.f11342a.reduce(longBinaryOperator));
    }

    @Override // j$.util.stream.B0, j$.util.stream.InterfaceC1261i
    public final /* synthetic */ B0 sequential() {
        return a(this.f11342a.sequential());
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i sequential() {
        return C1251g.a(this.f11342a.sequential());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 skip(long j) {
        return a(this.f11342a.skip(j));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 sorted() {
        return a(this.f11342a.sorted());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfLong] */
    @Override // j$.util.stream.B0, j$.util.stream.InterfaceC1261i
    public final /* synthetic */ j$.util.B spliterator() {
        return j$.util.z.a(this.f11342a.spliterator());
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ Spliterator spliterator() {
        return j$.util.F.a(this.f11342a.spliterator());
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ long sum() {
        return this.f11342a.sum();
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ B0 takeWhile(LongPredicate longPredicate) {
        return a(this.f11342a.takeWhile(longPredicate));
    }

    @Override // j$.util.stream.B0
    public final /* synthetic */ long[] toArray() {
        return this.f11342a.toArray();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i unordered() {
        return C1251g.a(this.f11342a.unordered());
    }

    @Override // j$.util.stream.B0
    public final C1205c summaryStatistics() {
        this.f11342a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.LongSummaryStatistics");
    }
}
