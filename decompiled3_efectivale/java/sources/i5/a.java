package i5;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.d;
import kotlin.collections.g;
import kotlin.collections.m;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a extends d implements List, RandomAccess, Serializable, KMutableList {

    /* renamed from: g, reason: collision with root package name */
    private static final b f12027g = new b(null);

    /* renamed from: h, reason: collision with root package name */
    private static final a f12028h;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f12029b;

    /* renamed from: e, reason: collision with root package name */
    private int f12030e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f12031f;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: i5.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0138a extends d implements List, RandomAccess, Serializable, KMutableList {

        /* renamed from: b, reason: collision with root package name */
        private Object[] f12032b;

        /* renamed from: e, reason: collision with root package name */
        private final int f12033e;

        /* renamed from: f, reason: collision with root package name */
        private int f12034f;

        /* renamed from: g, reason: collision with root package name */
        private final C0138a f12035g;

        /* renamed from: h, reason: collision with root package name */
        private final a f12036h;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
        /* renamed from: i5.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0139a implements ListIterator, KMutableListIterator {

            /* renamed from: b, reason: collision with root package name */
            private final C0138a f12037b;

            /* renamed from: e, reason: collision with root package name */
            private int f12038e;

            /* renamed from: f, reason: collision with root package name */
            private int f12039f;

            /* renamed from: g, reason: collision with root package name */
            private int f12040g;

            public C0139a(C0138a c0138a, int i6) {
                h.f(c0138a, "list");
                this.f12037b = c0138a;
                this.f12038e = i6;
                this.f12039f = -1;
                this.f12040g = ((AbstractList) c0138a).modCount;
            }

            private final void a() {
                if (((AbstractList) this.f12037b.f12036h).modCount == this.f12040g) {
                } else {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                a();
                C0138a c0138a = this.f12037b;
                int i6 = this.f12038e;
                this.f12038e = i6 + 1;
                c0138a.add(i6, obj);
                this.f12039f = -1;
                this.f12040g = ((AbstractList) this.f12037b).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                if (this.f12038e < this.f12037b.f12034f) {
                    return true;
                }
                return false;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                if (this.f12038e > 0) {
                    return true;
                }
                return false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                a();
                if (this.f12038e < this.f12037b.f12034f) {
                    int i6 = this.f12038e;
                    this.f12038e = i6 + 1;
                    this.f12039f = i6;
                    return this.f12037b.f12032b[this.f12037b.f12033e + this.f12039f];
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f12038e;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                a();
                int i6 = this.f12038e;
                if (i6 > 0) {
                    int i7 = i6 - 1;
                    this.f12038e = i7;
                    this.f12039f = i7;
                    return this.f12037b.f12032b[this.f12037b.f12033e + this.f12039f];
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f12038e - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                a();
                int i6 = this.f12039f;
                if (i6 != -1) {
                    this.f12037b.b(i6);
                    this.f12038e = this.f12039f;
                    this.f12039f = -1;
                    this.f12040g = ((AbstractList) this.f12037b).modCount;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                a();
                int i6 = this.f12039f;
                if (i6 != -1) {
                    this.f12037b.set(i6, obj);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
        }

        public C0138a(Object[] objArr, int i6, int i7, C0138a c0138a, a aVar) {
            h.f(objArr, "backing");
            h.f(aVar, "root");
            this.f12032b = objArr;
            this.f12033e = i6;
            this.f12034f = i7;
            this.f12035g = c0138a;
            this.f12036h = aVar;
            ((AbstractList) this).modCount = ((AbstractList) aVar).modCount;
        }

        private final void h(int i6, Collection collection, int i7) {
            n();
            C0138a c0138a = this.f12035g;
            if (c0138a == null) {
                this.f12036h.l(i6, collection, i7);
            } else {
                c0138a.h(i6, collection, i7);
            }
            this.f12032b = this.f12036h.f12029b;
            this.f12034f += i7;
        }

        private final void i(int i6, Object obj) {
            n();
            C0138a c0138a = this.f12035g;
            if (c0138a == null) {
                this.f12036h.m(i6, obj);
            } else {
                c0138a.i(i6, obj);
            }
            this.f12032b = this.f12036h.f12029b;
            this.f12034f++;
        }

        private final void j() {
            if (((AbstractList) this.f12036h).modCount == ((AbstractList) this).modCount) {
            } else {
                throw new ConcurrentModificationException();
            }
        }

        private final void k() {
            if (!m()) {
            } else {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean l(List list) {
            boolean h6;
            h6 = i5.b.h(this.f12032b, this.f12033e, this.f12034f, list);
            return h6;
        }

        private final boolean m() {
            return this.f12036h.f12031f;
        }

        private final void n() {
            ((AbstractList) this).modCount++;
        }

        private final Object o(int i6) {
            Object u6;
            n();
            C0138a c0138a = this.f12035g;
            if (c0138a == null) {
                u6 = this.f12036h.u(i6);
            } else {
                u6 = c0138a.o(i6);
            }
            this.f12034f--;
            return u6;
        }

        private final void p(int i6, int i7) {
            if (i7 > 0) {
                n();
            }
            C0138a c0138a = this.f12035g;
            if (c0138a == null) {
                this.f12036h.v(i6, i7);
            } else {
                c0138a.p(i6, i7);
            }
            this.f12034f -= i7;
        }

        private final int q(int i6, int i7, Collection collection, boolean z6) {
            int w6;
            C0138a c0138a = this.f12035g;
            if (c0138a == null) {
                w6 = this.f12036h.w(i6, i7, collection, z6);
            } else {
                w6 = c0138a.q(i6, i7, collection, z6);
            }
            if (w6 > 0) {
                n();
            }
            this.f12034f -= w6;
            return w6;
        }

        @Override // kotlin.collections.d
        public int a() {
            j();
            return this.f12034f;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            k();
            j();
            i(this.f12033e + this.f12034f, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection collection) {
            h.f(collection, "elements");
            k();
            j();
            int size = collection.size();
            h(this.f12033e + this.f12034f, collection, size);
            return size > 0;
        }

        @Override // kotlin.collections.d
        public Object b(int i6) {
            k();
            j();
            kotlin.collections.c.f13315b.b(i6, this.f12034f);
            return o(this.f12033e + i6);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            k();
            j();
            p(this.f12033e, this.f12034f);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            j();
            if (obj != this) {
                if (!(obj instanceof List) || !l((List) obj)) {
                    return false;
                }
                return true;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i6) {
            j();
            kotlin.collections.c.f13315b.b(i6, this.f12034f);
            return this.f12032b[this.f12033e + i6];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i6;
            j();
            i6 = i5.b.i(this.f12032b, this.f12033e, this.f12034f);
            return i6;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            j();
            for (int i6 = 0; i6 < this.f12034f; i6++) {
                if (h.a(this.f12032b[this.f12033e + i6], obj)) {
                    return i6;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            j();
            if (this.f12034f == 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            j();
            for (int i6 = this.f12034f - 1; i6 >= 0; i6--) {
                if (h.a(this.f12032b[this.f12033e + i6], obj)) {
                    return i6;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            k();
            j();
            int indexOf = indexOf(obj);
            if (indexOf >= 0) {
                b(indexOf);
            }
            if (indexOf >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection collection) {
            h.f(collection, "elements");
            k();
            j();
            if (q(this.f12033e, this.f12034f, collection, false) <= 0) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection collection) {
            h.f(collection, "elements");
            k();
            j();
            if (q(this.f12033e, this.f12034f, collection, true) > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i6, Object obj) {
            k();
            j();
            kotlin.collections.c.f13315b.b(i6, this.f12034f);
            Object[] objArr = this.f12032b;
            int i7 = this.f12033e;
            Object obj2 = objArr[i7 + i6];
            objArr[i7 + i6] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i6, int i7) {
            kotlin.collections.c.f13315b.d(i6, i7, this.f12034f);
            return new C0138a(this.f12032b, this.f12033e + i6, i7 - i6, this, this.f12036h);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] objArr) {
            h.f(objArr, "array");
            j();
            int length = objArr.length;
            int i6 = this.f12034f;
            if (length < i6) {
                Object[] objArr2 = this.f12032b;
                int i7 = this.f12033e;
                Object[] copyOfRange = Arrays.copyOfRange(objArr2, i7, i6 + i7, objArr.getClass());
                h.e(copyOfRange, "copyOfRange(...)");
                return copyOfRange;
            }
            Object[] objArr3 = this.f12032b;
            int i8 = this.f12033e;
            g.e(objArr3, objArr, 0, i8, i6 + i8);
            return m.e(this.f12034f, objArr);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            String j6;
            j();
            j6 = i5.b.j(this.f12032b, this.f12033e, this.f12034f, this);
            return j6;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i6) {
            j();
            kotlin.collections.c.f13315b.c(i6, this.f12034f);
            return new C0139a(this, i6);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i6, Object obj) {
            k();
            j();
            kotlin.collections.c.f13315b.c(i6, this.f12034f);
            i(this.f12033e + i6, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i6, Collection collection) {
            h.f(collection, "elements");
            k();
            j();
            kotlin.collections.c.f13315b.c(i6, this.f12034f);
            int size = collection.size();
            h(this.f12033e + i6, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            j();
            Object[] objArr = this.f12032b;
            int i6 = this.f12033e;
            return g.i(objArr, i6, this.f12034f + i6);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class c implements ListIterator, KMutableListIterator {

        /* renamed from: b, reason: collision with root package name */
        private final a f12041b;

        /* renamed from: e, reason: collision with root package name */
        private int f12042e;

        /* renamed from: f, reason: collision with root package name */
        private int f12043f;

        /* renamed from: g, reason: collision with root package name */
        private int f12044g;

        public c(a aVar, int i6) {
            h.f(aVar, "list");
            this.f12041b = aVar;
            this.f12042e = i6;
            this.f12043f = -1;
            this.f12044g = ((AbstractList) aVar).modCount;
        }

        private final void a() {
            if (((AbstractList) this.f12041b).modCount == this.f12044g) {
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            a();
            a aVar = this.f12041b;
            int i6 = this.f12042e;
            this.f12042e = i6 + 1;
            aVar.add(i6, obj);
            this.f12043f = -1;
            this.f12044g = ((AbstractList) this.f12041b).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.f12042e < this.f12041b.f12030e) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (this.f12042e > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            a();
            if (this.f12042e < this.f12041b.f12030e) {
                int i6 = this.f12042e;
                this.f12042e = i6 + 1;
                this.f12043f = i6;
                return this.f12041b.f12029b[this.f12043f];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f12042e;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            a();
            int i6 = this.f12042e;
            if (i6 > 0) {
                int i7 = i6 - 1;
                this.f12042e = i7;
                this.f12043f = i7;
                return this.f12041b.f12029b[this.f12043f];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f12042e - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            a();
            int i6 = this.f12043f;
            if (i6 != -1) {
                this.f12041b.b(i6);
                this.f12042e = this.f12043f;
                this.f12043f = -1;
                this.f12044g = ((AbstractList) this.f12041b).modCount;
                return;
            }
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            a();
            int i6 = this.f12043f;
            if (i6 != -1) {
                this.f12041b.set(i6, obj);
                return;
            }
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
    }

    static {
        a aVar = new a(0);
        aVar.f12031f = true;
        f12028h = aVar;
    }

    public a(int i6) {
        this.f12029b = i5.b.d(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(int i6, Collection collection, int i7) {
        t();
        s(i6, i7);
        Iterator it = collection.iterator();
        for (int i8 = 0; i8 < i7; i8++) {
            this.f12029b[i6 + i8] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(int i6, Object obj) {
        t();
        s(i6, 1);
        this.f12029b[i6] = obj;
    }

    private final void o() {
        if (!this.f12031f) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean p(List list) {
        boolean h6;
        h6 = i5.b.h(this.f12029b, 0, this.f12030e, list);
        return h6;
    }

    private final void q(int i6) {
        if (i6 >= 0) {
            Object[] objArr = this.f12029b;
            if (i6 > objArr.length) {
                this.f12029b = i5.b.e(this.f12029b, kotlin.collections.c.f13315b.e(objArr.length, i6));
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    private final void r(int i6) {
        q(this.f12030e + i6);
    }

    private final void s(int i6, int i7) {
        r(i7);
        Object[] objArr = this.f12029b;
        g.e(objArr, objArr, i6 + i7, i6, this.f12030e);
        this.f12030e += i7;
    }

    private final void t() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object u(int i6) {
        t();
        Object[] objArr = this.f12029b;
        Object obj = objArr[i6];
        g.e(objArr, objArr, i6, i6 + 1, this.f12030e);
        i5.b.f(this.f12029b, this.f12030e - 1);
        this.f12030e--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(int i6, int i7) {
        if (i7 > 0) {
            t();
        }
        Object[] objArr = this.f12029b;
        g.e(objArr, objArr, i6, i6 + i7, this.f12030e);
        Object[] objArr2 = this.f12029b;
        int i8 = this.f12030e;
        i5.b.g(objArr2, i8 - i7, i8);
        this.f12030e -= i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int w(int i6, int i7, Collection collection, boolean z6) {
        int i8 = 0;
        int i9 = 0;
        while (i8 < i7) {
            int i10 = i6 + i8;
            if (collection.contains(this.f12029b[i10]) == z6) {
                Object[] objArr = this.f12029b;
                i8++;
                objArr[i9 + i6] = objArr[i10];
                i9++;
            } else {
                i8++;
            }
        }
        int i11 = i7 - i9;
        Object[] objArr2 = this.f12029b;
        g.e(objArr2, objArr2, i6 + i9, i7 + i6, this.f12030e);
        Object[] objArr3 = this.f12029b;
        int i12 = this.f12030e;
        i5.b.g(objArr3, i12 - i11, i12);
        if (i11 > 0) {
            t();
        }
        this.f12030e -= i11;
        return i11;
    }

    @Override // kotlin.collections.d
    public int a() {
        return this.f12030e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        o();
        m(this.f12030e, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        h.f(collection, "elements");
        o();
        int size = collection.size();
        l(this.f12030e, collection, size);
        return size > 0;
    }

    @Override // kotlin.collections.d
    public Object b(int i6) {
        o();
        kotlin.collections.c.f13315b.b(i6, this.f12030e);
        return u(i6);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        o();
        v(0, this.f12030e);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List) || !p((List) obj)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i6) {
        kotlin.collections.c.f13315b.b(i6, this.f12030e);
        return this.f12029b[i6];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i6;
        i6 = i5.b.i(this.f12029b, 0, this.f12030e);
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i6 = 0; i6 < this.f12030e; i6++) {
            if (h.a(this.f12029b[i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (this.f12030e == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i6 = this.f12030e - 1; i6 >= 0; i6--) {
            if (h.a(this.f12029b[i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    public final List n() {
        o();
        this.f12031f = true;
        if (this.f12030e > 0) {
            return this;
        }
        return f12028h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        o();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            b(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        h.f(collection, "elements");
        o();
        if (w(0, this.f12030e, collection, false) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        h.f(collection, "elements");
        o();
        if (w(0, this.f12030e, collection, true) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i6, Object obj) {
        o();
        kotlin.collections.c.f13315b.b(i6, this.f12030e);
        Object[] objArr = this.f12029b;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i6, int i7) {
        kotlin.collections.c.f13315b.d(i6, i7, this.f12030e);
        return new C0138a(this.f12029b, i6, i7 - i6, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        h.f(objArr, "array");
        int length = objArr.length;
        int i6 = this.f12030e;
        if (length < i6) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f12029b, 0, i6, objArr.getClass());
            h.e(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        g.e(this.f12029b, objArr, 0, 0, i6);
        return m.e(this.f12030e, objArr);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String j6;
        j6 = i5.b.j(this.f12029b, 0, this.f12030e, this);
        return j6;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i6) {
        kotlin.collections.c.f13315b.c(i6, this.f12030e);
        return new c(this, i6);
    }

    public /* synthetic */ a(int i6, int i7, f fVar) {
        this((i7 & 1) != 0 ? 10 : i6);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i6, Object obj) {
        o();
        kotlin.collections.c.f13315b.c(i6, this.f12030e);
        m(i6, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i6, Collection collection) {
        h.f(collection, "elements");
        o();
        kotlin.collections.c.f13315b.c(i6, this.f12030e);
        int size = collection.size();
        l(i6, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return g.i(this.f12029b, 0, this.f12030e);
    }
}
