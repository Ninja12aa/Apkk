package j$.util.stream;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public class u6 extends c implements Consumer, Iterable {

    /* renamed from: e, reason: collision with root package name */
    public Object[] f12847e = new Object[1 << 4];

    /* renamed from: f, reason: collision with root package name */
    public Object[][] f12848f;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return j$.util.h1.a(spliterator());
    }

    public final void p(long j6) {
        long length;
        int i6 = this.f12573c;
        if (i6 == 0) {
            length = this.f12847e.length;
        } else {
            length = this.f12574d[i6] + this.f12848f[i6].length;
        }
        if (j6 > length) {
            if (this.f12848f == null) {
                Object[][] objArr = new Object[8];
                this.f12848f = objArr;
                this.f12574d = new long[8];
                objArr[0] = this.f12847e;
            }
            int i7 = i6 + 1;
            while (j6 > length) {
                Object[][] objArr2 = this.f12848f;
                if (i7 >= objArr2.length) {
                    int length2 = objArr2.length * 2;
                    this.f12848f = (Object[][]) Arrays.copyOf(objArr2, length2);
                    this.f12574d = Arrays.copyOf(this.f12574d, length2);
                }
                int i8 = this.f12571a;
                if (i7 != 0 && i7 != 1) {
                    i8 = Math.min((i8 + i7) - 1, 30);
                }
                int i9 = 1 << i8;
                this.f12848f[i7] = new Object[i9];
                long[] jArr = this.f12574d;
                jArr[i7] = jArr[i7 - 1] + r5[r7].length;
                length += i9;
                i7++;
            }
        }
    }

    @Override // j$.util.stream.c
    public final void clear() {
        Object[][] objArr = this.f12848f;
        if (objArr != null) {
            this.f12847e = objArr[0];
            int i6 = 0;
            while (true) {
                Object[] objArr2 = this.f12847e;
                if (i6 >= objArr2.length) {
                    break;
                }
                objArr2[i6] = null;
                i6++;
            }
            this.f12848f = null;
            this.f12574d = null;
        } else {
            for (int i7 = 0; i7 < this.f12572b; i7++) {
                this.f12847e[i7] = null;
            }
        }
        this.f12572b = 0;
        this.f12573c = 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        j$.util.i1 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.j1(spliterator);
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer consumer) {
        for (int i6 = 0; i6 < this.f12573c; i6++) {
            for (Object obj : this.f12848f[i6]) {
                consumer.n(obj);
            }
        }
        for (int i7 = 0; i7 < this.f12572b; i7++) {
            consumer.n(this.f12847e[i7]);
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void n(Object obj) {
        long length;
        int i6 = this.f12572b;
        Object[] objArr = this.f12847e;
        if (i6 == objArr.length) {
            if (this.f12848f == null) {
                Object[][] objArr2 = new Object[8];
                this.f12848f = objArr2;
                this.f12574d = new long[8];
                objArr2[0] = objArr;
            }
            int i7 = this.f12573c;
            int i8 = i7 + 1;
            Object[][] objArr3 = this.f12848f;
            if (i8 >= objArr3.length || objArr3[i8] == null) {
                if (i7 == 0) {
                    length = objArr.length;
                } else {
                    length = objArr3[i7].length + this.f12574d[i7];
                }
                p(length + 1);
            }
            this.f12572b = 0;
            int i9 = this.f12573c + 1;
            this.f12573c = i9;
            this.f12847e = this.f12848f[i9];
        }
        Object[] objArr4 = this.f12847e;
        int i10 = this.f12572b;
        this.f12572b = i10 + 1;
        objArr4[i10] = obj;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(arrayList);
        forEach(new j$.util.r(8, arrayList));
        return "SpinedBuffer:" + arrayList.toString();
    }

    @Override // java.lang.Iterable
    public j$.util.i1 spliterator() {
        return new l6(this, 0, this.f12573c, 0, this.f12572b);
    }
}
