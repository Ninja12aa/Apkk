package t5;

import java.util.ListIterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t implements ListIterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final ListIterator f13081H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ u f13082L;

    public t(u uVar, int i6) {
        this.f13082L = uVar;
        this.f13081H = uVar.f13083H.listIterator(AbstractC1729h.k(uVar, i6));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f13081H;
        listIterator.add(obj);
        listIterator.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f13081H.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f13081H.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f13081H.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return AbstractC1730i.c(this.f13082L) - this.f13081H.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f13081H.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return AbstractC1730i.c(this.f13082L) - this.f13081H.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f13081H.remove();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f13081H.set(obj);
    }
}
