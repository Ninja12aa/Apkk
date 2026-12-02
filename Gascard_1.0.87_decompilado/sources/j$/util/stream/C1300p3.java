package j$.util.stream;

import j$.util.C1206d;
import j$.util.Spliterator;
import j$.util.stream.IntStream;
import java.util.Comparator;
import java.util.Iterator;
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

/* renamed from: j$.util.stream.p3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1300p3 implements InterfaceC1309r3 {

    /* renamed from: a */
    public final /* synthetic */ Stream f11248a;

    public /* synthetic */ C1300p3(Stream stream) {
        this.f11248a = stream;
    }

    public static /* synthetic */ InterfaceC1309r3 a(Stream stream) {
        if (stream == null) {
            return null;
        }
        return stream instanceof C1305q3 ? ((C1305q3) stream).f11255a : new C1300p3(stream);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ boolean allMatch(Predicate predicate) {
        return this.f11248a.allMatch(predicate);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ boolean anyMatch(Predicate predicate) {
        return this.f11248a.anyMatch(predicate);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ Object b(C1271k c1271k) {
        return this.f11248a.collect(c1271k == null ? null : c1271k.f11206a);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f11248a.close();
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        return this.f11248a.collect(supplier, biConsumer, biConsumer2);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ long count() {
        return this.f11248a.count();
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 distinct() {
        return a(this.f11248a.distinct());
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 dropWhile(Predicate predicate) {
        return a(this.f11248a.dropWhile(predicate));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Stream stream = this.f11248a;
        if (obj instanceof C1300p3) {
            obj = ((C1300p3) obj).f11248a;
        }
        return stream.equals(obj);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 filter(Predicate predicate) {
        return a(this.f11248a.filter(predicate));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ C1206d findAny() {
        return j$.com.android.tools.r8.a.c(this.f11248a.findAny());
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ C1206d findFirst() {
        return j$.com.android.tools.r8.a.c(this.f11248a.findFirst());
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 flatMap(Function function) {
        return a(this.f11248a.flatMap(function));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ K flatMapToDouble(Function function) {
        return I.a(this.f11248a.flatMapToDouble(function));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ IntStream flatMapToInt(Function function) {
        return IntStream.VivifiedWrapper.convert(this.f11248a.flatMapToInt(function));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ B0 flatMapToLong(Function function) {
        return C1346z0.a(this.f11248a.flatMapToLong(function));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ void forEach(Consumer consumer) {
        this.f11248a.forEach(consumer);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ void forEachOrdered(Consumer consumer) {
        this.f11248a.forEachOrdered(consumer);
    }

    public final /* synthetic */ int hashCode() {
        return this.f11248a.hashCode();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ boolean isParallel() {
        return this.f11248a.isParallel();
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ Iterator iterator() {
        return this.f11248a.iterator();
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 limit(long j) {
        return a(this.f11248a.limit(j));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 map(Function function) {
        return a(this.f11248a.map(function));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ K mapToDouble(ToDoubleFunction toDoubleFunction) {
        return I.a(this.f11248a.mapToDouble(toDoubleFunction));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ IntStream mapToInt(ToIntFunction toIntFunction) {
        return IntStream.VivifiedWrapper.convert(this.f11248a.mapToInt(toIntFunction));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ B0 mapToLong(ToLongFunction toLongFunction) {
        return C1346z0.a(this.f11248a.mapToLong(toLongFunction));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ C1206d max(Comparator comparator) {
        return j$.com.android.tools.r8.a.c(this.f11248a.max(comparator));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ C1206d min(Comparator comparator) {
        return j$.com.android.tools.r8.a.c(this.f11248a.min(comparator));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ boolean noneMatch(Predicate predicate) {
        return this.f11248a.noneMatch(predicate);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i onClose(Runnable runnable) {
        return C1251g.a(this.f11248a.onClose(runnable));
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i parallel() {
        return C1251g.a(this.f11248a.parallel());
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 peek(Consumer consumer) {
        return a(this.f11248a.peek(consumer));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ C1206d reduce(BinaryOperator binaryOperator) {
        return j$.com.android.tools.r8.a.c(this.f11248a.reduce(binaryOperator));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        return this.f11248a.reduce(obj, biFunction, binaryOperator);
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ Object reduce(Object obj, BinaryOperator binaryOperator) {
        return this.f11248a.reduce(obj, binaryOperator);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i sequential() {
        return C1251g.a(this.f11248a.sequential());
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 skip(long j) {
        return a(this.f11248a.skip(j));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 sorted() {
        return a(this.f11248a.sorted());
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 sorted(Comparator comparator) {
        return a(this.f11248a.sorted(comparator));
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ Spliterator spliterator() {
        return j$.util.F.a(this.f11248a.spliterator());
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ InterfaceC1309r3 takeWhile(Predicate predicate) {
        return a(this.f11248a.takeWhile(predicate));
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ Object[] toArray() {
        return this.f11248a.toArray();
    }

    @Override // j$.util.stream.InterfaceC1309r3
    public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
        return this.f11248a.toArray(intFunction);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final /* synthetic */ InterfaceC1261i unordered() {
        return C1251g.a(this.f11248a.unordered());
    }
}
