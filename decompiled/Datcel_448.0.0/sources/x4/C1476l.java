package x4;

import java.util.List;
import java.util.ListIterator;

/* renamed from: x4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1476l extends C1468d implements ListIterator {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1477m f17562e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1476l(C1477m c1477m) {
        super(c1477m);
        this.f17562e = c1477m;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C1477m c1477m = this.f17562e;
        boolean isEmpty = c1477m.isEmpty();
        b().add(obj);
        c1477m.f17570f.f17575e++;
        if (isEmpty) {
            c1477m.i();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.f17538b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1476l(C1477m c1477m, int i9) {
        super(c1477m, ((List) c1477m.f17566b).listIterator(i9));
        this.f17562e = c1477m;
    }
}
