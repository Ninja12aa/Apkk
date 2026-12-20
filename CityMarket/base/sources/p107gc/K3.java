package p107gc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class K3 extends P4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P4[] f27824b;

    public class a implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27825a = 0;

        public a() {
        }

        @Override // java.util.Enumeration
        public final boolean hasMoreElements() {
            return this.f27825a < K3.this.f27824b.length;
        }

        @Override // java.util.Enumeration
        public final Object nextElement() {
            P4[] p4Arr = K3.this.f27824b;
            int i10 = this.f27825a;
            this.f27825a = i10 + 1;
            return p4Arr[i10];
        }
    }

    public K3(byte[] bArr) {
        super(bArr);
    }

    public K3(P4[] p4Arr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 != p4Arr.length; i10++) {
            try {
                byteArrayOutputStream.write(((R4) p4Arr[i10]).f27923a);
            } catch (IOException e10) {
                throw new IllegalArgumentException("exception converting octets " + e10.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(p4Arr[i10].getClass().getName().concat(" found in input should only contain DEROctetString"));
            }
        }
        super(byteArrayOutputStream.toByteArray());
        this.f27824b = p4Arr;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.b(36);
        w10.b(128);
        Enumeration enumerationV = v();
        while (enumerationV.hasMoreElements()) {
            w10.e((InterfaceC2823u3) enumerationV.nextElement());
        }
        w10.b(0);
        w10.b(0);
    }

    @Override // p107gc.o5
    public final int h() {
        Enumeration enumerationV = v();
        int iH = 0;
        while (enumerationV.hasMoreElements()) {
            iH += ((InterfaceC2823u3) enumerationV.nextElement()).c().h();
        }
        return iH + 4;
    }

    @Override // p107gc.o5
    public final boolean i() {
        return true;
    }

    @Override // p107gc.P4
    public final byte[] t() {
        return this.f27923a;
    }

    public final Enumeration v() {
        if (this.f27824b != null) {
            return new a();
        }
        Vector vector = new Vector();
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f27923a;
            if (i10 >= bArr.length) {
                return vector.elements();
            }
            int i11 = i10 + 1000;
            int length = (i11 > bArr.length ? bArr.length : i11) - i10;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i10, bArr2, 0, length);
            vector.addElement(new R4(bArr2));
            i10 = i11;
        }
    }
}
