package wb;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Vector;

/* loaded from: classes3.dex */
public final class z extends AbstractList implements lc.l, List {

    /* renamed from: k, reason: collision with root package name */
    private static final boolean[] f35804k = {false, true, true, true, false, true, true, false, false, false, true, true, false, false, false, true, true};

    /* renamed from: a, reason: collision with root package name */
    private final int f35805a;

    /* renamed from: b, reason: collision with root package name */
    private final String[] f35806b;

    /* renamed from: c, reason: collision with root package name */
    private final e[] f35807c;

    /* renamed from: d, reason: collision with root package name */
    private final hc.p f35808d;

    /* renamed from: e, reason: collision with root package name */
    private final hc.p f35809e;

    /* renamed from: f, reason: collision with root package name */
    private final lc.m[] f35810f;

    /* renamed from: g, reason: collision with root package name */
    private final lc.m[][] f35811g;

    /* renamed from: h, reason: collision with root package name */
    private final lc.e f35812h;

    /* renamed from: i, reason: collision with root package name */
    private lc.q f35813i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f35814j;

    private final class a implements ListIterator {

        /* renamed from: a, reason: collision with root package name */
        private int f35815a;

        public a(int i10) {
            this.f35815a = i10;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f35815a < z.this.f35805a;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f35815a > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            if (this.f35815a >= z.this.f35805a) {
                throw new NoSuchElementException();
            }
            e[] eVarArr = z.this.f35807c;
            int i10 = this.f35815a;
            this.f35815a = i10 + 1;
            return eVarArr[i10];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f35815a;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (this.f35815a <= 0) {
                throw new NoSuchElementException();
            }
            e[] eVarArr = z.this.f35807c;
            int i10 = this.f35815a - 1;
            this.f35815a = i10;
            return eVarArr[i10];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f35815a - 1;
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

    public z(e[] eVarArr) {
        this(eVarArr, (short) 1);
    }

    private hc.p o() {
        h hVar = new h(null);
        for (int i10 = 0; i10 < this.f35805a; i10++) {
            hVar.a(this.f35807c[i10].O());
        }
        bc.f q10 = q();
        int length = q10.getLength();
        hc.p pVar = new hc.p(length * 2);
        for (int i11 = 0; i11 < length; i11++) {
            t tVar = (t) q10.d(i11);
            t[] e10 = hVar.e(tVar);
            pVar.h(tVar, e10.length > 0 ? new bc.f(e10, e10.length) : bc.f.f5314c);
        }
        return pVar;
    }

    private bc.f q() {
        hc.p[] pVarArr = new hc.p[this.f35805a];
        int i10 = 0;
        for (int i11 = 0; i11 < this.f35805a; i11++) {
            hc.p pVar = this.f35807c[i11].f35532p;
            pVarArr[i11] = pVar;
            i10 += pVar.c();
        }
        if (i10 == 0) {
            return bc.f.f5314c;
        }
        lc.p[] pVarArr2 = new lc.p[i10];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f35805a; i13++) {
            pVarArr[i13].d(pVarArr2, i12);
            i12 += pVarArr[i13].c();
        }
        return new bc.f(pVarArr2, i10);
    }

    private ListIterator s(int i10) {
        return new a(i10);
    }

    private static final String t(String str) {
        return str == null ? hc.y.f28836a : str;
    }

    private void u(Object[] objArr) {
        int i10 = this.f35805a;
        if (i10 > 0) {
            System.arraycopy(this.f35807c, 0, objArr, 0, i10);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        if (i10 >= 0 && i10 < this.f35805a) {
            return this.f35807c[i10];
        }
        throw new IndexOutOfBoundsException("Index: " + i10);
    }

    public int getLength() {
        return this.f35805a;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return s(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return s(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return getLength();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        Object[] objArr = new Object[this.f35805a];
        u(objArr);
        return objArr;
    }

    public z(e[] eVarArr, short s10) {
        this.f35813i = null;
        int length = eVarArr.length;
        int i10 = length + 1;
        int max = Math.max(i10, 5);
        String[] strArr = new String[max];
        e[] eVarArr2 = new e[max];
        boolean z10 = false;
        for (int i11 = 0; i11 < length; i11++) {
            e eVar = eVarArr[i11];
            String P = eVar.P();
            strArr[i11] = P;
            eVarArr2[i11] = eVar;
            if (P == g.f35560f) {
                z10 = true;
            }
        }
        if (!z10) {
            strArr[length] = g.f35560f;
            eVarArr2[length] = e.N(s10);
            length = i10;
        }
        for (int i12 = 0; i12 < length; i12++) {
            Vector K = eVarArr2[i12].K();
            for (int size = K == null ? -1 : K.size() - 1; size >= 0; size--) {
                e eVar2 = (e) K.elementAt(size);
                int i13 = 0;
                while (i13 < length && eVar2 != eVarArr2[i13]) {
                    i13++;
                }
                if (i13 == length) {
                    if (length == eVarArr2.length) {
                        int i14 = length * 2;
                        String[] strArr2 = new String[i14];
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                        e[] eVarArr3 = new e[i14];
                        System.arraycopy(eVarArr2, 0, eVarArr3, 0, length);
                        eVarArr2 = eVarArr3;
                        strArr = strArr2;
                    }
                    strArr[length] = eVar2.P();
                    eVarArr2[length] = eVar2;
                    length++;
                }
            }
        }
        this.f35806b = strArr;
        this.f35807c = eVarArr2;
        this.f35808d = new hc.p(length * 2);
        boolean z11 = false;
        for (int i15 = 0; i15 < length; i15++) {
            this.f35808d.h(t(this.f35806b[i15]), this.f35807c[i15]);
            if (this.f35807c[i15].T()) {
                z11 = true;
            }
        }
        this.f35814j = z11;
        this.f35805a = length;
        this.f35810f = new lc.m[17];
        this.f35811g = (lc.m[][]) Array.newInstance((Class<?>) lc.m.class, length, 17);
        this.f35812h = new bc.c(this.f35806b, length);
        this.f35809e = o();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        if (i10 >= 0 && i10 < this.f35805a) {
            return s(i10);
        }
        throw new IndexOutOfBoundsException("Index: " + i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f35805a) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f35805a);
        }
        u(objArr);
        int length = objArr.length;
        int i10 = this.f35805a;
        if (length > i10) {
            objArr[i10] = null;
        }
        return objArr;
    }
}
