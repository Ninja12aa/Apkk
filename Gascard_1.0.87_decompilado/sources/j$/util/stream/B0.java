package j$.util.stream;

import j$.util.C1205c;
import j$.util.C1207e;
import j$.util.C1209g;
import j$.util.InterfaceC1220s;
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

/* loaded from: classes2.dex */
public interface B0 extends InterfaceC1261i {
    boolean allMatch(LongPredicate longPredicate);

    boolean anyMatch(LongPredicate longPredicate);

    K asDoubleStream();

    C1207e average();

    InterfaceC1309r3 boxed();

    Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer);

    long count();

    B0 distinct();

    B0 dropWhile(LongPredicate longPredicate);

    B0 filter(LongPredicate longPredicate);

    C1209g findAny();

    C1209g findFirst();

    B0 flatMap(LongFunction longFunction);

    void forEach(LongConsumer longConsumer);

    void forEachOrdered(LongConsumer longConsumer);

    @Override // j$.util.stream.InterfaceC1261i
    InterfaceC1220s iterator();

    B0 limit(long j);

    B0 map(LongUnaryOperator longUnaryOperator);

    K mapToDouble(LongToDoubleFunction longToDoubleFunction);

    IntStream mapToInt(LongToIntFunction longToIntFunction);

    InterfaceC1309r3 mapToObj(LongFunction longFunction);

    C1209g max();

    C1209g min();

    boolean noneMatch(LongPredicate longPredicate);

    @Override // j$.util.stream.InterfaceC1261i
    B0 parallel();

    B0 peek(LongConsumer longConsumer);

    long reduce(long j, LongBinaryOperator longBinaryOperator);

    C1209g reduce(LongBinaryOperator longBinaryOperator);

    @Override // j$.util.stream.InterfaceC1261i
    B0 sequential();

    B0 skip(long j);

    B0 sorted();

    @Override // j$.util.stream.InterfaceC1261i
    j$.util.B spliterator();

    long sum();

    C1205c summaryStatistics();

    B0 takeWhile(LongPredicate longPredicate);

    long[] toArray();
}
