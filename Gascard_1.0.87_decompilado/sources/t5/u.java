package t5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u extends AbstractC1725d {

    /* renamed from: H, reason: collision with root package name */
    public final ArrayList f13083H;

    public u(ArrayList arrayList) {
        this.f13083H = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        this.f13083H.add(AbstractC1729h.k(this, i6), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f13083H.clear();
    }

    @Override // t5.AbstractC1725d
    public final int d() {
        return this.f13083H.size();
    }

    @Override // t5.AbstractC1725d
    public final Object e(int i6) {
        return this.f13083H.remove(AbstractC1729h.j(this, i6));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        return this.f13083H.get(AbstractC1729h.j(this, i6));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new t(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new t(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        return this.f13083H.set(AbstractC1729h.j(this, i6), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i6) {
        return new t(this, i6);
    }
}
