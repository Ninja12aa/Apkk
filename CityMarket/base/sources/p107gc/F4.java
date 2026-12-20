package p107gc;

import com.medallia.digital.mobilesdk.C2606t1;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes3.dex */
public class F4 extends AbstractC2785o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[][] f27716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27717d;

    public F4(int i10, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length != ((i10 + 31) >> 5)) {
            throw new ArithmeticException("Int array does not match given number of columns.");
        }
        this.f28359b = i10;
        this.f28358a = iArr.length;
        this.f27717d = iArr2.length;
        int i11 = i10 & 31;
        int i12 = i11 == 0 ? -1 : (1 << i11) - 1;
        for (int i13 = 0; i13 < this.f28358a; i13++) {
            int[] iArr3 = iArr[i13];
            int i14 = this.f27717d - 1;
            iArr3[i14] = iArr3[i14] & i12;
        }
        this.f27716c = iArr;
    }

    public F4(F4 f10) {
        this.f28359b = f10.f28359b;
        this.f28358a = f10.f28358a;
        this.f27717d = f10.f27717d;
        this.f27716c = new int[f10.f27716c.length][];
        int i10 = 0;
        while (true) {
            int[][] iArr = this.f27716c;
            if (i10 >= iArr.length) {
                return;
            }
            int[] iArr2 = f10.f27716c[i10];
            int[] iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            iArr[i10] = iArr3;
            i10++;
        }
    }

    public F4(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.f28358a = C2813t.c(0, bArr);
        int iC = C2813t.c(4, bArr);
        this.f28359b = iC;
        int i10 = this.f28358a;
        int i11 = ((iC + 7) >>> 3) * i10;
        if (i10 > 0) {
            int i12 = 8;
            if (i11 == bArr.length - 8) {
                int i13 = (iC + 31) >>> 5;
                this.f27717d = i13;
                this.f27716c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i13);
                int i14 = iC >> 5;
                int i15 = iC & 31;
                for (int i16 = 0; i16 < this.f28358a; i16++) {
                    int i17 = 0;
                    while (i17 < i14) {
                        this.f27716c[i16][i17] = C2813t.c(i12, bArr);
                        i17++;
                        i12 += 4;
                    }
                    int i18 = 0;
                    while (i18 < i15) {
                        int[] iArr = this.f27716c[i16];
                        iArr[i14] = ((bArr[i12] & 255) << i18) ^ iArr[i14];
                        i18 += 8;
                        i12++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }

    public final byte[] a() {
        int[][] iArr;
        int i10 = (this.f28359b + 7) >>> 3;
        int i11 = this.f28358a;
        int i12 = 8;
        byte[] bArr = new byte[(i10 * i11) + 8];
        C2813t.j(i11, 0, bArr);
        C2813t.j(this.f28359b, 4, bArr);
        int i13 = this.f28359b;
        int i14 = i13 >>> 5;
        int i15 = i13 & 31;
        for (int i16 = 0; i16 < this.f28358a; i16++) {
            int i17 = 0;
            while (true) {
                iArr = this.f27716c;
                if (i17 >= i14) {
                    break;
                }
                C2813t.j(iArr[i16][i17], i12, bArr);
                i17++;
                i12 += 4;
            }
            int i18 = 0;
            while (i18 < i15) {
                bArr[i12] = (byte) ((iArr[i16][i14] >>> i18) & C2606t1.f25309c);
                i18 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof F4)) {
            return false;
        }
        F4 f10 = (F4) obj;
        if (this.f28358a != f10.f28358a || this.f28359b != f10.f28359b || this.f27717d != f10.f27717d) {
            return false;
        }
        for (int i10 = 0; i10 < this.f28358a; i10++) {
            if (!C2813t.k(this.f27716c[i10], f10.f27716c[i10])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = (((this.f28358a * 31) + this.f28359b) * 31) + this.f27717d;
        for (int i10 = 0; i10 < this.f28358a; i10++) {
            iHashCode = (iHashCode * 31) + this.f27716c[i10].hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        int[][] iArr;
        int i10 = this.f28359b & 31;
        int i11 = this.f27717d;
        int i12 = i10 == 0 ? i11 : i11 - 1;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i13 = 0; i13 < this.f28358a; i13++) {
            stringBuffer.append(i13 + ": ");
            int i14 = 0;
            while (true) {
                iArr = this.f27716c;
                if (i14 >= i12) {
                    break;
                }
                int i15 = iArr[i13][i14];
                for (int i16 = 0; i16 < 32; i16++) {
                    if (((i15 >>> i16) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
                i14++;
            }
            int i17 = iArr[i13][i11 - 1];
            for (int i18 = 0; i18 < i10; i18++) {
                if (((i17 >>> i18) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }
}
