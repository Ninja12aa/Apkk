package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public class j3 implements c2 {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f12676a;

    /* renamed from: b, reason: collision with root package name */
    public int f12677b;

    @Override // j$.util.stream.e2
    public final /* synthetic */ void forEach(Consumer consumer) {
        u3.S(this, consumer);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ e2 j(long j6, long j7, IntFunction intFunction) {
        return u3.V(this, j6, j7);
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
        u3.P(this, (Long[]) objArr, i6);
    }

    @Override // j$.util.stream.d2
    public final void f(int i6, Object obj) {
        int i7 = this.f12677b;
        System.arraycopy(this.f12676a, 0, (long[]) obj, i6, i7);
    }

    @Override // j$.util.stream.d2
    public final void g(Object obj) {
        LongConsumer longConsumer = (LongConsumer) obj;
        for (int i6 = 0; i6 < this.f12677b; i6++) {
            longConsumer.accept(this.f12676a[i6]);
        }
    }

    public j3(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12676a = new long[(int) j6];
        this.f12677b = 0;
    }

    public j3(long[] jArr) {
        this.f12676a = jArr;
        this.f12677b = jArr.length;
    }

    @Override // j$.util.stream.d2, j$.util.stream.e2
    public final j$.util.f1 spliterator() {
        int i6 = this.f12677b;
        long[] jArr = this.f12676a;
        j$.util.w1.a(((long[]) Objects.requireNonNull(jArr)).length, 0, i6);
        return new j$.util.v1(jArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.e2
    public final j$.util.i1 spliterator() {
        int i6 = this.f12677b;
        long[] jArr = this.f12676a;
        j$.util.w1.a(((long[]) Objects.requireNonNull(jArr)).length, 0, i6);
        return new j$.util.v1(jArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.d2
    public final Object b() {
        long[] jArr = this.f12676a;
        int length = jArr.length;
        int i6 = this.f12677b;
        return length == i6 ? jArr : Arrays.copyOf(jArr, i6);
    }

    @Override // j$.util.stream.e2
    public final long count() {
        return this.f12677b;
    }

    public String toString() {
        long[] jArr = this.f12676a;
        return String.format("LongArrayNode[%d][%s]", Integer.valueOf(jArr.length - this.f12677b), Arrays.toString(jArr));
    }
}
