package nc;

import java.io.ByteArrayOutputStream;

/* loaded from: classes3.dex */
public class o0 extends h {
    public o0(n nVar, k kVar, s sVar, int i10, s sVar2) {
        super(nVar, kVar, sVar, i10, sVar2);
    }

    @Override // nc.h, nc.s
    s A() {
        return this;
    }

    @Override // nc.s
    s B() {
        return this;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        n nVar = this.f31984a;
        if (nVar != null) {
            byteArrayOutputStream.write(nVar.t("DER"));
        }
        k kVar = this.f31985b;
        if (kVar != null) {
            byteArrayOutputStream.write(kVar.t("DER"));
        }
        s sVar = this.f31986c;
        if (sVar != null) {
            byteArrayOutputStream.write(sVar.t("DER"));
        }
        byteArrayOutputStream.write(new f1(true, this.f31987d, this.f31988e).t("DER"));
        qVar.m(z10, 32, 8, byteArrayOutputStream.toByteArray());
    }

    @Override // nc.s
    int w() {
        return getEncoded().length;
    }
}
