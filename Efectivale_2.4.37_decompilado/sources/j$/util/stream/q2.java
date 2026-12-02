package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class q2 extends h2 {
    @Override // j$.util.stream.e2
    public final e2 j(long j6, long j7, IntFunction intFunction) {
        if (j6 == 0 && j7 == this.f12641c) {
            return this;
        }
        long count = this.f12639a.count();
        if (j6 >= count) {
            return this.f12640b.j(j6 - count, j7 - count, intFunction);
        }
        if (j7 > count) {
            return u3.f0(a7.REFERENCE, this.f12639a.j(j6, count, intFunction), this.f12640b.j(0L, j7 - count, intFunction));
        }
        return this.f12639a.j(j6, j7, intFunction);
    }

    @Override // j$.util.stream.e2
    public final j$.util.i1 spliterator() {
        return new i3(this);
    }

    @Override // j$.util.stream.e2
    public final void k(Object[] objArr, int i6) {
        Objects.requireNonNull(objArr);
        e2 e2Var = this.f12639a;
        e2Var.k(objArr, i6);
        this.f12640b.k(objArr, i6 + ((int) e2Var.count()));
    }

    @Override // j$.util.stream.e2
    public final Object[] m(IntFunction intFunction) {
        long j6 = this.f12641c;
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) j6);
        k(objArr, 0);
        return objArr;
    }

    @Override // j$.util.stream.e2
    public final void forEach(Consumer consumer) {
        this.f12639a.forEach(consumer);
        this.f12640b.forEach(consumer);
    }

    public final String toString() {
        long j6 = this.f12641c;
        return j6 < 32 ? String.format("ConcNode[%s.%s]", this.f12639a, this.f12640b) : String.format("ConcNode[size=%d]", Long.valueOf(j6));
    }
}
