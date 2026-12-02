package j$.util.concurrent;

import j$.util.h1;
import j$.util.i1;
import j$.util.stream.w6;
import j$.util.stream.x6;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* loaded from: classes2.dex */
public final class e extends b implements Set, j$.util.d {
    private static final long serialVersionUID = 2249069246763182397L;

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

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        return this.f12396a.f(entry.getKey(), entry.getValue(), false) == null;
    }

    @Override // j$.util.concurrent.b, java.util.Collection
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        Object obj2;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = this.f12396a.get(key)) == null || (value = entry.getValue()) == null) {
            return false;
        }
        return value == obj2 || value.equals(obj2);
    }

    @Override // j$.util.concurrent.b, java.util.Collection
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (value = entry.getValue()) != null && this.f12396a.remove(key, value);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [j$.util.concurrent.a, java.util.Iterator] */
    @Override // j$.util.concurrent.b, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ConcurrentHashMap concurrentHashMap = this.f12396a;
        l[] lVarArr = concurrentHashMap.f12381a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        return new a(lVarArr, length, length, concurrentHashMap);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (this.f12396a.f(entry.getKey(), entry.getValue(), false) == null) {
                z6 = true;
            }
        }
        return z6;
    }

    @Override // java.util.Collection, j$.util.d
    public final boolean removeIf(Predicate predicate) {
        ConcurrentHashMap concurrentHashMap = this.f12396a;
        predicate.getClass();
        l[] lVarArr = concurrentHashMap.f12381a;
        boolean z6 = false;
        if (lVarArr != null) {
            p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a7 = pVar.a();
                if (a7 == null) {
                    break;
                }
                Object obj = a7.f12407b;
                Object obj2 = a7.f12408c;
                if (predicate.test(new AbstractMap.SimpleImmutableEntry(obj, obj2)) && concurrentHashMap.g(obj, null, obj2) != null) {
                    z6 = true;
                }
            }
        }
        return z6;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        l[] lVarArr = this.f12396a.f12381a;
        int i6 = 0;
        if (lVarArr != null) {
            p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a7 = pVar.a();
                if (a7 == null) {
                    break;
                }
                i6 += a7.hashCode();
            }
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
        return new f(lVarArr, length, 0, length, j6 >= 0 ? j6 : 0L, concurrentHashMap);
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
                consumer.n(new k(a7.f12407b, a7.f12408c, this.f12396a));
            }
        }
    }
}
