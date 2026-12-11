package n3;

import X2.E4;
import Y2.V;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public class t extends AbstractList {

    /* renamed from: S, reason: collision with root package name */
    public final List f11378S;

    public t(List list) {
        list.getClass();
        this.f11378S = list;
    }

    public final int a(int i5) {
        int size = this.f11378S.size();
        E4.g(i5, size);
        return size - i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        this.f11378S.add(a(i5), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f11378S.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        List list = this.f11378S;
        int size = list.size();
        E4.d(i5, size);
        return list.get((size - 1) - i5);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        return new s(this, this.f11378S.listIterator(a(i5)));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        List list = this.f11378S;
        int size = list.size();
        E4.d(i5, size);
        return list.remove((size - 1) - i5);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        subList(i5, i6).clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        List list = this.f11378S;
        int size = list.size();
        E4.d(i5, size);
        return list.set((size - 1) - i5, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11378S.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i5, int i6) {
        List list = this.f11378S;
        E4.h(i5, i6, list.size());
        return V.a(list.subList(a(i6), a(i5)));
    }
}
