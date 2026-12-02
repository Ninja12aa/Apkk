package j$.util.stream;

import j$.util.C1203a;
import j$.util.C1207e;
import j$.util.InterfaceC1213k;
import j$.util.InterfaceC1352v;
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

/* loaded from: classes2.dex */
public interface K extends InterfaceC1261i {
    boolean allMatch(DoublePredicate doublePredicate);

    boolean anyMatch(DoublePredicate doublePredicate);

    C1207e average();

    InterfaceC1309r3 boxed();

    Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer);

    long count();

    K distinct();

    K dropWhile(DoublePredicate doublePredicate);

    K filter(DoublePredicate doublePredicate);

    C1207e findAny();

    C1207e findFirst();

    K flatMap(DoubleFunction doubleFunction);

    void forEach(DoubleConsumer doubleConsumer);

    void forEachOrdered(DoubleConsumer doubleConsumer);

    @Override // j$.util.stream.InterfaceC1261i
    InterfaceC1213k iterator();

    K limit(long j);

    K map(DoubleUnaryOperator doubleUnaryOperator);

    IntStream mapToInt(DoubleToIntFunction doubleToIntFunction);

    B0 mapToLong(DoubleToLongFunction doubleToLongFunction);

    InterfaceC1309r3 mapToObj(DoubleFunction doubleFunction);

    C1207e max();

    C1207e min();

    boolean noneMatch(DoublePredicate doublePredicate);

    @Override // j$.util.stream.InterfaceC1261i
    K parallel();

    K peek(DoubleConsumer doubleConsumer);

    double reduce(double d6, DoubleBinaryOperator doubleBinaryOperator);

    C1207e reduce(DoubleBinaryOperator doubleBinaryOperator);

    @Override // j$.util.stream.InterfaceC1261i
    K sequential();

    K skip(long j);

    K sorted();

    @Override // j$.util.stream.InterfaceC1261i
    InterfaceC1352v spliterator();

    double sum();

    C1203a summaryStatistics();

    K takeWhile(DoublePredicate doublePredicate);

    double[] toArray();
}
