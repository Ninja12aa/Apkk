package j$.util;

import j$.util.stream.w6;
import j$.util.stream.x6;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* loaded from: classes2.dex */
public class i implements Collection, Serializable, d {
    private static final long serialVersionUID = 3053995032091335093L;

    /* renamed from: a, reason: collision with root package name */
    public final Collection f12483a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12484b;

    @Override // java.util.Collection
    public final Object[] toArray(IntFunction intFunction) {
        return toArray((Object[]) intFunction.apply(0));
    }

    public i(Collection collection) {
        this.f12483a = (Collection) Objects.requireNonNull(collection);
        this.f12484b = this;
    }

    public i(Collection collection, Object obj) {
        this.f12483a = (Collection) Objects.requireNonNull(collection);
        this.f12484b = Objects.requireNonNull(obj);
    }

    @Override // java.util.Collection
    public final int size() {
        int size;
        synchronized (this.f12484b) {
            size = this.f12483a.size();
        }
        return size;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        boolean isEmpty;
        synchronized (this.f12484b) {
            isEmpty = this.f12483a.isEmpty();
        }
        return isEmpty;
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        boolean contains;
        synchronized (this.f12484b) {
            contains = this.f12483a.contains(obj);
        }
        return contains;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        Object[] array;
        synchronized (this.f12484b) {
            array = this.f12483a.toArray();
        }
        return array;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] array;
        synchronized (this.f12484b) {
            array = this.f12483a.toArray(objArr);
        }
        return array;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f12483a.iterator();
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        boolean add;
        synchronized (this.f12484b) {
            add = this.f12483a.add(obj);
        }
        return add;
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        boolean remove;
        synchronized (this.f12484b) {
            remove = this.f12483a.remove(obj);
        }
        return remove;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        boolean containsAll;
        synchronized (this.f12484b) {
            containsAll = this.f12483a.containsAll(collection);
        }
        return containsAll;
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        boolean addAll;
        synchronized (this.f12484b) {
            addAll = this.f12483a.addAll(collection);
        }
        return addAll;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        boolean removeAll;
        synchronized (this.f12484b) {
            removeAll = this.f12483a.removeAll(collection);
        }
        return removeAll;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        boolean retainAll;
        synchronized (this.f12484b) {
            retainAll = this.f12483a.retainAll(collection);
        }
        return retainAll;
    }

    @Override // java.util.Collection
    public final void clear() {
        synchronized (this.f12484b) {
            this.f12483a.clear();
        }
    }

    public final String toString() {
        String obj;
        synchronized (this.f12484b) {
            obj = this.f12483a.toString();
        }
        return obj;
    }

    @Override // java.lang.Iterable, j$.util.d
    public final void forEach(Consumer consumer) {
        synchronized (this.f12484b) {
            c.s(this.f12483a, consumer);
        }
    }

    @Override // java.util.Collection, j$.util.d
    public final boolean removeIf(Predicate predicate) {
        boolean z6;
        synchronized (this.f12484b) {
            Collection collection = this.f12483a;
            if (collection instanceof d) {
                z6 = ((d) collection).removeIf(predicate);
            } else {
                Objects.requireNonNull(predicate);
                Iterator it = collection.iterator();
                boolean z7 = false;
                while (it.hasNext()) {
                    if (predicate.test(it.next())) {
                        it.remove();
                        z7 = true;
                    }
                }
                z6 = z7;
            }
        }
        return z6;
    }

    @Override // java.util.Collection, java.lang.Iterable, j$.util.d, java.util.Set
    public final i1 spliterator() {
        return c.z(this.f12483a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return h1.a(c.z(this.f12483a));
    }

    @Override // java.util.Collection, j$.util.d
    public final x6 stream() {
        return c.A(this.f12483a);
    }

    @Override // java.util.Collection
    public final Stream stream() {
        return w6.f(c.A(this.f12483a));
    }

    @Override // java.util.Collection, j$.util.d
    public final x6 parallelStream() {
        return c.w(this.f12483a);
    }

    @Override // java.util.Collection
    public final Stream parallelStream() {
        return w6.f(c.w(this.f12483a));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        synchronized (this.f12484b) {
            objectOutputStream.defaultWriteObject();
        }
    }
}
