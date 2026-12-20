package p9;

import aa.k;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import o9.c;
import o9.d;
import o9.f;
import o9.j;

/* loaded from: classes3.dex */
public final class a extends d implements RandomAccess, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private Object[] f32682a;

    /* renamed from: b, reason: collision with root package name */
    private int f32683b;

    /* renamed from: c, reason: collision with root package name */
    private int f32684c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f32685d;

    /* renamed from: e, reason: collision with root package name */
    private final a f32686e;

    /* renamed from: f, reason: collision with root package name */
    private final a f32687f;

    /* renamed from: p9.a$a, reason: collision with other inner class name */
    private static final class C0275a implements ListIterator, ba.a {

        /* renamed from: a, reason: collision with root package name */
        private final a f32688a;

        /* renamed from: b, reason: collision with root package name */
        private int f32689b;

        /* renamed from: c, reason: collision with root package name */
        private int f32690c;

        public C0275a(a aVar, int i10) {
            k.f(aVar, "list");
            this.f32688a = aVar;
            this.f32689b = i10;
            this.f32690c = -1;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            a aVar = this.f32688a;
            int i10 = this.f32689b;
            this.f32689b = i10 + 1;
            aVar.add(i10, obj);
            this.f32690c = -1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f32689b < this.f32688a.f32684c;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f32689b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            if (this.f32689b >= this.f32688a.f32684c) {
                throw new NoSuchElementException();
            }
            int i10 = this.f32689b;
            this.f32689b = i10 + 1;
            this.f32690c = i10;
            return this.f32688a.f32682a[this.f32688a.f32683b + this.f32690c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f32689b;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i10 = this.f32689b;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f32689b = i11;
            this.f32690c = i11;
            return this.f32688a.f32682a[this.f32688a.f32683b + this.f32690c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f32689b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            int i10 = this.f32690c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
            }
            this.f32688a.remove(i10);
            this.f32689b = this.f32690c;
            this.f32690c = -1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            int i10 = this.f32690c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
            }
            this.f32688a.set(i10, obj);
        }
    }

    public a() {
        this(10);
    }

    private final boolean A(List list) {
        boolean h10;
        h10 = b.h(this.f32682a, this.f32683b, this.f32684c, list);
        return h10;
    }

    private final void B(int i10) {
        if (this.f32686e != null) {
            throw new IllegalStateException();
        }
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f32682a;
        if (i10 > objArr.length) {
            this.f32682a = b.e(this.f32682a, f.f32175a.a(objArr.length, i10));
        }
    }

    private final void D(int i10) {
        B(this.f32684c + i10);
    }

    private final void E(int i10, int i11) {
        D(i11);
        Object[] objArr = this.f32682a;
        j.d(objArr, objArr, i10 + i11, i10, this.f32683b + this.f32684c);
        this.f32684c += i11;
    }

    private final boolean H() {
        a aVar;
        return this.f32685d || ((aVar = this.f32687f) != null && aVar.f32685d);
    }

    private final Object I(int i10) {
        a aVar = this.f32686e;
        if (aVar != null) {
            this.f32684c--;
            return aVar.I(i10);
        }
        Object[] objArr = this.f32682a;
        Object obj = objArr[i10];
        j.d(objArr, objArr, i10, i10 + 1, this.f32683b + this.f32684c);
        b.f(this.f32682a, (this.f32683b + this.f32684c) - 1);
        this.f32684c--;
        return obj;
    }

    private final void K(int i10, int i11) {
        a aVar = this.f32686e;
        if (aVar != null) {
            aVar.K(i10, i11);
        } else {
            Object[] objArr = this.f32682a;
            j.d(objArr, objArr, i10, i10 + i11, this.f32684c);
            Object[] objArr2 = this.f32682a;
            int i12 = this.f32684c;
            b.g(objArr2, i12 - i11, i12);
        }
        this.f32684c -= i11;
    }

    private final int L(int i10, int i11, Collection collection, boolean z10) {
        a aVar = this.f32686e;
        if (aVar != null) {
            int L = aVar.L(i10, i11, collection, z10);
            this.f32684c -= L;
            return L;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f32682a[i14]) == z10) {
                Object[] objArr = this.f32682a;
                i12++;
                objArr[i13 + i10] = objArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        Object[] objArr2 = this.f32682a;
        j.d(objArr2, objArr2, i10 + i13, i11 + i10, this.f32684c);
        Object[] objArr3 = this.f32682a;
        int i16 = this.f32684c;
        b.g(objArr3, i16 - i15, i16);
        this.f32684c -= i15;
        return i15;
    }

    private final void t(int i10, Collection collection, int i11) {
        a aVar = this.f32686e;
        if (aVar != null) {
            aVar.t(i10, collection, i11);
            this.f32682a = this.f32686e.f32682a;
            this.f32684c += i11;
        } else {
            E(i10, i11);
            Iterator it = collection.iterator();
            for (int i12 = 0; i12 < i11; i12++) {
                this.f32682a[i10 + i12] = it.next();
            }
        }
    }

    private final void x(int i10, Object obj) {
        a aVar = this.f32686e;
        if (aVar == null) {
            E(i10, 1);
            this.f32682a[i10] = obj;
        } else {
            aVar.x(i10, obj);
            this.f32682a = this.f32686e.f32682a;
            this.f32684c++;
        }
    }

    private final void z() {
        if (H()) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        z();
        c.f32166a.b(i10, this.f32684c);
        x(this.f32683b + i10, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        k.f(collection, "elements");
        z();
        c.f32166a.b(i10, this.f32684c);
        int size = collection.size();
        t(this.f32683b + i10, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        z();
        K(this.f32683b, this.f32684c);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof List) && A((List) obj));
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        c.f32166a.a(i10, this.f32684c);
        return this.f32682a[this.f32683b + i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10;
        i10 = b.i(this.f32682a, this.f32683b, this.f32684c);
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f32684c; i10++) {
            if (k.a(this.f32682a[this.f32683b + i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f32684c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new C0275a(this, 0);
    }

    @Override // o9.d
    public int l() {
        return this.f32684c;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.f32684c - 1; i10 >= 0; i10--) {
            if (k.a(this.f32682a[this.f32683b + i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return new C0275a(this, 0);
    }

    @Override // o9.d
    public Object m(int i10) {
        z();
        c.f32166a.a(i10, this.f32684c);
        return I(this.f32683b + i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        z();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            remove(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        k.f(collection, "elements");
        z();
        return L(this.f32683b, this.f32684c, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        k.f(collection, "elements");
        z();
        return L(this.f32683b, this.f32684c, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        z();
        c.f32166a.a(i10, this.f32684c);
        Object[] objArr = this.f32682a;
        int i11 = this.f32683b;
        Object obj2 = objArr[i11 + i10];
        objArr[i11 + i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i10, int i11) {
        c.f32166a.c(i10, i11, this.f32684c);
        Object[] objArr = this.f32682a;
        int i12 = this.f32683b + i10;
        int i13 = i11 - i10;
        boolean z10 = this.f32685d;
        a aVar = this.f32687f;
        return new a(objArr, i12, i13, z10, this, aVar == null ? this : aVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        Object[] h10;
        Object[] objArr = this.f32682a;
        int i10 = this.f32683b;
        h10 = j.h(objArr, i10, this.f32684c + i10);
        return h10;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String j10;
        j10 = b.j(this.f32682a, this.f32683b, this.f32684c);
        return j10;
    }

    public final List y() {
        if (this.f32686e != null) {
            throw new IllegalStateException();
        }
        z();
        this.f32685d = true;
        return this;
    }

    public a(int i10) {
        this(b.d(i10), 0, 0, false, null, null);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        z();
        x(this.f32683b + this.f32684c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        k.f(collection, "elements");
        z();
        int size = collection.size();
        t(this.f32683b + this.f32684c, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        c.f32166a.b(i10, this.f32684c);
        return new C0275a(this, i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        k.f(objArr, FirebaseAnalytics.Param.DESTINATION);
        int length = objArr.length;
        int i10 = this.f32684c;
        if (length < i10) {
            Object[] objArr2 = this.f32682a;
            int i11 = this.f32683b;
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, i11, i10 + i11, objArr.getClass());
            k.e(copyOfRange, "copyOfRange(array, offse…h, destination.javaClass)");
            return copyOfRange;
        }
        Object[] objArr3 = this.f32682a;
        int i12 = this.f32683b;
        j.d(objArr3, objArr, 0, i12, i10 + i12);
        int length2 = objArr.length;
        int i13 = this.f32684c;
        if (length2 > i13) {
            objArr[i13] = null;
        }
        return objArr;
    }

    private a(Object[] objArr, int i10, int i11, boolean z10, a aVar, a aVar2) {
        this.f32682a = objArr;
        this.f32683b = i10;
        this.f32684c = i11;
        this.f32685d = z10;
        this.f32686e = aVar;
        this.f32687f = aVar2;
    }
}
