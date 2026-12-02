package j$.util.stream;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.stream.l3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C1280l3 extends AbstractC1290n3 implements LongConsumer {
    @Override // j$.util.stream.AbstractC1290n3
    public final void p(Object obj, int i6, int i7, Object obj2) {
        long[] jArr = (long[]) obj;
        LongConsumer longConsumer = (LongConsumer) obj2;
        while (i6 < i7) {
            longConsumer.accept(jArr[i6]);
            i6++;
        }
    }

    @Override // j$.util.stream.AbstractC1290n3
    public final int q(Object obj) {
        return ((long[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            j((LongConsumer) consumer);
        } else {
            if (d4.f11143a) {
                d4.a(getClass(), "{0} calling SpinedBuffer.OfLong.forEach(Consumer)");
                throw null;
            }
            spliterator().forEachRemaining(consumer);
        }
    }

    @Override // j$.util.stream.AbstractC1290n3
    public final Object[] t() {
        return new long[8];
    }

    @Override // j$.util.stream.AbstractC1290n3
    public final Object newArray(int i6) {
        return new long[i6];
    }

    @Override // j$.util.stream.AbstractC1290n3
    public final long[] newArray(int i6) {
        return new long[i6];
    }

    @Override // java.util.function.LongConsumer
    public void accept(long j) {
        u();
        long[] jArr = (long[]) this.f11230e;
        int i6 = this.f11145b;
        this.f11145b = i6 + 1;
        jArr[i6] = j;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new j$.util.I(spliterator());
    }

    @Override // j$.util.stream.AbstractC1290n3, java.lang.Iterable, j$.util.stream.V0, j$.util.stream.W0
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public j$.util.B spliterator() {
        return new C1275k3(this, 0, this.f11146c, 0, this.f11145b);
    }

    public final String toString() {
        long[] jArr = (long[]) e();
        if (jArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f11146c), Arrays.toString(jArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f11146c), Arrays.toString(Arrays.copyOf(jArr, 200)));
    }
}
