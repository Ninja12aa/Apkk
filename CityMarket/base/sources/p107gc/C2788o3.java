package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2788o3 extends Z2 {
    public C2788o3(boolean z10, int i10, byte[] bArr) {
        super(z10, i10, bArr);
    }

    @Override // p107gc.Z2, p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.c(this.f28112a ? 96 : 64, this.f28113b);
        byte[] bArr = this.f28114c;
        w10.g(bArr.length);
        w10.f28076a.write(bArr);
    }

    public final String toString() {
        String strC;
        StringBuffer stringBuffer = new StringBuffer("[");
        if (this.f28112a) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(this.f28113b));
        stringBuffer.append("]");
        byte[] bArr = this.f28114c;
        if (bArr != null) {
            stringBuffer.append(" #");
            strC = L.c(P.a(bArr.length, bArr));
        } else {
            strC = " #null";
        }
        stringBuffer.append(strC);
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }
}
