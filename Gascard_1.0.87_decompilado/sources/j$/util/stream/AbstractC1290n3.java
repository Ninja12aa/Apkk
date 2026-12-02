package j$.util.stream;

import j$.util.Spliterator;
import java.util.Arrays;

/* renamed from: j$.util.stream.n3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1290n3 extends AbstractC1241e implements Iterable {

    /* renamed from: e, reason: collision with root package name */
    public Object f11230e;

    /* renamed from: f, reason: collision with root package name */
    public Object[] f11231f;

    public abstract Object newArray(int i6);

    public abstract void p(Object obj, int i6, int i7, Object obj2);

    public abstract int q(Object obj);

    public abstract Spliterator spliterator();

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    public abstract Object[] t();

    public AbstractC1290n3(int i6) {
        super(i6);
        this.f11230e = newArray(1 << this.f11144a);
    }

    public AbstractC1290n3() {
        this.f11230e = newArray(16);
    }

    public final void s(long j) {
        long q6;
        int i6 = this.f11146c;
        if (i6 == 0) {
            q6 = q(this.f11230e);
        } else {
            q6 = q(this.f11231f[i6]) + this.f11147d[i6];
        }
        if (j > q6) {
            if (this.f11231f == null) {
                Object[] t6 = t();
                this.f11231f = t6;
                this.f11147d = new long[8];
                t6[0] = this.f11230e;
            }
            int i7 = this.f11146c + 1;
            while (j > q6) {
                Object[] objArr = this.f11231f;
                if (i7 >= objArr.length) {
                    int length = objArr.length * 2;
                    this.f11231f = Arrays.copyOf(objArr, length);
                    this.f11147d = Arrays.copyOf(this.f11147d, length);
                }
                int i8 = this.f11144a;
                if (i7 != 0 && i7 != 1) {
                    i8 = Math.min((i8 + i7) - 1, 30);
                }
                int i9 = 1 << i8;
                this.f11231f[i7] = newArray(i9);
                long[] jArr = this.f11147d;
                jArr[i7] = jArr[i7 - 1] + q(this.f11231f[r6]);
                q6 += i9;
                i7++;
            }
        }
    }

    public final int r(long j) {
        if (this.f11146c == 0) {
            if (j < this.f11145b) {
                return 0;
            }
            throw new IndexOutOfBoundsException(Long.toString(j));
        }
        if (j >= count()) {
            throw new IndexOutOfBoundsException(Long.toString(j));
        }
        for (int i6 = 0; i6 <= this.f11146c; i6++) {
            if (j < this.f11147d[i6] + q(this.f11231f[i6])) {
                return i6;
            }
        }
        throw new IndexOutOfBoundsException(Long.toString(j));
    }

    public void i(Object obj, int i6) {
        long j = i6;
        long count = count() + j;
        if (count > q(obj) || count < j) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.f11146c == 0) {
            System.arraycopy(this.f11230e, 0, obj, i6, this.f11145b);
            return;
        }
        for (int i7 = 0; i7 < this.f11146c; i7++) {
            Object obj2 = this.f11231f[i7];
            System.arraycopy(obj2, 0, obj, i6, q(obj2));
            i6 += q(this.f11231f[i7]);
        }
        int i8 = this.f11145b;
        if (i8 > 0) {
            System.arraycopy(this.f11230e, 0, obj, i6, i8);
        }
    }

    public Object e() {
        long count = count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object newArray = newArray((int) count);
        i(newArray, 0);
        return newArray;
    }

    public final void u() {
        long q6;
        if (this.f11145b == q(this.f11230e)) {
            if (this.f11231f == null) {
                Object[] t6 = t();
                this.f11231f = t6;
                this.f11147d = new long[8];
                t6[0] = this.f11230e;
            }
            int i6 = this.f11146c;
            int i7 = i6 + 1;
            Object[] objArr = this.f11231f;
            if (i7 >= objArr.length || objArr[i7] == null) {
                if (i6 == 0) {
                    q6 = q(this.f11230e);
                } else {
                    q6 = q(objArr[i6]) + this.f11147d[i6];
                }
                s(q6 + 1);
            }
            this.f11145b = 0;
            int i8 = this.f11146c + 1;
            this.f11146c = i8;
            this.f11230e = this.f11231f[i8];
        }
    }

    @Override // j$.util.stream.AbstractC1241e
    public final void clear() {
        Object[] objArr = this.f11231f;
        if (objArr != null) {
            this.f11230e = objArr[0];
            this.f11231f = null;
            this.f11147d = null;
        }
        this.f11145b = 0;
        this.f11146c = 0;
    }

    public void j(Object obj) {
        for (int i6 = 0; i6 < this.f11146c; i6++) {
            Object obj2 = this.f11231f[i6];
            p(obj2, 0, q(obj2), obj);
        }
        p(this.f11230e, 0, this.f11145b, obj);
    }
}
