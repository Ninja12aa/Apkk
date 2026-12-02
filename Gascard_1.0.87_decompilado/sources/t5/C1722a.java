package t5;

import B.AbstractC0025m0;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1722a extends G5.a implements ListIterator {

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ AbstractC1724c f13067Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1722a(AbstractC1724c abstractC1724c, int i6) {
        super(abstractC1724c);
        this.f13067Q = abstractC1724c;
        int d6 = abstractC1724c.d();
        if (i6 >= 0 && i6 <= d6) {
            this.f1112L = i6;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, d6, "index: ", ", size: "));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f1112L > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1112L;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f1112L - 1;
            this.f1112L = i6;
            return this.f13067Q.get(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1112L - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
