package j$.util.stream;

import java.util.Arrays;
import java.util.Spliterator;

/* loaded from: classes2.dex */
public abstract class t6 extends c implements Iterable {

    /* renamed from: e, reason: collision with root package name */
    public Object f12823e;

    /* renamed from: f, reason: collision with root package name */
    public Object[] f12824f;

    public abstract Object newArray(int i6);

    public abstract void p(Object obj, int i6, int i7, Object obj2);

    public abstract int q(Object obj);

    public abstract j$.util.i1 spliterator();

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return j$.util.h1.a(spliterator());
    }

    public abstract Object[] t();

    public t6(int i6) {
        super(i6);
        this.f12823e = newArray(1 << this.f12571a);
    }

    public t6() {
        this.f12823e = newArray(16);
    }

    public final void s(long j6) {
        long q6;
        int i6 = this.f12573c;
        if (i6 == 0) {
            q6 = q(this.f12823e);
        } else {
            q6 = q(this.f12824f[i6]) + this.f12574d[i6];
        }
        if (j6 > q6) {
            if (this.f12824f == null) {
                Object[] t6 = t();
                this.f12824f = t6;
                this.f12574d = new long[8];
                t6[0] = this.f12823e;
            }
            int i7 = this.f12573c + 1;
            while (j6 > q6) {
                Object[] objArr = this.f12824f;
                if (i7 >= objArr.length) {
                    int length = objArr.length * 2;
                    this.f12824f = Arrays.copyOf(objArr, length);
                    this.f12574d = Arrays.copyOf(this.f12574d, length);
                }
                int i8 = this.f12571a;
                if (i7 != 0 && i7 != 1) {
                    i8 = Math.min((i8 + i7) - 1, 30);
                }
                int i9 = 1 << i8;
                this.f12824f[i7] = newArray(i9);
                long[] jArr = this.f12574d;
                jArr[i7] = jArr[i7 - 1] + q(this.f12824f[r6]);
                q6 += i9;
                i7++;
            }
        }
    }

    public final int r(long j6) {
        if (this.f12573c == 0) {
            if (j6 < this.f12572b) {
                return 0;
            }
            throw new IndexOutOfBoundsException(Long.toString(j6));
        }
        if (j6 >= count()) {
            throw new IndexOutOfBoundsException(Long.toString(j6));
        }
        for (int i6 = 0; i6 <= this.f12573c; i6++) {
            if (j6 < this.f12574d[i6] + q(this.f12824f[i6])) {
                return i6;
            }
        }
        throw new IndexOutOfBoundsException(Long.toString(j6));
    }

    public void f(int i6, Object obj) {
        long j6 = i6;
        long count = count() + j6;
        if (count > q(obj) || count < j6) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.f12573c == 0) {
            System.arraycopy(this.f12823e, 0, obj, i6, this.f12572b);
            return;
        }
        for (int i7 = 0; i7 < this.f12573c; i7++) {
            Object obj2 = this.f12824f[i7];
            System.arraycopy(obj2, 0, obj, i6, q(obj2));
            i6 += q(this.f12824f[i7]);
        }
        int i8 = this.f12572b;
        if (i8 > 0) {
            System.arraycopy(this.f12823e, 0, obj, i6, i8);
        }
    }

    public Object b() {
        long count = count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object newArray = newArray((int) count);
        f(0, newArray);
        return newArray;
    }

    public final void u() {
        long q6;
        if (this.f12572b == q(this.f12823e)) {
            if (this.f12824f == null) {
                Object[] t6 = t();
                this.f12824f = t6;
                this.f12574d = new long[8];
                t6[0] = this.f12823e;
            }
            int i6 = this.f12573c;
            int i7 = i6 + 1;
            Object[] objArr = this.f12824f;
            if (i7 >= objArr.length || objArr[i7] == null) {
                if (i6 == 0) {
                    q6 = q(this.f12823e);
                } else {
                    q6 = q(objArr[i6]) + this.f12574d[i6];
                }
                s(q6 + 1);
            }
            this.f12572b = 0;
            int i8 = this.f12573c + 1;
            this.f12573c = i8;
            this.f12823e = this.f12824f[i8];
        }
    }

    @Override // j$.util.stream.c
    public final void clear() {
        Object[] objArr = this.f12824f;
        if (objArr != null) {
            this.f12823e = objArr[0];
            this.f12824f = null;
            this.f12574d = null;
        }
        this.f12572b = 0;
        this.f12573c = 0;
    }

    public void g(Object obj) {
        for (int i6 = 0; i6 < this.f12573c; i6++) {
            Object obj2 = this.f12824f[i6];
            p(obj2, 0, q(obj2), obj);
        }
        p(this.f12823e, 0, this.f12572b, obj);
    }
}
