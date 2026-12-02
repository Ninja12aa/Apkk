package j$.util;

import j$.util.stream.x6;
import j$.util.stream.z6;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class u extends x {
    private static final long serialVersionUID = 7854390611657943733L;

    @Override // j$.util.o, java.lang.Iterable, j$.util.d
    public final void forEach(Consumer consumer) {
        Objects.requireNonNull(consumer);
        c.s(this.f12514a, new r(0, consumer));
    }

    @Override // j$.util.o, java.util.Collection, java.lang.Iterable, j$.util.d, java.util.Set
    public final i1 spliterator() {
        return new t(c.z(this.f12514a));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [j$.util.stream.x6, j$.util.stream.a] */
    @Override // j$.util.o, java.util.Collection, j$.util.d
    public final x6 stream() {
        i1 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.stream.a(spliterator, z6.j(spliterator), false);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [j$.util.stream.x6, j$.util.stream.a] */
    @Override // j$.util.o, java.util.Collection, j$.util.d
    public final x6 parallelStream() {
        i1 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.stream.a(spliterator, z6.j(spliterator), true);
    }

    @Override // j$.util.o, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new n(this);
    }

    @Override // j$.util.o, java.util.Collection
    public final Object[] toArray() {
        Object[] array = this.f12514a.toArray();
        for (int i6 = 0; i6 < array.length; i6++) {
            array[i6] = new s((Map.Entry) array[i6]);
        }
        return array;
    }

    @Override // j$.util.o, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] array = this.f12514a.toArray(objArr.length == 0 ? objArr : Arrays.copyOf(objArr, 0));
        for (int i6 = 0; i6 < array.length; i6++) {
            array[i6] = new s((Map.Entry) array[i6]);
        }
        if (array.length > objArr.length) {
            return array;
        }
        System.arraycopy(array, 0, objArr, 0, array.length);
        if (objArr.length > array.length) {
            objArr[array.length] = null;
        }
        return objArr;
    }

    @Override // j$.util.o, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return this.f12514a.contains(new s((Map.Entry) obj));
        }
        return false;
    }

    @Override // j$.util.o, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // j$.util.x, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (set.size() != this.f12514a.size()) {
            return false;
        }
        return containsAll(set);
    }
}
