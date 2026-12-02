package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.stream.k1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C1273k1 implements Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final double[] f11207a;

    /* renamed from: b, reason: collision with root package name */
    public int f11208b;

    @Override // j$.util.stream.V0
    public final void i(Object obj, int i6) {
        int i7 = this.f11208b;
        System.arraycopy(this.f11207a, 0, (double[]) obj, i6, i7);
    }

    @Override // j$.util.stream.V0
    public final void j(Object obj) {
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj;
        for (int i6 = 0; i6 < this.f11208b; i6++) {
            doubleConsumer.accept(this.f11207a[i6]);
        }
    }

    public C1273k1(long j) {
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f11207a = new double[(int) j];
        this.f11208b = 0;
    }

    public C1273k1(double[] dArr) {
        this.f11207a = dArr;
        this.f11208b = dArr.length;
    }

    @Override // j$.util.stream.V0, j$.util.stream.W0
    public final j$.util.E spliterator() {
        int i6 = this.f11208b;
        double[] dArr = this.f11207a;
        Objects.requireNonNull(dArr);
        Spliterators.a(dArr.length, 0, i6);
        return new j$.util.L(dArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.W0
    public final Spliterator spliterator() {
        int i6 = this.f11208b;
        double[] dArr = this.f11207a;
        Objects.requireNonNull(dArr);
        Spliterators.a(dArr.length, 0, i6);
        return new j$.util.L(dArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.V0
    public final Object e() {
        double[] dArr = this.f11207a;
        int length = dArr.length;
        int i6 = this.f11208b;
        return length == i6 ? dArr : Arrays.copyOf(dArr, i6);
    }

    @Override // j$.util.stream.W0
    public final long count() {
        return this.f11208b;
    }

    public String toString() {
        double[] dArr = this.f11207a;
        return String.format("DoubleArrayNode[%d][%s]", Integer.valueOf(dArr.length - this.f11208b), Arrays.toString(dArr));
    }
}
