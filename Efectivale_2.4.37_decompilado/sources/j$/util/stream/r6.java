package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public class r6 extends t6 implements LongConsumer {
    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.stream.t6
    public final void p(Object obj, int i6, int i7, Object obj2) {
        long[] jArr = (long[]) obj;
        LongConsumer longConsumer = (LongConsumer) obj2;
        while (i6 < i7) {
            longConsumer.accept(jArr[i6]);
            i6++;
        }
    }

    @Override // j$.util.stream.t6
    public final int q(Object obj) {
        return ((long[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            g((LongConsumer) consumer);
        } else {
            if (h8.f12648a) {
                h8.a(getClass(), "{0} calling SpinedBuffer.OfLong.forEach(Consumer)");
                throw null;
            }
            j$.util.c.c((q6) spliterator(), consumer);
        }
    }

    @Override // j$.util.stream.t6
    public final Object[] t() {
        return new long[8];
    }

    @Override // j$.util.stream.t6
    public final Object newArray(int i6) {
        return new long[i6];
    }

    @Override // java.util.function.LongConsumer
    public void accept(long j6) {
        u();
        long[] jArr = (long[]) this.f12823e;
        int i6 = this.f12572b;
        this.f12572b = i6 + 1;
        jArr[i6] = j6;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        j$.util.c1 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.l1(spliterator);
    }

    @Override // j$.util.stream.t6, java.lang.Iterable, j$.util.stream.d2, j$.util.stream.e2
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public j$.util.c1 spliterator() {
        return new q6(this, 0, this.f12573c, 0, this.f12572b);
    }

    public final String toString() {
        long[] jArr = (long[]) b();
        if (jArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f12573c), Arrays.toString(jArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f12573c), Arrays.toString(Arrays.copyOf(jArr, 200)));
    }
}
