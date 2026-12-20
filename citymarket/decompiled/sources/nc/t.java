package nc;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import xd.a;

/* loaded from: classes3.dex */
public abstract class t extends s implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    d[] f32022a;

    class a implements Enumeration {

        /* renamed from: a, reason: collision with root package name */
        private int f32023a = 0;

        a() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f32023a < t.this.f32022a.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.f32023a;
            d[] dVarArr = t.this.f32022a;
            if (i10 >= dVarArr.length) {
                throw new NoSuchElementException("ASN1Sequence Enumeration");
            }
            this.f32023a = i10 + 1;
            return dVarArr[i10];
        }
    }

    protected t() {
        this.f32022a = e.f31972d;
    }

    public static t C(Object obj) {
        if (obj == null || (obj instanceof t)) {
            return (t) obj;
        }
        if (obj instanceof u) {
            return C(((u) obj).m());
        }
        if (obj instanceof byte[]) {
            try {
                return C(s.y((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
            }
        }
        if (obj instanceof d) {
            s m10 = ((d) obj).m();
            if (m10 instanceof t) {
                return (t) m10;
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    @Override // nc.s
    s A() {
        return new a1(this.f32022a, false);
    }

    @Override // nc.s
    s B() {
        return new p1(this.f32022a, false);
    }

    public d D(int i10) {
        return this.f32022a[i10];
    }

    public Enumeration E() {
        return new a();
    }

    d[] H() {
        return this.f32022a;
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        int length = this.f32022a.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ this.f32022a[length].m().hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new a.C0322a(this.f32022a);
    }

    public int size() {
        return this.f32022a.length;
    }

    public String toString() {
        int size = size();
        if (size == 0) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        int i10 = 0;
        while (true) {
            stringBuffer.append(this.f32022a[i10]);
            i10++;
            if (i10 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (!(sVar instanceof t)) {
            return false;
        }
        t tVar = (t) sVar;
        int size = size();
        if (tVar.size() != size) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            s m10 = this.f32022a[i10].m();
            s m11 = tVar.f32022a[i10].m();
            if (m10 != m11 && !m10.u(m11)) {
                return false;
            }
        }
        return true;
    }

    @Override // nc.s
    boolean z() {
        return true;
    }

    protected t(e eVar) {
        if (eVar == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        this.f32022a = eVar.g();
    }

    t(d[] dVarArr, boolean z10) {
        this.f32022a = z10 ? e.b(dVarArr) : dVarArr;
    }
}
