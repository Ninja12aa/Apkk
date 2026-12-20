package com.google.common.cache;

import com.google.common.base.Suppliers;
import com.google.common.collect.AbstractC2381e;
import com.google.common.collect.Iterators;
import com.google.common.collect.X;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.F;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Logger f20559w = Logger.getLogger(LocalCache.class.getName());

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C2367a f20560x = new C2367a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C2368b f20561y = new C2368b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<K, V>[] f20564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.common.base.e<Object> f20566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.common.base.e<Object> f20567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Strength f20568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Strength f20569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f20570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.common.cache.n<K, V> f20571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f20572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f20573l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f20574m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AbstractQueue f20575n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.common.cache.k<K, V> f20576o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.common.base.C f20577p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final EntryFactory f20578q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f20579r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c<? super K, V> f20580s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j f20581t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u f20582u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g f20583v;

    public static final class A<K, V> extends m<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f20584b;

        public A(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar, int i10) {
            super(referenceQueue, v10, jVar);
            this.f20584b = i10;
        }

        @Override // com.google.common.cache.LocalCache.m, com.google.common.cache.LocalCache.t
        public final int d() {
            return this.f20584b;
        }

        @Override // com.google.common.cache.LocalCache.m, com.google.common.cache.LocalCache.t
        public final t<K, V> f(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar) {
            return new A(referenceQueue, v10, jVar, this.f20584b);
        }
    }

    public static final class B<K, V> extends q<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f20585b;

        public B(V v10, int i10) {
            super(v10);
            this.f20585b = i10;
        }

        @Override // com.google.common.cache.LocalCache.q, com.google.common.cache.LocalCache.t
        public final int d() {
            return this.f20585b;
        }
    }

    public static final class C<K, V> extends y<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f20586b;

        public C(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar, int i10) {
            super(referenceQueue, v10, jVar);
            this.f20586b = i10;
        }

        @Override // com.google.common.cache.LocalCache.y, com.google.common.cache.LocalCache.t
        public final int d() {
            return this.f20586b;
        }

        @Override // com.google.common.cache.LocalCache.y, com.google.common.cache.LocalCache.t
        public final t<K, V> f(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar) {
            return new C(referenceQueue, v10, jVar, this.f20586b);
        }
    }

    public static final class D<K, V> extends AbstractQueue<com.google.common.cache.j<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f20587a = new a(this);

        public class a extends AbstractC2370d<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public com.google.common.cache.j<K, V> f20588a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public com.google.common.cache.j<K, V> f20589b = this;

            public a(D d10) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final com.google.common.cache.j<K, V> getNextInWriteQueue() {
                return this.f20588a;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final com.google.common.cache.j<K, V> getPreviousInWriteQueue() {
                return this.f20589b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final long getWriteTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final void setNextInWriteQueue(com.google.common.cache.j<K, V> jVar) {
                this.f20588a = jVar;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final void setPreviousInWriteQueue(com.google.common.cache.j<K, V> jVar) {
                this.f20589b = jVar;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final void setWriteTime(long j10) {
            }
        }

        public class b extends AbstractC2381e<com.google.common.cache.j<K, V>> {
            public b(com.google.common.cache.j jVar) {
                super(jVar);
            }

            @Override // com.google.common.collect.AbstractC2381e
            public final com.google.common.cache.j a(Object obj) {
                com.google.common.cache.j<K, V> nextInWriteQueue = ((com.google.common.cache.j) obj).getNextInWriteQueue();
                if (nextInWriteQueue == D.this.f20587a) {
                    return null;
                }
                return nextInWriteQueue;
            }
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            a aVar = this.f20587a;
            com.google.common.cache.j<K, V> jVar = aVar.f20588a;
            while (jVar != aVar) {
                com.google.common.cache.j<K, V> nextInWriteQueue = jVar.getNextInWriteQueue();
                Logger logger = LocalCache.f20559w;
                NullEntry nullEntry = NullEntry.INSTANCE;
                jVar.setNextInWriteQueue(nullEntry);
                jVar.setPreviousInWriteQueue(nullEntry);
                jVar = nextInWriteQueue;
            }
            aVar.f20588a = aVar;
            aVar.f20589b = aVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return ((com.google.common.cache.j) obj).getNextInWriteQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            a aVar = this.f20587a;
            return aVar.f20588a == aVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<com.google.common.cache.j<K, V>> iterator() {
            a aVar = this.f20587a;
            com.google.common.cache.j<K, V> jVar = aVar.f20588a;
            if (jVar == aVar) {
                jVar = null;
            }
            return new b(jVar);
        }

        @Override // java.util.Queue
        public final boolean offer(Object obj) {
            com.google.common.cache.j<K, V> jVar = (com.google.common.cache.j) obj;
            com.google.common.cache.j<K, V> previousInWriteQueue = jVar.getPreviousInWriteQueue();
            com.google.common.cache.j<K, V> nextInWriteQueue = jVar.getNextInWriteQueue();
            Logger logger = LocalCache.f20559w;
            previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
            nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
            a aVar = this.f20587a;
            com.google.common.cache.j<K, V> jVar2 = aVar.f20589b;
            jVar2.setNextInWriteQueue(jVar);
            jVar.setPreviousInWriteQueue(jVar2);
            jVar.setNextInWriteQueue(aVar);
            aVar.f20589b = jVar;
            return true;
        }

        @Override // java.util.Queue
        public final Object peek() {
            a aVar = this.f20587a;
            com.google.common.cache.j<K, V> jVar = aVar.f20588a;
            if (jVar == aVar) {
                return null;
            }
            return jVar;
        }

        @Override // java.util.Queue
        public final Object poll() {
            a aVar = this.f20587a;
            com.google.common.cache.j<K, V> jVar = aVar.f20588a;
            if (jVar == aVar) {
                return null;
            }
            remove(jVar);
            return jVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            com.google.common.cache.j jVar = (com.google.common.cache.j) obj;
            com.google.common.cache.j<K, V> previousInWriteQueue = jVar.getPreviousInWriteQueue();
            com.google.common.cache.j<K, V> nextInWriteQueue = jVar.getNextInWriteQueue();
            Logger logger = LocalCache.f20559w;
            previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
            nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
            NullEntry nullEntry = NullEntry.INSTANCE;
            jVar.setNextInWriteQueue(nullEntry);
            jVar.setPreviousInWriteQueue(nullEntry);
            return nextInWriteQueue != nullEntry;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            a aVar = this.f20587a;
            int i10 = 0;
            for (com.google.common.cache.j<K, V> nextInWriteQueue = aVar.f20588a; nextInWriteQueue != aVar; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                i10++;
            }
            return i10;
        }
    }

    public final class E implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f20591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f20592b;

        public E(K k10, V v10) {
            this.f20591a = k10;
            this.f20592b = v10;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f20591a.equals(entry.getKey()) && this.f20592b.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f20591a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f20592b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.f20591a.hashCode() ^ this.f20592b.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            V v11 = (V) LocalCache.this.put(this.f20591a, v10);
            this.f20592b = v10;
            return v11;
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f20591a);
            String strValueOf2 = String.valueOf(this.f20592b);
            return androidx.camera.camera2.pipe.internal.j.k(strValueOf2.length() + strValueOf.length() + 1, strValueOf, ContainerUtils.KEY_VALUE_DELIMITER, strValueOf2);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
      (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x0058: FILLED_NEW_ARRAY 
      (r0v0 com.google.common.cache.LocalCache$EntryFactory)
      (r1v1 com.google.common.cache.LocalCache$EntryFactory)
      (r3v1 com.google.common.cache.LocalCache$EntryFactory)
      (r5v1 com.google.common.cache.LocalCache$EntryFactory)
      (r7v1 com.google.common.cache.LocalCache$EntryFactory)
      (r9v1 com.google.common.cache.LocalCache$EntryFactory)
      (r11v1 com.google.common.cache.LocalCache$EntryFactory)
      (r13v1 com.google.common.cache.LocalCache$EntryFactory)
     A[WRAPPED] elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new p(k10, i10, jVar);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyAccessEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new n(k10, i10, jVar);
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyWriteEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new r(k10, i10, jVar);
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyAccessEntry(jVar, jVarCopyEntry);
                copyWriteEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new o(k10, i10, jVar);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new x(lVar.f20619h, k10, i10, jVar);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyAccessEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new v(lVar.f20619h, k10, i10, jVar);
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyWriteEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new z(lVar.f20619h, k10, i10, jVar);
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyAccessEntry(jVar, jVarCopyEntry);
                copyWriteEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new w(lVar.f20619h, k10, i10, jVar);
            }
        };

        static final int ACCESS_MASK = 1;
        static final int WEAK_MASK = 4;
        static final int WRITE_MASK = 2;
        static final EntryFactory[] factories = {new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new p(k10, i10, jVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyAccessEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new n(k10, i10, jVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyWriteEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new r(k10, i10, jVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyAccessEntry(jVar, jVarCopyEntry);
                copyWriteEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new o(k10, i10, jVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new x(lVar.f20619h, k10, i10, jVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyAccessEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new v(lVar.f20619h, k10, i10, jVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyWriteEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new z(lVar.f20619h, k10, i10, jVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
                com.google.common.cache.j<K, V> jVarCopyEntry = super.copyEntry(lVar, jVar, jVar2);
                copyAccessEntry(jVar, jVarCopyEntry);
                copyWriteEntry(jVar, jVarCopyEntry);
                return jVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
                return new w(lVar.f20619h, k10, i10, jVar);
            }
        }};

        static {
        }

        private EntryFactory(String str, int i10) {
            super(str, i10);
        }

        public /* synthetic */ EntryFactory(String str, int i10, C2367a c2367a) {
            this(str, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static EntryFactory getFactory(Strength strength, boolean z10, boolean z11) {
            return factories[((strength == Strength.WEAK ? (char) 4 : (char) 0) | (z10 ? 1 : 0) ? 1 : 0) | (z11 ? 2 : 0)];
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) $VALUES.clone();
        }

        public <K, V> void copyAccessEntry(com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
            jVar2.setAccessTime(jVar.getAccessTime());
            com.google.common.cache.j<K, V> previousInAccessQueue = jVar.getPreviousInAccessQueue();
            Logger logger = LocalCache.f20559w;
            previousInAccessQueue.setNextInAccessQueue(jVar2);
            jVar2.setPreviousInAccessQueue(previousInAccessQueue);
            com.google.common.cache.j<K, V> nextInAccessQueue = jVar.getNextInAccessQueue();
            jVar2.setNextInAccessQueue(nextInAccessQueue);
            nextInAccessQueue.setPreviousInAccessQueue(jVar2);
            NullEntry nullEntry = NullEntry.INSTANCE;
            jVar.setNextInAccessQueue(nullEntry);
            jVar.setPreviousInAccessQueue(nullEntry);
        }

        public <K, V> com.google.common.cache.j<K, V> copyEntry(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
            return newEntry(lVar, jVar.getKey(), jVar.getHash(), jVar2);
        }

        public <K, V> void copyWriteEntry(com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
            jVar2.setWriteTime(jVar.getWriteTime());
            com.google.common.cache.j<K, V> previousInWriteQueue = jVar.getPreviousInWriteQueue();
            Logger logger = LocalCache.f20559w;
            previousInWriteQueue.setNextInWriteQueue(jVar2);
            jVar2.setPreviousInWriteQueue(previousInWriteQueue);
            com.google.common.cache.j<K, V> nextInWriteQueue = jVar.getNextInWriteQueue();
            jVar2.setNextInWriteQueue(nextInWriteQueue);
            nextInWriteQueue.setPreviousInWriteQueue(jVar2);
            NullEntry nullEntry = NullEntry.INSTANCE;
            jVar.setNextInWriteQueue(nullEntry);
            jVar.setPreviousInWriteQueue(nullEntry);
        }

        public abstract <K, V> com.google.common.cache.j<K, V> newEntry(l<K, V> lVar, K k10, int i10, com.google.common.cache.j<K, V> jVar);
    }

    public enum NullEntry implements com.google.common.cache.j<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.j
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.j
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.j
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<Object, Object> getNext() {
            return null;
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.j
        public t<Object, Object> getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.j
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.j
        public void setAccessTime(long j10) {
        }

        @Override // com.google.common.cache.j
        public void setNextInAccessQueue(com.google.common.cache.j<Object, Object> jVar) {
        }

        @Override // com.google.common.cache.j
        public void setNextInWriteQueue(com.google.common.cache.j<Object, Object> jVar) {
        }

        @Override // com.google.common.cache.j
        public void setPreviousInAccessQueue(com.google.common.cache.j<Object, Object> jVar) {
        }

        @Override // com.google.common.cache.j
        public void setPreviousInWriteQueue(com.google.common.cache.j<Object, Object> jVar) {
        }

        @Override // com.google.common.cache.j
        public void setValueReference(t<Object, Object> tVar) {
        }

        @Override // com.google.common.cache.j
        public void setWriteTime(long j10) {
        }
    }

    public enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            public com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.a.f20523a;
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> t<K, V> referenceValue(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, V v10, int i10) {
                return i10 == 1 ? new q(v10) : new B(v10, i10);
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            public com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.b.f20524a;
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> t<K, V> referenceValue(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, V v10, int i10) {
                return i10 == 1 ? new m(lVar.f20620i, v10, jVar) : new A(lVar.f20620i, v10, jVar, i10);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            public com.google.common.base.e<Object> defaultEquivalence() {
                return com.google.common.base.e.b.f20524a;
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> t<K, V> referenceValue(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, V v10, int i10) {
                return i10 == 1 ? new y(lVar.f20620i, v10, jVar) : new C(lVar.f20620i, v10, jVar, i10);
            }
        };

        /* synthetic */ Strength(C2367a c2367a) {
            this();
        }

        public abstract com.google.common.base.e<Object> defaultEquivalence();

        public abstract <K, V> t<K, V> referenceValue(l<K, V> lVar, com.google.common.cache.j<K, V> jVar, V v10, int i10);
    }

    /* JADX INFO: renamed from: com.google.common.cache.LocalCache$a, reason: case insensitive filesystem */
    public class C2367a implements t<Object, Object> {
        @Override // com.google.common.cache.LocalCache.t
        public final boolean a() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final com.google.common.cache.j<Object, Object> b() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final void c(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.t
        public final int d() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final boolean e() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final t<Object, Object> f(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.j<Object, Object> jVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final Object get() {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.LocalCache$b, reason: case insensitive filesystem */
    public class C2368b extends AbstractQueue<Object> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<Object> iterator() {
            return X.f20821j.iterator();
        }

        @Override // java.util.Queue
        public final boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public final Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public final Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.LocalCache$c, reason: case insensitive filesystem */
    public abstract class AbstractC2369c<T> extends AbstractSet<T> {
        public AbstractC2369c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final Object[] toArray() {
            return LocalCache.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.a(this).toArray(eArr);
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.LocalCache$d, reason: case insensitive filesystem */
    public static abstract class AbstractC2370d<K, V> implements com.google.common.cache.j<K, V> {
        @Override // com.google.common.cache.j
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public K getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<K, V> getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public com.google.common.cache.j<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public t<K, V> getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public void setAccessTime(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public void setNextInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public void setNextInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public void setPreviousInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public void setPreviousInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public void setValueReference(t<K, V> tVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public void setWriteTime(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.LocalCache$e, reason: case insensitive filesystem */
    public static final class C2371e<K, V> extends AbstractQueue<com.google.common.cache.j<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f20595a = new a(this);

        /* JADX INFO: renamed from: com.google.common.cache.LocalCache$e$a */
        public class a extends AbstractC2370d<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public com.google.common.cache.j<K, V> f20596a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public com.google.common.cache.j<K, V> f20597b = this;

            public a(C2371e c2371e) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final long getAccessTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final com.google.common.cache.j<K, V> getNextInAccessQueue() {
                return this.f20596a;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final com.google.common.cache.j<K, V> getPreviousInAccessQueue() {
                return this.f20597b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final void setAccessTime(long j10) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final void setNextInAccessQueue(com.google.common.cache.j<K, V> jVar) {
                this.f20596a = jVar;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
            public final void setPreviousInAccessQueue(com.google.common.cache.j<K, V> jVar) {
                this.f20597b = jVar;
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.LocalCache$e$b */
        public class b extends AbstractC2381e<com.google.common.cache.j<K, V>> {
            public b(com.google.common.cache.j jVar) {
                super(jVar);
            }

            @Override // com.google.common.collect.AbstractC2381e
            public final com.google.common.cache.j a(Object obj) {
                com.google.common.cache.j<K, V> nextInAccessQueue = ((com.google.common.cache.j) obj).getNextInAccessQueue();
                if (nextInAccessQueue == C2371e.this.f20595a) {
                    return null;
                }
                return nextInAccessQueue;
            }
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            a aVar = this.f20595a;
            com.google.common.cache.j<K, V> jVar = aVar.f20596a;
            while (jVar != aVar) {
                com.google.common.cache.j<K, V> nextInAccessQueue = jVar.getNextInAccessQueue();
                Logger logger = LocalCache.f20559w;
                NullEntry nullEntry = NullEntry.INSTANCE;
                jVar.setNextInAccessQueue(nullEntry);
                jVar.setPreviousInAccessQueue(nullEntry);
                jVar = nextInAccessQueue;
            }
            aVar.f20596a = aVar;
            aVar.f20597b = aVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return ((com.google.common.cache.j) obj).getNextInAccessQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            a aVar = this.f20595a;
            return aVar.f20596a == aVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<com.google.common.cache.j<K, V>> iterator() {
            a aVar = this.f20595a;
            com.google.common.cache.j<K, V> jVar = aVar.f20596a;
            if (jVar == aVar) {
                jVar = null;
            }
            return new b(jVar);
        }

        @Override // java.util.Queue
        public final boolean offer(Object obj) {
            com.google.common.cache.j<K, V> jVar = (com.google.common.cache.j) obj;
            com.google.common.cache.j<K, V> previousInAccessQueue = jVar.getPreviousInAccessQueue();
            com.google.common.cache.j<K, V> nextInAccessQueue = jVar.getNextInAccessQueue();
            Logger logger = LocalCache.f20559w;
            previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
            nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
            a aVar = this.f20595a;
            com.google.common.cache.j<K, V> jVar2 = aVar.f20597b;
            jVar2.setNextInAccessQueue(jVar);
            jVar.setPreviousInAccessQueue(jVar2);
            jVar.setNextInAccessQueue(aVar);
            aVar.f20597b = jVar;
            return true;
        }

        @Override // java.util.Queue
        public final Object peek() {
            a aVar = this.f20595a;
            com.google.common.cache.j<K, V> jVar = aVar.f20596a;
            if (jVar == aVar) {
                return null;
            }
            return jVar;
        }

        @Override // java.util.Queue
        public final Object poll() {
            a aVar = this.f20595a;
            com.google.common.cache.j<K, V> jVar = aVar.f20596a;
            if (jVar == aVar) {
                return null;
            }
            remove(jVar);
            return jVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            com.google.common.cache.j jVar = (com.google.common.cache.j) obj;
            com.google.common.cache.j<K, V> previousInAccessQueue = jVar.getPreviousInAccessQueue();
            com.google.common.cache.j<K, V> nextInAccessQueue = jVar.getNextInAccessQueue();
            Logger logger = LocalCache.f20559w;
            previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
            nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
            NullEntry nullEntry = NullEntry.INSTANCE;
            jVar.setNextInAccessQueue(nullEntry);
            jVar.setPreviousInAccessQueue(nullEntry);
            return nextInAccessQueue != nullEntry;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            a aVar = this.f20595a;
            int i10 = 0;
            for (com.google.common.cache.j<K, V> nextInAccessQueue = aVar.f20596a; nextInAccessQueue != aVar; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                i10++;
            }
            return i10;
        }
    }

    public final class f extends LocalCache<K, V>.h<Map.Entry<K, V>> {
        public f(LocalCache localCache) {
            super();
        }
    }

    public final class g extends LocalCache<K, V>.AbstractC2369c<Map.Entry<K, V>> {
        public g() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            LocalCache localCache;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = (localCache = LocalCache.this).get(key)) != null && localCache.f20567f.c(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new f(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    public abstract class h<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20601b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l<K, V> f20602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public AtomicReferenceArray<com.google.common.cache.j<K, V>> f20603d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20604e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public LocalCache<K, V>.E f20605f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public LocalCache<K, V>.E f20606g;

        public h() {
            this.f20600a = LocalCache.this.f20564c.length - 1;
            a();
        }

        public final void a() {
            this.f20605f = null;
            if (e() || f()) {
                return;
            }
            while (true) {
                int i10 = this.f20600a;
                if (i10 < 0) {
                    return;
                }
                l<K, V>[] lVarArr = LocalCache.this.f20564c;
                this.f20600a = i10 - 1;
                l<K, V> lVar = lVarArr[i10];
                this.f20602c = lVar;
                if (lVar.f20613b != 0) {
                    AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = this.f20602c.f20617f;
                    this.f20603d = atomicReferenceArray;
                    this.f20601b = atomicReferenceArray.length() - 1;
                    if (f()) {
                        return;
                    }
                }
            }
        }

        public final boolean b(com.google.common.cache.j<K, V> jVar) {
            V v10;
            l<K, V> lVar;
            LocalCache localCache = LocalCache.this;
            try {
                long jA = localCache.f20577p.a();
                K key = jVar.getKey();
                localCache.getClass();
                V v11 = null;
                if (jVar.getKey() != null && (v10 = jVar.getValueReference().get()) != null && !localCache.g(jVar, jA)) {
                    v11 = v10;
                }
                if (v11 == null) {
                    return false;
                }
                this.f20605f = new E(key, v11);
                return true;
            } finally {
                this.f20602c.j();
            }
        }

        public final LocalCache<K, V>.E d() {
            LocalCache<K, V>.E e10 = this.f20605f;
            if (e10 == null) {
                throw new NoSuchElementException();
            }
            this.f20606g = e10;
            a();
            return this.f20606g;
        }

        public final boolean e() {
            com.google.common.cache.j<K, V> jVar = this.f20604e;
            if (jVar == null) {
                return false;
            }
            while (true) {
                this.f20604e = jVar.getNext();
                com.google.common.cache.j<K, V> jVar2 = this.f20604e;
                if (jVar2 == null) {
                    return false;
                }
                if (b(jVar2)) {
                    return true;
                }
                jVar = this.f20604e;
            }
        }

        public final boolean f() {
            while (true) {
                int i10 = this.f20601b;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = this.f20603d;
                this.f20601b = i10 - 1;
                com.google.common.cache.j<K, V> jVar = atomicReferenceArray.get(i10);
                this.f20604e = jVar;
                if (jVar != null && (b(jVar) || e())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f20605f != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            return d();
        }

        @Override // java.util.Iterator
        public final void remove() {
            com.google.common.base.o.n(this.f20606g != null);
            LocalCache.this.remove(this.f20606g.f20591a);
            this.f20606g = null;
        }
    }

    public final class i extends LocalCache<K, V>.h<K> {
        public i(LocalCache localCache) {
            super();
        }

        @Override // com.google.common.cache.LocalCache.h, java.util.Iterator
        public final K next() {
            return d().f20591a;
        }
    }

    public final class j extends LocalCache<K, V>.AbstractC2369c<K> {
        public j() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return LocalCache.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new i(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return LocalCache.this.remove(obj) != null;
        }
    }

    public static class k<K, V> implements t<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile t<K, V> f20609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.common.util.concurrent.D<V> f20610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.google.common.base.y f20611c;

        public k() {
            this(LocalCache.f20560x);
        }

        public k(t<K, V> tVar) {
            this.f20610b = com.google.common.util.concurrent.D.r();
            this.f20611c = new com.google.common.base.y();
            this.f20609a = tVar;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final boolean a() {
            return this.f20609a.a();
        }

        @Override // com.google.common.cache.LocalCache.t
        public final com.google.common.cache.j<K, V> b() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final void c(V v10) {
            if (v10 != null) {
                this.f20610b.n(v10);
            } else {
                this.f20609a = LocalCache.f20560x;
            }
        }

        @Override // com.google.common.cache.LocalCache.t
        public final int d() {
            return this.f20609a.d();
        }

        @Override // com.google.common.cache.LocalCache.t
        public final boolean e() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final t<K, V> f(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final V get() {
            return this.f20609a.get();
        }
    }

    public static class l<K, V> extends ReentrantLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LocalCache<K, V> f20612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile int f20613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f20614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f20615d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20616e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile AtomicReferenceArray<com.google.common.cache.j<K, V>> f20617f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f20618g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ReferenceQueue<K> f20619h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ReferenceQueue<V> f20620i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AbstractQueue f20621j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final AtomicInteger f20622k = new AtomicInteger();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final AbstractQueue f20623l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final AbstractQueue f20624m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final b f20625n;

        public l(LocalCache<K, V> localCache, int i10, long j10, b bVar) {
            this.f20612a = localCache;
            this.f20618g = j10;
            bVar.getClass();
            this.f20625n = bVar;
            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = new AtomicReferenceArray<>(i10);
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.f20616e = length;
            if (localCache.f20571j == CacheBuilder.OneWeigher.INSTANCE && length == j10) {
                this.f20616e = length + 1;
            }
            this.f20617f = atomicReferenceArray;
            Strength strength = localCache.f20568g;
            Strength strength2 = Strength.STRONG;
            this.f20619h = strength != strength2 ? new ReferenceQueue<>() : null;
            this.f20620i = localCache.f20569h != strength2 ? new ReferenceQueue<>() : null;
            this.f20621j = (localCache.c() || localCache.b()) ? new ConcurrentLinkedQueue() : LocalCache.f20561y;
            this.f20623l = localCache.d() ? new D() : LocalCache.f20561y;
            this.f20624m = (localCache.c() || localCache.b()) ? new C2371e() : LocalCache.f20561y;
        }

        public final com.google.common.cache.j<K, V> a(com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
            if (jVar.getKey() == null) {
                return null;
            }
            t<K, V> valueReference = jVar.getValueReference();
            V v10 = valueReference.get();
            if (v10 == null && valueReference.a()) {
                return null;
            }
            com.google.common.cache.j<K, V> jVarCopyEntry = this.f20612a.f20578q.copyEntry(this, jVar, jVar2);
            jVarCopyEntry.setValueReference(valueReference.f(this.f20620i, v10, jVarCopyEntry));
            return jVarCopyEntry;
        }

        public final void b() {
            while (true) {
                com.google.common.cache.j jVar = (com.google.common.cache.j) this.f20621j.poll();
                if (jVar == null) {
                    return;
                }
                AbstractQueue abstractQueue = this.f20624m;
                if (abstractQueue.contains(jVar)) {
                    abstractQueue.add(jVar);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00ff A[EDGE_INSN: B:45:0x00ff->B:56:0x011e BREAK  A[LOOP:3: B:34:0x00c0->B:51:0x010f]] */
        public final void c() {
            if (this.f20612a.f20568g != Strength.STRONG) {
                int i10 = 0;
                do {
                    Reference<? extends K> referencePoll = this.f20619h.poll();
                    if (referencePoll == null) {
                        break;
                    }
                    com.google.common.cache.j<K, V> jVar = (com.google.common.cache.j) referencePoll;
                    LocalCache<K, V> localCache = this.f20612a;
                    localCache.getClass();
                    int hash = jVar.getHash();
                    l<K, V> lVarH = localCache.h(hash);
                    lVarH.lock();
                    try {
                        AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = lVarH.f20617f;
                        int length = hash & (atomicReferenceArray.length() - 1);
                        com.google.common.cache.j<K, V> jVar2 = atomicReferenceArray.get(length);
                        com.google.common.cache.j<K, V> next = jVar2;
                        while (next != null) {
                            if (next == jVar) {
                                lVarH.f20615d++;
                                com.google.common.cache.j<K, V> jVarO = lVarH.o(jVar2, next, next.getKey(), hash, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                                int i11 = lVarH.f20613b - 1;
                                atomicReferenceArray.set(length, jVarO);
                                lVarH.f20613b = i11;
                                break;
                            }
                            int i12 = length;
                            next = next.getNext();
                            length = i12;
                        }
                        lVarH.unlock();
                        lVarH.q();
                        i10++;
                    } catch (Throwable th) {
                        lVarH.unlock();
                        lVarH.q();
                        throw th;
                    }
                } while (i10 != 16);
            }
            if (this.f20612a.f20569h != Strength.STRONG) {
                int i13 = 0;
                do {
                    Reference<? extends V> referencePoll2 = this.f20620i.poll();
                    if (referencePoll2 == null) {
                        return;
                    }
                    t<K, V> tVar = (t) referencePoll2;
                    LocalCache<K, V> localCache2 = this.f20612a;
                    localCache2.getClass();
                    com.google.common.cache.j<K, V> jVarB = tVar.b();
                    int hash2 = jVarB.getHash();
                    l<K, V> lVarH2 = localCache2.h(hash2);
                    K key = jVarB.getKey();
                    lVarH2.lock();
                    try {
                        AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray2 = lVarH2.f20617f;
                        int length2 = hash2 & (atomicReferenceArray2.length() - 1);
                        com.google.common.cache.j<K, V> jVar3 = atomicReferenceArray2.get(length2);
                        com.google.common.cache.j<K, V> next2 = jVar3;
                        while (true) {
                            if (next2 == null) {
                                lVarH2.unlock();
                                if (!lVarH2.isHeldByCurrentThread()) {
                                    lVarH2.q();
                                    break;
                                }
                                break;
                            }
                            K key2 = next2.getKey();
                            if (next2.getHash() == hash2 && key2 != null && lVarH2.f20612a.f20566e.c(key, key2)) {
                                if (next2.getValueReference() != tVar) {
                                    lVarH2.unlock();
                                    if (!lVarH2.isHeldByCurrentThread()) {
                                        lVarH2.q();
                                        break;
                                    }
                                    break;
                                }
                                lVarH2.f20615d++;
                                com.google.common.cache.j<K, V> jVarO2 = lVarH2.o(jVar3, next2, key2, hash2, tVar.get(), tVar, RemovalCause.COLLECTED);
                                int i14 = lVarH2.f20613b - 1;
                                atomicReferenceArray2.set(length2, jVarO2);
                                lVarH2.f20613b = i14;
                                lVarH2.unlock();
                                if (!lVarH2.isHeldByCurrentThread()) {
                                    lVarH2.q();
                                    break;
                                }
                                break;
                            }
                            next2 = next2.getNext();
                        }
                        i13++;
                    } catch (Throwable th2) {
                        lVarH2.unlock();
                        if (!lVarH2.isHeldByCurrentThread()) {
                            lVarH2.q();
                        }
                        throw th2;
                    }
                } while (i13 != 16);
            }
        }

        public final void d(Object obj, Object obj2, int i10, RemovalCause removalCause) {
            this.f20614c -= (long) i10;
            if (removalCause.wasEvicted()) {
                this.f20625n.a();
            }
            LocalCache<K, V> localCache = this.f20612a;
            if (localCache.f20575n != LocalCache.f20561y) {
                localCache.f20575n.offer(com.google.common.cache.l.a(obj, obj2, removalCause));
            }
        }

        public final void e(com.google.common.cache.j<K, V> jVar) {
            com.google.common.cache.j<K, V> jVar2;
            if (this.f20612a.b()) {
                b();
                long jD = jVar.getValueReference().d();
                long j10 = this.f20618g;
                if (jD > j10 && !m(jVar, jVar.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
                while (this.f20614c > j10) {
                    Iterator it = this.f20624m.iterator();
                    do {
                        if (!it.hasNext()) {
                            throw new AssertionError();
                        }
                        jVar2 = (com.google.common.cache.j) it.next();
                    } while (jVar2.getValueReference().d() <= 0);
                    if (!m(jVar2, jVar2.getHash(), RemovalCause.SIZE)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        public final void f() {
            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = this.f20617f;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.f20613b;
            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray2 = new AtomicReferenceArray<>(length << 1);
            this.f20616e = (atomicReferenceArray2.length() * 3) / 4;
            int length2 = atomicReferenceArray2.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                com.google.common.cache.j<K, V> next = atomicReferenceArray.get(i11);
                if (next != null) {
                    com.google.common.cache.j<K, V> next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArray2.set(hash, next);
                    } else {
                        com.google.common.cache.j<K, V> jVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                jVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArray2.set(hash, jVar);
                        while (next != jVar) {
                            int hash3 = next.getHash() & length2;
                            com.google.common.cache.j<K, V> jVarA = a(next, atomicReferenceArray2.get(hash3));
                            if (jVarA != null) {
                                atomicReferenceArray2.set(hash3, jVarA);
                            } else {
                                l(next);
                                i10--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.f20617f = atomicReferenceArray2;
            this.f20613b = i10;
        }

        public final void g(long j10) {
            com.google.common.cache.j<K, V> jVar;
            com.google.common.cache.j<K, V> jVar2;
            b();
            do {
                jVar = (com.google.common.cache.j) this.f20623l.peek();
                LocalCache<K, V> localCache = this.f20612a;
                if (jVar == null || !localCache.g(jVar, j10)) {
                    do {
                        jVar2 = (com.google.common.cache.j) this.f20624m.peek();
                        if (jVar2 == null || !localCache.g(jVar2, j10)) {
                            return;
                        }
                    } while (m(jVar2, jVar2.getHash(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (m(jVar, jVar.getHash(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        public final void h(Object obj, int i10, k kVar, ListenableFuture listenableFuture) throws Throwable {
            Object objA;
            b bVar = this.f20625n;
            try {
                objA = F.a(listenableFuture);
                try {
                    if (objA != null) {
                        kVar.getClass();
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        com.google.common.base.y yVar = kVar.f20611c;
                        bVar.c(timeUnit.convert(yVar.f20553b ? yVar.f20552a.a() - yVar.f20554c : 0L, timeUnit));
                        t(obj, i10, kVar, objA);
                        return;
                    }
                    String strValueOf = String.valueOf(obj);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 35);
                    sb2.append("CacheLoader returned null for key ");
                    sb2.append(strValueOf);
                    sb2.append(".");
                    throw new c.a(sb2.toString());
                } catch (Throwable th) {
                    th = th;
                    if (objA == null) {
                        kVar.getClass();
                        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                        com.google.common.base.y yVar2 = kVar.f20611c;
                        bVar.b(timeUnit2.convert(yVar2.f20553b ? yVar2.f20552a.a() - yVar2.f20554c : 0L, timeUnit2));
                        lock();
                        try {
                            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = this.f20617f;
                            int length = (atomicReferenceArray.length() - 1) & i10;
                            com.google.common.cache.j<K, V> jVar = atomicReferenceArray.get(length);
                            for (com.google.common.cache.j<K, V> next = jVar; next != null; next = next.getNext()) {
                                K key = next.getKey();
                                if (next.getHash() == i10 && key != null && this.f20612a.f20566e.c(obj, key)) {
                                    if (next.getValueReference() != kVar) {
                                        break;
                                    }
                                    if (kVar.f20609a.a()) {
                                        next.setValueReference(kVar.f20609a);
                                        break;
                                    } else {
                                        atomicReferenceArray.set(length, n(jVar, next));
                                        break;
                                    }
                                }
                            }
                        } finally {
                            unlock();
                            q();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                objA = null;
            }
        }

        public final com.google.common.cache.j i(int i10, long j10, Object obj) {
            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = this.f20617f;
            com.google.common.cache.j<K, V> next = atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i10);
            while (true) {
                if (next == null) {
                    next = null;
                    break;
                }
                if (next.getHash() == i10) {
                    K key = next.getKey();
                    if (key == null) {
                        u();
                    } else if (this.f20612a.f20566e.c(obj, key)) {
                        break;
                    }
                }
                next = next.getNext();
            }
            if (next == null) {
                return null;
            }
            if (!this.f20612a.g(next, j10)) {
                return next;
            }
            if (tryLock()) {
                try {
                    g(j10);
                } finally {
                    unlock();
                }
            }
            return null;
        }

        public final void j() {
            if ((this.f20622k.incrementAndGet() & 63) == 0) {
                p(this.f20612a.f20577p.a());
                q();
            }
        }

        public final V k(K k10, int i10, V v10, boolean z10) {
            int i11;
            lock();
            try {
                long jA = this.f20612a.f20577p.a();
                p(jA);
                if (this.f20613b + 1 > this.f20616e) {
                    f();
                }
                AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = this.f20617f;
                int length = i10 & (atomicReferenceArray.length() - 1);
                com.google.common.cache.j<K, V> jVar = atomicReferenceArray.get(length);
                for (com.google.common.cache.j<K, V> next = jVar; next != null; next = next.getNext()) {
                    K key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.f20612a.f20566e.c(k10, key)) {
                        t<K, V> valueReference = next.getValueReference();
                        V v11 = valueReference.get();
                        if (v11 == null) {
                            this.f20615d++;
                            if (valueReference.a()) {
                                d(k10, v11, valueReference.d(), RemovalCause.COLLECTED);
                                s(next, k10, v10, jA);
                                i11 = this.f20613b;
                            } else {
                                s(next, k10, v10, jA);
                                i11 = this.f20613b + 1;
                            }
                            this.f20613b = i11;
                            e(next);
                            return null;
                        }
                        if (z10) {
                            if (this.f20612a.c()) {
                                next.setAccessTime(jA);
                            }
                            this.f20624m.add(next);
                            return v11;
                        }
                        this.f20615d++;
                        d(k10, v11, valueReference.d(), RemovalCause.REPLACED);
                        s(next, k10, v10, jA);
                        e(next);
                        return v11;
                    }
                }
                this.f20615d++;
                EntryFactory entryFactory = this.f20612a.f20578q;
                k10.getClass();
                com.google.common.cache.j<K, V> jVarNewEntry = entryFactory.newEntry(this, k10, i10, jVar);
                s(jVarNewEntry, k10, v10, jA);
                atomicReferenceArray.set(length, jVarNewEntry);
                this.f20613b++;
                e(jVarNewEntry);
                return null;
            } finally {
                unlock();
                q();
            }
        }

        public final void l(com.google.common.cache.j<K, V> jVar) {
            K key = jVar.getKey();
            jVar.getHash();
            d(key, jVar.getValueReference().get(), jVar.getValueReference().d(), RemovalCause.COLLECTED);
            this.f20623l.remove(jVar);
            this.f20624m.remove(jVar);
        }

        public final boolean m(com.google.common.cache.j<K, V> jVar, int i10, RemovalCause removalCause) {
            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = this.f20617f;
            int length = (atomicReferenceArray.length() - 1) & i10;
            com.google.common.cache.j<K, V> jVar2 = atomicReferenceArray.get(length);
            for (com.google.common.cache.j<K, V> next = jVar2; next != null; next = next.getNext()) {
                if (next == jVar) {
                    this.f20615d++;
                    com.google.common.cache.j<K, V> jVarO = o(jVar2, next, next.getKey(), i10, next.getValueReference().get(), next.getValueReference(), removalCause);
                    int i11 = this.f20613b - 1;
                    atomicReferenceArray.set(length, jVarO);
                    this.f20613b = i11;
                    return true;
                }
            }
            return false;
        }

        public final com.google.common.cache.j<K, V> n(com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2) {
            int i10 = this.f20613b;
            com.google.common.cache.j<K, V> next = jVar2.getNext();
            while (jVar != jVar2) {
                com.google.common.cache.j<K, V> jVarA = a(jVar, next);
                if (jVarA != null) {
                    next = jVarA;
                } else {
                    l(jVar);
                    i10--;
                }
                jVar = jVar.getNext();
            }
            this.f20613b = i10;
            return next;
        }

        public final com.google.common.cache.j<K, V> o(com.google.common.cache.j<K, V> jVar, com.google.common.cache.j<K, V> jVar2, K k10, int i10, V v10, t<K, V> tVar, RemovalCause removalCause) {
            d(k10, v10, tVar.d(), removalCause);
            this.f20623l.remove(jVar2);
            this.f20624m.remove(jVar2);
            if (!tVar.e()) {
                return n(jVar, jVar2);
            }
            tVar.c(null);
            return jVar;
        }

        public final void p(long j10) {
            if (tryLock()) {
                try {
                    c();
                    g(j10);
                    this.f20622k.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public final void q() {
            if (isHeldByCurrentThread()) {
                return;
            }
            while (true) {
                LocalCache<K, V> localCache = this.f20612a;
                com.google.common.cache.l<K, V> lVar = (com.google.common.cache.l) localCache.f20575n.poll();
                if (lVar == null) {
                    return;
                }
                try {
                    localCache.f20576o.onRemoval(lVar);
                } catch (Throwable th) {
                    LocalCache.f20559w.log(Level.WARNING, "Exception thrown by removal listener", th);
                }
            }
        }

        public final V r(com.google.common.cache.j<K, V> jVar, K k10, int i10, V v10, long j10, c<? super K, V> cVar) {
            V v11;
            k kVar;
            k kVar2;
            ListenableFuture listenableFutureE;
            if (this.f20612a.f20574m > 0 && j10 - jVar.getWriteTime() > this.f20612a.f20574m && !jVar.getValueReference().e()) {
                lock();
                try {
                    long jA = this.f20612a.f20577p.a();
                    p(jA);
                    AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = this.f20617f;
                    int length = (atomicReferenceArray.length() - 1) & i10;
                    com.google.common.cache.j<K, V> jVar2 = atomicReferenceArray.get(length);
                    com.google.common.cache.j<K, V> next = jVar2;
                    while (true) {
                        v11 = null;
                        if (next != null) {
                            K key = next.getKey();
                            if (next.getHash() == i10 && key != null && this.f20612a.f20566e.c(k10, key)) {
                                t<K, V> valueReference = next.getValueReference();
                                if (valueReference.e() || jA - next.getWriteTime() < this.f20612a.f20574m) {
                                    unlock();
                                    q();
                                    kVar2 = null;
                                    break;
                                }
                                this.f20615d++;
                                kVar = new k(valueReference);
                                next.setValueReference(kVar);
                                unlock();
                            } else {
                                next = next.getNext();
                            }
                        } else {
                            this.f20615d++;
                            kVar = new k();
                            EntryFactory entryFactory = this.f20612a.f20578q;
                            k10.getClass();
                            com.google.common.cache.j<K, V> jVarNewEntry = entryFactory.newEntry(this, k10, i10, jVar2);
                            jVarNewEntry.setValueReference(kVar);
                            atomicReferenceArray.set(length, jVarNewEntry);
                            unlock();
                        }
                        q();
                        kVar2 = kVar;
                        break;
                    }
                    if (kVar2 != null) {
                        try {
                            com.google.common.base.y yVar = kVar2.f20611c;
                            com.google.common.base.o.m("This stopwatch is already running.", !yVar.f20553b);
                            yVar.f20553b = true;
                            yVar.f20554c = yVar.f20552a.a();
                            if (kVar2.f20609a.get() == null) {
                                Object objA = cVar.a();
                                listenableFutureE = kVar2.f20610b.n((V) objA) ? kVar2.f20610b : com.google.common.util.concurrent.t.c(objA);
                            } else {
                                cVar.getClass();
                                k10.getClass();
                                com.google.common.util.concurrent.x xVarC = com.google.common.util.concurrent.t.c(cVar.a());
                                listenableFutureE = xVarC == null ? com.google.common.util.concurrent.x.f21085b : com.google.common.util.concurrent.t.e(xVarC, new e(kVar2), com.google.common.util.concurrent.C.a());
                            }
                        } catch (Throwable th) {
                            ListenableFuture bVar = kVar2.f20610b.o(th) ? kVar2.f20610b : new com.google.common.util.concurrent.x.b(th);
                            if (th instanceof InterruptedException) {
                                Thread.currentThread().interrupt();
                            }
                            listenableFutureE = bVar;
                        }
                        listenableFutureE.c(new com.google.common.cache.f(this, k10, i10, kVar2, listenableFutureE), com.google.common.util.concurrent.C.a());
                        if (listenableFutureE.isDone()) {
                            try {
                                v11 = (V) F.a(listenableFutureE);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    if (v11 != null) {
                        return v11;
                    }
                } catch (Throwable th2) {
                    unlock();
                    q();
                    throw th2;
                }
            }
            return v10;
        }

        public final void s(com.google.common.cache.j<K, V> jVar, K k10, V v10, long j10) {
            t<K, V> valueReference = jVar.getValueReference();
            LocalCache<K, V> localCache = this.f20612a;
            int iWeigh = localCache.f20571j.weigh(k10, v10);
            com.google.common.base.o.m("Weights must be non-negative", iWeigh >= 0);
            jVar.setValueReference(localCache.f20569h.referenceValue(this, jVar, v10, iWeigh));
            b();
            this.f20614c += (long) iWeigh;
            if (localCache.c()) {
                jVar.setAccessTime(j10);
            }
            if (localCache.d() || localCache.f20574m > 0) {
                jVar.setWriteTime(j10);
            }
            this.f20624m.add(jVar);
            this.f20623l.add(jVar);
            valueReference.c(v10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void t(Object obj, int i10, k kVar, Object obj2) {
            lock();
            try {
                long jA = this.f20612a.f20577p.a();
                p(jA);
                int i11 = this.f20613b + 1;
                if (i11 > this.f20616e) {
                    f();
                    i11 = this.f20613b + 1;
                }
                AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = this.f20617f;
                int length = i10 & (atomicReferenceArray.length() - 1);
                com.google.common.cache.j<K, V> jVar = atomicReferenceArray.get(length);
                for (com.google.common.cache.j<K, V> next = jVar; next != null; next = next.getNext()) {
                    K key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.f20612a.f20566e.c(obj, key)) {
                        t<K, V> valueReference = next.getValueReference();
                        V v10 = valueReference.get();
                        if (kVar != valueReference && (v10 != null || valueReference == LocalCache.f20560x)) {
                            d(obj, obj2, 0, RemovalCause.REPLACED);
                            return;
                        }
                        this.f20615d++;
                        if (kVar.f20609a.a()) {
                            d(obj, v10, kVar.f20609a.d(), v10 == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                            i11--;
                        }
                        s(next, obj, obj2, jA);
                        this.f20613b = i11;
                        e(next);
                        return;
                    }
                }
                this.f20615d++;
                EntryFactory entryFactory = this.f20612a.f20578q;
                obj.getClass();
                com.google.common.cache.j<K, V> jVarNewEntry = entryFactory.newEntry(this, obj, i10, jVar);
                s(jVarNewEntry, obj, obj2, jA);
                atomicReferenceArray.set(length, jVarNewEntry);
                this.f20613b = i11;
                e(jVarNewEntry);
            } finally {
                unlock();
                q();
            }
        }

        public final void u() {
            if (tryLock()) {
                try {
                    c();
                } finally {
                    unlock();
                }
            }
        }
    }

    public static class m<K, V> extends SoftReference<V> implements t<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.common.cache.j<K, V> f20626a;

        public m(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar) {
            super(v10, referenceQueue);
            this.f20626a = jVar;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final com.google.common.cache.j<K, V> b() {
            return this.f20626a;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final void c(V v10) {
        }

        public int d() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final boolean e() {
            return false;
        }

        public t<K, V> f(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar) {
            return new m(referenceQueue, v10, jVar);
        }
    }

    public static final class n<K, V> extends p<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile long f20627e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20628f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20629g;

        public n(K k10, int i10, com.google.common.cache.j<K, V> jVar) {
            super(k10, i10, jVar);
            this.f20627e = Long.MAX_VALUE;
            Logger logger = LocalCache.f20559w;
            NullEntry nullEntry = NullEntry.INSTANCE;
            this.f20628f = nullEntry;
            this.f20629g = nullEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final long getAccessTime() {
            return this.f20627e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNextInAccessQueue() {
            return this.f20628f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getPreviousInAccessQueue() {
            return this.f20629g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setAccessTime(long j10) {
            this.f20627e = j10;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setNextInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20628f = jVar;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setPreviousInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20629g = jVar;
        }
    }

    public static final class o<K, V> extends p<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile long f20630e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20631f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20632g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile long f20633h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20634i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20635j;

        public o(K k10, int i10, com.google.common.cache.j<K, V> jVar) {
            super(k10, i10, jVar);
            this.f20630e = Long.MAX_VALUE;
            Logger logger = LocalCache.f20559w;
            NullEntry nullEntry = NullEntry.INSTANCE;
            this.f20631f = nullEntry;
            this.f20632g = nullEntry;
            this.f20633h = Long.MAX_VALUE;
            this.f20634i = nullEntry;
            this.f20635j = nullEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final long getAccessTime() {
            return this.f20630e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNextInAccessQueue() {
            return this.f20631f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNextInWriteQueue() {
            return this.f20634i;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getPreviousInAccessQueue() {
            return this.f20632g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getPreviousInWriteQueue() {
            return this.f20635j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final long getWriteTime() {
            return this.f20633h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setAccessTime(long j10) {
            this.f20630e = j10;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setNextInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20631f = jVar;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setNextInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20634i = jVar;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setPreviousInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20632g = jVar;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setPreviousInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20635j = jVar;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setWriteTime(long j10) {
            this.f20633h = j10;
        }
    }

    public static class p<K, V> extends AbstractC2370d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f20636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f20637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.google.common.cache.j<K, V> f20638c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile t<K, V> f20639d = LocalCache.f20560x;

        public p(K k10, int i10, com.google.common.cache.j<K, V> jVar) {
            this.f20636a = k10;
            this.f20637b = i10;
            this.f20638c = jVar;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final int getHash() {
            return this.f20637b;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final K getKey() {
            return this.f20636a;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNext() {
            return this.f20638c;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final t<K, V> getValueReference() {
            return this.f20639d;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setValueReference(t<K, V> tVar) {
            this.f20639d = tVar;
        }
    }

    public static class q<K, V> implements t<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V f20640a;

        public q(V v10) {
            this.f20640a = v10;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final com.google.common.cache.j<K, V> b() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final void c(V v10) {
        }

        @Override // com.google.common.cache.LocalCache.t
        public int d() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final boolean e() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final t<K, V> f(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final V get() {
            return this.f20640a;
        }
    }

    public static final class r<K, V> extends p<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile long f20641e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20642f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20643g;

        public r(K k10, int i10, com.google.common.cache.j<K, V> jVar) {
            super(k10, i10, jVar);
            this.f20641e = Long.MAX_VALUE;
            Logger logger = LocalCache.f20559w;
            NullEntry nullEntry = NullEntry.INSTANCE;
            this.f20642f = nullEntry;
            this.f20643g = nullEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNextInWriteQueue() {
            return this.f20642f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getPreviousInWriteQueue() {
            return this.f20643g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final long getWriteTime() {
            return this.f20641e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setNextInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20642f = jVar;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setPreviousInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20643g = jVar;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC2370d, com.google.common.cache.j
        public final void setWriteTime(long j10) {
            this.f20641e = j10;
        }
    }

    public final class s extends LocalCache<K, V>.h<V> {
        public s(LocalCache localCache) {
            super();
        }

        @Override // com.google.common.cache.LocalCache.h, java.util.Iterator
        public final V next() {
            return d().f20592b;
        }
    }

    public interface t<K, V> {
        boolean a();

        com.google.common.cache.j<K, V> b();

        void c(V v10);

        int d();

        boolean e();

        t<K, V> f(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar);

        V get();
    }

    public final class u extends AbstractCollection<V> {
        public u() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new s(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final Object[] toArray() {
            return LocalCache.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.a(this).toArray(eArr);
        }
    }

    public static final class v<K, V> extends x<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile long f20645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20646e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20647f;

        public v(ReferenceQueue<K> referenceQueue, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
            super(referenceQueue, k10, i10, jVar);
            this.f20645d = Long.MAX_VALUE;
            Logger logger = LocalCache.f20559w;
            NullEntry nullEntry = NullEntry.INSTANCE;
            this.f20646e = nullEntry;
            this.f20647f = nullEntry;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final long getAccessTime() {
            return this.f20645d;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNextInAccessQueue() {
            return this.f20646e;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getPreviousInAccessQueue() {
            return this.f20647f;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setAccessTime(long j10) {
            this.f20645d = j10;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setNextInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20646e = jVar;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setPreviousInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20647f = jVar;
        }
    }

    public static final class w<K, V> extends x<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile long f20648d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20649e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20650f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile long f20651g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20652h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20653i;

        public w(ReferenceQueue<K> referenceQueue, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
            super(referenceQueue, k10, i10, jVar);
            this.f20648d = Long.MAX_VALUE;
            Logger logger = LocalCache.f20559w;
            NullEntry nullEntry = NullEntry.INSTANCE;
            this.f20649e = nullEntry;
            this.f20650f = nullEntry;
            this.f20651g = Long.MAX_VALUE;
            this.f20652h = nullEntry;
            this.f20653i = nullEntry;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final long getAccessTime() {
            return this.f20648d;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNextInAccessQueue() {
            return this.f20649e;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNextInWriteQueue() {
            return this.f20652h;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getPreviousInAccessQueue() {
            return this.f20650f;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getPreviousInWriteQueue() {
            return this.f20653i;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final long getWriteTime() {
            return this.f20651g;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setAccessTime(long j10) {
            this.f20648d = j10;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setNextInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20649e = jVar;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setNextInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20652h = jVar;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setPreviousInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20650f = jVar;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setPreviousInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20653i = jVar;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setWriteTime(long j10) {
            this.f20651g = j10;
        }
    }

    public static class x<K, V> extends WeakReference<K> implements com.google.common.cache.j<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.common.cache.j<K, V> f20655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile t<K, V> f20656c;

        public x(ReferenceQueue<K> referenceQueue, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
            super(k10, referenceQueue);
            this.f20656c = LocalCache.f20560x;
            this.f20654a = i10;
            this.f20655b = jVar;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public final int getHash() {
            return this.f20654a;
        }

        @Override // com.google.common.cache.j
        public final K getKey() {
            return get();
        }

        @Override // com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNext() {
            return this.f20655b;
        }

        public com.google.common.cache.j<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.j<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.j<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.j<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public final t<K, V> getValueReference() {
            return this.f20656c;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long j10) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(com.google.common.cache.j<K, V> jVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.j
        public final void setValueReference(t<K, V> tVar) {
            this.f20656c = tVar;
        }

        public void setWriteTime(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    public static class y<K, V> extends WeakReference<V> implements t<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.common.cache.j<K, V> f20657a;

        public y(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar) {
            super(v10, referenceQueue);
            this.f20657a = jVar;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final com.google.common.cache.j<K, V> b() {
            return this.f20657a;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final void c(V v10) {
        }

        public int d() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.t
        public final boolean e() {
            return false;
        }

        public t<K, V> f(ReferenceQueue<V> referenceQueue, V v10, com.google.common.cache.j<K, V> jVar) {
            return new y(referenceQueue, v10, jVar);
        }
    }

    public static final class z<K, V> extends x<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile long f20658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.google.common.cache.j<K, V> f20660f;

        public z(ReferenceQueue<K> referenceQueue, K k10, int i10, com.google.common.cache.j<K, V> jVar) {
            super(referenceQueue, k10, i10, jVar);
            this.f20658d = Long.MAX_VALUE;
            Logger logger = LocalCache.f20559w;
            NullEntry nullEntry = NullEntry.INSTANCE;
            this.f20659e = nullEntry;
            this.f20660f = nullEntry;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getNextInWriteQueue() {
            return this.f20659e;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final com.google.common.cache.j<K, V> getPreviousInWriteQueue() {
            return this.f20660f;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final long getWriteTime() {
            return this.f20658d;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setNextInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20659e = jVar;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setPreviousInWriteQueue(com.google.common.cache.j<K, V> jVar) {
            this.f20660f = jVar;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.j
        public final void setWriteTime(long j10) {
            this.f20658d = j10;
        }
    }

    public LocalCache(CacheBuilder<? super K, ? super V> cacheBuilder, c<? super K, V> cVar) {
        cacheBuilder.getClass();
        this.f20565d = Math.min(4, 65536);
        Strength strength = Strength.STRONG;
        Strength strength2 = (Strength) com.google.common.base.k.a(null, strength);
        this.f20568g = strength2;
        this.f20569h = (Strength) com.google.common.base.k.a(null, strength);
        this.f20566e = (com.google.common.base.e) com.google.common.base.k.a(null, ((Strength) com.google.common.base.k.a(null, strength)).defaultEquivalence());
        this.f20567f = (com.google.common.base.e) com.google.common.base.k.a(null, ((Strength) com.google.common.base.k.a(null, strength)).defaultEquivalence());
        this.f20570i = -1L;
        CacheBuilder.OneWeigher oneWeigher = CacheBuilder.OneWeigher.INSTANCE;
        com.google.common.cache.n<K, V> nVar = (com.google.common.cache.n) com.google.common.base.k.a(null, oneWeigher);
        this.f20571j = nVar;
        this.f20572k = 0L;
        this.f20573l = 0L;
        this.f20574m = 0L;
        CacheBuilder.NullListener nullListener = CacheBuilder.NullListener.INSTANCE;
        com.google.common.cache.k<K, V> kVar = (com.google.common.cache.k) com.google.common.base.k.a(null, nullListener);
        this.f20576o = kVar;
        this.f20575n = kVar == nullListener ? f20561y : new ConcurrentLinkedQueue();
        this.f20577p = (d() || 0 > 0 || c()) ? com.google.common.base.C.f20506a : CacheBuilder.f20557c;
        int i10 = 0;
        int i11 = 1;
        this.f20578q = EntryFactory.getFactory(strength2, (c() || b()) || c(), d() || d() || 0 > 0);
        Suppliers.c cVar2 = cacheBuilder.f20558a;
        this.f20579r = (b) cVar2.f20515a;
        this.f20580s = cVar;
        int iMin = Math.min(16, 1073741824);
        if (b() && nVar == oneWeigher) {
            iMin = (int) Math.min(iMin, -1L);
        }
        int i12 = 0;
        int i13 = 1;
        while (i13 < this.f20565d && (!b() || i13 * 20 <= this.f20570i)) {
            i12++;
            i13 <<= 1;
        }
        this.f20563b = 32 - i12;
        this.f20562a = i13 - 1;
        this.f20564c = new l[i13];
        int i14 = iMin / i13;
        while (i11 < (i14 * i13 < iMin ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        if (b()) {
            long j10 = this.f20570i;
            long j11 = i13;
            long j12 = (j10 / j11) + 1;
            long j13 = j10 % j11;
            while (true) {
                l<K, V>[] lVarArr = this.f20564c;
                if (i10 >= lVarArr.length) {
                    return;
                }
                if (i10 == j13) {
                    j12--;
                }
                lVarArr[i10] = new l<>(this, i11, j12, (b) cVar2.f20515a);
                i10++;
            }
        } else {
            while (true) {
                l<K, V>[] lVarArr2 = this.f20564c;
                if (i10 >= lVarArr2.length) {
                    return;
                }
                lVarArr2[i10] = new l<>(this, i11, -1L, (b) cVar2.f20515a);
                i10++;
            }
        }
    }

    public static ArrayList a(AbstractCollection abstractCollection) {
        ArrayList arrayList = new ArrayList(abstractCollection.size());
        Iterators.a(arrayList, abstractCollection.iterator());
        return arrayList;
    }

    public final boolean b() {
        return this.f20570i >= 0;
    }

    public final boolean c() {
        return this.f20572k > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (l<K, V> lVar : this.f20564c) {
            if (lVar.f20613b != 0) {
                lVar.lock();
                try {
                    lVar.p(lVar.f20612a.f20577p.a());
                    AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = lVar.f20617f;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        for (com.google.common.cache.j<K, V> next = atomicReferenceArray.get(i10); next != null; next = next.getNext()) {
                            if (next.getValueReference().a()) {
                                K key = next.getKey();
                                V v10 = next.getValueReference().get();
                                RemovalCause removalCause = (key == null || v10 == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT;
                                next.getHash();
                                lVar.d(key, v10, next.getValueReference().d(), removalCause);
                            }
                        }
                    }
                    for (int i11 = 0; i11 < atomicReferenceArray.length(); i11++) {
                        atomicReferenceArray.set(i11, null);
                    }
                    LocalCache<K, V> localCache = lVar.f20612a;
                    if (localCache.f20568g != Strength.STRONG) {
                        while (lVar.f20619h.poll() != null) {
                        }
                    }
                    if (localCache.f20569h != Strength.STRONG) {
                        while (lVar.f20620i.poll() != null) {
                        }
                    }
                    lVar.f20623l.clear();
                    lVar.f20624m.clear();
                    lVar.f20622k.set(0);
                    lVar.f20615d++;
                    lVar.f20613b = 0;
                    lVar.unlock();
                    lVar.q();
                } catch (Throwable th) {
                    lVar.unlock();
                    lVar.q();
                    throw th;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        com.google.common.cache.j jVarI;
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        int iE = e(obj);
        l<K, V> lVarH = h(iE);
        lVarH.getClass();
        try {
            if (lVarH.f20613b != 0 && (jVarI = lVarH.i(iE, lVarH.f20612a.f20577p.a(), obj)) != null && jVarI.getValueReference().get() != null) {
                z10 = true;
            }
            return z10;
        } finally {
            lVarH.j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        V v10;
        l<K, V>[] lVarArr;
        V v11;
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        long jA = this.f20577p.a();
        l<K, V>[] lVarArr2 = this.f20564c;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = lVarArr2.length;
            long j11 = 0;
            for (?? r12 = z10; r12 < length; r12++) {
                l<K, V> lVar = lVarArr2[r12];
                int i11 = lVar.f20613b;
                AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = lVar.f20617f;
                for (?? r15 = z10; r15 < atomicReferenceArray.length(); r15++) {
                    com.google.common.cache.j<K, V> next = atomicReferenceArray.get(r15);
                    while (next != null) {
                        if (next.getKey() == null || (v10 = next.getValueReference().get()) == null) {
                            lVar.u();
                            lVarArr = lVarArr2;
                            v11 = null;
                        } else {
                            lVarArr = lVarArr2;
                            if (lVar.f20612a.g(next, jA)) {
                                if (lVar.tryLock()) {
                                    try {
                                        lVar.g(jA);
                                        lVar.unlock();
                                    } catch (Throwable th) {
                                        lVar.unlock();
                                        throw th;
                                    }
                                }
                                v11 = null;
                            } else {
                                v11 = v10;
                            }
                        }
                        long j12 = jA;
                        if (v11 != null && this.f20567f.c(obj, v11)) {
                            return true;
                        }
                        next = next.getNext();
                        jA = j12;
                        lVarArr2 = lVarArr;
                    }
                }
                j11 += (long) lVar.f20615d;
                jA = jA;
                z10 = false;
            }
            long j13 = jA;
            l<K, V>[] lVarArr3 = lVarArr2;
            if (j11 == j10) {
                return false;
            }
            i10++;
            j10 = j11;
            jA = j13;
            lVarArr2 = lVarArr3;
            z10 = false;
        }
        return z10;
    }

    public final boolean d() {
        return this.f20573l > 0;
    }

    public final int e(Object obj) {
        int iB;
        com.google.common.base.e<Object> eVar = this.f20566e;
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

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        g gVar = this.f20583v;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g();
        this.f20583v = gVar2;
        return gVar2;
    }

    public final boolean g(com.google.common.cache.j<K, V> jVar, long j10) {
        jVar.getClass();
        if (!c() || j10 - jVar.getAccessTime() < this.f20572k) {
            return d() && j10 - jVar.getWriteTime() >= this.f20573l;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        long jA;
        com.google.common.cache.j<K, V> jVarI;
        V vR = null;
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        l<K, V> lVarH = h(iE);
        lVarH.getClass();
        try {
            if (lVarH.f20613b != 0 && (jVarI = lVarH.i(iE, (jA = lVarH.f20612a.f20577p.a()), obj)) != null) {
                V v10 = jVarI.getValueReference().get();
                if (v10 != null) {
                    if (lVarH.f20612a.c()) {
                        jVarI.setAccessTime(jA);
                    }
                    lVarH.f20621j.add(jVarI);
                    vR = lVarH.r(jVarI, jVarI.getKey(), iE, v10, jA, lVarH.f20612a.f20580s);
                } else {
                    lVarH.u();
                }
            }
            return vR;
        } finally {
            lVarH.j();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V getOrDefault(Object obj, V v10) {
        V v11 = get(obj);
        return v11 != null ? v11 : v10;
    }

    public final l<K, V> h(int i10) {
        return this.f20564c[(i10 >>> this.f20563b) & this.f20562a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        l<K, V>[] lVarArr = this.f20564c;
        long j10 = 0;
        for (int i10 = 0; i10 < lVarArr.length; i10++) {
            if (lVarArr[i10].f20613b != 0) {
                return false;
            }
            j10 += (long) lVarArr[i10].f20615d;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < lVarArr.length; i11++) {
            if (lVarArr[i11].f20613b != 0) {
                return false;
            }
            j10 -= (long) lVarArr[i11].f20615d;
        }
        return j10 == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        j jVar = this.f20581t;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j();
        this.f20581t = jVar2;
        return jVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        int iE = e(k10);
        return h(iE).k(k10, iE, v10, false);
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
        int iE = e(k10);
        return h(iE).k(k10, iE, v10, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        RemovalCause removalCause;
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        l<K, V> lVarH = h(iE);
        lVarH.lock();
        try {
            lVarH.p(lVarH.f20612a.f20577p.a());
            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = lVarH.f20617f;
            int length = iE & (atomicReferenceArray.length() - 1);
            com.google.common.cache.j<K, V> jVar = atomicReferenceArray.get(length);
            for (com.google.common.cache.j<K, V> next = jVar; next != null; next = next.getNext()) {
                K key = next.getKey();
                if (next.getHash() == iE && key != null && lVarH.f20612a.f20566e.c(obj, key)) {
                    t<K, V> valueReference = next.getValueReference();
                    V v10 = valueReference.get();
                    if (v10 == null) {
                        if (!valueReference.a()) {
                            break;
                        }
                        removalCause = RemovalCause.COLLECTED;
                    } else {
                        removalCause = RemovalCause.EXPLICIT;
                    }
                    RemovalCause removalCause2 = removalCause;
                    lVarH.f20615d++;
                    com.google.common.cache.j<K, V> jVarO = lVarH.o(jVar, next, key, iE, v10, valueReference, removalCause2);
                    int i10 = lVarH.f20613b - 1;
                    atomicReferenceArray.set(length, jVarO);
                    lVarH.f20613b = i10;
                    return v10;
                }
            }
            return null;
        } finally {
            lVarH.unlock();
            lVarH.q();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        RemovalCause removalCause;
        boolean z10 = false;
        if (obj == null || obj2 == null) {
            return false;
        }
        int iE = e(obj);
        l<K, V> lVarH = h(iE);
        lVarH.lock();
        try {
            lVarH.p(lVarH.f20612a.f20577p.a());
            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = lVarH.f20617f;
            int length = iE & (atomicReferenceArray.length() - 1);
            com.google.common.cache.j<K, V> jVar = atomicReferenceArray.get(length);
            for (com.google.common.cache.j<K, V> next = jVar; next != null; next = next.getNext()) {
                K key = next.getKey();
                if (next.getHash() == iE && key != null && lVarH.f20612a.f20566e.c(obj, key)) {
                    t<K, V> valueReference = next.getValueReference();
                    V v10 = valueReference.get();
                    if (!lVarH.f20612a.f20567f.c(obj2, v10)) {
                        if (v10 != null || !valueReference.a()) {
                            break;
                            break;
                        }
                        removalCause = RemovalCause.COLLECTED;
                    } else {
                        removalCause = RemovalCause.EXPLICIT;
                    }
                    lVarH.f20615d++;
                    com.google.common.cache.j<K, V> jVarO = lVarH.o(jVar, next, key, iE, v10, valueReference, removalCause);
                    int i10 = lVarH.f20613b - 1;
                    atomicReferenceArray.set(length, jVarO);
                    lVarH.f20613b = i10;
                    if (removalCause != RemovalCause.EXPLICIT) {
                        break;
                    }
                    z10 = true;
                    break;
                }
            }
            return z10;
        } finally {
            lVarH.unlock();
            lVarH.q();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V replace(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        int iE = e(k10);
        l<K, V> lVarH = h(iE);
        lVarH.lock();
        try {
            long jA = lVarH.f20612a.f20577p.a();
            lVarH.p(jA);
            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = lVarH.f20617f;
            int length = iE & (atomicReferenceArray.length() - 1);
            com.google.common.cache.j<K, V> jVar = atomicReferenceArray.get(length);
            for (com.google.common.cache.j<K, V> next = jVar; next != null; next = next.getNext()) {
                K key = next.getKey();
                if (next.getHash() == iE && key != null && lVarH.f20612a.f20566e.c(k10, key)) {
                    t<K, V> valueReference = next.getValueReference();
                    V v11 = valueReference.get();
                    if (v11 != null) {
                        lVarH.f20615d++;
                        lVarH.d(k10, v11, valueReference.d(), RemovalCause.REPLACED);
                        lVarH.s(next, k10, v10, jA);
                        lVarH.e(next);
                        return v11;
                    }
                    if (!valueReference.a()) {
                        break;
                    }
                    lVarH.f20615d++;
                    com.google.common.cache.j<K, V> jVarO = lVarH.o(jVar, next, key, iE, v11, valueReference, RemovalCause.COLLECTED);
                    int i10 = lVarH.f20613b - 1;
                    atomicReferenceArray.set(length, jVarO);
                    lVarH.f20613b = i10;
                    break;
                }
            }
            return null;
        } finally {
            lVarH.unlock();
            lVarH.q();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(K k10, V v10, V v11) {
        k10.getClass();
        v11.getClass();
        if (v10 == null) {
            return false;
        }
        int iE = e(k10);
        l<K, V> lVarH = h(iE);
        lVarH.lock();
        try {
            long jA = lVarH.f20612a.f20577p.a();
            lVarH.p(jA);
            AtomicReferenceArray<com.google.common.cache.j<K, V>> atomicReferenceArray = lVarH.f20617f;
            int length = iE & (atomicReferenceArray.length() - 1);
            com.google.common.cache.j<K, V> jVar = atomicReferenceArray.get(length);
            for (com.google.common.cache.j<K, V> next = jVar; next != null; next = next.getNext()) {
                K key = next.getKey();
                if (next.getHash() == iE && key != null && lVarH.f20612a.f20566e.c(k10, key)) {
                    t<K, V> valueReference = next.getValueReference();
                    V v12 = valueReference.get();
                    if (v12 != null) {
                        if (!lVarH.f20612a.f20567f.c(v10, v12)) {
                            if (lVarH.f20612a.c()) {
                                next.setAccessTime(jA);
                            }
                            lVarH.f20624m.add(next);
                            break;
                        }
                        lVarH.f20615d++;
                        lVarH.d(k10, v12, valueReference.d(), RemovalCause.REPLACED);
                        lVarH.s(next, k10, v11, jA);
                        lVarH.e(next);
                        return true;
                    }
                    if (!valueReference.a()) {
                        break;
                    }
                    lVarH.f20615d++;
                    com.google.common.cache.j<K, V> jVarO = lVarH.o(jVar, next, key, iE, v12, valueReference, RemovalCause.COLLECTED);
                    int i10 = lVarH.f20613b - 1;
                    atomicReferenceArray.set(length, jVarO);
                    lVarH.f20613b = i10;
                    break;
                }
            }
            return false;
        } finally {
            lVarH.unlock();
            lVarH.q();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long jMax = 0;
        for (l<K, V> lVar : this.f20564c) {
            jMax += (long) Math.max(0, lVar.f20613b);
        }
        return Ints.a(jMax);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        u uVar = this.f20582u;
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u();
        this.f20582u = uVar2;
        return uVar2;
    }
}
