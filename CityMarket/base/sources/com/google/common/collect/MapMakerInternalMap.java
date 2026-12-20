package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap.h;
import com.google.common.collect.MapMakerInternalMap.m;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class MapMakerInternalMap<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C2372a f20713j = new C2372a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f20714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient int f20715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient m<K, V, E, S>[] f20716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.common.base.e<Object> f20718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient i<K, V, E, S> f20719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient k f20720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient u f20721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient f f20722i;

    public static final class A<K, V> extends m<K, V, z<K, V>, A<K, V>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ReferenceQueue<K> f20723h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ReferenceQueue<V> f20724i;

        public A(MapMakerInternalMap<K, V, z<K, V>, A<K, V>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
            this.f20723h = new ReferenceQueue<>();
            this.f20724i = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final void e() {
            while (this.f20723h.poll() != null) {
            }
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final void f() {
            a(this.f20723h);
            b(this.f20724i);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final m k() {
            return this;
        }
    }

    public interface B<K, V, E extends h<K, V, E>> extends h<K, V, E> {
        C<K, V, E> getValueReference();
    }

    public interface C<K, V, E extends h<K, V, E>> {
        C a(ReferenceQueue referenceQueue, B b10);

        E b();

        void clear();

        V get();
    }

    public static final class D<K, V, E extends h<K, V, E>> extends WeakReference<V> implements C<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f20725a;

        public D(ReferenceQueue<V> referenceQueue, V v10, E e10) {
            super(v10, referenceQueue);
            this.f20725a = e10;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.C
        public final C a(ReferenceQueue referenceQueue, B b10) {
            return new D(referenceQueue, get(), b10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.C
        public final E b() {
            return this.f20725a;
        }
    }

    public final class E extends AbstractC2379c<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f20726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f20727b;

        public E(K k10, V v10) {
            this.f20726a = k10;
            this.f20727b = v10;
        }

        @Override // com.google.common.collect.AbstractC2379c, java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f20726a.equals(entry.getKey()) && this.f20727b.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f20726a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f20727b;
        }

        @Override // com.google.common.collect.AbstractC2379c, java.util.Map.Entry
        public final int hashCode() {
            return this.f20726a.hashCode() ^ this.f20727b.hashCode();
        }

        @Override // com.google.common.collect.AbstractC2379c, java.util.Map.Entry
        public final V setValue(V v10) {
            V v11 = (V) MapMakerInternalMap.this.put(this.f20726a, v10);
            this.f20727b = v10;
            return v11;
        }
    }

    public enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.a.f20523a;
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.b.f20524a;
            }
        };

        /* synthetic */ Strength(C2372a c2372a) {
            this();
        }

        public abstract com.google.common.base.e<Object> defaultEquivalence();
    }

    /* JADX INFO: renamed from: com.google.common.collect.MapMakerInternalMap$a, reason: case insensitive filesystem */
    public class C2372a implements C<Object, Object, C2375d> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.MapMakerInternalMap.C
        public final C a(ReferenceQueue referenceQueue, B b10) {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.C
        public final /* bridge */ /* synthetic */ h b() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.C
        public final void clear() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.C
        public final Object get() {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.MapMakerInternalMap$b, reason: case insensitive filesystem */
    public static abstract class AbstractC2373b<K, V, E extends h<K, V, E>> implements h<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f20729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f20730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E f20731c;

        public AbstractC2373b(K k10, int i10, E e10) {
            this.f20729a = k10;
            this.f20730b = i10;
            this.f20731c = e10;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int getHash() {
            return this.f20730b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final K getKey() {
            return this.f20729a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final E getNext() {
            return this.f20731c;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.MapMakerInternalMap$c, reason: case insensitive filesystem */
    public static abstract class AbstractC2374c<K, V, E extends h<K, V, E>> extends WeakReference<K> implements h<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final E f20733b;

        public AbstractC2374c(ReferenceQueue<K> referenceQueue, K k10, int i10, E e10) {
            super(k10, referenceQueue);
            this.f20732a = i10;
            this.f20733b = e10;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int getHash() {
            return this.f20732a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final K getKey() {
            return get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final E getNext() {
            return this.f20733b;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.MapMakerInternalMap$d, reason: case insensitive filesystem */
    public static final class C2375d implements h<Object, Object, C2375d> {
        private C2375d() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int getHash() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final h getNext() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.MapMakerInternalMap$e, reason: case insensitive filesystem */
    public final class C2376e extends MapMakerInternalMap<K, V, E, S>.g<Map.Entry<K, V>> {
        public C2376e(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }
    }

    public final class f extends l<Map.Entry<K, V>> {
        public f() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            MapMakerInternalMap mapMakerInternalMap;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = (mapMakerInternalMap = MapMakerInternalMap.this).get(key)) != null && mapMakerInternalMap.f20719f.c().defaultEquivalence().c(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new C2376e(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && MapMakerInternalMap.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    public abstract class g<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20736b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public m<K, V, E, S> f20737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public AtomicReferenceArray<E> f20738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public E f20739e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public MapMakerInternalMap<K, V, E, S>.E f20740f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public MapMakerInternalMap<K, V, E, S>.E f20741g;

        public g() {
            this.f20735a = MapMakerInternalMap.this.f20716c.length - 1;
            a();
        }

        public final void a() {
            this.f20740f = null;
            if (e() || f()) {
                return;
            }
            while (true) {
                int i10 = this.f20735a;
                if (i10 < 0) {
                    return;
                }
                m<K, V, E, S>[] mVarArr = MapMakerInternalMap.this.f20716c;
                this.f20735a = i10 - 1;
                m<K, V, E, S> mVar = mVarArr[i10];
                this.f20737c = mVar;
                if (mVar.f20746b != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f20737c.f20749e;
                    this.f20738d = atomicReferenceArray;
                    this.f20736b = atomicReferenceArray.length() - 1;
                    if (f()) {
                        return;
                    }
                }
            }
        }

        public final boolean b(E e10) {
            m<K, V, E, S> mVar;
            MapMakerInternalMap mapMakerInternalMap = MapMakerInternalMap.this;
            try {
                Object key = e10.getKey();
                mapMakerInternalMap.getClass();
                Object value = e10.getKey() == null ? null : e10.getValue();
                if (value == null) {
                    return false;
                }
                this.f20740f = new E(key, value);
                return true;
            } finally {
                this.f20737c.g();
            }
        }

        public final MapMakerInternalMap<K, V, E, S>.E d() {
            MapMakerInternalMap<K, V, E, S>.E e10 = this.f20740f;
            if (e10 == null) {
                throw new NoSuchElementException();
            }
            this.f20741g = e10;
            a();
            return this.f20741g;
        }

        public final boolean e() {
            E e10 = this.f20739e;
            if (e10 == null) {
                return false;
            }
            while (true) {
                this.f20739e = (E) e10.getNext();
                E e11 = this.f20739e;
                if (e11 == null) {
                    return false;
                }
                if (b(e11)) {
                    return true;
                }
                e10 = this.f20739e;
            }
        }

        public final boolean f() {
            while (true) {
                int i10 = this.f20736b;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f20738d;
                this.f20736b = i10 - 1;
                E e10 = atomicReferenceArray.get(i10);
                this.f20739e = e10;
                if (e10 != null && (b(e10) || e())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f20740f != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            return d();
        }

        @Override // java.util.Iterator
        public final void remove() {
            com.google.common.base.o.m("no calls to next() since the last call to remove()", this.f20741g != null);
            MapMakerInternalMap.this.remove(this.f20741g.f20726a);
            this.f20741g = null;
        }
    }

    public interface h<K, V, E extends h<K, V, E>> {
        int getHash();

        K getKey();

        E getNext();

        V getValue();
    }

    public interface i<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> {
        m a(MapMakerInternalMap mapMakerInternalMap, int i10);

        E b(S s10, E e10, E e11);

        Strength c();

        void d(S s10, E e10, V v10);

        E e(S s10, K k10, int i10, E e10);
    }

    public final class j extends MapMakerInternalMap<K, V, E, S>.g<K> {
        public j(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.g, java.util.Iterator
        public final K next() {
            return d().f20726a;
        }
    }

    public final class k extends l<K> {
        public k() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new j(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return MapMakerInternalMap.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    public static abstract class l<E> extends AbstractSet<E> {
        private l() {
        }

        public /* synthetic */ l(C2372a c2372a) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final Object[] toArray() {
            return MapMakerInternalMap.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) MapMakerInternalMap.a(this).toArray(tArr);
        }
    }

    public static abstract class m<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends ReentrantLock {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int f20744g = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MapMakerInternalMap<K, V, E, S> f20745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile int f20746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f20748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile AtomicReferenceArray<E> f20749e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicInteger f20750f = new AtomicInteger();

        public m(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i10, int i11) {
            this.f20745a = mapMakerInternalMap;
            AtomicReferenceArray<E> atomicReferenceArray = new AtomicReferenceArray<>(i10);
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.f20748d = length;
            if (length == i11) {
                this.f20748d = length + 1;
            }
            this.f20749e = atomicReferenceArray;
        }

        public final void a(ReferenceQueue<K> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                h hVar = (h) referencePoll;
                MapMakerInternalMap<K, V, E, S> mapMakerInternalMap = this.f20745a;
                mapMakerInternalMap.getClass();
                int hash = hVar.getHash();
                m<K, V, E, S> mVarE = mapMakerInternalMap.e(hash);
                mVarE.lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = mVarE.f20749e;
                    int length = hash & (atomicReferenceArray.length() - 1);
                    E e10 = atomicReferenceArray.get(length);
                    for (h next = e10; next != null; next = next.getNext()) {
                        if (next == hVar) {
                            mVarE.f20747c++;
                            h hVarI = mVarE.i(e10, next);
                            int i11 = mVarE.f20746b - 1;
                            atomicReferenceArray.set(length, (E) hVarI);
                            mVarE.f20746b = i11;
                            break;
                        }
                    }
                    mVarE.unlock();
                    i10++;
                } catch (Throwable th) {
                    mVarE.unlock();
                    throw th;
                }
            } while (i10 != 16);
        }

        public final void b(ReferenceQueue<V> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                C<K, V, E> c10 = (C) referencePoll;
                MapMakerInternalMap<K, V, E, S> mapMakerInternalMap = this.f20745a;
                mapMakerInternalMap.getClass();
                h hVarB = c10.b();
                int hash = hVarB.getHash();
                m<K, V, E, S> mVarE = mapMakerInternalMap.e(hash);
                Object key = hVarB.getKey();
                mVarE.lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = mVarE.f20749e;
                    int length = (atomicReferenceArray.length() - 1) & hash;
                    E e10 = atomicReferenceArray.get(length);
                    for (h next = e10; next != null; next = next.getNext()) {
                        Object key2 = next.getKey();
                        if (next.getHash() == hash && key2 != null && mVarE.f20745a.f20718e.c(key, key2)) {
                            if (((B) next).getValueReference() != c10) {
                                break;
                            }
                            mVarE.f20747c++;
                            h hVarI = mVarE.i(e10, next);
                            int i11 = mVarE.f20746b - 1;
                            atomicReferenceArray.set(length, (E) hVarI);
                            mVarE.f20746b = i11;
                            break;
                        }
                    }
                    mVarE.unlock();
                    i10++;
                } catch (Throwable th) {
                    mVarE.unlock();
                    throw th;
                }
            } while (i10 != 16);
        }

        public final void c() {
            AtomicReferenceArray<E> atomicReferenceArray = this.f20749e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.f20746b;
            Rc.j jVar = (AtomicReferenceArray<E>) new AtomicReferenceArray(length << 1);
            this.f20748d = (jVar.length() * 3) / 4;
            int length2 = jVar.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                E next = atomicReferenceArray.get(i11);
                if (next != null) {
                    h next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        jVar.set(hash, next);
                    } else {
                        h hVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                hVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        jVar.set(hash, hVar);
                        while (next != hVar) {
                            int hash3 = next.getHash() & length2;
                            h hVarB = this.f20745a.f20719f.b(k(), next, (h) jVar.get(hash3));
                            if (hVarB != null) {
                                jVar.set(hash3, hVarB);
                            } else {
                                i10--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.f20749e = jVar;
            this.f20746b = i10;
        }

        public final h d(int i10, Object obj) {
            if (this.f20746b == 0) {
                return null;
            }
            AtomicReferenceArray<E> atomicReferenceArray = this.f20749e;
            for (E next = atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i10); next != null; next = next.getNext()) {
                if (next.getHash() == i10) {
                    Object key = next.getKey();
                    if (key == null) {
                        m();
                    } else if (this.f20745a.f20718e.c(obj, key)) {
                        return next;
                    }
                }
            }
            return null;
        }

        public void e() {
        }

        public void f() {
        }

        public final void g() {
            if ((this.f20750f.incrementAndGet() & 63) == 0) {
                j();
            }
        }

        public final V h(K k10, int i10, V v10, boolean z10) {
            lock();
            try {
                j();
                int i11 = this.f20746b + 1;
                if (i11 > this.f20748d) {
                    c();
                    i11 = this.f20746b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f20749e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.f20745a.f20718e.c(k10, key)) {
                        V v11 = (V) next.getValue();
                        if (v11 == null) {
                            this.f20747c++;
                            l(next, v10);
                            this.f20746b = this.f20746b;
                            return null;
                        }
                        if (z10) {
                            return v11;
                        }
                        this.f20747c++;
                        l(next, v10);
                        return v11;
                    }
                }
                this.f20747c++;
                h hVarE = this.f20745a.f20719f.e(k(), k10, i10, e10);
                l(hVarE, v10);
                atomicReferenceArray.set(length, (E) hVarE);
                this.f20746b = i11;
                return null;
            } finally {
                unlock();
            }
        }

        public final E i(E e10, E e11) {
            int i10 = this.f20746b;
            E e12 = (E) e11.getNext();
            while (e10 != e11) {
                h hVarB = this.f20745a.f20719f.b(k(), e10, e12);
                if (hVarB != null) {
                    e12 = (E) hVarB;
                } else {
                    i10--;
                }
                e10 = (E) e10.getNext();
            }
            this.f20746b = i10;
            return e12;
        }

        public final void j() {
            if (tryLock()) {
                try {
                    f();
                    this.f20750f.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S k();

        public final void l(E e10, V v10) {
            this.f20745a.f20719f.d(k(), e10, v10);
        }

        public final void m() {
            if (tryLock()) {
                try {
                    f();
                } finally {
                    unlock();
                }
            }
        }
    }

    public static final class n<K> extends AbstractC2373b<K, MapMaker.Dummy, n<K>> {

        public static final class a<K> implements i<K, MapMaker.Dummy, n<K>, o<K>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?> f20751a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final m a(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return new o(mapMakerInternalMap, i10, -1);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h b(m mVar, h hVar, h hVar2) {
                n nVar = (n) hVar;
                return new n(nVar.f20729a, nVar.f20730b, (n) hVar2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final /* bridge */ /* synthetic */ void d(m mVar, h hVar, MapMaker.Dummy dummy) {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h e(m mVar, Object obj, int i10, h hVar) {
                return new n(obj, i10, (n) hVar);
            }
        }

        public n(K k10, int i10, n<K> nVar) {
            super(k10, i10, nVar);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    public static final class o<K> extends m<K, MapMaker.Dummy, n<K>, o<K>> {
        public o(MapMakerInternalMap<K, MapMaker.Dummy, n<K>, o<K>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final m k() {
            return this;
        }
    }

    public static final class p<K, V> extends AbstractC2373b<K, V, p<K, V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile V f20752d;

        public static final class a<K, V> implements i<K, V, p<K, V>, q<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f20753a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final m a(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return new q(mapMakerInternalMap, i10, -1);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h b(m mVar, h hVar, h hVar2) {
                p pVar = (p) hVar;
                p pVar2 = new p(pVar.f20729a, pVar.f20730b, (p) hVar2);
                pVar2.f20752d = pVar.f20752d;
                return pVar2;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final void d(m mVar, h hVar, Object obj) {
                ((p) hVar).f20752d = obj;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h e(m mVar, Object obj, int i10, h hVar) {
                return new p(obj, i10, (p) hVar);
            }
        }

        public p(K k10, int i10, p<K, V> pVar) {
            super(k10, i10, pVar);
            this.f20752d = null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.f20752d;
        }
    }

    public static final class q<K, V> extends m<K, V, p<K, V>, q<K, V>> {
        public q(MapMakerInternalMap<K, V, p<K, V>, q<K, V>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final m k() {
            return this;
        }
    }

    public static final class r<K, V> extends AbstractC2373b<K, V, r<K, V>> implements B<K, V, r<K, V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile C<K, V, r<K, V>> f20754d;

        public static final class a<K, V> implements i<K, V, r<K, V>, s<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f20755a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final m a(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return new s(mapMakerInternalMap, i10, -1);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h b(m mVar, h hVar, h hVar2) {
                s sVar = (s) mVar;
                r rVar = (r) hVar;
                r rVar2 = (r) hVar2;
                int i10 = m.f20744g;
                if (rVar.getValue() == null) {
                    return null;
                }
                ReferenceQueue<V> referenceQueue = sVar.f20756h;
                r rVar3 = new r(rVar.f20729a, rVar.f20730b, rVar2);
                rVar3.f20754d = rVar.f20754d.a(referenceQueue, rVar3);
                return rVar3;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final void d(m mVar, h hVar, Object obj) {
                r rVar = (r) hVar;
                ReferenceQueue<V> referenceQueue = ((s) mVar).f20756h;
                C<K, V, r<K, V>> c10 = rVar.f20754d;
                rVar.f20754d = new D(referenceQueue, obj, rVar);
                c10.clear();
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h e(m mVar, Object obj, int i10, h hVar) {
                return new r(obj, i10, (r) hVar);
            }
        }

        public r(K k10, int i10, r<K, V> rVar) {
            super(k10, i10, rVar);
            this.f20754d = MapMakerInternalMap.f20713j;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.f20754d.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.B
        public final C<K, V, r<K, V>> getValueReference() {
            return this.f20754d;
        }
    }

    public static final class s<K, V> extends m<K, V, r<K, V>, s<K, V>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ReferenceQueue<V> f20756h;

        public s(MapMakerInternalMap<K, V, r<K, V>, s<K, V>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
            this.f20756h = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final void e() {
            while (this.f20756h.poll() != null) {
            }
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final void f() {
            b(this.f20756h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final m k() {
            return this;
        }
    }

    public final class t extends MapMakerInternalMap<K, V, E, S>.g<V> {
        public t(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.g, java.util.Iterator
        public final V next() {
            return d().f20727b;
        }
    }

    public final class u extends AbstractCollection<V> {
        public u() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new t(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return MapMakerInternalMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final Object[] toArray() {
            return MapMakerInternalMap.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) MapMakerInternalMap.a(this).toArray(tArr);
        }
    }

    public static final class v<K> extends AbstractC2374c<K, MapMaker.Dummy, v<K>> {

        public static final class a<K> implements i<K, MapMaker.Dummy, v<K>, w<K>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?> f20758a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final m a(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return new w(mapMakerInternalMap, i10, -1);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h b(m mVar, h hVar, h hVar2) {
                w wVar = (w) mVar;
                v vVar = (v) hVar;
                v vVar2 = (v) hVar2;
                if (vVar.get() == null) {
                    return null;
                }
                return new v(wVar.f20759h, vVar.get(), vVar.f20732a, vVar2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final /* bridge */ /* synthetic */ void d(m mVar, h hVar, MapMaker.Dummy dummy) {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h e(m mVar, Object obj, int i10, h hVar) {
                return new v(((w) mVar).f20759h, obj, i10, (v) hVar);
            }
        }

        public v(ReferenceQueue<K> referenceQueue, K k10, int i10, v<K> vVar) {
            super(referenceQueue, k10, i10, vVar);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    public static final class w<K> extends m<K, MapMaker.Dummy, v<K>, w<K>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ReferenceQueue<K> f20759h;

        public w(MapMakerInternalMap<K, MapMaker.Dummy, v<K>, w<K>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
            this.f20759h = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final void e() {
            while (this.f20759h.poll() != null) {
            }
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final void f() {
            a(this.f20759h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final m k() {
            return this;
        }
    }

    public static final class x<K, V> extends AbstractC2374c<K, V, x<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile V f20760c;

        public static final class a<K, V> implements i<K, V, x<K, V>, y<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f20761a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final m a(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return new y(mapMakerInternalMap, i10, -1);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h b(m mVar, h hVar, h hVar2) {
                y yVar = (y) mVar;
                x xVar = (x) hVar;
                x xVar2 = (x) hVar2;
                if (xVar.get() == null) {
                    return null;
                }
                x xVar3 = new x(yVar.f20762h, xVar.get(), xVar.f20732a, xVar2);
                xVar3.f20760c = xVar.f20760c;
                return xVar3;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final void d(m mVar, h hVar, Object obj) {
                ((x) hVar).f20760c = obj;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h e(m mVar, Object obj, int i10, h hVar) {
                return new x(((y) mVar).f20762h, obj, i10, (x) hVar);
            }
        }

        public x(ReferenceQueue<K> referenceQueue, K k10, int i10, x<K, V> xVar) {
            super(referenceQueue, k10, i10, xVar);
            this.f20760c = null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.f20760c;
        }
    }

    public static final class y<K, V> extends m<K, V, x<K, V>, y<K, V>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ReferenceQueue<K> f20762h;

        public y(MapMakerInternalMap<K, V, x<K, V>, y<K, V>> mapMakerInternalMap, int i10, int i11) {
            super(mapMakerInternalMap, i10, i11);
            this.f20762h = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final void e() {
            while (this.f20762h.poll() != null) {
            }
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final void f() {
            a(this.f20762h);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.m
        public final m k() {
            return this;
        }
    }

    public static final class z<K, V> extends AbstractC2374c<K, V, z<K, V>> implements B<K, V, z<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile C<K, V, z<K, V>> f20763c;

        public static final class a<K, V> implements i<K, V, z<K, V>, A<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f20764a = new a<>();

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final m a(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return new A(mapMakerInternalMap, i10, -1);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h b(m mVar, h hVar, h hVar2) {
                A a10 = (A) mVar;
                z zVar = (z) hVar;
                z zVar2 = (z) hVar2;
                if (zVar.get() == null) {
                    return null;
                }
                int i10 = m.f20744g;
                if (zVar.f20763c.get() == null) {
                    return null;
                }
                ReferenceQueue<K> referenceQueue = a10.f20723h;
                ReferenceQueue<V> referenceQueue2 = a10.f20724i;
                z zVar3 = new z(referenceQueue, zVar.get(), zVar.f20732a, zVar2);
                zVar3.f20763c = zVar.f20763c.a(referenceQueue2, zVar3);
                return zVar3;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final Strength c() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final void d(m mVar, h hVar, Object obj) {
                z zVar = (z) hVar;
                ReferenceQueue<V> referenceQueue = ((A) mVar).f20724i;
                C<K, V, z<K, V>> c10 = zVar.f20763c;
                zVar.f20763c = new D(referenceQueue, obj, zVar);
                c10.clear();
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public final h e(m mVar, Object obj, int i10, h hVar) {
                return new z(((A) mVar).f20723h, obj, i10, (z) hVar);
            }
        }

        public z(ReferenceQueue<K> referenceQueue, K k10, int i10, z<K, V> zVar) {
            super(referenceQueue, k10, i10, zVar);
            this.f20763c = MapMakerInternalMap.f20713j;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final V getValue() {
            return this.f20763c.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.B
        public final C<K, V, z<K, V>> getValueReference() {
            return this.f20763c;
        }
    }

    private MapMakerInternalMap(MapMaker mapMaker, i<K, V, E, S> iVar) {
        mapMaker.getClass();
        this.f20717d = Math.min(4, 65536);
        this.f20718e = (com.google.common.base.e) com.google.common.base.k.a(mapMaker.f20712c, mapMaker.a().defaultEquivalence());
        this.f20719f = iVar;
        int iMin = Math.min(16, 1073741824);
        int i10 = 1;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i12 < this.f20717d) {
            i13++;
            i12 <<= 1;
        }
        this.f20715b = 32 - i13;
        this.f20714a = i12 - 1;
        this.f20716c = new m[i12];
        int i14 = iMin / i12;
        while (i10 < (i12 * i14 < iMin ? i14 + 1 : i14)) {
            i10 <<= 1;
        }
        while (true) {
            m<K, V, E, S>[] mVarArr = this.f20716c;
            if (i11 >= mVarArr.length) {
                return;
            }
            mVarArr[i11] = this.f20719f.a(this, i10);
            i11++;
        }
    }

    public static ArrayList a(AbstractCollection abstractCollection) {
        ArrayList arrayList = new ArrayList(abstractCollection.size());
        Iterators.a(arrayList, abstractCollection.iterator());
        return arrayList;
    }

    public static <K, V> MapMakerInternalMap<K, V, ? extends h<K, V, ?>, ?> b(MapMaker mapMaker) {
        Strength strengthA = mapMaker.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && MapMaker.b() == strength) {
            return new MapMakerInternalMap<>(mapMaker, p.a.f20753a);
        }
        if (mapMaker.a() == strength && MapMaker.b() == Strength.WEAK) {
            return new MapMakerInternalMap<>(mapMaker, r.a.f20755a);
        }
        Strength strengthA2 = mapMaker.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && MapMaker.b() == strength) {
            return new MapMakerInternalMap<>(mapMaker, x.a.f20761a);
        }
        if (mapMaker.a() == strength2 && MapMaker.b() == strength2) {
            return new MapMakerInternalMap<>(mapMaker, z.a.f20764a);
        }
        throw new AssertionError();
    }

    public static <K> MapMakerInternalMap<K, MapMaker.Dummy, ? extends h<K, MapMaker.Dummy, ?>, ?> c(MapMaker mapMaker) {
        Strength strengthA = mapMaker.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && MapMaker.b() == strength) {
            return new MapMakerInternalMap<>(mapMaker, n.a.f20751a);
        }
        Strength strengthA2 = mapMaker.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && MapMaker.b() == strength) {
            return new MapMakerInternalMap<>(mapMaker, v.a.f20758a);
        }
        if (MapMaker.b() == strength2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (m<K, V, E, S> mVar : this.f20716c) {
            if (mVar.f20746b != 0) {
                mVar.lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = mVar.f20749e;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        atomicReferenceArray.set(i10, null);
                    }
                    mVar.e();
                    mVar.f20750f.set(0);
                    mVar.f20747c++;
                    mVar.f20746b = 0;
                    mVar.unlock();
                } catch (Throwable th) {
                    mVar.unlock();
                    throw th;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        h hVarD;
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        int iD = d(obj);
        m<K, V, E, S> mVarE = e(iD);
        mVarE.getClass();
        try {
            if (mVarE.f20746b != 0 && (hVarD = mVarE.d(iD, obj)) != null && hVarD.getValue() != null) {
                z10 = true;
            }
            return z10;
        } finally {
            mVarE.g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Object value;
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        m<K, V, E, S>[] mVarArr = this.f20716c;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = mVarArr.length;
            long j11 = 0;
            for (?? r10 = z10; r10 < length; r10++) {
                m<K, V, E, S> mVar = mVarArr[r10];
                int i11 = mVar.f20746b;
                AtomicReferenceArray<E> atomicReferenceArray = mVar.f20749e;
                for (?? r13 = z10; r13 < atomicReferenceArray.length(); r13++) {
                    for (E next = atomicReferenceArray.get(r13); next != null; next = next.getNext()) {
                        if (next.getKey() == null || (value = next.getValue()) == null) {
                            mVar.m();
                            value = null;
                        }
                        if (value != null && this.f20719f.c().defaultEquivalence().c(obj, value)) {
                            return true;
                        }
                    }
                }
                j11 += (long) mVar.f20747c;
                z10 = false;
            }
            if (j11 == j10) {
                return false;
            }
            i10++;
            j10 = j11;
            z10 = false;
        }
        return z10;
    }

    public final int d(Object obj) {
        int iB;
        com.google.common.base.e<Object> eVar = this.f20718e;
        if (obj == null) {
            eVar.getClass();
            iB = 0;
        } else {
            iB = eVar.b(obj);
        }
        int i10 = iB + ((iB << 15) ^ (-12931));
        int i11 = i10 ^ (i10 >>> 10);
        int i12 = i11 + (i11 << 3);
        int i13 = i12 ^ (i12 >>> 6);
        int i14 = (i13 << 2) + (i13 << 14) + i13;
        return (i14 >>> 16) ^ i14;
    }

    public final m<K, V, E, S> e(int i10) {
        return this.f20716c[(i10 >>> this.f20715b) & this.f20714a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        f fVar = this.f20722i;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f();
        this.f20722i = fVar2;
        return fVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        V v10 = null;
        if (obj == null) {
            return null;
        }
        int iD = d(obj);
        m<K, V, E, S> mVarE = e(iD);
        mVarE.getClass();
        try {
            h hVarD = mVarE.d(iD, obj);
            if (hVarD != null && (v10 = (V) hVarD.getValue()) == null) {
                mVarE.m();
            }
            return v10;
        } finally {
            mVarE.g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        m<K, V, E, S>[] mVarArr = this.f20716c;
        long j10 = 0;
        for (int i10 = 0; i10 < mVarArr.length; i10++) {
            if (mVarArr[i10].f20746b != 0) {
                return false;
            }
            j10 += (long) mVarArr[i10].f20747c;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < mVarArr.length; i11++) {
            if (mVarArr[i11].f20746b != 0) {
                return false;
            }
            j10 -= (long) mVarArr[i11].f20747c;
        }
        return j10 == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        k kVar = this.f20720g;
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k();
        this.f20720g = kVar2;
        return kVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        int iD = d(k10);
        return e(iD).h(k10, iD, v10, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V putIfAbsent(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        int iD = d(k10);
        return e(iD).h(k10, iD, v10, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (r6.getValue() == null) goto L18;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final V remove(java.lang.Object r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            int r1 = r9.d(r10)
            com.google.common.collect.MapMakerInternalMap$m r2 = r9.e(r1)
            r2.lock()
            r2.j()     // Catch: java.lang.Throwable -> L5f
            java.util.concurrent.atomic.AtomicReferenceArray<E extends com.google.common.collect.MapMakerInternalMap$h<K, V, E>> r3 = r2.f20749e     // Catch: java.lang.Throwable -> L5f
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L5f
            int r4 = r4 + (-1)
            r4 = r4 & r1
            java.lang.Object r5 = r3.get(r4)     // Catch: java.lang.Throwable -> L5f
            com.google.common.collect.MapMakerInternalMap$h r5 = (com.google.common.collect.MapMakerInternalMap.h) r5     // Catch: java.lang.Throwable -> L5f
            r6 = r5
        L22:
            if (r6 == 0) goto L61
            java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L5f
            int r8 = r6.getHash()     // Catch: java.lang.Throwable -> L5f
            if (r8 != r1) goto L65
            if (r7 == 0) goto L65
            com.google.common.collect.MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap$h<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap$m<K, V, E, S>> r8 = r2.f20745a     // Catch: java.lang.Throwable -> L5f
            com.google.common.base.e<java.lang.Object> r8 = r8.f20718e     // Catch: java.lang.Throwable -> L5f
            boolean r7 = r8.c(r10, r7)     // Catch: java.lang.Throwable -> L5f
            if (r7 == 0) goto L65
            java.lang.Object r10 = r6.getValue()     // Catch: java.lang.Throwable -> L5f
            if (r10 == 0) goto L41
            goto L47
        L41:
            java.lang.Object r1 = r6.getValue()     // Catch: java.lang.Throwable -> L5f
            if (r1 != 0) goto L61
        L47:
            int r0 = r2.f20747c     // Catch: java.lang.Throwable -> L5f
            int r0 = r0 + 1
            r2.f20747c = r0     // Catch: java.lang.Throwable -> L5f
            com.google.common.collect.MapMakerInternalMap$h r0 = r2.i(r5, r6)     // Catch: java.lang.Throwable -> L5f
            int r1 = r2.f20746b     // Catch: java.lang.Throwable -> L5f
            int r1 = r1 + (-1)
            r3.set(r4, r0)     // Catch: java.lang.Throwable -> L5f
            r2.f20746b = r1     // Catch: java.lang.Throwable -> L5f
            r2.unlock()
            r0 = r10
            goto L6a
        L5f:
            r10 = move-exception
            goto L6b
        L61:
            r2.unlock()
            goto L6a
        L65:
            com.google.common.collect.MapMakerInternalMap$h r6 = r6.getNext()     // Catch: java.lang.Throwable -> L5f
            goto L22
        L6a:
            return r0
        L6b:
            r2.unlock()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.MapMakerInternalMap.remove(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        boolean z10 = false;
        if (obj == null || obj2 == null) {
            return false;
        }
        int iD = d(obj);
        m<K, V, E, S> mVarE = e(iD);
        mVarE.lock();
        try {
            mVarE.j();
            AtomicReferenceArray<E> atomicReferenceArray = mVarE.f20749e;
            int length = (atomicReferenceArray.length() - 1) & iD;
            E e10 = atomicReferenceArray.get(length);
            for (h next = e10; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == iD && key != null && mVarE.f20745a.f20718e.c(obj, key)) {
                    if (!mVarE.f20745a.f20719f.c().defaultEquivalence().c(obj2, next.getValue())) {
                        if (next.getValue() != null) {
                            break;
                        }
                        break;
                    }
                    z10 = true;
                    mVarE.f20747c++;
                    h hVarI = mVarE.i(e10, next);
                    int i10 = mVarE.f20746b - 1;
                    atomicReferenceArray.set(length, (E) hVarI);
                    mVarE.f20746b = i10;
                    break;
                }
            }
            return z10;
        } finally {
            mVarE.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V replace(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        int iD = d(k10);
        m<K, V, E, S> mVarE = e(iD);
        mVarE.lock();
        try {
            mVarE.j();
            AtomicReferenceArray<E> atomicReferenceArray = mVarE.f20749e;
            int length = (atomicReferenceArray.length() - 1) & iD;
            E e10 = atomicReferenceArray.get(length);
            for (h next = e10; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == iD && key != null && mVarE.f20745a.f20718e.c(k10, key)) {
                    V v11 = (V) next.getValue();
                    if (v11 != null) {
                        mVarE.f20747c++;
                        mVarE.l(next, v10);
                        return v11;
                    }
                    if (next.getValue() != null) {
                        break;
                    }
                    mVarE.f20747c++;
                    h hVarI = mVarE.i(e10, next);
                    int i10 = mVarE.f20746b - 1;
                    atomicReferenceArray.set(length, (E) hVarI);
                    mVarE.f20746b = i10;
                    break;
                }
            }
            return null;
        } finally {
            mVarE.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(K k10, V v10, V v11) {
        k10.getClass();
        v11.getClass();
        if (v10 == null) {
            return false;
        }
        int iD = d(k10);
        m<K, V, E, S> mVarE = e(iD);
        mVarE.lock();
        try {
            mVarE.j();
            AtomicReferenceArray<E> atomicReferenceArray = mVarE.f20749e;
            int length = (atomicReferenceArray.length() - 1) & iD;
            E e10 = atomicReferenceArray.get(length);
            for (h next = e10; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == iD && key != null && mVarE.f20745a.f20718e.c(k10, key)) {
                    Object value = next.getValue();
                    if (value != null) {
                        if (!mVarE.f20745a.f20719f.c().defaultEquivalence().c(v10, value)) {
                            break;
                        }
                        mVarE.f20747c++;
                        mVarE.l(next, v11);
                        return true;
                    }
                    if (next.getValue() != null) {
                        break;
                    }
                    mVarE.f20747c++;
                    h hVarI = mVarE.i(e10, next);
                    int i10 = mVarE.f20746b - 1;
                    atomicReferenceArray.set(length, (E) hVarI);
                    mVarE.f20746b = i10;
                    break;
                }
            }
            return false;
        } finally {
            mVarE.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j10 = 0;
        for (m<K, V, E, S> mVar : this.f20716c) {
            j10 += (long) mVar.f20746b;
        }
        return Ints.a(j10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        u uVar = this.f20721h;
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u();
        this.f20721h = uVar2;
        return uVar2;
    }
}
