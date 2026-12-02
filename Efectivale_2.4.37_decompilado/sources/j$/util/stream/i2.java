package j$.util.stream;

import j$.util.Objects;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public class i2 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f12653a;

    /* renamed from: b, reason: collision with root package name */
    public int f12654b;

    @Override // j$.util.stream.e2
    public final /* synthetic */ e2 j(long j6, long j7, IntFunction intFunction) {
        return u3.W(this, j6, j7, intFunction);
    }

    @Override // j$.util.stream.e2
    public final /* synthetic */ int o() {
        return 0;
    }

    @Override // j$.util.stream.e2
    public final e2 a(int i6) {
        throw new IndexOutOfBoundsException();
    }

    public i2(long j6, IntFunction intFunction) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f12653a = (Object[]) intFunction.apply((int) j6);
        this.f12654b = 0;
    }

    public i2(Object[] objArr) {
        this.f12653a = objArr;
        this.f12654b = objArr.length;
    }

    @Override // j$.util.stream.e2
    public final j$.util.i1 spliterator() {
        int i6 = this.f12654b;
        Object[] objArr = this.f12653a;
        j$.util.w1.a(((Object[]) Objects.requireNonNull(objArr)).length, 0, i6);
        return new j$.util.n1(objArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.e2
    public final void k(Object[] objArr, int i6) {
        System.arraycopy(this.f12653a, 0, objArr, i6, this.f12654b);
    }

    @Override // j$.util.stream.e2
    public final Object[] m(IntFunction intFunction) {
        Object[] objArr = this.f12653a;
        if (objArr.length == this.f12654b) {
            return objArr;
        }
        throw new IllegalStateException();
    }

    @Override // j$.util.stream.e2
    public final long count() {
        return this.f12654b;
    }

    @Override // j$.util.stream.e2
    public final void forEach(Consumer consumer) {
        for (int i6 = 0; i6 < this.f12654b; i6++) {
            consumer.n(this.f12653a[i6]);
        }
    }

    public String toString() {
        Object[] objArr = this.f12653a;
        return String.format("ArrayNode[%d][%s]", Integer.valueOf(objArr.length - this.f12654b), Arrays.toString(objArr));
    }
}
