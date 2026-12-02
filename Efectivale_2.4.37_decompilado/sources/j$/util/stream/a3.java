package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public class a3 implements a2 {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f12544a;

    /* renamed from: b, reason: collision with root package name */
    public int f12545b;

    @Override // j$.util.stream.e2
    public final /* synthetic */ void forEach(Consumer consumer) {
        u3.R(this, consumer);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ e2 j(long j6, long j7, IntFunction intFunction) {
        return u3.U(this, j6, j7);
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
        u3.O(this, (Integer[]) objArr, i6);
    }

    @Override // j$.util.stream.d2
    public final void f(int i6, Object obj) {
        int i7 = this.f12545b;
        System.arraycopy(this.f12544a, 0, (int[]) obj, i6, i7);
    }

    @Override // j$.util.stream.d2
    public final void g(Object obj) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i6 = 0; i6 < this.f12545b; i6++) {
            intConsumer.accept(this.f12544a[i6]);
        }
    }

    public a3(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12544a = new int[(int) j6];
        this.f12545b = 0;
    }

    public a3(int[] iArr) {
        this.f12544a = iArr;
        this.f12545b = iArr.length;
    }

    @Override // j$.util.stream.d2, j$.util.stream.e2
    public final j$.util.f1 spliterator() {
        int i6 = this.f12545b;
        int[] iArr = this.f12544a;
        j$.util.w1.a(((int[]) Objects.requireNonNull(iArr)).length, 0, i6);
        return new j$.util.t1(iArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.e2
    public final j$.util.i1 spliterator() {
        int i6 = this.f12545b;
        int[] iArr = this.f12544a;
        j$.util.w1.a(((int[]) Objects.requireNonNull(iArr)).length, 0, i6);
        return new j$.util.t1(iArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.d2
    public final Object b() {
        int[] iArr = this.f12544a;
        int length = iArr.length;
        int i6 = this.f12545b;
        return length == i6 ? iArr : Arrays.copyOf(iArr, i6);
    }

    @Override // j$.util.stream.e2
    public final long count() {
        return this.f12545b;
    }

    public String toString() {
        int[] iArr = this.f12544a;
        return String.format("IntArrayNode[%d][%s]", Integer.valueOf(iArr.length - this.f12545b), Arrays.toString(iArr));
    }
}
