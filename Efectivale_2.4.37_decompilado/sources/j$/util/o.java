package j$.util;

import j$.util.stream.w6;
import j$.util.stream.x6;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* loaded from: classes2.dex */
public class o implements Collection, Serializable, d {
    private static final long serialVersionUID = 1820017752578914078L;

    /* renamed from: a, reason: collision with root package name */
    public final Collection f12514a;

    @Override // java.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        return w6.f(parallelStream());
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return h1.a(spliterator());
    }

    @Override // java.util.Collection
    public final /* synthetic */ Stream stream() {
        return w6.f(stream());
    }

    public o(Collection collection) {
        collection.getClass();
        this.f12514a = collection;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f12514a.size();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f12514a.isEmpty();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f12514a.contains(obj);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return this.f12514a.toArray();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f12514a.toArray(objArr);
    }

    public final String toString() {
        return this.f12514a.toString();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new n(this);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f12514a.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Iterable, j$.util.d
    public void forEach(Consumer consumer) {
        c.s(this.f12514a, consumer);
    }

    @Override // java.util.Collection, j$.util.d
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable, j$.util.d, java.util.Set
    public i1 spliterator() {
        return c.z(this.f12514a);
    }

    @Override // java.util.Collection, j$.util.d
    public x6 stream() {
        return c.A(this.f12514a);
    }

    @Override // java.util.Collection, j$.util.d
    public x6 parallelStream() {
        return c.w(this.f12514a);
    }

    @Override // java.util.Collection
    public final Object[] toArray(IntFunction intFunction) {
        return toArray((Object[]) intFunction.apply(0));
    }
}
