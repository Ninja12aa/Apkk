package nc;

import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes3.dex */
public class n0 extends b {
    public n0(d dVar) {
        super(dVar.m().t("DER"), 0);
    }

    static n0 J(byte[] bArr) {
        if (bArr.length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        byte b10 = bArr[0];
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        if (length != 0) {
            System.arraycopy(bArr, 1, bArr2, 0, bArr.length - 1);
        }
        return new n0(bArr2, b10);
    }

    public static n0 K(Object obj) {
        if (obj == null || (obj instanceof n0)) {
            return (n0) obj;
        }
        if (obj instanceof l1) {
            l1 l1Var = (l1) obj;
            return new n0(l1Var.f31955a, l1Var.f31956b);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (n0) s.y((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static n0 L(y yVar, boolean z10) {
        s D = yVar.D();
        return (z10 || (D instanceof n0)) ? K(D) : J(o.C(D).E());
    }

    @Override // nc.b, nc.s
    s A() {
        return this;
    }

    @Override // nc.s
    s B() {
        return this;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        int i10;
        byte[] bArr = this.f31955a;
        int length = bArr.length;
        if (length != 0 && (i10 = this.f31956b) != 0) {
            int i11 = length - 1;
            byte b10 = bArr[i11];
            if (b10 != ((byte) ((j3.f23711c << i10) & b10))) {
                qVar.l(z10, 3, (byte) i10, bArr, 0, i11, (byte) (b10 & (j3.f23711c << i10)));
                return;
            }
        }
        qVar.k(z10, 3, (byte) this.f31956b, bArr);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f31955a.length + 1) + 1 + this.f31955a.length + 1;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }

    public n0(byte[] bArr) {
        this(bArr, 0);
    }

    public n0(byte[] bArr, int i10) {
        super(bArr, i10);
    }
}
