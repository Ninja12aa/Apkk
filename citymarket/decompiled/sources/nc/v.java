package nc;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import xd.a;

/* loaded from: classes3.dex */
public abstract class v extends s implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    protected final d[] f32031a;

    /* renamed from: b, reason: collision with root package name */
    protected final boolean f32032b;

    class a implements Enumeration {

        /* renamed from: a, reason: collision with root package name */
        private int f32033a = 0;

        a() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f32033a < v.this.f32031a.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.f32033a;
            d[] dVarArr = v.this.f32031a;
            if (i10 >= dVarArr.length) {
                throw new NoSuchElementException("ASN1Set Enumeration");
            }
            this.f32033a = i10 + 1;
            return dVarArr[i10];
        }
    }

    protected v() {
        this.f32031a = e.f31972d;
        this.f32032b = true;
    }

    private static byte[] C(d dVar) {
        try {
            return dVar.m().t("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static v D(Object obj) {
        if (obj == null || (obj instanceof v)) {
            return (v) obj;
        }
        if (obj instanceof w) {
            return D(((w) obj).m());
        }
        if (obj instanceof byte[]) {
            try {
                return D(s.y((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct set from byte[]: " + e10.getMessage());
            }
        }
        if (obj instanceof d) {
            s m10 = ((d) obj).m();
            if (m10 instanceof v) {
                return (v) m10;
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static v E(y yVar, boolean z10) {
        if (z10) {
            if (yVar.H()) {
                return D(yVar.D());
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        s D = yVar.D();
        if (yVar.H()) {
            return yVar instanceof j0 ? new h0(D) : new r1(D);
        }
        if (D instanceof v) {
            v vVar = (v) D;
            return yVar instanceof j0 ? vVar : (v) vVar.B();
        }
        if (D instanceof t) {
            d[] H = ((t) D).H();
            return yVar instanceof j0 ? new h0(false, H) : new r1(false, H);
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + yVar.getClass().getName());
    }

    private static boolean I(byte[] bArr, byte[] bArr2) {
        int i10 = bArr[0] & (-33);
        int i11 = bArr2[0] & (-33);
        if (i10 != i11) {
            return i10 < i11;
        }
        int min = Math.min(bArr.length, bArr2.length) - 1;
        for (int i12 = 1; i12 < min; i12++) {
            byte b10 = bArr[i12];
            byte b11 = bArr2[i12];
            if (b10 != b11) {
                return (b10 & UnsignedBytes.MAX_VALUE) < (b11 & UnsignedBytes.MAX_VALUE);
            }
        }
        return (bArr[min] & UnsignedBytes.MAX_VALUE) <= (bArr2[min] & UnsignedBytes.MAX_VALUE);
    }

    private static void J(d[] dVarArr) {
        int i10;
        int length = dVarArr.length;
        if (length < 2) {
            return;
        }
        d dVar = dVarArr[0];
        d dVar2 = dVarArr[1];
        byte[] C = C(dVar);
        byte[] C2 = C(dVar2);
        if (I(C2, C)) {
            dVar2 = dVar;
            dVar = dVar2;
            C2 = C;
            C = C2;
        }
        for (int i11 = 2; i11 < length; i11++) {
            d dVar3 = dVarArr[i11];
            byte[] C3 = C(dVar3);
            if (I(C2, C3)) {
                dVarArr[i11 - 2] = dVar;
                dVar = dVar2;
                C = C2;
                dVar2 = dVar3;
                C2 = C3;
            } else if (I(C, C3)) {
                dVarArr[i11 - 2] = dVar;
                dVar = dVar3;
                C = C3;
            } else {
                int i12 = i11 - 1;
                while (true) {
                    i10 = i12 - 1;
                    if (i10 <= 0) {
                        break;
                    }
                    d dVar4 = dVarArr[i12 - 2];
                    if (I(C(dVar4), C3)) {
                        break;
                    }
                    dVarArr[i10] = dVar4;
                    i12 = i10;
                }
                dVarArr[i10] = dVar3;
            }
        }
        dVarArr[length - 2] = dVar;
        dVarArr[length - 1] = dVar2;
    }

    @Override // nc.s
    s A() {
        d[] dVarArr;
        if (this.f32032b) {
            dVarArr = this.f32031a;
        } else {
            dVarArr = (d[]) this.f32031a.clone();
            J(dVarArr);
        }
        return new c1(true, dVarArr);
    }

    @Override // nc.s
    s B() {
        return new r1(this.f32032b, this.f32031a);
    }

    public Enumeration H() {
        return new a();
    }

    public d[] K() {
        return e.b(this.f32031a);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        int length = this.f32031a.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 += this.f32031a[length].m().hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new a.C0322a(K());
    }

    public int size() {
        return this.f32031a.length;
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
            stringBuffer.append(this.f32031a[i10]);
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
        if (!(sVar instanceof v)) {
            return false;
        }
        v vVar = (v) sVar;
        int size = size();
        if (vVar.size() != size) {
            return false;
        }
        c1 c1Var = (c1) A();
        c1 c1Var2 = (c1) vVar.A();
        for (int i10 = 0; i10 < size; i10++) {
            s m10 = c1Var.f32031a[i10].m();
            s m11 = c1Var2.f32031a[i10].m();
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

    protected v(d dVar) {
        if (dVar == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.f32031a = new d[]{dVar};
        this.f32032b = true;
    }

    protected v(e eVar, boolean z10) {
        d[] g10;
        if (eVar == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        if (!z10 || eVar.f() < 2) {
            g10 = eVar.g();
        } else {
            g10 = eVar.c();
            J(g10);
        }
        this.f32031a = g10;
        this.f32032b = z10 || g10.length < 2;
    }

    v(boolean z10, d[] dVarArr) {
        this.f32031a = dVarArr;
        this.f32032b = z10 || dVarArr.length < 2;
    }
}
