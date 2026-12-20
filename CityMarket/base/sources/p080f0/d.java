package p080f0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p174kotlin.Metadata;
import p219nd.a;

/* JADX INFO: compiled from: IndexBasedArrayIterator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\u0010\b\n\u0002\b\u0004\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lf0/d;", "T", "", "", "startingSize", "<init>", "(I)V", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class d<T> implements Iterator<T>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27200c;

    public d(int i10) {
        this.f27198a = i10;
    }

    public abstract T b(int i10);

    public abstract void d(int i10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27199b < this.f27198a;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T tB = b(this.f27199b);
        this.f27199b++;
        this.f27200c = true;
        return tB;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f27200c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i10 = this.f27199b - 1;
        this.f27199b = i10;
        d(i10);
        this.f27198a--;
        this.f27200c = false;
    }
}
