package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public interface b0 extends g {
    IntStream A();

    boolean C();

    b0 a();

    j$.util.d0 average();

    b0 b();

    x6 boxed();

    b0 c();

    Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer);

    long count();

    b0 d(j$.util.r rVar);

    b0 distinct();

    b0 e();

    j$.util.d0 findAny();

    j$.util.d0 findFirst();

    void forEach(DoubleConsumer doubleConsumer);

    void forEachOrdered(DoubleConsumer doubleConsumer);

    @Override // j$.util.stream.g
    j$.util.j0 iterator();

    b0 limit(long j6);

    x6 mapToObj(DoubleFunction doubleFunction);

    j$.util.d0 max();

    j$.util.d0 min();

    boolean p();

    @Override // j$.util.stream.g
    b0 parallel();

    b0 peek(DoubleConsumer doubleConsumer);

    double reduce(double d6, DoubleBinaryOperator doubleBinaryOperator);

    j$.util.d0 reduce(DoubleBinaryOperator doubleBinaryOperator);

    @Override // j$.util.stream.g
    b0 sequential();

    b0 skip(long j6);

    b0 sorted();

    @Override // j$.util.stream.g
    j$.util.w0 spliterator();

    double sum();

    j$.util.y summaryStatistics();

    double[] toArray();

    boolean u();

    k1 v();
}
