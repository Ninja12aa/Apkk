package p107gc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class O extends o5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f27883b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27884a;

    public O(byte[] bArr) {
        this.f27884a = C2761k0.d(bArr);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(28, C2761k0.d(this.f27884a));
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof O)) {
            return false;
        }
        return C2761k0.c(this.f27884a, ((O) o5Var).f27884a);
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f27884a;
        return C2849z.a(bArr.length) + 1 + bArr.length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return C2761k0.f(this.f27884a);
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new W4(byteArrayOutputStream).e(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i10 = 0; i10 != byteArray.length; i10++) {
                char[] cArr = f27883b;
                stringBuffer.append(cArr[(byteArray[i10] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i10] & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException unused) {
            throw new h5("internal error encoding BitString");
        }
    }
}
