package j$.util.stream;

import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class r3 extends u6 implements e2, w1 {
    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d6) {
        u3.D();
        throw null;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void accept(int i6) {
        u3.K();
        throw null;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    @Override // j$.util.stream.w1
    public final e2 build() {
        return this;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final void end() {
    }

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

    @Override // j$.util.stream.e2
    public final void k(Object[] objArr, int i6) {
        long j6 = i6;
        long count = count() + j6;
        if (count > objArr.length || count < j6) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.f12573c == 0) {
            System.arraycopy(this.f12847e, 0, objArr, i6, this.f12572b);
            return;
        }
        for (int i7 = 0; i7 < this.f12573c; i7++) {
            Object[] objArr2 = this.f12848f[i7];
            System.arraycopy(objArr2, 0, objArr, i6, objArr2.length);
            i6 += this.f12848f[i7].length;
        }
        int i8 = this.f12572b;
        if (i8 > 0) {
            System.arraycopy(this.f12847e, 0, objArr, i6, i8);
        }
    }

    @Override // j$.util.stream.e2
    public final Object[] m(IntFunction intFunction) {
        long count = count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) count);
        k(objArr, 0);
        return objArr;
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        clear();
        p(j6);
    }
}
