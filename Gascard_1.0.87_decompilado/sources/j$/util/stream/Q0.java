package j$.util.stream;

import j$.util.InterfaceC1352v;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public interface Q0 extends V0 {
    @Override // j$.util.stream.W0
    default void b(Object[] objArr, int i6) {
        Double[] dArr = (Double[]) objArr;
        if (d4.f11143a) {
            d4.a(getClass(), "{0} calling Node.OfDouble.copyInto(Double[], int)");
            throw null;
        }
        double[] dArr2 = (double[]) e();
        for (int i7 = 0; i7 < dArr2.length; i7++) {
            dArr[i6 + i7] = Double.valueOf(dArr2[i7]);
        }
    }

    @Override // j$.util.stream.W0
    default void forEach(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            j((DoubleConsumer) consumer);
        } else {
            if (d4.f11143a) {
                d4.a(getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((InterfaceC1352v) spliterator()).forEachRemaining(consumer);
        }
    }

    @Override // j$.util.stream.W0
    default W0 a(long j, long j6, IntFunction intFunction) {
        if (j == 0 && j6 == count()) {
            return this;
        }
        long j7 = j6 - j;
        InterfaceC1352v interfaceC1352v = (InterfaceC1352v) spliterator();
        L0 q6 = N1.q(j7);
        q6.f(j7);
        for (int i6 = 0; i6 < j && interfaceC1352v.tryAdvance((DoubleConsumer) new P0(0)); i6++) {
        }
        if (j6 == count()) {
            interfaceC1352v.forEachRemaining((DoubleConsumer) q6);
        } else {
            for (int i7 = 0; i7 < j7 && interfaceC1352v.tryAdvance((DoubleConsumer) q6); i7++) {
            }
        }
        q6.end();
        return q6.build();
    }

    @Override // j$.util.stream.V0
    default double[] newArray(int i6) {
        return new double[i6];
    }
}
