package nc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* loaded from: classes3.dex */
public class d0 extends o {

    /* renamed from: b, reason: collision with root package name */
    private final int f31967b;

    /* renamed from: c, reason: collision with root package name */
    private final o[] f31968c;

    class a implements Enumeration {

        /* renamed from: a, reason: collision with root package name */
        int f31969a = 0;

        a() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f31969a < d0.this.f31968c.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            o[] oVarArr = d0.this.f31968c;
            int i10 = this.f31969a;
            this.f31969a = i10 + 1;
            return oVarArr[i10];
        }
    }

    public d0(byte[] bArr) {
        this(bArr, 1000);
    }

    static d0 I(t tVar) {
        int size = tVar.size();
        o[] oVarArr = new o[size];
        for (int i10 = 0; i10 < size; i10++) {
            oVarArr[i10] = o.C(tVar.D(i10));
        }
        return new d0(oVarArr);
    }

    private Vector J() {
        Vector vector = new Vector();
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f32014a;
            if (i10 >= bArr.length) {
                return vector;
            }
            int min = Math.min(bArr.length, this.f31967b + i10) - i10;
            byte[] bArr2 = new byte[min];
            System.arraycopy(this.f32014a, i10, bArr2, 0, min);
            vector.addElement(new w0(bArr2));
            i10 += this.f31967b;
        }
    }

    private static byte[] L(o[] oVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 != oVarArr.length; i10++) {
            try {
                byteArrayOutputStream.write(((w0) oVarArr[i10]).E());
            } catch (IOException e10) {
                throw new IllegalArgumentException("exception converting octets " + e10.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(oVarArr[i10].getClass().getName() + " found in input should only contain DEROctetString");
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public Enumeration K() {
        return this.f31968c == null ? J().elements() : new a();
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.p(z10, 36, K());
    }

    @Override // nc.s
    int w() {
        Enumeration K = K();
        int i10 = 0;
        while (K.hasMoreElements()) {
            i10 += ((d) K.nextElement()).m().w();
        }
        return i10 + 4;
    }

    @Override // nc.s
    boolean z() {
        return true;
    }

    public d0(byte[] bArr, int i10) {
        this(bArr, null, i10);
    }

    private d0(byte[] bArr, o[] oVarArr, int i10) {
        super(bArr);
        this.f31968c = oVarArr;
        this.f31967b = i10;
    }

    public d0(o[] oVarArr) {
        this(oVarArr, 1000);
    }

    public d0(o[] oVarArr, int i10) {
        this(L(oVarArr), oVarArr, i10);
    }
}
