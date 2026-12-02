package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public class r2 implements y1 {

    /* renamed from: a, reason: collision with root package name */
    public final double[] f12791a;

    /* renamed from: b, reason: collision with root package name */
    public int f12792b;

    @Override // j$.util.stream.e2
    public final /* synthetic */ void forEach(Consumer consumer) {
        u3.Q(this, consumer);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ e2 j(long j6, long j7, IntFunction intFunction) {
        return u3.T(this, j6, j7);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ Object[] m(IntFunction intFunction) {
        return u3.M(this, intFunction);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ int o() {
        return 0;
    }

    @Override // j$.util.stream.e2
    public final /* bridge */ /* synthetic */ e2 a(int i6) {
        a(i6);
        throw null;
    }

    @Override // j$.util.stream.d2, j$.util.stream.e2
    public final d2 a(int i6) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ void k(Object[] objArr, int i6) {
        u3.N(this, (Double[]) objArr, i6);
    }

    @Override // j$.util.stream.d2
    public final void f(int i6, Object obj) {
        int i7 = this.f12792b;
        System.arraycopy(this.f12791a, 0, (double[]) obj, i6, i7);
    }

    @Override // j$.util.stream.d2
    public final void g(Object obj) {
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj;
        for (int i6 = 0; i6 < this.f12792b; i6++) {
            doubleConsumer.accept(this.f12791a[i6]);
        }
    }

    public r2(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12791a = new double[(int) j6];
        this.f12792b = 0;
    }

    public r2(double[] dArr) {
        this.f12791a = dArr;
        this.f12792b = dArr.length;
    }

    @Override // j$.util.stream.d2, j$.util.stream.e2
    public final j$.util.f1 spliterator() {
        int i6 = this.f12792b;
        double[] dArr = this.f12791a;
        j$.util.w1.a(((double[]) Objects.requireNonNull(dArr)).length, 0, i6);
        return new j$.util.o1(dArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.e2
    public final j$.util.i1 spliterator() {
        int i6 = this.f12792b;
        double[] dArr = this.f12791a;
        j$.util.w1.a(((double[]) Objects.requireNonNull(dArr)).length, 0, i6);
        return new j$.util.o1(dArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.d2
    public final Object b() {
        double[] dArr = this.f12791a;
        int length = dArr.length;
        int i6 = this.f12792b;
        return length == i6 ? dArr : Arrays.copyOf(dArr, i6);
    }

    @Override // j$.util.stream.e2
    public final long count() {
        return this.f12792b;
    }

    public String toString() {
        double[] dArr = this.f12791a;
        return String.format("DoubleArrayNode[%d][%s]", Integer.valueOf(dArr.length - this.f12792b), Arrays.toString(dArr));
    }
}
