package j$.util;

import java.io.Serializable;
import java.util.Collection;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* loaded from: classes2.dex */
public final class v implements java.util.Map, Serializable, Map {
    private static final long serialVersionUID = -1034234728574286014L;

    /* renamed from: a, reason: collision with root package name */
    public final java.util.Map f12942a;

    /* renamed from: b, reason: collision with root package name */
    public transient Set f12943b;

    /* renamed from: c, reason: collision with root package name */
    public transient u f12944c;

    /* renamed from: d, reason: collision with root package name */
    public transient o f12945d;

    public v(java.util.Map map) {
        map.getClass();
        this.f12942a = map;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f12942a.size();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f12942a.isEmpty();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f12942a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f12942a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f12942a.get(obj);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f12943b == null) {
            this.f12943b = DesugarCollections.unmodifiableSet(this.f12942a.keySet());
        }
        return this.f12943b;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [j$.util.u, j$.util.o] */
    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f12944c == null) {
            this.f12944c = new o(this.f12942a.entrySet());
        }
        return this.f12944c;
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f12945d == null) {
            this.f12945d = new o(this.f12942a.values());
        }
        return this.f12945d;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj == this || this.f12942a.equals(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f12942a.hashCode();
    }

    public final String toString() {
        return this.f12942a.toString();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final Object getOrDefault(Object obj, Object obj2) {
        return c.v(this.f12942a, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final void forEach(BiConsumer biConsumer) {
        c.t(this.f12942a, biConsumer);
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }
}
