package nc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public class a0 extends a {
    public a0(int i10, e eVar) {
        super(true, i10, D(eVar));
    }

    private static byte[] D(e eVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 != eVar.f(); i10++) {
            try {
                byteArrayOutputStream.write(((m) eVar.d(i10)).t("BER"));
            } catch (IOException e10) {
                throw new r("malformed object: " + e10, e10);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.o(z10, this.f31948a ? 96 : 64, this.f31949b, this.f31950c);
    }
}
