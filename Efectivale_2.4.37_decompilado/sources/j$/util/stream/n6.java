package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public class n6 extends t6 implements DoubleConsumer {
    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.stream.t6
    public final void p(Object obj, int i6, int i7, Object obj2) {
        double[] dArr = (double[]) obj;
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj2;
        while (i6 < i7) {
            doubleConsumer.accept(dArr[i6]);
            i6++;
        }
    }

    @Override // j$.util.stream.t6
    public final int q(Object obj) {
        return ((double[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            g((DoubleConsumer) consumer);
        } else {
            if (h8.f12648a) {
                h8.a(getClass(), "{0} calling SpinedBuffer.OfDouble.forEach(Consumer)");
                throw null;
            }
            j$.util.c.a((m6) spliterator(), consumer);
        }
    }

    @Override // j$.util.stream.t6
    public final Object[] t() {
        return new double[8];
    }

    @Override // j$.util.stream.t6
    public final Object newArray(int i6) {
        return new double[i6];
    }

    @Override // java.util.function.DoubleConsumer
    public void accept(double d6) {
        u();
        double[] dArr = (double[]) this.f12823e;
        int i6 = this.f12572b;
        this.f12572b = i6 + 1;
        dArr[i6] = d6;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        j$.util.w0 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.m1(spliterator);
    }

    @Override // j$.util.stream.t6, java.lang.Iterable, j$.util.stream.d2, j$.util.stream.e2
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public j$.util.w0 spliterator() {
        return new m6(this, 0, this.f12573c, 0, this.f12572b);
    }

    public final String toString() {
        double[] dArr = (double[]) b();
        if (dArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.f12573c), Arrays.toString(dArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.f12573c), Arrays.toString(Arrays.copyOf(dArr, 200)));
    }
}
