package p107gc;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: gc.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2746h3 extends o5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f28248c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28250b;

    public AbstractC2746h3(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new NullPointerException("data cannot be null");
        }
        if (bArr.length == 0 && i10 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f28249a = C2761k0.d(bArr);
        this.f28250b = i10;
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof AbstractC2746h3)) {
            return false;
        }
        AbstractC2746h3 abstractC2746h3 = (AbstractC2746h3) o5Var;
        int i10 = abstractC2746h3.f28250b;
        int i11 = this.f28250b;
        if (i11 != i10) {
            return false;
        }
        byte[] bArr = this.f28249a;
        byte[] bArrD = C2761k0.d(bArr);
        if (i11 > 0) {
            int length = bArr.length - 1;
            bArrD[length] = (byte) ((C2606t1.f25309c << i11) & bArrD[length]);
        }
        byte[] bArr2 = abstractC2746h3.f28249a;
        byte[] bArrD2 = C2761k0.d(bArr2);
        int i12 = abstractC2746h3.f28250b;
        if (i12 > 0) {
            int length2 = bArr2.length - 1;
            bArrD2[length2] = (byte) ((C2606t1.f25309c << i12) & bArrD2[length2]);
        }
        return C2761k0.c(bArrD, bArrD2);
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        byte[] bArr = this.f28249a;
        byte[] bArrD = C2761k0.d(bArr);
        int i10 = this.f28250b;
        if (i10 > 0) {
            int length = bArr.length - 1;
            bArrD[length] = (byte) (bArrD[length] & (C2606t1.f25309c << i10));
        }
        return C2761k0.f(bArrD) ^ i10;
    }

    @Override // p107gc.o5
    public final o5 p() {
        return new D3(this.f28249a, this.f28250b);
    }

    @Override // p107gc.o5
    public final o5 q() {
        return new C2773m0(this.f28249a, this.f28250b);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new W4(byteArrayOutputStream).e(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i10 = 0; i10 != byteArray.length; i10++) {
                char[] cArr = f28248c;
                stringBuffer.append(cArr[(byteArray[i10] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i10] & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new h5("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }
}
