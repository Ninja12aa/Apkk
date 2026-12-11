package n3;

import X2.E4;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class s implements ListIterator {

    /* renamed from: S, reason: collision with root package name */
    public boolean f11375S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ ListIterator f11376T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ t f11377U;

    public s(t tVar, ListIterator listIterator) {
        this.f11376T = listIterator;
        this.f11377U = tVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f11376T;
        listIterator.add(obj);
        listIterator.previous();
        this.f11375S = false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f11376T.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11376T.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        ListIterator listIterator = this.f11376T;
        if (!listIterator.hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f11375S = true;
        return listIterator.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11377U.a(this.f11376T.nextIndex());
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        ListIterator listIterator = this.f11376T;
        if (!listIterator.hasNext()) {
            throw new NoSuchElementException();
        }
        this.f11375S = true;
        return listIterator.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return nextIndex() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        E4.i(this.f11375S, "no calls to next() since the last call to remove()");
        this.f11376T.remove();
        this.f11375S = false;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        if (!this.f11375S) {
            throw new IllegalStateException();
        }
        this.f11376T.set(obj);
    }
}
