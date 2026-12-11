package Y2;

import java.util.List;
import java.util.ListIterator;

/* renamed from: Y2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0410f extends C0374b implements ListIterator {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ C0419g f4696W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0410f(C0419g c0419g) {
        super(c0419g);
        this.f4696W = c0419g;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C0419g c0419g = this.f4696W;
        boolean isEmpty = c0419g.isEmpty();
        a();
        ((ListIterator) this.f4646T).add(obj);
        c0419g.f4712X.getClass();
        if (isEmpty) {
            c0419g.a();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.f4646T).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.f4646T).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.f4646T).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.f4646T).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.f4646T).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0410f(C0419g c0419g, int i5) {
        super(c0419g, ((List) c0419g.f4708T).listIterator(i5));
        this.f4696W = c0419g;
    }
}
