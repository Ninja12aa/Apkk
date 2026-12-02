package j$.util.stream;

import j$.util.Spliterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* renamed from: j$.util.stream.o3, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C1295o3 extends AbstractC1241e implements Consumer, Iterable {

    /* renamed from: e, reason: collision with root package name */
    public Object[] f11237e = new Object[1 << 4];

    /* renamed from: f, reason: collision with root package name */
    public Object[][] f11238f;

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    public final void p(long j) {
        long length;
        int i6 = this.f11146c;
        if (i6 == 0) {
            length = this.f11237e.length;
        } else {
            length = this.f11147d[i6] + this.f11238f[i6].length;
        }
        if (j > length) {
            if (this.f11238f == null) {
                Object[][] objArr = new Object[8];
                this.f11238f = objArr;
                this.f11147d = new long[8];
                objArr[0] = this.f11237e;
            }
            int i7 = i6 + 1;
            while (j > length) {
                Object[][] objArr2 = this.f11238f;
                if (i7 >= objArr2.length) {
                    int length2 = objArr2.length * 2;
                    this.f11238f = (Object[][]) Arrays.copyOf(objArr2, length2);
                    this.f11147d = Arrays.copyOf(this.f11147d, length2);
                }
                int i8 = this.f11144a;
                if (i7 != 0 && i7 != 1) {
                    i8 = Math.min((i8 + i7) - 1, 30);
                }
                int i9 = 1 << i8;
                this.f11238f[i7] = new Object[i9];
                long[] jArr = this.f11147d;
                jArr[i7] = jArr[i7 - 1] + r5[r7].length;
                length += i9;
                i7++;
            }
        }
    }

    @Override // j$.util.stream.AbstractC1241e
    public final void clear() {
        Object[][] objArr = this.f11238f;
        if (objArr != null) {
            this.f11237e = objArr[0];
            int i6 = 0;
            while (true) {
                Object[] objArr2 = this.f11237e;
                if (i6 >= objArr2.length) {
                    break;
                }
                objArr2[i6] = null;
                i6++;
            }
            this.f11238f = null;
            this.f11147d = null;
        } else {
            for (int i7 = 0; i7 < this.f11145b; i7++) {
                this.f11237e[i7] = null;
            }
        }
        this.f11145b = 0;
        this.f11146c = 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new j$.util.G(spliterator());
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer consumer) {
        for (int i6 = 0; i6 < this.f11146c; i6++) {
            for (Object obj : this.f11238f[i6]) {
                consumer.accept(obj);
            }
        }
        for (int i7 = 0; i7 < this.f11145b; i7++) {
            consumer.accept(this.f11237e[i7]);
        }
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        long length;
        int i6 = this.f11145b;
        Object[] objArr = this.f11237e;
        if (i6 == objArr.length) {
            if (this.f11238f == null) {
                Object[][] objArr2 = new Object[8];
                this.f11238f = objArr2;
                this.f11147d = new long[8];
                objArr2[0] = objArr;
            }
            int i7 = this.f11146c;
            int i8 = i7 + 1;
            Object[][] objArr3 = this.f11238f;
            if (i8 >= objArr3.length || objArr3[i8] == null) {
                if (i7 == 0) {
                    length = objArr.length;
                } else {
                    length = objArr3[i7].length + this.f11147d[i7];
                }
                p(length + 1);
            }
            this.f11145b = 0;
            int i9 = this.f11146c + 1;
            this.f11146c = i9;
            this.f11237e = this.f11238f[i9];
        }
        Object[] objArr4 = this.f11237e;
        int i10 = this.f11145b;
        this.f11145b = i10 + 1;
        objArr4[i10] = obj;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        forEach(new Z2(arrayList, 1));
        return "SpinedBuffer:" + arrayList.toString();
    }

    @Override // java.lang.Iterable
    public j$.util.Spliterator spliterator() {
        return new C1250f3(this, 0, this.f11146c, 0, this.f11145b);
    }
}
