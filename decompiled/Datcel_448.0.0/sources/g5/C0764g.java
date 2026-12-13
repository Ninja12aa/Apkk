package g5;

import j5.AbstractC0876n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.tika.utils.StringUtils;

/* renamed from: g5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0764g implements Iterable, Comparable {

    /* renamed from: d, reason: collision with root package name */
    public static final C0764g f12192d = new C0764g(StringUtils.EMPTY);

    /* renamed from: a, reason: collision with root package name */
    public final o5.c[] f12193a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12194b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12195c;

    public C0764g(o5.c... cVarArr) {
        this.f12193a = (o5.c[]) Arrays.copyOf(cVarArr, cVarArr.length);
        this.f12194b = 0;
        this.f12195c = cVarArr.length;
        for (o5.c cVar : cVarArr) {
            AbstractC0876n.b("Can't construct a path with a null value!", cVar != null);
        }
    }

    public static C0764g B(C0764g c0764g, C0764g c0764g2) {
        o5.c z8 = c0764g.z();
        o5.c z9 = c0764g2.z();
        if (z8 == null) {
            return c0764g2;
        }
        if (z8.equals(z9)) {
            return B(c0764g.C(), c0764g2.C());
        }
        throw new b5.d("INTERNAL ERROR: " + c0764g2 + " is not contained in " + c0764g);
    }

    public final C0764g A() {
        if (isEmpty()) {
            return null;
        }
        return new C0764g(this.f12193a, this.f12194b, this.f12195c - 1);
    }

    public final C0764g C() {
        boolean isEmpty = isEmpty();
        int i9 = this.f12194b;
        if (!isEmpty) {
            i9++;
        }
        return new C0764g(this.f12193a, i9, this.f12195c);
    }

    public final String D() {
        if (isEmpty()) {
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        int i9 = this.f12194b;
        for (int i10 = i9; i10 < this.f12195c; i10++) {
            if (i10 > i9) {
                sb.append("/");
            }
            sb.append(this.f12193a[i10].f14664a);
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0764g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C0764g c0764g = (C0764g) obj;
        if (size() != c0764g.size()) {
            return false;
        }
        int i9 = this.f12194b;
        for (int i10 = c0764g.f12194b; i9 < this.f12195c && i10 < c0764g.f12195c; i10++) {
            if (!this.f12193a[i9].equals(c0764g.f12193a[i10])) {
                return false;
            }
            i9++;
        }
        return true;
    }

    public final int hashCode() {
        int i9 = 0;
        for (int i10 = this.f12194b; i10 < this.f12195c; i10++) {
            i9 = (i9 * 37) + this.f12193a[i10].f14664a.hashCode();
        }
        return i9;
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList(size());
        d5.l lVar = new d5.l(this);
        while (lVar.hasNext()) {
            arrayList.add(((o5.c) lVar.next()).f14664a);
        }
        return arrayList;
    }

    public final boolean isEmpty() {
        return this.f12194b >= this.f12195c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d5.l(this);
    }

    public final C0764g k(C0764g c0764g) {
        int size = c0764g.size() + size();
        o5.c[] cVarArr = new o5.c[size];
        System.arraycopy(this.f12193a, this.f12194b, cVarArr, 0, size());
        System.arraycopy(c0764g.f12193a, c0764g.f12194b, cVarArr, size(), c0764g.size());
        return new C0764g(cVarArr, 0, size);
    }

    public final int size() {
        return this.f12195c - this.f12194b;
    }

    public final String toString() {
        if (isEmpty()) {
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        for (int i9 = this.f12194b; i9 < this.f12195c; i9++) {
            sb.append("/");
            sb.append(this.f12193a[i9].f14664a);
        }
        return sb.toString();
    }

    public final C0764g v(o5.c cVar) {
        int size = size();
        int i9 = size + 1;
        o5.c[] cVarArr = new o5.c[i9];
        System.arraycopy(this.f12193a, this.f12194b, cVarArr, 0, size);
        cVarArr[size] = cVar;
        return new C0764g(cVarArr, 0, i9);
    }

    @Override // java.lang.Comparable
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C0764g c0764g) {
        int i9;
        int i10;
        int i11 = c0764g.f12194b;
        int i12 = this.f12194b;
        while (true) {
            i9 = c0764g.f12195c;
            i10 = this.f12195c;
            if (i12 >= i10 || i11 >= i9) {
                break;
            }
            int compareTo = this.f12193a[i12].compareTo(c0764g.f12193a[i11]);
            if (compareTo != 0) {
                return compareTo;
            }
            i12++;
            i11++;
        }
        if (i12 == i10 && i11 == i9) {
            return 0;
        }
        return i12 == i10 ? -1 : 1;
    }

    public final boolean x(C0764g c0764g) {
        if (size() > c0764g.size()) {
            return false;
        }
        int i9 = this.f12194b;
        int i10 = c0764g.f12194b;
        while (i9 < this.f12195c) {
            if (!this.f12193a[i9].equals(c0764g.f12193a[i10])) {
                return false;
            }
            i9++;
            i10++;
        }
        return true;
    }

    public final o5.c y() {
        if (isEmpty()) {
            return null;
        }
        return this.f12193a[this.f12195c - 1];
    }

    public final o5.c z() {
        if (isEmpty()) {
            return null;
        }
        return this.f12193a[this.f12194b];
    }

    public C0764g(ArrayList arrayList) {
        this.f12193a = new o5.c[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            this.f12193a[i9] = o5.c.b((String) it.next());
            i9++;
        }
        this.f12194b = 0;
        this.f12195c = arrayList.size();
    }

    public C0764g(String str) {
        String[] split = str.split("/", -1);
        int i9 = 0;
        for (String str2 : split) {
            if (str2.length() > 0) {
                i9++;
            }
        }
        this.f12193a = new o5.c[i9];
        int i10 = 0;
        for (String str3 : split) {
            if (str3.length() > 0) {
                this.f12193a[i10] = o5.c.b(str3);
                i10++;
            }
        }
        this.f12194b = 0;
        this.f12195c = this.f12193a.length;
    }

    public C0764g(o5.c[] cVarArr, int i9, int i10) {
        this.f12193a = cVarArr;
        this.f12194b = i9;
        this.f12195c = i10;
    }
}
