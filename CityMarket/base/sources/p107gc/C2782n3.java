package p107gc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: gc.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2782n3 extends Z2 {
    public C2782n3(int i10, B3 b10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i11 = 0; i11 != b10.f27639a.size(); i11++) {
            try {
                byteArrayOutputStream.write(((B4) b10.a(i11)).b("BER"));
            } catch (IOException e10) {
                throw new h5("malformed object: " + e10, e10);
            }
        }
        super(true, i10, byteArrayOutputStream.toByteArray());
    }

    @Override // p107gc.Z2, p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.c(this.f28112a ? 96 : 64, this.f28113b);
        w10.b(128);
        w10.f28076a.write(this.f28114c);
        w10.b(0);
        w10.b(0);
    }
}
