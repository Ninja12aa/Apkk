package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public class C1 implements U0 {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f10920a;

    /* renamed from: b, reason: collision with root package name */
    public int f10921b;

    @Override // j$.util.stream.V0
    public final void i(Object obj, int i6) {
        int i7 = this.f10921b;
        System.arraycopy(this.f10920a, 0, (long[]) obj, i6, i7);
    }

    @Override // j$.util.stream.V0
    public final void j(Object obj) {
        LongConsumer longConsumer = (LongConsumer) obj;
        for (int i6 = 0; i6 < this.f10921b; i6++) {
            longConsumer.accept(this.f10920a[i6]);
        }
    }

    public C1(long j) {
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f10920a = new long[(int) j];
        this.f10921b = 0;
    }

    public C1(long[] jArr) {
        this.f10920a = jArr;
        this.f10921b = jArr.length;
    }

    @Override // j$.util.stream.V0, j$.util.stream.W0
    public final j$.util.E spliterator() {
        int i6 = this.f10921b;
        long[] jArr = this.f10920a;
        Objects.requireNonNull(jArr);
        Spliterators.a(jArr.length, 0, i6);
        return new j$.util.T(jArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.W0
    public final Spliterator spliterator() {
        int i6 = this.f10921b;
        long[] jArr = this.f10920a;
        Objects.requireNonNull(jArr);
        Spliterators.a(jArr.length, 0, i6);
        return new j$.util.T(jArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.V0
    public final Object e() {
        long[] jArr = this.f10920a;
        int length = jArr.length;
        int i6 = this.f10921b;
        return length == i6 ? jArr : Arrays.copyOf(jArr, i6);
    }

    @Override // j$.util.stream.W0
    public final long count() {
        return this.f10921b;
    }

    public String toString() {
        long[] jArr = this.f10920a;
        return String.format("LongArrayNode[%d][%s]", Integer.valueOf(jArr.length - this.f10921b), Arrays.toString(jArr));
    }
}
