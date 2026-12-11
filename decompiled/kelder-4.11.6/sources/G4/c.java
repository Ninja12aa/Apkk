package G4;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class c extends b implements ListIterator {

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ e f1718V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, int i5) {
        super(eVar);
        this.f1718V = eVar;
        int a3 = eVar.a();
        if (i5 < 0 || i5 > a3) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, a3, "index: ", ", size: "));
        }
        this.f1716T = i5;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1716T > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1716T;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f1716T - 1;
        this.f1716T = i5;
        return this.f1718V.get(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1716T - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
