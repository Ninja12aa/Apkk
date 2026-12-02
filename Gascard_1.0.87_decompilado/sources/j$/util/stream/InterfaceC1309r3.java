package j$.util.stream;

import j$.util.C1206d;
import java.util.Comparator;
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

/* renamed from: j$.util.stream.r3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC1309r3 extends InterfaceC1261i {
    boolean allMatch(Predicate predicate);

    boolean anyMatch(Predicate predicate);

    Object b(C1271k c1271k);

    Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2);

    long count();

    InterfaceC1309r3 distinct();

    InterfaceC1309r3 dropWhile(Predicate predicate);

    InterfaceC1309r3 filter(Predicate predicate);

    C1206d findAny();

    C1206d findFirst();

    InterfaceC1309r3 flatMap(Function function);

    K flatMapToDouble(Function function);

    IntStream flatMapToInt(Function function);

    B0 flatMapToLong(Function function);

    void forEach(Consumer consumer);

    void forEachOrdered(Consumer consumer);

    InterfaceC1309r3 limit(long j);

    InterfaceC1309r3 map(Function function);

    K mapToDouble(ToDoubleFunction toDoubleFunction);

    IntStream mapToInt(ToIntFunction toIntFunction);

    B0 mapToLong(ToLongFunction toLongFunction);

    C1206d max(Comparator comparator);

    C1206d min(Comparator comparator);

    boolean noneMatch(Predicate predicate);

    InterfaceC1309r3 peek(Consumer consumer);

    C1206d reduce(BinaryOperator binaryOperator);

    Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator);

    Object reduce(Object obj, BinaryOperator binaryOperator);

    InterfaceC1309r3 skip(long j);

    InterfaceC1309r3 sorted();

    InterfaceC1309r3 sorted(Comparator comparator);

    InterfaceC1309r3 takeWhile(Predicate predicate);

    Object[] toArray();

    Object[] toArray(IntFunction intFunction);
}
