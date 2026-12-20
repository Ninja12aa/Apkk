package nc;

import java.io.ByteArrayOutputStream;

/* loaded from: classes3.dex */
public class m1 extends h {
    public m1(e eVar) {
        super(eVar);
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
            byteArrayOutputStream.write(nVar.t("DL"));
        }
        k kVar = this.f31985b;
        if (kVar != null) {
            byteArrayOutputStream.write(kVar.t("DL"));
        }
        s sVar = this.f31986c;
        if (sVar != null) {
            byteArrayOutputStream.write(sVar.t("DL"));
        }
        byteArrayOutputStream.write(new t1(true, this.f31987d, this.f31988e).t("DL"));
        qVar.m(z10, 32, 8, byteArrayOutputStream.toByteArray());
    }

    @Override // nc.s
    int w() {
        return getEncoded().length;
    }
}
