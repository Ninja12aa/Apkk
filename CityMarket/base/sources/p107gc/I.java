package p107gc;

import java.io.IOException;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
public class I extends o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27737a;

    public I(byte[] bArr) {
        this.f27737a = bArr;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(12, this.f27737a);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (o5Var instanceof I) {
            return C2761k0.c(this.f27737a, ((I) o5Var).f27737a);
        }
        return false;
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f27737a;
        return C2849z.a(bArr.length) + 1 + bArr.length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return C2761k0.f(this.f27737a);
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }

    public final String toString() {
        byte[] bArr;
        char c10;
        int i10 = L.f27828a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            bArr = this.f27737a;
            if (i12 >= bArr.length) {
                break;
            }
            int i14 = i13 + 1;
            byte b10 = bArr[i12];
            if ((b10 & 240) == 240) {
                i13 += 2;
                i12 += 4;
            } else {
                if ((b10 & 224) == 224) {
                    i12 += 3;
                } else {
                    i12 = (b10 & 192) == 192 ? i12 + 2 : i12 + 1;
                }
                i13 = i14;
            }
        }
        char[] cArr = new char[i13];
        int i15 = 0;
        while (i11 < bArr.length) {
            byte b11 = bArr[i11];
            if ((b11 & 240) == 240) {
                int i16 = (((((b11 & 3) << 18) | ((bArr[i11 + 1] & Utf8.REPLACEMENT_BYTE) << 12)) | ((bArr[i11 + 2] & Utf8.REPLACEMENT_BYTE) << 6)) | (bArr[i11 + 3] & Utf8.REPLACEMENT_BYTE)) - 65536;
                char c11 = (char) ((i16 >> 10) | 55296);
                c10 = (char) ((i16 & 1023) | Utf8.LOG_SURROGATE_HEADER);
                cArr[i15] = c11;
                i11 += 4;
                i15++;
            } else if ((b11 & 224) == 224) {
                c10 = (char) (((b11 & 15) << 12) | ((bArr[i11 + 1] & Utf8.REPLACEMENT_BYTE) << 6) | (bArr[i11 + 2] & Utf8.REPLACEMENT_BYTE));
                i11 += 3;
            } else if ((b11 & 208) == 208 || (b11 & 192) == 192) {
                int i17 = (b11 & 31) << 6;
                byte b12 = bArr[i11 + 1];
                c10 = (char) (i17 | (b12 & Utf8.REPLACEMENT_BYTE));
                i11 += 2;
            } else {
                c10 = (char) (b11 & 255);
                i11++;
            }
            cArr[i15] = c10;
            i15++;
        }
        return new String(cArr);
    }
}
