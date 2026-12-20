package v6;

import java.io.Serializable;
import java.util.Enumeration;

/* loaded from: classes.dex */
public final class j implements Cloneable, Serializable {

    /* renamed from: a, reason: collision with root package name */
    protected Object[] f34740a;

    /* renamed from: b, reason: collision with root package name */
    protected int f34741b;

    /* renamed from: c, reason: collision with root package name */
    protected int f34742c;

    public j() {
        this(10);
    }

    private void d(int i10) {
        Object[] objArr = this.f34740a;
        int length = objArr.length;
        int i11 = this.f34742c;
        int i12 = i11 > 0 ? length + i11 : length * 2;
        if (i12 >= i10) {
            i10 = i12;
        }
        Object[] objArr2 = new Object[i10];
        this.f34740a = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, this.f34741b);
    }

    public final void a(Object obj) {
        int i10 = this.f34741b + 1;
        if (i10 > this.f34740a.length) {
            d(i10);
        }
        Object[] objArr = this.f34740a;
        int i11 = this.f34741b;
        this.f34741b = i11 + 1;
        objArr[i11] = obj;
    }

    public final Object b(int i10) {
        if (i10 < this.f34741b) {
            try {
                return this.f34740a[i10];
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ArrayIndexOutOfBoundsException(i10 + " < 0");
            }
        }
        throw new ArrayIndexOutOfBoundsException(i10 + " >= " + this.f34741b);
    }

    public final Enumeration c() {
        return new h0(this);
    }

    public Object clone() {
        try {
            j jVar = (j) super.clone();
            int i10 = this.f34741b;
            Object[] objArr = new Object[i10];
            jVar.f34740a = objArr;
            System.arraycopy(this.f34740a, 0, objArr, 0, i10);
            return jVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final void e() {
        for (int i10 = 0; i10 < this.f34741b; i10++) {
            this.f34740a[i10] = null;
        }
        this.f34741b = 0;
    }

    public final int f() {
        return this.f34741b;
    }

    public final String toString() {
        int f10 = f() - 1;
        StringBuffer stringBuffer = new StringBuffer();
        Enumeration c10 = c();
        stringBuffer.append("[");
        for (int i10 = 0; i10 <= f10; i10++) {
            stringBuffer.append(c10.nextElement().toString());
            if (i10 < f10) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public j(int i10) {
        this(i10, 0);
    }

    public j(int i10, int i11) {
        this.f34740a = new Object[i10];
        this.f34742c = i11;
    }
}
