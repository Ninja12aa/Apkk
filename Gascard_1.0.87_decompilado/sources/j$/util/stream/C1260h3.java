package j$.util.stream;

import j$.util.InterfaceC1352v;
import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.stream.h3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C1260h3 extends AbstractC1290n3 implements DoubleConsumer {
    @Override // j$.util.stream.AbstractC1290n3
    public final void p(Object obj, int i6, int i7, Object obj2) {
        double[] dArr = (double[]) obj;
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj2;
        while (i6 < i7) {
            doubleConsumer.accept(dArr[i6]);
            i6++;
        }
    }

    @Override // j$.util.stream.AbstractC1290n3
    public final int q(Object obj) {
        return ((double[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            j((DoubleConsumer) consumer);
        } else {
            if (d4.f11143a) {
                d4.a(getClass(), "{0} calling SpinedBuffer.OfDouble.forEach(Consumer)");
                throw null;
            }
            spliterator().forEachRemaining(consumer);
        }
    }

    @Override // j$.util.stream.AbstractC1290n3
    public final Object[] t() {
        return new double[8];
    }

    @Override // j$.util.stream.AbstractC1290n3
    public final Object newArray(int i6) {
        return new double[i6];
    }

    @Override // j$.util.stream.AbstractC1290n3
    public final double[] newArray(int i6) {
        return new double[i6];
    }

    @Override // java.util.function.DoubleConsumer
    public void accept(double d6) {
        u();
        double[] dArr = (double[]) this.f11230e;
        int i6 = this.f11145b;
        this.f11145b = i6 + 1;
        dArr[i6] = d6;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new j$.util.J(spliterator());
    }

    @Override // j$.util.stream.AbstractC1290n3, java.lang.Iterable, j$.util.stream.V0, j$.util.stream.W0
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public InterfaceC1352v spliterator() {
        return new C1255g3(this, 0, this.f11146c, 0, this.f11145b);
    }

    public final String toString() {
        double[] dArr = (double[]) e();
        if (dArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.f11146c), Arrays.toString(dArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.f11146c), Arrays.toString(Arrays.copyOf(dArr, 200)));
    }
}
