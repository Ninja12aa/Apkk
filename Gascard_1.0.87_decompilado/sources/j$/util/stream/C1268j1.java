package j$.util.stream;

import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* renamed from: j$.util.stream.j1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1268j1 extends Y0 {
    @Override // j$.util.stream.W0
    public final W0 a(long j, long j6, IntFunction intFunction) {
        if (j == 0 && j6 == this.f11077c) {
            return this;
        }
        long count = this.f11075a.count();
        if (j >= count) {
            return this.f11076b.a(j - count, j6 - count, intFunction);
        }
        if (j6 > count) {
            return N1.n(EnumC1329v3.REFERENCE, this.f11075a.a(j, count, intFunction), this.f11076b.a(0L, j6 - count, intFunction));
        }
        return this.f11075a.a(j, j6, intFunction);
    }

    @Override // j$.util.stream.W0
    public final Spliterator spliterator() {
        return new B1(this);
    }

    @Override // j$.util.stream.W0
    public final void b(Object[] objArr, int i6) {
        Objects.requireNonNull(objArr);
        W0 w02 = this.f11075a;
        w02.b(objArr, i6);
        this.f11076b.b(objArr, i6 + ((int) w02.count()));
    }

    @Override // j$.util.stream.W0
    public final Object[] d(IntFunction intFunction) {
        long j = this.f11077c;
        if (j >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) j);
        b(objArr, 0);
        return objArr;
    }

    @Override // j$.util.stream.W0
    public final void forEach(Consumer consumer) {
        this.f11075a.forEach(consumer);
        this.f11076b.forEach(consumer);
    }

    public final String toString() {
        long j = this.f11077c;
        if (j < 32) {
            return String.format("ConcNode[%s.%s]", this.f11075a, this.f11076b);
        }
        return String.format("ConcNode[size=%d]", Long.valueOf(j));
    }
}
