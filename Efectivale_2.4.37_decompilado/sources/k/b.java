package k;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements Collection, Set {

    /* renamed from: h, reason: collision with root package name */
    private static final int[] f13066h = new int[0];

    /* renamed from: i, reason: collision with root package name */
    private static final Object[] f13067i = new Object[0];

    /* renamed from: j, reason: collision with root package name */
    private static Object[] f13068j;

    /* renamed from: k, reason: collision with root package name */
    private static int f13069k;

    /* renamed from: l, reason: collision with root package name */
    private static Object[] f13070l;

    /* renamed from: m, reason: collision with root package name */
    private static int f13071m;

    /* renamed from: b, reason: collision with root package name */
    private int[] f13072b;

    /* renamed from: e, reason: collision with root package name */
    Object[] f13073e;

    /* renamed from: f, reason: collision with root package name */
    int f13074f;

    /* renamed from: g, reason: collision with root package name */
    private f f13075g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends f {
        a() {
        }

        @Override // k.f
        protected void a() {
            b.this.clear();
        }

        @Override // k.f
        protected Object b(int i6, int i7) {
            return b.this.f13073e[i6];
        }

        @Override // k.f
        protected Map c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // k.f
        protected int d() {
            return b.this.f13074f;
        }

        @Override // k.f
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // k.f
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // k.f
        protected void g(Object obj, Object obj2) {
            b.this.add(obj);
        }

        @Override // k.f
        protected void h(int i6) {
            b.this.g(i6);
        }

        @Override // k.f
        protected Object i(int i6, Object obj) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    private void a(int i6) {
        if (i6 == 8) {
            synchronized (b.class) {
                try {
                    Object[] objArr = f13070l;
                    if (objArr != null) {
                        this.f13073e = objArr;
                        f13070l = (Object[]) objArr[0];
                        this.f13072b = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f13071m--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i6 == 4) {
            synchronized (b.class) {
                try {
                    Object[] objArr2 = f13068j;
                    if (objArr2 != null) {
                        this.f13073e = objArr2;
                        f13068j = (Object[]) objArr2[0];
                        this.f13072b = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f13069k--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f13072b = new int[i6];
        this.f13073e = new Object[i6];
    }

    private static void c(int[] iArr, Object[] objArr, int i6) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                try {
                    if (f13071m < 10) {
                        objArr[0] = f13070l;
                        objArr[1] = iArr;
                        for (int i7 = i6 - 1; i7 >= 2; i7--) {
                            objArr[i7] = null;
                        }
                        f13070l = objArr;
                        f13071m++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (b.class) {
                try {
                    if (f13069k < 10) {
                        objArr[0] = f13068j;
                        objArr[1] = iArr;
                        for (int i8 = i6 - 1; i8 >= 2; i8--) {
                            objArr[i8] = null;
                        }
                        f13068j = objArr;
                        f13069k++;
                    }
                } finally {
                }
            }
        }
    }

    private f d() {
        if (this.f13075g == null) {
            this.f13075g = new a();
        }
        return this.f13075g;
    }

    private int e(Object obj, int i6) {
        int i7 = this.f13074f;
        if (i7 == 0) {
            return -1;
        }
        int a7 = c.a(this.f13072b, i7, i6);
        if (a7 < 0 || obj.equals(this.f13073e[a7])) {
            return a7;
        }
        int i8 = a7 + 1;
        while (i8 < i7 && this.f13072b[i8] == i6) {
            if (obj.equals(this.f13073e[i8])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = a7 - 1; i9 >= 0 && this.f13072b[i9] == i6; i9--) {
            if (obj.equals(this.f13073e[i9])) {
                return i9;
            }
        }
        return ~i8;
    }

    private int f() {
        int i6 = this.f13074f;
        if (i6 == 0) {
            return -1;
        }
        int a7 = c.a(this.f13072b, i6, 0);
        if (a7 < 0 || this.f13073e[a7] == null) {
            return a7;
        }
        int i7 = a7 + 1;
        while (i7 < i6 && this.f13072b[i7] == 0) {
            if (this.f13073e[i7] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = a7 - 1; i8 >= 0 && this.f13072b[i8] == 0; i8--) {
            if (this.f13073e[i8] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i6;
        int e6;
        if (obj == null) {
            e6 = f();
            i6 = 0;
        } else {
            int hashCode = obj.hashCode();
            i6 = hashCode;
            e6 = e(obj, hashCode);
        }
        if (e6 >= 0) {
            return false;
        }
        int i7 = ~e6;
        int i8 = this.f13074f;
        int[] iArr = this.f13072b;
        if (i8 >= iArr.length) {
            int i9 = 8;
            if (i8 >= 8) {
                i9 = (i8 >> 1) + i8;
            } else if (i8 < 4) {
                i9 = 4;
            }
            Object[] objArr = this.f13073e;
            a(i9);
            int[] iArr2 = this.f13072b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f13073e, 0, objArr.length);
            }
            c(iArr, objArr, this.f13074f);
        }
        int i10 = this.f13074f;
        if (i7 < i10) {
            int[] iArr3 = this.f13072b;
            int i11 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i11, i10 - i7);
            Object[] objArr2 = this.f13073e;
            System.arraycopy(objArr2, i7, objArr2, i11, this.f13074f - i7);
        }
        this.f13072b[i7] = i6;
        this.f13073e[i7] = obj;
        this.f13074f++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        b(this.f13074f + collection.size());
        Iterator it = collection.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            z6 |= add(it.next());
        }
        return z6;
    }

    public void b(int i6) {
        int[] iArr = this.f13072b;
        if (iArr.length < i6) {
            Object[] objArr = this.f13073e;
            a(i6);
            int i7 = this.f13074f;
            if (i7 > 0) {
                System.arraycopy(iArr, 0, this.f13072b, 0, i7);
                System.arraycopy(objArr, 0, this.f13073e, 0, this.f13074f);
            }
            c(iArr, objArr, this.f13074f);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i6 = this.f13074f;
        if (i6 != 0) {
            c(this.f13072b, this.f13073e, i6);
            this.f13072b = f13066h;
            this.f13073e = f13067i;
            this.f13074f = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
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
            for (int i6 = 0; i6 < this.f13074f; i6++) {
                try {
                    if (!set.contains(h(i6))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public Object g(int i6) {
        Object[] objArr = this.f13073e;
        Object obj = objArr[i6];
        int i7 = this.f13074f;
        if (i7 <= 1) {
            c(this.f13072b, objArr, i7);
            this.f13072b = f13066h;
            this.f13073e = f13067i;
            this.f13074f = 0;
            return obj;
        }
        int[] iArr = this.f13072b;
        int i8 = 8;
        if (iArr.length > 8 && i7 < iArr.length / 3) {
            if (i7 > 8) {
                i8 = i7 + (i7 >> 1);
            }
            a(i8);
            this.f13074f--;
            if (i6 > 0) {
                System.arraycopy(iArr, 0, this.f13072b, 0, i6);
                System.arraycopy(objArr, 0, this.f13073e, 0, i6);
            }
            int i9 = this.f13074f;
            if (i6 < i9) {
                int i10 = i6 + 1;
                System.arraycopy(iArr, i10, this.f13072b, i6, i9 - i6);
                System.arraycopy(objArr, i10, this.f13073e, i6, this.f13074f - i6);
            }
            return obj;
        }
        int i11 = i7 - 1;
        this.f13074f = i11;
        if (i6 < i11) {
            int i12 = i6 + 1;
            System.arraycopy(iArr, i12, iArr, i6, i11 - i6);
            Object[] objArr2 = this.f13073e;
            System.arraycopy(objArr2, i12, objArr2, i6, this.f13074f - i6);
        }
        this.f13073e[this.f13074f] = null;
        return obj;
    }

    public Object h(int i6) {
        return this.f13073e[i6];
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f13072b;
        int i6 = this.f13074f;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += iArr[i8];
        }
        return i7;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return f();
        }
        return e(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (this.f13074f <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return d().m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            g(indexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            z6 |= remove(it.next());
        }
        return z6;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        boolean z6 = false;
        for (int i6 = this.f13074f - 1; i6 >= 0; i6--) {
            if (!collection.contains(this.f13073e[i6])) {
                g(i6);
                z6 = true;
            }
        }
        return z6;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f13074f;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i6 = this.f13074f;
        Object[] objArr = new Object[i6];
        System.arraycopy(this.f13073e, 0, objArr, 0, i6);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f13074f * 14);
        sb.append('{');
        for (int i6 = 0; i6 < this.f13074f; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object h6 = h(i6);
            if (h6 != this) {
                sb.append(h6);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public b(int i6) {
        if (i6 == 0) {
            this.f13072b = f13066h;
            this.f13073e = f13067i;
        } else {
            a(i6);
        }
        this.f13074f = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f13074f) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f13074f);
        }
        System.arraycopy(this.f13073e, 0, objArr, 0, this.f13074f);
        int length = objArr.length;
        int i6 = this.f13074f;
        if (length > i6) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
