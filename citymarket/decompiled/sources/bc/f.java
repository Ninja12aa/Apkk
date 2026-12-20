package bc;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import lc.p;
import lc.q;

/* loaded from: classes3.dex */
public class f extends AbstractList implements q {

    /* renamed from: c, reason: collision with root package name */
    public static final f f5314c = new f(new p[0], 0);

    /* renamed from: d, reason: collision with root package name */
    private static final ListIterator f5315d = new a();

    /* renamed from: a, reason: collision with root package name */
    private p[] f5316a;

    /* renamed from: b, reason: collision with root package name */
    private int f5317b;

    static class a implements ListIterator {
        a() {
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return 0;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return -1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException();
        }
    }

    private final class b implements ListIterator {

        /* renamed from: a, reason: collision with root package name */
        private int f5318a;

        public b(int i10) {
            this.f5318a = i10;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f5318a < f.this.f5317b;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f5318a > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            if (this.f5318a >= f.this.f5317b) {
                throw new NoSuchElementException();
            }
            p[] pVarArr = f.this.f5316a;
            int i10 = this.f5318a;
            this.f5318a = i10 + 1;
            return pVarArr[i10];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f5318a;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (this.f5318a <= 0) {
                throw new NoSuchElementException();
            }
            p[] pVarArr = f.this.f5316a;
            int i10 = this.f5318a - 1;
            this.f5318a = i10;
            return pVarArr[i10];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f5318a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException();
        }
    }

    public f() {
        this.f5316a = new p[4];
        this.f5317b = 0;
    }

    private boolean s() {
        for (int i10 = this.f5317b - 1; i10 >= 0; i10--) {
            if (this.f5316a[i10] == null) {
                return true;
            }
        }
        return false;
    }

    private boolean t(Object obj) {
        for (int i10 = this.f5317b - 1; i10 >= 0; i10--) {
            if (obj.equals(this.f5316a[i10])) {
                return true;
            }
        }
        return false;
    }

    private ListIterator u(int i10) {
        return this.f5317b == 0 ? f5315d : new b(i10);
    }

    private void v(Object[] objArr) {
        int i10 = this.f5317b;
        if (i10 > 0) {
            System.arraycopy(this.f5316a, 0, objArr, 0, i10);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return obj == null ? s() : t(obj);
    }

    @Override // lc.q
    public p d(int i10) {
        if (i10 < 0 || i10 >= this.f5317b) {
            return null;
        }
        return this.f5316a[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        if (i10 >= 0 && i10 < this.f5317b) {
            return this.f5316a[i10];
        }
        throw new IndexOutOfBoundsException("Index: " + i10);
    }

    @Override // lc.q
    public int getLength() {
        return this.f5317b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return u(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return u(0);
    }

    public void o(int i10, p pVar) {
        this.f5316a[i10] = pVar;
    }

    public void q(p pVar) {
        int i10 = this.f5317b;
        p[] pVarArr = this.f5316a;
        if (i10 == pVarArr.length) {
            p[] pVarArr2 = new p[i10 + 4];
            System.arraycopy(pVarArr, 0, pVarArr2, 0, i10);
            this.f5316a = pVarArr2;
        }
        p[] pVarArr3 = this.f5316a;
        int i11 = this.f5317b;
        this.f5317b = i11 + 1;
        pVarArr3[i11] = pVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return getLength();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        Object[] objArr = new Object[this.f5317b];
        v(objArr);
        return objArr;
    }

    public f(p[] pVarArr, int i10) {
        this.f5316a = pVarArr;
        this.f5317b = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        if (i10 >= 0 && i10 < this.f5317b) {
            return u(i10);
        }
        throw new IndexOutOfBoundsException("Index: " + i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f5317b) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f5317b);
        }
        v(objArr);
        int length = objArr.length;
        int i10 = this.f5317b;
        if (length > i10) {
            objArr[i10] = null;
        }
        return objArr;
    }
}
