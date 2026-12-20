package J5;

import com.google.android.gms.internal.mlkit_common.z8;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class C2 extends AbstractC0690b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3424b;

    public C2(int i10, int i11) {
        if (i11 < 0 || i11 > i10) {
            throw new IndexOutOfBoundsException(z8.n(i11, i10, "index"));
        }
        this.f3423a = i10;
        this.f3424b = i11;
    }

    public abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f3424b < this.f3423a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3424b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f3424b;
        this.f3424b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3424b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f3424b - 1;
        this.f3424b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3424b - 1;
    }
}
