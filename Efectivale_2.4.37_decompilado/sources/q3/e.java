package q3;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements List, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    private final List f14407b;

    private e(List list) {
        this.f14407b = DesugarCollections.unmodifiableList(list);
    }

    public static e a(List list) {
        return new e(list);
    }

    public static e b(Object... objArr) {
        return new e(Arrays.asList(objArr));
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        return this.f14407b.add(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        return this.f14407b.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f14407b.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f14407b.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f14407b.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.f14407b.equals(obj);
    }

    @Override // java.util.List
    public Object get(int i6) {
        return this.f14407b.get(i6);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f14407b.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f14407b.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f14407b.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f14407b.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f14407b.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return this.f14407b.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.f14407b.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        return this.f14407b.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        return this.f14407b.retainAll(collection);
    }

    @Override // java.util.List
    public Object set(int i6, Object obj) {
        return this.f14407b.set(i6, obj);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.f14407b.size();
    }

    @Override // java.util.List
    public List subList(int i6, int i7) {
        return this.f14407b.subList(i6, i7);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f14407b.toArray();
    }

    @Override // java.util.List
    public void add(int i6, Object obj) {
        this.f14407b.add(i6, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i6, Collection collection) {
        return this.f14407b.addAll(i6, collection);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i6) {
        return this.f14407b.listIterator(i6);
    }

    @Override // java.util.List
    public Object remove(int i6) {
        return this.f14407b.remove(i6);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f14407b.toArray(objArr);
    }
}
