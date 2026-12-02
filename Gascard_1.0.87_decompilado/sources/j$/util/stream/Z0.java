package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public class Z0 implements W0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f11092a;

    /* renamed from: b, reason: collision with root package name */
    public int f11093b;

    public Z0(long j, IntFunction intFunction) {
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f11092a = (Object[]) intFunction.apply((int) j);
        this.f11093b = 0;
    }

    public Z0(Object[] objArr) {
        this.f11092a = objArr;
        this.f11093b = objArr.length;
    }

    @Override // j$.util.stream.W0
    public final Spliterator spliterator() {
        int i6 = this.f11093b;
        Object[] objArr = this.f11092a;
        Objects.requireNonNull(objArr);
        Spliterators.a(objArr.length, 0, i6);
        return new j$.util.K(objArr, 0, i6, 1040);
    }

    @Override // j$.util.stream.W0
    public final void b(Object[] objArr, int i6) {
        System.arraycopy(this.f11092a, 0, objArr, i6, this.f11093b);
    }

    @Override // j$.util.stream.W0
    public final Object[] d(IntFunction intFunction) {
        Object[] objArr = this.f11092a;
        if (objArr.length == this.f11093b) {
            return objArr;
        }
        throw new IllegalStateException();
    }

    @Override // j$.util.stream.W0
    public final long count() {
        return this.f11093b;
    }

    @Override // j$.util.stream.W0
    public final void forEach(Consumer consumer) {
        for (int i6 = 0; i6 < this.f11093b; i6++) {
            consumer.accept(this.f11092a[i6]);
        }
    }

    public String toString() {
        Object[] objArr = this.f11092a;
        return String.format("ArrayNode[%d][%s]", Integer.valueOf(objArr.length - this.f11093b), Arrays.toString(objArr));
    }
}
