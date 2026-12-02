package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public interface S0 extends V0 {
    @Override // j$.util.stream.W0
    default void b(Object[] objArr, int i6) {
        Integer[] numArr = (Integer[]) objArr;
        if (d4.f11143a) {
            d4.a(getClass(), "{0} calling Node.OfInt.copyInto(Integer[], int)");
            throw null;
        }
        int[] iArr = (int[]) e();
        for (int i7 = 0; i7 < iArr.length; i7++) {
            numArr[i6 + i7] = Integer.valueOf(iArr[i7]);
        }
    }

    @Override // j$.util.stream.W0
    default void forEach(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            j((IntConsumer) consumer);
        } else {
            if (d4.f11143a) {
                d4.a(getClass(), "{0} calling Node.OfInt.forEachRemaining(Consumer)");
                throw null;
            }
            ((j$.util.y) spliterator()).forEachRemaining(consumer);
        }
    }

    @Override // j$.util.stream.W0
    default W0 a(long j, long j6, IntFunction intFunction) {
        if (j == 0 && j6 == count()) {
            return this;
        }
        long j7 = j6 - j;
        j$.util.y yVar = (j$.util.y) spliterator();
        M0 z3 = N1.z(j7);
        z3.f(j7);
        for (int i6 = 0; i6 < j && yVar.tryAdvance((IntConsumer) new R0(0)); i6++) {
        }
        if (j6 == count()) {
            yVar.forEachRemaining((IntConsumer) z3);
        } else {
            for (int i7 = 0; i7 < j7 && yVar.tryAdvance((IntConsumer) z3); i7++) {
            }
        }
        z3.end();
        return z3.build();
    }

    @Override // j$.util.stream.V0
    default int[] newArray(int i6) {
        return new int[i6];
    }
}
