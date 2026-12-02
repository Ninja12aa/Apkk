package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public interface U0 extends V0 {
    @Override // j$.util.stream.W0
    default void b(Object[] objArr, int i6) {
        Long[] lArr = (Long[]) objArr;
        if (d4.f11143a) {
            d4.a(getClass(), "{0} calling Node.OfInt.copyInto(Long[], int)");
            throw null;
        }
        long[] jArr = (long[]) e();
        for (int i7 = 0; i7 < jArr.length; i7++) {
            lArr[i6 + i7] = Long.valueOf(jArr[i7]);
        }
    }

    @Override // j$.util.stream.W0
    default void forEach(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            j((LongConsumer) consumer);
        } else {
            if (d4.f11143a) {
                d4.a(getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((j$.util.B) spliterator()).forEachRemaining(consumer);
        }
    }

    @Override // j$.util.stream.W0
    default W0 a(long j, long j6, IntFunction intFunction) {
        if (j == 0 && j6 == count()) {
            return this;
        }
        long j7 = j6 - j;
        j$.util.B b6 = (j$.util.B) spliterator();
        N0 B6 = N1.B(j7);
        B6.f(j7);
        for (int i6 = 0; i6 < j && b6.tryAdvance((LongConsumer) new T0(0)); i6++) {
        }
        if (j6 == count()) {
            b6.forEachRemaining((LongConsumer) B6);
        } else {
            for (int i7 = 0; i7 < j7 && b6.tryAdvance((LongConsumer) B6); i7++) {
            }
        }
        B6.end();
        return B6.build();
    }

    @Override // j$.util.stream.V0
    default long[] newArray(int i6) {
        return new long[i6];
    }
}
