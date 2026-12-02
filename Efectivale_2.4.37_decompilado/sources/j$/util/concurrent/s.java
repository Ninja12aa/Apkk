package j$.util.concurrent;

import j$.util.h1;
import j$.util.i1;
import j$.util.stream.w6;
import j$.util.stream.x6;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* loaded from: classes2.dex */
public final class s extends b implements j$.util.d {
    private static final long serialVersionUID = 2249069246763182397L;

    @Override // java.util.Collection, j$.util.d
    public final /* synthetic */ x6 parallelStream() {
        return j$.util.c.f(this);
    }

    @Override // java.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        return w6.f(j$.util.c.f(this));
    }

    @Override // java.util.Collection, java.lang.Iterable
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

    @Override // j$.util.concurrent.b, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f12396a.containsValue(obj);
    }

    @Override // j$.util.concurrent.b, java.util.Collection
    public final boolean remove(Object obj) {
        a aVar;
        if (obj == null) {
            return false;
        }
        Object it = iterator();
        do {
            aVar = (a) it;
            if (!aVar.hasNext()) {
                return false;
            }
        } while (!obj.equals(((h) it).next()));
        aVar.remove();
        return true;
    }

    @Override // j$.util.concurrent.b, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ConcurrentHashMap concurrentHashMap = this.f12396a;
        l[] lVarArr = concurrentHashMap.f12381a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        return new h(lVarArr, length, length, concurrentHashMap, 1);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // j$.util.concurrent.b, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Object it = iterator();
        boolean z6 = false;
        while (true) {
            a aVar = (a) it;
            if (!aVar.hasNext()) {
                return z6;
            }
            if (collection.contains(((h) it).next())) {
                aVar.remove();
                z6 = true;
            }
        }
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
                if (predicate.test(obj2) && concurrentHashMap.g(obj, null, obj2) != null) {
                    z6 = true;
                }
            }
        }
        return z6;
    }

    @Override // java.util.Collection, java.lang.Iterable, j$.util.d, java.util.Set
    public final i1 spliterator() {
        ConcurrentHashMap concurrentHashMap = this.f12396a;
        long j6 = concurrentHashMap.j();
        l[] lVarArr = concurrentHashMap.f12381a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        return new j(lVarArr, length, 0, length, j6 < 0 ? 0L : j6, 1);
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
                consumer.n(a7.f12408c);
            }
        }
    }
}
