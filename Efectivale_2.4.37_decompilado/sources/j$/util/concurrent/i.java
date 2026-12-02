package j$.util.concurrent;

import j$.util.Objects;
import j$.util.h1;
import j$.util.i1;
import j$.util.stream.w6;
import j$.util.stream.x6;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* loaded from: classes2.dex */
public final class i extends b implements Set, j$.util.d {
    private static final long serialVersionUID = 7249069246763182397L;

    @Override // java.util.Collection, j$.util.d
    public final /* synthetic */ x6 parallelStream() {
        return j$.util.c.f(this);
    }

    @Override // java.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        return w6.f(j$.util.c.f(this));
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return h1.a(spliterator());
    }

    @Override // java.util.Collection, j$.util.d
    public final /* synthetic */ x6 stream() {
        return j$.util.c.g(this);
    }

    @Override // java.util.Collection
    public final /* synthetic */ Stream stream() {
        return w6.f(j$.util.c.g(this));
    }

    @Override // java.util.Collection
    public final Object[] toArray(IntFunction intFunction) {
        return toArray((Object[]) intFunction.apply(0));
    }

    @Override // java.util.Collection, j$.util.d
    public final boolean removeIf(Predicate predicate) {
        Objects.requireNonNull(predicate);
        Object it = iterator();
        boolean z6 = false;
        while (true) {
            a aVar = (a) it;
            if (!aVar.hasNext()) {
                return z6;
            }
            if (predicate.test(((h) it).next())) {
                aVar.remove();
                z6 = true;
            }
        }
    }

    @Override // j$.util.concurrent.b, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f12396a.containsKey(obj);
    }

    @Override // j$.util.concurrent.b, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f12396a.remove(obj) != null;
    }

    @Override // j$.util.concurrent.b, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ConcurrentHashMap concurrentHashMap = this.f12396a;
        l[] lVarArr = concurrentHashMap.f12381a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        return new h(lVarArr, length, length, concurrentHashMap, 0);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Object it = iterator();
        int i6 = 0;
        while (((a) it).hasNext()) {
            i6 += ((h) it).next().hashCode();
        }
        return i6;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (set != this) {
            return containsAll(set) && set.containsAll(this);
        }
        return true;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set, j$.util.d
    public final i1 spliterator() {
        ConcurrentHashMap concurrentHashMap = this.f12396a;
        long j6 = concurrentHashMap.j();
        l[] lVarArr = concurrentHashMap.f12381a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        return new j(lVarArr, length, 0, length, j6 < 0 ? 0L : j6, 0);
    }

    @Override // java.lang.Iterable, j$.util.d
    public final void forEach(Consumer consumer) {
        consumer.getClass();
        l[] lVarArr = this.f12396a.f12381a;
        if (lVarArr == null) {
            return;
        }
        p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
        while (true) {
            l a7 = pVar.a();
            if (a7 == null) {
                return;
            } else {
                consumer.n(a7.f12407b);
            }
        }
    }
}
