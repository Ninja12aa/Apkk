package p107gc;

import B.l;
import android.support.v4.media.session.c;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: renamed from: gc.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2719d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L4 f28181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f28183c;

    public C2719d0(L4 l9, int i10) {
        this.f28181a = l9;
        this.f28182b = i10;
        int[] iArr = new int[i10 + 1];
        this.f28183c = iArr;
        iArr[i10] = 1;
    }

    public C2719d0(L4 l9, byte[] bArr) {
        this.f28181a = l9;
        int i10 = 8;
        int i11 = 1;
        while (l9.f27864a > i10) {
            i11++;
            i10 += 8;
        }
        if (bArr.length % i11 != 0) {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
        this.f28183c = new int[bArr.length / i11];
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f28183c;
            if (i12 >= iArr.length) {
                if (iArr.length != 1 && iArr[iArr.length - 1] == 0) {
                    throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                }
                b();
                return;
            }
            int i14 = 0;
            while (i14 < i10) {
                int[] iArr2 = this.f28183c;
                iArr2[i12] = ((bArr[i13] & 255) << i14) ^ iArr2[i12];
                i14 += 8;
                i13++;
            }
            if (!this.f28181a.b(this.f28183c[i12])) {
                throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
            }
            i12++;
        }
    }

    public C2719d0(L4 l9, int[] iArr) {
        int[] iArr2;
        this.f28181a = l9;
        int iA = a(iArr);
        if (iA == -1) {
            iArr2 = new int[1];
        } else {
            int i10 = iA + 1;
            if (iArr.length == i10) {
                iArr2 = new int[iArr.length];
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            } else {
                int[] iArr3 = new int[i10];
                System.arraycopy(iArr, 0, iArr3, 0, i10);
                iArr2 = iArr3;
            }
        }
        this.f28183c = iArr2;
        b();
    }

    public C2719d0(C2719d0 c2719d0) {
        this.f28181a = c2719d0.f28181a;
        this.f28182b = c2719d0.f28182b;
        int[] iArr = c2719d0.f28183c;
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        this.f28183c = iArr2;
    }

    public static int a(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    public final void b() {
        int length = this.f28183c.length;
        do {
            this.f28182b = length - 1;
            length = this.f28182b;
            if (length < 0) {
                return;
            }
        } while (this.f28183c[length] == 0);
    }

    public final int[] c(int[] iArr, int i10) {
        int iA = a(iArr);
        if (iA == -1 || i10 == 0) {
            return new int[1];
        }
        if (i10 == 1) {
            int[] iArr2 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            return iArr2;
        }
        int[] iArr3 = new int[iA + 1];
        while (iA >= 0) {
            iArr3[iA] = C2813t.b(iArr[iA], i10, this.f28181a.f27865b);
            iA--;
        }
        return iArr3;
    }

    public final int[] d(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            int i10 = iArr3[length];
            int i11 = iArr[length];
            this.f28181a.getClass();
            iArr3[length] = i10 ^ i11;
        }
        return iArr3;
    }

    public final int e(int i10) {
        if (i10 < 0 || i10 > this.f28182b) {
            return 0;
        }
        return this.f28183c[i10];
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C2719d0)) {
            C2719d0 c2719d0 = (C2719d0) obj;
            if (this.f28181a.equals(c2719d0.f28181a) && this.f28182b == c2719d0.f28182b) {
                int[] iArr = this.f28183c;
                int[] iArr2 = c2719d0.f28183c;
                int iA = a(iArr);
                if (iA == a(iArr2)) {
                    for (int i10 = 0; i10 <= iA; i10++) {
                        if (iArr[i10] == iArr2[i10]) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final byte[] f() {
        int i10 = 8;
        int i11 = 1;
        while (this.f28181a.f27864a > i10) {
            i11++;
            i10 += 8;
        }
        byte[] bArr = new byte[this.f28183c.length * i11];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f28183c.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                bArr[i12] = (byte) (this.f28183c[i13] >>> i14);
                i14 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public final int hashCode() {
        int i10 = this.f28181a.f27865b;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28183c;
            if (i11 >= iArr.length) {
                return i10;
            }
            i10 = (i10 * 31) + iArr[i11];
            i11++;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(" Polynomial over ");
        L4 l9 = this.f28181a;
        sb2.append(l9.toString());
        sb2.append(": \n");
        String string = sb2.toString();
        for (int i10 = 0; i10 < this.f28183c.length; i10++) {
            StringBuilder sbN = c.n(string);
            int i11 = this.f28183c[i10];
            String strK = "";
            for (int i12 = 0; i12 < l9.f27864a; i12++) {
                strK = l.k((((byte) i11) & 1) == 0 ? "0" : "1", strK);
                i11 >>>= 1;
            }
            sbN.append(strK);
            sbN.append("Y^");
            sbN.append(i10);
            sbN.append("+");
            string = sbN.toString();
        }
        return j.l(string, ";");
    }
}
