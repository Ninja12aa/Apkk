package x4;

import java.util.AbstractList;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class a0 extends w0 implements ListIterator {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17525b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractList f17526c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(AbstractList abstractList, ListIterator listIterator, int i9) {
        super(listIterator);
        this.f17525b = i9;
        this.f17526c = abstractList;
    }

    @Override // x4.w0
    public final Object a(Object obj) {
        switch (this.f17525b) {
            case 0:
                return ((b0) this.f17526c).f17533b.apply(obj);
            default:
                return ((c0) this.f17526c).f17536b.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f17612a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f17612a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.f17612a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f17612a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
