package bc;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Vector;

/* loaded from: classes3.dex */
public final class c extends AbstractList implements lc.e {

    /* renamed from: d, reason: collision with root package name */
    public static final c f5308d = new c(new String[0], 0);

    /* renamed from: a, reason: collision with root package name */
    private final String[] f5309a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5310b;

    /* renamed from: c, reason: collision with root package name */
    private final Vector f5311c;

    public c(Vector vector) {
        this.f5311c = vector;
        this.f5310b = vector == null ? 0 : vector.size();
        this.f5309a = null;
    }

    private void l(Object[] objArr) {
        int i10 = this.f5310b;
        if (i10 > 0) {
            System.arraycopy(this.f5309a, 0, objArr, 0, i10);
        }
    }

    @Override // lc.e
    public boolean Y(String str) {
        Vector vector = this.f5311c;
        if (vector != null) {
            return vector.contains(str);
        }
        if (str == null) {
            for (int i10 = 0; i10 < this.f5310b; i10++) {
                if (this.f5309a[i10] == null) {
                    return true;
                }
            }
        } else {
            for (int i11 = 0; i11 < this.f5310b; i11++) {
                if (str.equals(this.f5309a[i11])) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        if (i10 >= 0 && i10 < this.f5310b) {
            Vector vector = this.f5311c;
            return vector != null ? vector.elementAt(i10) : this.f5309a[i10];
        }
        throw new IndexOutOfBoundsException("Index: " + i10);
    }

    public int getLength() {
        return this.f5310b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return getLength();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        Vector vector = this.f5311c;
        if (vector != null) {
            return vector.toArray();
        }
        Object[] objArr = new Object[this.f5310b];
        l(objArr);
        return objArr;
    }

    public c(String[] strArr, int i10) {
        this.f5309a = strArr;
        this.f5310b = i10;
        this.f5311c = null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        Vector vector = this.f5311c;
        if (vector != null) {
            return vector.toArray(objArr);
        }
        if (objArr.length < this.f5310b) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f5310b);
        }
        l(objArr);
        int length = objArr.length;
        int i10 = this.f5310b;
        if (length > i10) {
            objArr[i10] = null;
        }
        return objArr;
    }
}
