package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class b implements Collection, Set {

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f2187e = new int[0];

    /* renamed from: f, reason: collision with root package name */
    private static final Object[] f2188f = new Object[0];

    /* renamed from: g, reason: collision with root package name */
    private static Object[] f2189g;

    /* renamed from: h, reason: collision with root package name */
    private static int f2190h;

    /* renamed from: i, reason: collision with root package name */
    private static Object[] f2191i;

    /* renamed from: j, reason: collision with root package name */
    private static int f2192j;

    /* renamed from: a, reason: collision with root package name */
    private int[] f2193a;

    /* renamed from: b, reason: collision with root package name */
    Object[] f2194b;

    /* renamed from: c, reason: collision with root package name */
    int f2195c;

    /* renamed from: d, reason: collision with root package name */
    private f f2196d;

    class a extends f {
        a() {
        }

        @Override // androidx.collection.f
        protected void a() {
            b.this.clear();
        }

        @Override // androidx.collection.f
        protected Object b(int i10, int i11) {
            return b.this.f2194b[i10];
        }

        @Override // androidx.collection.f
        protected Map c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // androidx.collection.f
        protected int d() {
            return b.this.f2195c;
        }

        @Override // androidx.collection.f
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // androidx.collection.f
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // androidx.collection.f
        protected void g(Object obj, Object obj2) {
            b.this.add(obj);
        }

        @Override // androidx.collection.f
        protected void h(int i10) {
            b.this.u(i10);
        }

        @Override // androidx.collection.f
        protected Object i(int i10, Object obj) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    private void l(int i10) {
        if (i10 == 8) {
            synchronized (b.class) {
                try {
                    Object[] objArr = f2191i;
                    if (objArr != null) {
                        this.f2194b = objArr;
                        f2191i = (Object[]) objArr[0];
                        this.f2193a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f2192j--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i10 == 4) {
            synchronized (b.class) {
                try {
                    Object[] objArr2 = f2189g;
                    if (objArr2 != null) {
                        this.f2194b = objArr2;
                        f2189g = (Object[]) objArr2[0];
                        this.f2193a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f2190h--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f2193a = new int[i10];
        this.f2194b = new Object[i10];
    }

    private static void o(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                try {
                    if (f2192j < 10) {
                        objArr[0] = f2191i;
                        objArr[1] = iArr;
                        for (int i11 = i10 - 1; i11 >= 2; i11--) {
                            objArr[i11] = null;
                        }
                        f2191i = objArr;
                        f2192j++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (b.class) {
                try {
                    if (f2190h < 10) {
                        objArr[0] = f2189g;
                        objArr[1] = iArr;
                        for (int i12 = i10 - 1; i12 >= 2; i12--) {
                            objArr[i12] = null;
                        }
                        f2189g = objArr;
                        f2190h++;
                    }
                } finally {
                }
            }
        }
    }

    private f q() {
        if (this.f2196d == null) {
            this.f2196d = new a();
        }
        return this.f2196d;
    }

    private int s(Object obj, int i10) {
        int i11 = this.f2195c;
        if (i11 == 0) {
            return -1;
        }
        int a10 = c.a(this.f2193a, i11, i10);
        if (a10 < 0 || obj.equals(this.f2194b[a10])) {
            return a10;
        }
        int i12 = a10 + 1;
        while (i12 < i11 && this.f2193a[i12] == i10) {
            if (obj.equals(this.f2194b[i12])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = a10 - 1; i13 >= 0 && this.f2193a[i13] == i10; i13--) {
            if (obj.equals(this.f2194b[i13])) {
                return i13;
            }
        }
        return ~i12;
    }

    private int t() {
        int i10 = this.f2195c;
        if (i10 == 0) {
            return -1;
        }
        int a10 = c.a(this.f2193a, i10, 0);
        if (a10 < 0 || this.f2194b[a10] == null) {
            return a10;
        }
        int i11 = a10 + 1;
        while (i11 < i10 && this.f2193a[i11] == 0) {
            if (this.f2194b[i11] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = a10 - 1; i12 >= 0 && this.f2193a[i12] == 0; i12--) {
            if (this.f2194b[i12] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i10;
        int s10;
        if (obj == null) {
            s10 = t();
            i10 = 0;
        } else {
            int hashCode = obj.hashCode();
            i10 = hashCode;
            s10 = s(obj, hashCode);
        }
        if (s10 >= 0) {
            return false;
        }
        int i11 = ~s10;
        int i12 = this.f2195c;
        int[] iArr = this.f2193a;
        if (i12 >= iArr.length) {
            int i13 = 8;
            if (i12 >= 8) {
                i13 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.f2194b;
            l(i13);
            int[] iArr2 = this.f2193a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f2194b, 0, objArr.length);
            }
            o(iArr, objArr, this.f2195c);
        }
        int i14 = this.f2195c;
        if (i11 < i14) {
            int[] iArr3 = this.f2193a;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr2 = this.f2194b;
            System.arraycopy(objArr2, i11, objArr2, i15, this.f2195c - i11);
        }
        this.f2193a[i11] = i10;
        this.f2194b[i11] = obj;
        this.f2195c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        m(this.f2195c + collection.size());
        Iterator it = collection.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 |= add(it.next());
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i10 = this.f2195c;
        if (i10 != 0) {
            o(this.f2193a, this.f2194b, i10);
            this.f2193a = f2187e;
            this.f2194b = f2188f;
            this.f2195c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f2195c; i10++) {
                try {
                    if (!set.contains(v(i10))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f2193a;
        int i10 = this.f2195c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    public int indexOf(Object obj) {
        return obj == null ? t() : s(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f2195c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return q().m().iterator();
    }

    public void m(int i10) {
        int[] iArr = this.f2193a;
        if (iArr.length < i10) {
            Object[] objArr = this.f2194b;
            l(i10);
            int i11 = this.f2195c;
            if (i11 > 0) {
                System.arraycopy(iArr, 0, this.f2193a, 0, i11);
                System.arraycopy(objArr, 0, this.f2194b, 0, this.f2195c);
            }
            o(iArr, objArr, this.f2195c);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        u(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 |= remove(it.next());
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        boolean z10 = false;
        for (int i10 = this.f2195c - 1; i10 >= 0; i10--) {
            if (!collection.contains(this.f2194b[i10])) {
                u(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f2195c;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i10 = this.f2195c;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f2194b, 0, objArr, 0, i10);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f2195c * 14);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f2195c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object v10 = v(i10);
            if (v10 != this) {
                sb2.append(v10);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public Object u(int i10) {
        Object[] objArr = this.f2194b;
        Object obj = objArr[i10];
        int i11 = this.f2195c;
        if (i11 <= 1) {
            o(this.f2193a, objArr, i11);
            this.f2193a = f2187e;
            this.f2194b = f2188f;
            this.f2195c = 0;
        } else {
            int[] iArr = this.f2193a;
            if (iArr.length <= 8 || i11 >= iArr.length / 3) {
                int i12 = i11 - 1;
                this.f2195c = i12;
                if (i10 < i12) {
                    int i13 = i10 + 1;
                    System.arraycopy(iArr, i13, iArr, i10, i12 - i10);
                    Object[] objArr2 = this.f2194b;
                    System.arraycopy(objArr2, i13, objArr2, i10, this.f2195c - i10);
                }
                this.f2194b[this.f2195c] = null;
            } else {
                l(i11 > 8 ? i11 + (i11 >> 1) : 8);
                this.f2195c--;
                if (i10 > 0) {
                    System.arraycopy(iArr, 0, this.f2193a, 0, i10);
                    System.arraycopy(objArr, 0, this.f2194b, 0, i10);
                }
                int i14 = this.f2195c;
                if (i10 < i14) {
                    int i15 = i10 + 1;
                    System.arraycopy(iArr, i15, this.f2193a, i10, i14 - i10);
                    System.arraycopy(objArr, i15, this.f2194b, i10, this.f2195c - i10);
                }
            }
        }
        return obj;
    }

    public Object v(int i10) {
        return this.f2194b[i10];
    }

    public b(int i10) {
        if (i10 == 0) {
            this.f2193a = f2187e;
            this.f2194b = f2188f;
        } else {
            l(i10);
        }
        this.f2195c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f2195c) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f2195c);
        }
        System.arraycopy(this.f2194b, 0, objArr, 0, this.f2195c);
        int length = objArr.length;
        int i10 = this.f2195c;
        if (length > i10) {
            objArr[i10] = null;
        }
        return objArr;
    }
}
