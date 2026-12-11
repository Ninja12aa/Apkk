package Y2;

import java.util.AbstractList;
import java.util.ListIterator;

/* renamed from: Y2.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0553v extends F implements ListIterator {

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f4907T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ AbstractList f4908U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0553v(AbstractList abstractList, ListIterator listIterator, int i5) {
        super(listIterator);
        this.f4907T = i5;
        this.f4908U = abstractList;
    }

    @Override // Y2.F
    public final Object a(Object obj) {
        switch (this.f4907T) {
            case 0:
                return ((Q7) ((C0562w) this.f4908U).f4915U).f(obj);
            default:
                return ((Q7) ((C0571x) this.f4908U).f4922U).f(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f4474S).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f4474S).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.f4474S).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f4474S).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
