package H5;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2824b;

    public t(int i10, int i11) {
        if (i11 < 0 || i11 > i10) {
            throw new IndexOutOfBoundsException(q.c(i11, i10, "index"));
        }
        this.f2823a = i10;
        this.f2824b = i11;
    }

    public abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f2824b < this.f2823a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2824b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2824b;
        this.f2824b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2824b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2824b - 1;
        this.f2824b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2824b - 1;
    }
}
