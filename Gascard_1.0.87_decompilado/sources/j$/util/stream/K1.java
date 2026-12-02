package j$.util.stream;

import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class K1 extends C1295o3 implements W0, O0 {
    @Override // j$.util.stream.O0
    public final W0 build() {
        return this;
    }

    @Override // j$.util.stream.D2
    public final void end() {
    }

    @Override // j$.util.stream.W0
    public final void b(Object[] objArr, int i6) {
        long j = i6;
        long count = count() + j;
        if (count > objArr.length || count < j) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.f11146c == 0) {
            System.arraycopy(this.f11237e, 0, objArr, i6, this.f11145b);
            return;
        }
        for (int i7 = 0; i7 < this.f11146c; i7++) {
            Object[] objArr2 = this.f11238f[i7];
            System.arraycopy(objArr2, 0, objArr, i6, objArr2.length);
            i6 += this.f11238f[i7].length;
        }
        int i8 = this.f11145b;
        if (i8 > 0) {
            System.arraycopy(this.f11237e, 0, objArr, i6, i8);
        }
    }

    @Override // j$.util.stream.W0
    public final Object[] d(IntFunction intFunction) {
        long count = count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) count);
        b(objArr, 0);
        return objArr;
    }

    @Override // j$.util.stream.D2
    public final void f(long j) {
        clear();
        p(j);
    }
}
