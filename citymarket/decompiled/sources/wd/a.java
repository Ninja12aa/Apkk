package wd;

import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.lang.reflect.Array;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class a extends g {

    /* renamed from: c, reason: collision with root package name */
    private int[][] f35818c;

    /* renamed from: d, reason: collision with root package name */
    private int f35819d;

    public a(int i10, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length != ((i10 + 31) >> 5)) {
            throw new ArithmeticException("Int array does not match given number of columns.");
        }
        this.f35830b = i10;
        this.f35829a = iArr.length;
        this.f35819d = iArr2.length;
        int i11 = i10 & 31;
        int i12 = i11 == 0 ? -1 : (1 << i11) - 1;
        for (int i13 = 0; i13 < this.f35829a; i13++) {
            int[] iArr3 = iArr[i13];
            int i14 = this.f35819d - 1;
            iArr3[i14] = iArr3[i14] & i12;
        }
        this.f35818c = iArr;
    }

    public byte[] c() {
        int i10 = (this.f35830b + 7) >>> 3;
        int i11 = this.f35829a;
        int i12 = 8;
        byte[] bArr = new byte[(i10 * i11) + 8];
        f.a(i11, bArr, 0);
        f.a(this.f35830b, bArr, 4);
        int i13 = this.f35830b;
        int i14 = i13 >>> 5;
        int i15 = i13 & 31;
        for (int i16 = 0; i16 < this.f35829a; i16++) {
            int i17 = 0;
            while (i17 < i14) {
                f.a(this.f35818c[i16][i17], bArr, i12);
                i17++;
                i12 += 4;
            }
            int i18 = 0;
            while (i18 < i15) {
                bArr[i12] = (byte) ((this.f35818c[i16][i14] >>> i18) & j3.f23711c);
                i18 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f35829a != aVar.f35829a || this.f35830b != aVar.f35830b || this.f35819d != aVar.f35819d) {
            return false;
        }
        for (int i10 = 0; i10 < this.f35829a; i10++) {
            if (!d.b(this.f35818c[i10], aVar.f35818c[i10])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i10 = (((this.f35829a * 31) + this.f35830b) * 31) + this.f35819d;
        for (int i11 = 0; i11 < this.f35829a; i11++) {
            i10 = (i10 * 31) + xd.a.m(this.f35818c[i11]);
        }
        return i10;
    }

    public String toString() {
        int i10 = this.f35830b & 31;
        int i11 = this.f35819d;
        if (i10 != 0) {
            i11--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < this.f35829a; i12++) {
            stringBuffer.append(i12 + ": ");
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = this.f35818c[i12][i13];
                for (int i15 = 0; i15 < 32; i15++) {
                    if (((i14 >>> i15) & 1) == 0) {
                        stringBuffer.append(PolyshapeWriter.KEY_POINT);
                    } else {
                        stringBuffer.append(PolyshapeWriter.KEY_LINE);
                    }
                }
                stringBuffer.append(PolyshapeWriter.KEY_SEPERATOR);
            }
            int i16 = this.f35818c[i12][this.f35819d - 1];
            for (int i17 = 0; i17 < i10; i17++) {
                if (((i16 >>> i17) & 1) == 0) {
                    stringBuffer.append(PolyshapeWriter.KEY_POINT);
                } else {
                    stringBuffer.append(PolyshapeWriter.KEY_LINE);
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public a(a aVar) {
        this.f35830b = aVar.a();
        this.f35829a = aVar.b();
        this.f35819d = aVar.f35819d;
        this.f35818c = new int[aVar.f35818c.length][];
        int i10 = 0;
        while (true) {
            int[][] iArr = this.f35818c;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = d.a(aVar.f35818c[i10]);
            i10++;
        }
    }

    public a(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.f35829a = f.e(bArr, 0);
        int e10 = f.e(bArr, 4);
        this.f35830b = e10;
        int i10 = this.f35829a;
        int i11 = ((e10 + 7) >>> 3) * i10;
        if (i10 > 0) {
            int i12 = 8;
            if (i11 == bArr.length - 8) {
                int i13 = (e10 + 31) >>> 5;
                this.f35819d = i13;
                this.f35818c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i13);
                int i14 = this.f35830b;
                int i15 = i14 >> 5;
                int i16 = i14 & 31;
                for (int i17 = 0; i17 < this.f35829a; i17++) {
                    int i18 = 0;
                    while (i18 < i15) {
                        this.f35818c[i17][i18] = f.e(bArr, i12);
                        i18++;
                        i12 += 4;
                    }
                    int i19 = 0;
                    while (i19 < i16) {
                        int[] iArr = this.f35818c[i17];
                        iArr[i15] = ((bArr[i12] & UnsignedBytes.MAX_VALUE) << i19) ^ iArr[i15];
                        i19 += 8;
                        i12++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }
}
